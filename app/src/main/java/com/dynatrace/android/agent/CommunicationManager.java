package com.dynatrace.android.agent;

import android.os.Looper;
import com.dynatrace.android.agent.BasicSegment;
import com.dynatrace.android.agent.comm.CommHandler;
import com.dynatrace.android.agent.comm.CommunicationProblemListener;
import com.dynatrace.android.agent.comm.CommunicationProblemListenerTask;
import com.dynatrace.android.agent.comm.HttpResponse;
import com.dynatrace.android.agent.comm.InvalidResponseException;
import com.dynatrace.android.agent.comm.MonitoringDataPacket;
import com.dynatrace.android.agent.comm.RequestExecutor;
import com.dynatrace.android.agent.communication.CommunicationManagerBridge;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.conf.ServerConfigurationManager;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.db.DataAccessObject;
import com.dynatrace.android.agent.db.DatabaseWriteQueue;
import com.dynatrace.android.agent.db.MonitoringDataEntity;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.util.Utility;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.common.net.HttpHeaders;
import java.io.File;
import java.io.IOException;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes.dex */
public class CommunicationManager {
    private static final int COMM_MAX_RETRIES = 3;
    private static final String TAG = Global.LOG_PREFIX + "CommunicationManager";
    private CalloutTable calloutTable;
    private CommunicationProblemListener communicationProblemListener;
    private ConnectionAttemptMonitor connAttemptMonitor;
    protected DataAccessObject dao;
    private ThreadPoolExecutor executor;
    private Thread mtEventSender;
    private Timer mtTimer;
    RequestExecutor requestExecutor;
    BasicSegment.UpdatableDataGenerator updatableDataGenerator = new BasicSegment.UpdatableDataGenerator();
    TimeLineProvider timeLineProvider = TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER;
    private final Object serverConfigLock = new Object();
    private final Object sessionConfigLock = new Object();
    private AtomicBoolean mForceUemUpdate = new AtomicBoolean(false);
    private AtomicBoolean mForceSendEvent = new AtomicBoolean(false);
    private AtomicBoolean mUemActive = new AtomicBoolean(false);
    private boolean mEventSenderActive = false;
    private long uemLastUpdate = 0;
    private AgentStateListener agentStateListener = null;
    private CommunicationManagerBridge communicationManagerBridge = null;
    private boolean bpV4Enabled = false;
    private volatile boolean waitingForInitialBPv4Config = true;
    private WriteLock writeLock = new WriteLock(this, null);

    enum SendState {
        NO_DATA,
        DATA_NOT_SENT,
        MORE_DATA_AVAILABLE,
        FINISHED
    }

    CommunicationManager(CalloutTable calloutTable) {
        this.calloutTable = calloutTable;
    }

    void startup(DataAccessObject dataAccessObject, Configuration configuration, AgentStateListener agentStateListener, CommunicationManagerBridge communicationManagerBridge) {
        this.communicationManagerBridge = communicationManagerBridge;
        this.dao = dataAccessObject;
        this.agentStateListener = agentStateListener;
        this.communicationProblemListener = configuration.communicationProblemListener;
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        boolean zIsBp4Enabled = serverConfiguration.isBp4Enabled();
        this.bpV4Enabled = zIsBp4Enabled;
        if (!zIsBp4Enabled) {
            this.waitingForInitialBPv4Config = false;
        }
        dataAccessObject.deleteOldEvents(this.timeLineProvider.now(), serverConfiguration.isCachingCrashes());
        if (this.communicationProblemListener != null) {
            this.executor = new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        }
        this.requestExecutor = new RequestExecutor(new CommHandler(), configuration, new ServerConfigurationManager(configuration.appIdEncoded));
        Thread thread = this.mtEventSender;
        if (thread != null && thread.isAlive()) {
            try {
                this.mtEventSender.interrupt();
            } catch (Exception e) {
                if (Global.DEBUG) {
                    Utility.zlogE(TAG, "event sender thread problem", e);
                }
            }
        }
        EventSenderThread eventSenderThread = new EventSenderThread(this, null);
        this.mtEventSender = eventSenderThread;
        eventSenderThread.start();
        this.mUemActive.set(true);
    }

    void startTimerLoop(boolean z) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        synchronized (this) {
            if (this.mtTimer != null) {
                return;
            }
            if (z || (connectionAttemptMonitor = this.connAttemptMonitor) == null) {
                this.connAttemptMonitor = new ConnectionAttemptMonitor(3);
            } else {
                connectionAttemptMonitor.restartTimer();
            }
            Timer timer = new Timer(TAG);
            this.mtTimer = timer;
            timer.schedule(new DataSendTimerTask(), this.mEventSenderActive ? 0L : 100L, RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT);
        }
    }

    protected void stopTimerLoop() {
        synchronized (this) {
            Timer timer = this.mtTimer;
            if (timer != null) {
                timer.cancel();
                this.mtTimer.purge();
            }
            this.mtTimer = null;
            this.calloutTable.purge();
            ConnectionAttemptMonitor connectionAttemptMonitor = this.connAttemptMonitor;
            if (connectionAttemptMonitor != null) {
                connectionAttemptMonitor.cancelTimer();
            }
        }
    }

    SendState sendMonitoringData(ServerConfiguration serverConfiguration, long j) {
        SendState sendState;
        String str;
        StringBuilder sb;
        if (!this.writeLock.available()) {
            return SendState.NO_DATA;
        }
        try {
            long jNow = this.timeLineProvider.now();
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "sendMonitoringData begin @" + jNow);
            }
            DatabaseWriteQueue.getInstance().flushQueue();
            this.dao.deleteOldEvents(jNow, serverConfiguration.isCachingCrashes());
            if (serverConfiguration.isCachingCrashes()) {
                this.dao.deleteOldCrashes(serverConfiguration.getMaxCachedCrashesCount());
            }
            MonitoringDataEntity monitoringDataEntityFetchEvents = this.dao.fetchEvents(serverConfiguration.maxSendLength(), this.updatableDataGenerator, jNow);
            if (monitoringDataEntityFetchEvents == null) {
                sendState = SendState.NO_DATA;
                if (Global.DEBUG) {
                    str = TAG;
                    sb = new StringBuilder("sendMonitoringData end @");
                    sb.append(this.timeLineProvider.now());
                    Utility.zlogD(str, sb.toString());
                }
            } else {
                if (handleSendEvents(serverConfiguration, monitoringDataEntityFetchEvents.monitoringData, monitoringDataEntityFetchEvents.serverId, monitoringDataEntityFetchEvents.visitorId == j, monitoringDataEntityFetchEvents.visitorId, monitoringDataEntityFetchEvents.sessionId, !monitoringDataEntityFetchEvents.finished)) {
                    this.dao.deleteSentEvents(monitoringDataEntityFetchEvents);
                    sendState = monitoringDataEntityFetchEvents.finished ? SendState.FINISHED : SendState.MORE_DATA_AVAILABLE;
                    if (Global.DEBUG) {
                        str = TAG;
                        sb = new StringBuilder("sendMonitoringData end @");
                        sb.append(this.timeLineProvider.now());
                        Utility.zlogD(str, sb.toString());
                    }
                } else {
                    sendState = SendState.DATA_NOT_SENT;
                    if (Global.DEBUG) {
                        str = TAG;
                        sb = new StringBuilder("sendMonitoringData end @");
                        sb.append(this.timeLineProvider.now());
                        Utility.zlogD(str, sb.toString());
                    }
                }
            }
            this.writeLock.release();
            return sendState;
        } catch (Throwable th) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "sendMonitoringData end @" + this.timeLineProvider.now());
            }
            this.writeLock.release();
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean handleSendEvents(ServerConfiguration serverConfiguration, MonitoringDataPacket monitoringDataPacket, int i, boolean z, long j, long j2, boolean z2) {
        boolean zAddNewVisitorInfoToDataChunk;
        try {
            if (AdkSettings.getInstance().newVisitorSent.get() || AdkSettings.getInstance().newVisitorSentPending.get() || !z) {
                zAddNewVisitorInfoToDataChunk = false;
            } else {
                zAddNewVisitorInfoToDataChunk = BasicSegment.addNewVisitorInfoToDataChunk(monitoringDataPacket);
                if (zAddNewVisitorInfoToDataChunk) {
                    try {
                        AdkSettings.getInstance().newVisitorSentPending.set(true);
                    } catch (Exception e) {
                        e = e;
                        if (zAddNewVisitorInfoToDataChunk) {
                            AdkSettings.getInstance().newVisitorSentPending.set(false);
                        }
                        if (Global.DEBUG) {
                            logRequestError("data request failed", e);
                        }
                        handleRequestError(e);
                        return false;
                    }
                }
            }
            ServerConfiguration serverConfigurationSendData = this.requestExecutor.sendData(serverConfiguration, monitoringDataPacket.generatePayload(), i, j, j2, z2);
            if (zAddNewVisitorInfoToDataChunk) {
                AdkSettings.getInstance().setNewVisitorSent(true);
                AdkSettings.getInstance().newVisitorSentPending.set(false);
            }
            handleConfigReceivedFromDataRequest(serverConfigurationSendData);
            return true;
        } catch (Exception e2) {
            e = e2;
            zAddNewVisitorInfoToDataChunk = false;
        }
    }

    private void forceUemStateUpdate(ServerConfiguration serverConfiguration, Session session) {
        this.dao.deleteOldEvents(this.timeLineProvider.now(), serverConfiguration.isCachingCrashes());
        try {
            handleConfigReceivedFromConfigRequest(session, this.requestExecutor.sendBeacon(serverConfiguration, !session.isConfigurationApplied(), AdkSettings.getInstance().serverId, session));
        } catch (Exception e) {
            if (Global.DEBUG) {
                logRequestError("beacon request failed", e);
            }
            handleRequestError(e);
        }
        if (Session.currentSession().isConfigurationApplied()) {
            this.mForceUemUpdate.set(false);
        }
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("UEM state update: UEM state: %b mForceUemUpdate: %b", Boolean.valueOf(this.mUemActive.get()), Boolean.valueOf(this.mForceUemUpdate.get())));
        }
    }

    private void logRequestError(String str, Exception exc) {
        if (exc instanceof UnknownHostException) {
            String str2 = TAG;
            Utility.zlogD(str2, str);
            Utility.zlogD(str2, exc.toString());
            return;
        }
        Utility.zlogD(TAG, str, exc);
    }

    protected void flushEvents() {
        if (this.waitingForInitialBPv4Config) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot flush events while still waiting for BPv4 configuration");
            }
        } else {
            synchronized (this.mtEventSender) {
                this.mForceSendEvent.set(true);
                this.mtEventSender.notify();
            }
        }
    }

    void scheduleNewBeaconRequest() {
        synchronized (this.mtEventSender) {
            this.mForceUemUpdate.set(true);
            this.mtEventSender.notify();
        }
    }

    protected void shutdown(long j) {
        ThreadPoolExecutor threadPoolExecutor = this.executor;
        if (threadPoolExecutor != null) {
            threadPoolExecutor.shutdownNow();
        }
        this.mUemActive.set(false);
        Thread thread = this.mtEventSender;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Shutdown allocated time: %s ms threadId=%s", Long.valueOf(j), Long.valueOf(thread.getId())));
        }
        long jNow = this.timeLineProvider.now();
        synchronized (thread) {
            if (this.waitingForInitialBPv4Config) {
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, "Cannot force flush while still waiting for BPv4 configuration");
                }
            } else {
                this.mForceSendEvent.set(true);
            }
            this.mEventSenderActive = false;
            thread.notify();
        }
        if (thread.isAlive()) {
            try {
                thread.join(j);
            } catch (InterruptedException e) {
                if (Global.DEBUG) {
                    Utility.zlogE(TAG, String.format("Thread to send final events Interrupted, allotted time: %s ms", Long.valueOf(j)), e);
                }
            }
            if (thread.isAlive() && Global.DEBUG) {
                Utility.zlogE(TAG, String.format("Thread to send final events didn't complete in allotted time:%s ms", Long.valueOf(j)));
            }
        }
        this.requestExecutor.resetBeaconRetries();
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Shutdown took: %s ms threadID=%s", Long.valueOf(this.timeLineProvider.now() - jNow), Long.valueOf(thread.getId())));
        }
    }

    public void handleConfigReceivedFromOneAgent(ServerConfiguration serverConfiguration) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        handleConfigReceived(Session.currentSession(), serverConfiguration, false);
        if (this.waitingForInitialBPv4Config && this.mtTimer != null && (connectionAttemptMonitor = this.connAttemptMonitor) != null) {
            connectionAttemptMonitor.notifyConnectionState(true, false);
        }
        this.waitingForInitialBPv4Config = false;
    }

    private void handleConfigReceivedFromConfigRequest(Session session, ServerConfiguration serverConfiguration) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        handleConfigReceived(session, serverConfiguration, true);
        if (this.mtTimer == null || (connectionAttemptMonitor = this.connAttemptMonitor) == null) {
            return;
        }
        connectionAttemptMonitor.notifyConnectionState(true, false);
    }

    private void handleConfigReceivedFromDataRequest(ServerConfiguration serverConfiguration) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        handleConfigReceived(null, serverConfiguration, true);
        if (this.mtTimer == null || (connectionAttemptMonitor = this.connAttemptMonitor) == null) {
            return;
        }
        connectionAttemptMonitor.notifyConnectionState(true, false);
    }

    private void handleConfigReceived(Session session, ServerConfiguration serverConfiguration, boolean z) {
        CommunicationManagerBridge communicationManagerBridge;
        synchronized (this.serverConfigLock) {
            ServerConfiguration serverConfiguration2 = AdkSettings.getInstance().getServerConfiguration();
            if (serverConfiguration.getTimestamp() >= serverConfiguration2.getTimestamp()) {
                this.mUemActive.set(serverConfiguration.isCaptureOn());
                if (serverConfiguration.getStatus() == ServerConfiguration.Status.ERROR) {
                    if (Global.DEBUG) {
                        Utility.zlogD(TAG, "Received faulty settings that will turn the agent off");
                    }
                } else {
                    AdkSettings.getInstance().preferencesManager.setServerConfiguration(serverConfiguration);
                }
                Core.applyServerConfiguration(serverConfiguration);
                boolean z2 = false;
                boolean z3 = serverConfiguration.getTimestamp() > serverConfiguration2.getTimestamp();
                if (z && (communicationManagerBridge = this.communicationManagerBridge) != null) {
                    communicationManagerBridge.updateConfigurationInNewAgent(serverConfiguration);
                }
                AgentStateListener agentStateListener = this.agentStateListener;
                if (agentStateListener != null) {
                    if (z3) {
                        agentStateListener.onServerConfigurationChanged(serverConfiguration);
                    }
                    if (serverConfiguration.isSwitchServer()) {
                        this.agentStateListener.onServerIdForceChanged(serverConfiguration.getServerId());
                    }
                }
                if (session == null || session.isConfigurationApplied()) {
                    return;
                }
                synchronized (this.sessionConfigLock) {
                    if (!session.isConfigurationApplied()) {
                        session.handleTrafficLimitation(serverConfiguration);
                        z2 = true;
                    }
                }
                if (z2) {
                    if (this.agentStateListener != null) {
                        this.agentStateListener.onSessionStatusChanged(session, serverConfiguration, new SrBeaconParamListener());
                    }
                    if (!session.isActive()) {
                        this.dao.deleteEventsFromVisit(session.visitorId, session.sessionId);
                    } else {
                        updateSessionPropertiesForEvents(session);
                    }
                    Core.handleTrafficLimitationForCookies(session);
                    return;
                }
                return;
            }
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Discard too old configuration");
            }
        }
    }

    private void handleRequestError(Exception exc) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        List<String> list;
        boolean z = exc instanceof InvalidResponseException;
        if (z) {
            HttpResponse response = ((InvalidResponseException) exc).getResponse();
            if (response.responseCode == 429 && (list = response.headers.get(HttpHeaders.RETRY_AFTER)) != null && !list.isEmpty()) {
                try {
                    int i = Integer.parseInt(list.get(0));
                    this.mUemActive.set(false);
                    DatabaseWriteQueue.getInstance().flushQueue();
                    Core.dao.deleteAllEvents();
                    ConnectionAttemptMonitor connectionAttemptMonitor2 = this.connAttemptMonitor;
                    if (connectionAttemptMonitor2 != null) {
                        connectionAttemptMonitor2.notifyStateTooManyRequests(i);
                        return;
                    }
                } catch (NumberFormatException e) {
                    if (Global.DEBUG) {
                        Utility.zlogE(TAG, "can't parse Retry-After header", e);
                    }
                }
            }
        }
        if (this.communicationProblemListener == null) {
            handleRequestError(false);
            return;
        }
        if (z) {
            this.mUemActive.set(false);
            if (this.mtTimer != null && (connectionAttemptMonitor = this.connAttemptMonitor) != null) {
                connectionAttemptMonitor.stop();
            }
        } else {
            handleRequestError(true);
        }
        if (this.executor.isShutdown()) {
            return;
        }
        this.executor.execute(new CommunicationProblemListenerTask(this.communicationProblemListener, exc));
    }

    private void handleRequestError(boolean z) {
        ConnectionAttemptMonitor connectionAttemptMonitor;
        this.mUemActive.set(false);
        if (this.mtTimer == null || (connectionAttemptMonitor = this.connAttemptMonitor) == null) {
            return;
        }
        connectionAttemptMonitor.notifyConnectionState(false, z);
    }

    boolean isUemActive() {
        return this.mUemActive.get();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doSenderTask(boolean z) {
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("EventSender active ... mForceSendEvent=%b mForceUemUpdate=%b", Boolean.valueOf(this.mForceSendEvent.get()), Boolean.valueOf(this.mForceUemUpdate.get())));
        }
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        if (!z) {
            this.dao.deleteOldEvents(this.timeLineProvider.now(), serverConfiguration.isCachingCrashes());
            return;
        }
        Session sessionCurrentSession = Session.currentSession();
        if (sessionCurrentSession.isConfigurationApplied() && this.mForceSendEvent.compareAndSet(true, false)) {
            int i = AnonymousClass1.$SwitchMap$com$dynatrace$android$agent$CommunicationManager$SendState[sendMonitoringData(serverConfiguration, sessionCurrentSession.visitorId).ordinal()];
            if (i == 1) {
                handleFlagUemUpdate(serverConfiguration);
                return;
            }
            if (i == 2) {
                this.mForceSendEvent.set(true);
                handleFlagUemUpdate(serverConfiguration);
                return;
            } else if (i == 3) {
                this.mForceSendEvent.set(true);
                return;
            } else {
                if (i == 4 && this.mForceUemUpdate.get()) {
                    forceUemStateUpdate(serverConfiguration, sessionCurrentSession);
                    return;
                }
                return;
            }
        }
        if (this.mForceUemUpdate.get()) {
            forceUemStateUpdate(serverConfiguration, sessionCurrentSession);
        } else {
            if (sessionCurrentSession.isConfigurationApplied() || !this.mForceSendEvent.get()) {
                return;
            }
            forceUemStateUpdate(serverConfiguration, sessionCurrentSession);
        }
    }

    /* JADX INFO: renamed from: com.dynatrace.android.agent.CommunicationManager$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$dynatrace$android$agent$CommunicationManager$SendState;

        static {
            int[] iArr = new int[SendState.values().length];
            $SwitchMap$com$dynatrace$android$agent$CommunicationManager$SendState = iArr;
            try {
                iArr[SendState.FINISHED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$CommunicationManager$SendState[SendState.MORE_DATA_AVAILABLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$CommunicationManager$SendState[SendState.DATA_NOT_SENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$dynatrace$android$agent$CommunicationManager$SendState[SendState.NO_DATA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    private void handleFlagUemUpdate(ServerConfiguration serverConfiguration) {
        Session sessionCurrentSession = Session.currentSession();
        if (sessionCurrentSession.isConfigurationApplied()) {
            this.mForceUemUpdate.set(false);
        } else if (this.mForceUemUpdate.get()) {
            forceUemStateUpdate(serverConfiguration, sessionCurrentSession);
        }
    }

    boolean sendCrashData(CustomSegment customSegment, int i, Session session) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(customSegment.createEventData().toString());
        MonitoringDataPacket monitoringDataPacket = new MonitoringDataPacket(Core.getOcvbString(customSegment.session) + this.updatableDataGenerator.generateUpdatableData(session.sessionStartTime, session.multiplicity, session.srBasicParam), arrayList);
        boolean z = Thread.currentThread() == Looper.getMainLooper().getThread();
        boolean z2 = customSegment.getParentTagId() == 0;
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        if (z) {
            PostCrashReportThread postCrashReportThread = new PostCrashReportThread(this, serverConfiguration, monitoringDataPacket, i, z2, session.visitorId, session.sessionId, null);
            postCrashReportThread.start();
            try {
                postCrashReportThread.join(5000L);
            } catch (InterruptedException e) {
                if (Global.DEBUG) {
                    Utility.zlogE(TAG, "crash reporting thread problem", e);
                }
            }
            return postCrashReportThread.hasBeenSuccessfully();
        }
        return handleSendEvents(serverConfiguration, monitoringDataPacket, i, z2, session.visitorId, session.sessionId, false);
    }

    void startNewSession(Session session) {
        if (this.waitingForInitialBPv4Config) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "New Session: waiting for the GET request executed via BPv4");
                return;
            }
            return;
        }
        this.mForceUemUpdate.set(session.isActive());
    }

    private void updateSessionPropertiesForEvents(Session session) {
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "updateSessionPropertiesForEvents");
        }
        DatabaseWriteQueue.getInstance().flushQueue();
        this.dao.updateSessionProperties(session);
    }

    class EventSenderThread extends Thread {
        /* synthetic */ EventSenderThread(CommunicationManager communicationManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        private EventSenderThread() {
            super(Global.LOG_PREFIX + "EventSenderThread");
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            boolean z;
            CommunicationManager.this.mEventSenderActive = true;
            do {
                try {
                } catch (InterruptedException unused) {
                    return;
                } catch (Exception e) {
                    if (Global.DEBUG) {
                        Utility.zlogD(CommunicationManager.TAG, e.getMessage(), e);
                        return;
                    }
                    return;
                }
                synchronized (this) {
                    if (!CommunicationManager.this.mEventSenderActive) {
                        return;
                    }
                    wait();
                    z = CommunicationManager.this.mEventSenderActive;
                    CommunicationManager.this.doSenderTask(AndroidMetrics.getInstance().isNetworkAvailable());
                    return;
                }
            } while (z);
        }
    }

    class DataSendTimerTask extends TimerTask {
        DataSendTimerTask() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (CommunicationManager.this.connAttemptMonitor != null) {
                if (CommunicationManager.this.connAttemptMonitor.moreAttemptsAllowed() || CommunicationManager.this.mUemActive.get()) {
                    long jNow = CommunicationManager.this.timeLineProvider.now() - CommunicationManager.this.uemLastUpdate;
                    if (CommunicationManager.this.connAttemptMonitor.reconnAttemptInProgress()) {
                        CommunicationManager.this.mForceUemUpdate.set(CommunicationManager.this.connAttemptMonitor.isTimeToConnect());
                        if (!CommunicationManager.this.mForceUemUpdate.get()) {
                            if (Global.DEBUG) {
                                Utility.zlogD(CommunicationManager.TAG, String.format("ReconnWait: mUemActive=%b lastCheck=%ds ago", Boolean.valueOf(CommunicationManager.this.mUemActive.get()), Long.valueOf(jNow / 1000)));
                                return;
                            }
                            return;
                        }
                    }
                    if (jNow >= 7200000 && !CommunicationManager.this.bpV4Enabled) {
                        CommunicationManager.this.mForceUemUpdate.set(true);
                    }
                    if (!CommunicationManager.this.mForceUemUpdate.get()) {
                        if (!CommunicationManager.this.waitingForInitialBPv4Config) {
                            CommunicationManager.this.mForceUemUpdate.set(CommunicationManager.this.connAttemptMonitor.isTimeToConnect() && Session.currentSession().isActive());
                        } else if (Global.DEBUG) {
                            Utility.zlogD(CommunicationManager.TAG, "TaskTimer: keep waiting for the GET request executed via BPv4");
                        }
                    }
                    if (Global.DEBUG) {
                        Utility.zlogD(CommunicationManager.TAG, String.format("TaskTimer mForceUemUpdate=%b mUemActive=%b waitingForInitialBPv4Config=%b", Boolean.valueOf(CommunicationManager.this.mForceUemUpdate.get()), Boolean.valueOf(CommunicationManager.this.mUemActive.get()), Boolean.valueOf(CommunicationManager.this.waitingForInitialBPv4Config)));
                    }
                    if (CommunicationManager.this.mUemActive.get() || CommunicationManager.this.mForceUemUpdate.get()) {
                        if (!CommunicationManager.this.waitingForInitialBPv4Config) {
                            if (CommunicationManager.this.calloutTable.isItTimeToSend()) {
                                CommunicationManager.this.mForceSendEvent.set(true);
                            }
                            if (CustomSegment.firstSendOccurred.get() == 1) {
                                CommunicationManager.this.mForceSendEvent.set(true);
                                CustomSegment.firstSendOccurred.set(2);
                            }
                        }
                        if (Global.DEBUG) {
                            Utility.zlogD(CommunicationManager.TAG, String.format("TaskTimer mForceSendEvent=%s thread ID=%d", Boolean.valueOf(CommunicationManager.this.mForceSendEvent.get()), Long.valueOf(CommunicationManager.this.mtEventSender.getId())));
                        }
                        if (CommunicationManager.this.mForceSendEvent.get() || CommunicationManager.this.mForceUemUpdate.get()) {
                            synchronized (CommunicationManager.this.mtEventSender) {
                                CommunicationManager.this.mtEventSender.notify();
                            }
                            CommunicationManager communicationManager = CommunicationManager.this;
                            communicationManager.uemLastUpdate = communicationManager.timeLineProvider.now();
                            return;
                        }
                        return;
                    }
                    return;
                }
                CommunicationManager.this.stopTimerLoop();
                Core.shutdown(99L);
                CommunicationManager.this.connAttemptMonitor = null;
                return;
            }
            if (Global.DEBUG) {
                Utility.zlogD(CommunicationManager.TAG, "invalid DataSendTimerTask appeared");
            }
            CommunicationManager.this.stopTimerLoop();
        }
    }

    class PostCrashReportThread extends Thread {
        private final boolean isRootEvent;
        private final MonitoringDataPacket monitoringData;
        private final ServerConfiguration serverConfig;
        private final int serverId;
        private final long sessionId;
        private boolean successfully;
        private final long visitorId;

        /* JADX INFO: Access modifiers changed from: private */
        public boolean hasBeenSuccessfully() {
            return this.successfully;
        }

        /* synthetic */ PostCrashReportThread(CommunicationManager communicationManager, ServerConfiguration serverConfiguration, MonitoringDataPacket monitoringDataPacket, int i, boolean z, long j, long j2, AnonymousClass1 anonymousClass1) {
            this(serverConfiguration, monitoringDataPacket, i, z, j, j2);
        }

        private PostCrashReportThread(ServerConfiguration serverConfiguration, MonitoringDataPacket monitoringDataPacket, int i, boolean z, long j, long j2) {
            this.successfully = false;
            setName("POST CrashReport");
            this.serverConfig = serverConfiguration;
            this.monitoringData = monitoringDataPacket;
            this.serverId = i;
            this.isRootEvent = z;
            this.visitorId = j;
            this.sessionId = j2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            this.successfully = CommunicationManager.this.handleSendEvents(this.serverConfig, this.monitoringData, this.serverId, this.isRootEvent, this.visitorId, this.sessionId, false);
        }
    }

    protected class WriteLock {
        private File lockFile;

        /* synthetic */ WriteLock(CommunicationManager communicationManager, AnonymousClass1 anonymousClass1) {
            this();
        }

        private WriteLock() {
        }

        public boolean available() {
            boolean z = false;
            try {
                File file = new File(AdkSettings.getInstance().getContext().getCacheDir() + File.separator + "Write.lock");
                boolean zExists = file.exists();
                if (!zExists || CommunicationManager.this.timeLineProvider.now() - file.lastModified() <= 60000) {
                    z = zExists;
                } else {
                    file.delete();
                    if (Global.DEBUG) {
                        Utility.zlogD(CommunicationManager.TAG, "Force taking write lock");
                    }
                }
                if (!z) {
                    try {
                    } catch (IOException e) {
                        if (Global.DEBUG) {
                            Utility.zlogE(CommunicationManager.TAG, e.toString());
                        }
                    }
                    if (file.createNewFile()) {
                        file.deleteOnExit();
                        this.lockFile = file;
                    } else {
                        z = true;
                    }
                }
                return !z;
            } catch (Exception e2) {
                if (Global.DEBUG) {
                    Utility.zlogE(CommunicationManager.TAG, e2.toString());
                }
                return false;
            }
        }

        void release() {
            File file = this.lockFile;
            if (file != null) {
                file.delete();
                this.lockFile = null;
            }
        }
    }
}
