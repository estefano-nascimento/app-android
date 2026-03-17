package com.dynatrace.android.agent;

import android.app.Activity;
import android.app.Application;
import android.location.Location;
import android.os.Build;
import com.dynatrace.android.agent.comm.HttpConstants;
import com.dynatrace.android.agent.communication.CommunicationManagerBridge;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.InitialServerIdProvider;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.ServerConfiguration;
import com.dynatrace.android.agent.cookie.CookieHandler;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.crash.CrashListener;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.db.DataAccessObject;
import com.dynatrace.android.agent.db.DatabaseWriteQueue;
import com.dynatrace.android.agent.events.eventsapi.CopyAttributeFilter;
import com.dynatrace.android.agent.events.eventsapi.EnrichmentAttributesGenerator;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregatorFactory;
import com.dynatrace.android.agent.events.eventsapi.EventPayloadGenerator;
import com.dynatrace.android.agent.events.eventsapi.EventPayloadUtility;
import com.dynatrace.android.agent.events.eventsapi.EventSegment;
import com.dynatrace.android.agent.events.ragetap.RageTapObserver;
import com.dynatrace.android.agent.metrics.AndroidMetrics;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.lifecycle.ActivityLifecycleMonitor;
import com.dynatrace.android.lifecycle.activitytracking.ActiveActivityMonitor;
import com.dynatrace.android.lifecycle.appstart.ApplicationStartMonitor;
import com.dynatrace.android.lifecycle.appstate.ApplicationStateMonitor;
import com.dynatrace.android.mixed.AgentServiceLocator;
import com.dynatrace.android.ragetap.detection.RageTapDetector;
import com.dynatrace.android.ragetap.measure.TapMonitorFactory;
import com.dynatrace.android.window.WindowCallbackMonitor;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class Core {
    public static final int DEFAULT_PURGE_DATA_TIMEOUT_MS = 540000;
    private static final int DEFAULT_SEND_EVENT_TIMEOUT_TICKS = 12;
    static final int FLUSH_WAIT_TIME_MS = 5000;
    static final int SECONDS_PER_TICK = 10;
    private static CookieHandler cookieHandler;
    public static DataAccessObject dao;
    private static final String TAG = Global.LOG_PREFIX + "Core";
    private static final ActivityLifecycleMonitor ACTIVITY_LIFECYCLE_MONITOR = new ActivityLifecycleMonitor();
    private static final ApplicationStartMonitor APPLICATION_START_MONITOR = new ApplicationStartMonitor();
    private static final ApplicationStateMonitor APPLICATION_STATE_MONITOR = new ApplicationStateMonitor();
    private static final ActiveActivityMonitor ACTIVE_ACTIVITY_MONITOR = new ActiveActivityMonitor();
    private static final WindowCallbackMonitor WINDOW_CALLBACK_MONITOR = new WindowCallbackMonitor();
    private static BasicSegment basicSegment = null;
    private static long mSendEventTimeoutTicks = 12;
    private static CalloutTable mCalloutTable = new CalloutTable(12);
    static CommunicationManager communicationManager = new CommunicationManager(mCalloutTable);
    private static AtomicBoolean isFirstStartup = new AtomicBoolean(true);
    private static AdkSettings adk = AdkSettings.getInstance();
    private static CrashReporter crashReporter = new CrashReporter(communicationManager);
    private static RageTapDetector rageTapDetector = null;
    private static CommunicationManagerBridge communicationManagerBridge = null;
    private static OneAgentStartup oneAgentStartup = null;

    public static ApplicationStartMonitor getApplicationStartMonitor() {
        return APPLICATION_START_MONITOR;
    }

    public static CalloutTable getCalloutTable() {
        return mCalloutTable;
    }

    static CrashListener getCrashListener() {
        return crashReporter;
    }

    public static void startNewSession(boolean z, PrivacyRules privacyRules) {
        startNewSession(z, privacyRules, TimeLineProvider.getSystemTime());
    }

    public static void startNewSession(boolean z, PrivacyRules privacyRules, long j) {
        long jGenerateVisitorId;
        long jUpdateSessionId;
        Session sessionStartNewSessionIfNeeded;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "new session with " + privacyRules.getPrivacySettings().toString());
        }
        if (privacyRules.keepVisitorId()) {
            jGenerateVisitorId = dao.getVisitorId();
            if (z && Session.currentSession().visitorId != jGenerateVisitorId) {
                AdkSettings.getInstance().setNewVisitorSent(false);
            }
            jUpdateSessionId = dao.updateSessionId();
            if (jUpdateSessionId < 0) {
                return;
            }
        } else {
            jGenerateVisitorId = dao.generateVisitorId();
            dao.deleteVisitorInformation();
            AdkSettings.getInstance().setNewVisitorSent(true);
            setGpsLocation(null);
            jUpdateSessionId = 1;
        }
        if (z) {
            sessionStartNewSessionIfNeeded = Session.startNewSession(privacyRules, j);
        } else {
            sessionStartNewSessionIfNeeded = Session.startNewSessionIfNeeded(privacyRules);
        }
        sessionStartNewSessionIfNeeded.visitorId = jGenerateVisitorId;
        sessionStartNewSessionIfNeeded.sessionId = jUpdateSessionId;
        if (!z) {
            sessionStartNewSessionIfNeeded.internalSetPrivacyRules(privacyRules);
        }
        startNewSession(sessionStartNewSessionIfNeeded, z);
    }

    public static void startNewSession(Session session, boolean z) {
        RageTapDetector rageTapDetector2;
        if (z) {
            resetLifecycleData();
        }
        ServerConfiguration serverConfiguration = AdkSettings.getInstance().getServerConfiguration();
        int serverId = serverConfiguration.getServerId();
        AdkSettings.getInstance().serverId = serverId;
        CommunicationManagerBridge communicationManagerBridge2 = communicationManagerBridge;
        if (communicationManagerBridge2 != null) {
            communicationManagerBridge2.updateServerId(serverId);
        }
        basicSegment.update(true);
        if (AdkSettings.getInstance().hybridApp) {
            if (!z) {
                cookieHandler.onAgentStart();
            }
            cookieHandler.onSessionStart(session, AdkSettings.appIdEncoded);
        }
        if (AdkSettings.getInstance().getConfiguration().isRageTapDetectionEnabled && (rageTapDetector2 = rageTapDetector) != null) {
            rageTapDetector2.onNewSession(session);
        }
        if (session.getPrivacyRules().shouldCollectEvent(EventType.ACTION_AUTO_LOADING_APP)) {
            DTXAutoAction dTXAutoAction = new DTXAutoAction(Global.LOADING + AdkSettings.applName, session, serverId, true);
            dTXAutoAction.updateEndTime();
            dTXAutoAction.endActionSequenceNum = Utility.getEventSeqNum();
            dTXAutoAction.eventType = EventType.ACTION_AUTO_LOADING_APP;
            saveSegment(dTXAutoAction);
        }
        communicationManager.startNewSession(session);
        flushEvents();
        AgentStateListener agentStateListener = adk.getAgentStateListener();
        if (agentStateListener != null) {
            agentStateListener.onNewSessionStarted(serverConfiguration, session, serverId, new SrBeaconParamListener());
        }
    }

    static void flushEvents() {
        if (dao == null) {
            return;
        }
        DatabaseWriteQueue.getInstance().flushQueue();
        mCalloutTable.purge();
        communicationManager.flushEvents();
    }

    static void applyServerConfiguration(ServerConfiguration serverConfiguration) {
        adk.switchServerConfiguration(serverConfiguration);
        long sendIntervalSec = (serverConfiguration.getSendIntervalSec() + 9) / 10;
        mSendEventTimeoutTicks = sendIntervalSec;
        mCalloutTable.changeSendEventTimeout(sendIntervalSec);
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Send event timeout set to: %s ticks", Long.valueOf(sendIntervalSec)));
        }
        if (serverConfiguration.isSwitchServer()) {
            int serverId = serverConfiguration.getServerId();
            AdkSettings.getInstance().serverId = serverId;
            CommunicationManagerBridge communicationManagerBridge2 = communicationManagerBridge;
            if (communicationManagerBridge2 != null) {
                communicationManagerBridge2.updateServerId(serverId);
            }
        }
    }

    public static void applyConfigurationFromOneAgent(ServerConfiguration serverConfiguration) {
        communicationManager.handleConfigReceivedFromOneAgent(serverConfiguration);
    }

    static void persistEventCmn(CustomSegment customSegment) {
        if (customSegment.session.getPrivacyRules().shouldCollectEvent(customSegment.getEventType())) {
            String string = customSegment.createEventData().toString();
            basicSegment.update(false);
            String ocvbString = getOcvbString(customSegment.session);
            if (Global.DEBUG) {
                Utility.zlogD(TAG, String.format("Store %dbytes", Integer.valueOf(ocvbString.length() + string.length())));
            }
            DatabaseWriteQueue.getInstance().accept(new DatabaseWriteQueue.DatabaseRecord(ocvbString, string, customSegment.session, customSegment.getEventType().getProtocolId(), customSegment.getStartTime(), customSegment.getServerId(), AdkSettings.appIdEncoded));
        }
    }

    static String getOcvbString(Session session) {
        return basicSegment.createEventData(session).toString();
    }

    static CustomSegment addEvent(String str, int i, long j, DTXActionImpl dTXActionImpl, Session session, int i2, String... strArr) {
        CustomSegment customSegment;
        CustomSegment errorSegment;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Handle event name=%s type=%s", str, Integer.valueOf(i)));
        }
        long j2 = j < 0 ? 0L : j;
        switch (i) {
            case 1:
                if (dTXActionImpl != null) {
                    mCalloutTable.addActionEvent(dTXActionImpl);
                }
                customSegment = dTXActionImpl;
                saveSegment(customSegment, i);
                break;
            case 2:
                if (dTXActionImpl != null) {
                    dTXActionImpl.updateEndTime();
                }
                customSegment = dTXActionImpl;
                saveSegment(customSegment, i);
                break;
            case 3:
            case 5:
            default:
                if (Global.DEBUG) {
                    Utility.zlogD(TAG, String.format("addEvent invalid type: %d", Integer.valueOf(i)));
                }
                customSegment = null;
                saveSegment(customSegment, i);
                break;
            case 4:
                if (str != null && !str.isEmpty()) {
                    customSegment = new CustomSegment(str, 4, EventType.NAMED_EVENT, j2, session, i2, true);
                    mCalloutTable.addOtherEvent();
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 6:
                if (str != null && !str.isEmpty()) {
                    customSegment = new CustomSegment(str, 6, EventType.VALUE_INT64, j2, session, i2, true);
                    customSegment.mValue = Utility.truncateString(strArr[0], 250);
                    mCalloutTable.addOtherEvent();
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 7:
                if (str != null && !str.isEmpty()) {
                    customSegment = new CustomSegment(str, 6, EventType.VALUE_DOUBLE, j2, session, i2, true);
                    customSegment.mValue = Utility.truncateString(strArr[0], 250);
                    mCalloutTable.addOtherEvent();
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 8:
                if (str != null && !str.isEmpty()) {
                    customSegment = new CustomSegment(str, 6, EventType.VALUE_STRING, j2, session, i2, true);
                    customSegment.mValue = Utility.truncateString(strArr[0], 250);
                    mCalloutTable.addOtherEvent();
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 9:
                if (str != null && !str.isEmpty()) {
                    customSegment = new CustomSegment(str, 6, EventType.ERROR_INT, j2, session, i2, true);
                    customSegment.mValue = Utility.truncateString(strArr[0], 250);
                    mCalloutTable.addOtherEvent();
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 10:
                if (str != null && !str.isEmpty()) {
                    errorSegment = new ErrorSegment(str, strArr[0], strArr[1], strArr[2], j2, session, i2, strArr[3], true);
                    mCalloutTable.addOtherEvent();
                    customSegment = errorSegment;
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 11:
                if (str != null && !str.isEmpty()) {
                    errorSegment = new CrashSegment(str, strArr[0], strArr[1], session, i2, strArr[2], true);
                    mCalloutTable.addOtherEvent();
                    CrashCatcher.notifyListeners(strArr[2], str, strArr[0], strArr[1]);
                    customSegment = errorSegment;
                    saveSegment(customSegment, i);
                    break;
                }
                break;
            case 12:
                customSegment = new CustomSegment(str, 12, EventType.IDENTIFY_USER, j2, session, i2, true);
                mCalloutTable.addOtherEvent();
                saveSegment(customSegment, i);
                break;
        }
        return null;
    }

    public static void reportUserTag(Session session) {
        addEvent(session.getUserTag(), 12, 0L, null, session, AdkSettings.getInstance().serverId, new String[0]);
    }

    public static void saveSegment(CustomSegment customSegment) {
        saveSegment(customSegment, customSegment.getType());
    }

    private static void saveSegment(CustomSegment customSegment, int i) {
        if (customSegment != null && customSegment.isFinalized() && customSegment.isEnabled()) {
            if (basicSegment != null) {
                persistEventCmn(customSegment);
                if (CustomSegment.firstSendOccurred.get() == 0) {
                    CustomSegment.firstSendOccurred.set(1);
                }
            } else if (Global.DEBUG) {
                Utility.zlogD(TAG, "discarded");
            }
            if (i == 2) {
                mCalloutTable.removeActionSendEvent(customSegment);
            }
        }
    }

    static void startup(Application application, Activity activity, Configuration configuration, AgentServiceLocator agentServiceLocator) {
        PrivacyRules privacyRules;
        AgentStateListener agentStateListenerGenerateAgentStateListener;
        if (configuration.debugLogLevel) {
            Global.DEBUG = true;
        }
        if (Global.DEBUG) {
            String str = TAG;
            Utility.zlogD(str, "startup configuration: " + configuration);
            Utility.zlogI(str, String.format("%s %s Target API %d Android API %d", AdkSettings.getADKName(), Version.getFullVersion(), Integer.valueOf(Utility.getAppTargetSdk(application)), Integer.valueOf(Build.VERSION.SDK_INT)));
            if (activity != null) {
                Utility.zlogD(str, "agent started within activity '" + activity.getClass().getName() + "'");
            }
        }
        DTXAutoAction.setAutoInstrProperties(configuration);
        adk.setup(configuration, application);
        ServerConfiguration serverConfiguration = adk.preferencesManager.getServerConfiguration(new InitialServerIdProvider().getDefaultServerId(configuration), agentServiceLocator.useMixedAgent());
        if (serverConfiguration.isBp4Enabled()) {
            agentServiceLocator.init();
            oneAgentStartup = agentServiceLocator.provideOneAgentStartup();
            communicationManagerBridge = agentServiceLocator.provideCommunicationManagerBridge();
        }
        applyServerConfiguration(serverConfiguration);
        if (configuration.userOptIn) {
            privacyRules = new PrivacyRules(adk.preferencesManager.readPrivacySettings());
        } else {
            adk.preferencesManager.removePrivacySettings();
            privacyRules = PrivacyRules.PRIVACY_MODE_DEACTIVATED;
        }
        AdkSettings.appIdEncoded = configuration.appIdEncoded;
        AndroidMetrics.getInstance();
        HttpConstants.bGHttps = configuration.getServerUrl().startsWith("https");
        HttpConstants.bGHttpsAnyCert = !configuration.certificateValidation;
        HttpConstants.keyStore = configuration.keyStore;
        if (HttpConstants.keyStore != null) {
            HttpConstants.keyMgrs = configuration.keyManagers;
        }
        if (isFirstStartup.get()) {
            if (agentServiceLocator.useMixedAgent()) {
                Session.startNewSessionIfNeeded(privacyRules, serverConfiguration.isBp4Enabled());
            } else {
                Session.startNewSessionIfNeeded(privacyRules, false);
            }
        } else {
            Utility.resetEventSeqNum();
            if (agentServiceLocator.useMixedAgent()) {
                Session.startNewSession(privacyRules, serverConfiguration.isBp4Enabled());
            } else {
                Session.startNewSession(privacyRules, false);
            }
        }
        DataAccessObject dataAccessObject = new DataAccessObject(application);
        dao = dataAccessObject;
        dataAccessObject.deleteEventsWithMismatchAppId(configuration.appIdEncoded);
        boolean z = configuration.sessionReplayComponentProvider != null;
        if (z) {
            agentStateListenerGenerateAgentStateListener = configuration.sessionReplayComponentProvider.generateAgentStateListener();
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "set new agent state listener: " + agentStateListenerGenerateAgentStateListener);
            }
            adk.setAgentStateListener(agentStateListenerGenerateAgentStateListener);
        } else {
            agentStateListenerGenerateAgentStateListener = null;
        }
        basicSegment = new BasicSegment(configuration.instrumentationFlavor);
        DatabaseWriteQueue.getInstance().start();
        mCalloutTable.changeSendEventTimeout(mSendEventTimeoutTicks);
        communicationManager.startup(dao, configuration, agentStateListenerGenerateAgentStateListener, communicationManagerBridge);
        OneAgentStartup oneAgentStartup2 = oneAgentStartup;
        if (oneAgentStartup2 != null) {
            oneAgentStartup2.start(serverConfiguration);
        }
        if (configuration.crashReporting) {
            CrashCatcher.installUncaughtExceptionHandler();
            CrashCatcher.registerUncaughtExceptionListener(getCrashListener());
        }
        if (agentStateListenerGenerateAgentStateListener != null) {
            agentStateListenerGenerateAgentStateListener.onAgentStarted(application, configuration, adk.getServerConfiguration(), privacyRules);
        }
        if (configuration.activityMonitoring) {
            ACTIVITY_LIFECYCLE_MONITOR.startMonitoring(application, TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        }
        ACTIVE_ACTIVITY_MONITOR.startMonitoring(application);
        if (configuration.applicationMonitoring) {
            APPLICATION_START_MONITOR.onAgentStart(application, TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
        }
        APPLICATION_STATE_MONITOR.startMonitoring(application);
        ArrayList arrayList = new ArrayList();
        if (z) {
            arrayList.add(configuration.sessionReplayComponentProvider.generateWindowListenerFactory());
        }
        if (configuration.isRageTapDetectionEnabled) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(new RageTapObserver());
            if (z) {
                arrayList2.add(configuration.sessionReplayComponentProvider.generateRageTapListener());
            }
            rageTapDetector = new RageTapDetector(arrayList2, Executors.newScheduledThreadPool(1), TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER);
            arrayList.add(new TapMonitorFactory(rageTapDetector, TimeLineProvider.GLOBAL_TIME_LINE_PROVIDER));
        }
        WINDOW_CALLBACK_MONITOR.startMonitoring(application, activity, arrayList);
        if (configuration.hybridApp) {
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            if (configuration.monitoredDomains != null) {
                Collections.addAll(hashSet, configuration.monitoredDomains);
            }
            if (configuration.monitoredHttpsDomains != null) {
                Collections.addAll(hashSet2, configuration.monitoredHttpsDomains);
            }
            if (configuration.mode == AgentMode.APP_MON) {
                if (configuration.getServerUrl().startsWith("https://")) {
                    hashSet2.add(configuration.getServerUrl());
                } else {
                    hashSet.add(configuration.getServerUrl());
                }
            }
            if (configuration.fileDomainCookies) {
                hashSet.add("file://");
            }
            cookieHandler = new CookieHandler(hashSet, hashSet2, configuration.fileDomainCookies, configuration.mode);
        }
        startNewSession(false, privacyRules);
        communicationManager.startTimerLoop(true);
        Global.isAlive.set(true);
        isFirstStartup.set(false);
    }

    public static void resetLifecycleData() {
        synchronized (Core.class) {
            forceCloseActiveActions("resetLifecycle");
            Utility.resetEventSeqNum();
        }
    }

    public static void forceCloseActiveActions(String str) {
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("%s ... force closed actions due to %s", Thread.currentThread().getName(), str));
        }
        ActionThreadLocal.closeAll();
        DTXAutoAction.closeAll();
    }

    static void shutdown(long j) {
        synchronized (Core.class) {
            Global.isAlive.set(false);
            Application application = (Application) AdkSettings.getInstance().getContext();
            APPLICATION_STATE_MONITOR.stopMonitoring(application);
            APPLICATION_START_MONITOR.onAgentShutdown(application);
            ACTIVITY_LIFECYCLE_MONITOR.stopMonitoring(application);
            ACTIVE_ACTIVITY_MONITOR.stopMonitoring(application);
            WINDOW_CALLBACK_MONITOR.stopMonitoring(application);
            rageTapDetector = null;
            DatabaseWriteQueue.getInstance().stopThread();
            communicationManager.shutdown(j);
        }
    }

    static boolean getCaptureState() {
        return communicationManager.isUemActive();
    }

    static void setGpsLocation(Location location) {
        if (Global.DEBUG && location != null) {
            Utility.zlogD(TAG, String.format("SetGpsCoord Lat:%s Lon:%s", Double.valueOf(location.getLatitude()), Double.valueOf(location.getLongitude())));
        }
        AndroidMetrics.getInstance().setGpsLocation(location);
    }

    static WebReqTag getRequestTag() {
        Session sessionDetermineActiveSession;
        WebReqTag webReqTag;
        int i;
        long tagId;
        if (!communicationManager.isUemActive()) {
            return null;
        }
        DTXActionImpl currentAction = ActionThreadLocal.getCurrentAction();
        if (currentAction == null) {
            currentAction = DTXAutoAction.getAutoAction();
        }
        if (currentAction != null) {
            tagId = currentAction.getTagId();
            sessionDetermineActiveSession = currentAction.session;
            i = currentAction.serverId;
            webReqTag = currentAction.getInternalRequestTag();
        } else {
            sessionDetermineActiveSession = null;
            webReqTag = null;
            i = 0;
            tagId = 0;
        }
        if (webReqTag == null) {
            sessionDetermineActiveSession = Session.determineActiveSession(false);
            i = AdkSettings.getInstance().serverId;
            webReqTag = new WebReqTag(0L, i, sessionDetermineActiveSession);
            tagId = 0;
        }
        Session session = sessionDetermineActiveSession;
        int i2 = i;
        if (!session.getPrivacyRules().shouldCollectEvent(EventType.WEB_REQUEST)) {
            return null;
        }
        CustomSegment customSegment = new CustomSegment(webReqTag.toString(), 100, EventType.PLACEHOLDER, tagId, session, i2, true);
        if (tagId == 0) {
            DTXActionImpl.addOrphanEvent(customSegment);
        } else {
            currentAction.addChildEvent(customSegment);
        }
        if (Global.DEBUG) {
            Utility.zlogD(TAG, String.format("Added an event %s id=%d pid=%d", customSegment.getName(), Long.valueOf(customSegment.getTagId()), Long.valueOf(customSegment.getParentTagId())));
        }
        return webReqTag;
    }

    public static void removeFromCalloutTable(CustomSegment customSegment) {
        mCalloutTable.removeActionSendEvent(customSegment);
    }

    protected static void endVisit() {
        Session sessionDetermineActiveSession = Session.determineActiveSession(true);
        int i = AdkSettings.getInstance().serverId;
        if (Global.DEBUG) {
            Utility.zlogD(TAG, "Ending current visit of session " + sessionDetermineActiveSession.sessionId);
        }
        saveSegment(VisitSegment.createVisitSegment(sessionDetermineActiveSession, i, true));
        startNewSession(true, sessionDetermineActiveSession.getPrivacyRules());
    }

    public static void modifyUserAction(UserActionModifier userActionModifier) {
        DTXAutoAction autoAction = DTXAutoAction.getAutoAction();
        if (autoAction == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot modify UserAction since there is none pending");
                return;
            }
            return;
        }
        userActionModifier.modify(new ExposedUserAction(autoAction));
    }

    static void restoreCookies() {
        if (AdkSettings.getInstance().hybridApp) {
            cookieHandler.restoreCookies();
        }
    }

    static void handleTrafficLimitationForCookies(Session session) {
        if (AdkSettings.getInstance().hybridApp) {
            cookieHandler.onTrafficControlUpdate(session);
        }
    }

    static void sendEvent(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot send event whose attributes are 'null'");
            }
        } else if (str == null || str.isEmpty()) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot send event whose name is 'null' or empty");
            }
        } else {
            long systemTimeNanos = TimeLineProvider.getSystemTimeNanos();
            Session sessionDetermineActiveSessionForInternalEvent = Session.determineActiveSessionForInternalEvent();
            storeEvent(str, sessionDetermineActiveSessionForInternalEvent, new EventPayloadGenerator(new CopyAttributeFilter()).generatePayload(new EnrichmentAttributesGenerator().withTimeStamp(systemTimeNanos).withEventMetrics(EventMetricsAggregatorFactory.createEventMetricsAggregator().aggregateEventMetrics(sessionDetermineActiveSessionForInternalEvent, AdkSettings.getInstance().getConfiguration(), AndroidMetrics.getInstance())).generateEventAttributes(str), jSONObject, false));
        }
    }

    static void sendBizEvent(String str, JSONObject jSONObject) {
        long systemTimeNanos = TimeLineProvider.getSystemTimeNanos();
        if (jSONObject == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot send biz event whose attributes are 'null'");
            }
        } else if (str == null || str.isEmpty()) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Cannot send biz event whose type is 'null' or empty");
            }
        } else {
            Session sessionDetermineActiveSessionForInternalEvent = Session.determineActiveSessionForInternalEvent();
            storeEvent(str, sessionDetermineActiveSessionForInternalEvent, new EventPayloadGenerator(new CopyAttributeFilter()).generatePayload(new EnrichmentAttributesGenerator().withTimeStamp(systemTimeNanos).withEventMetrics(EventMetricsAggregatorFactory.createEventMetricsAggregator().aggregateEventMetrics(sessionDetermineActiveSessionForInternalEvent, AdkSettings.getInstance().getConfiguration(), AndroidMetrics.getInstance())).generateBizEventAttributes(str, jSONObject), jSONObject, false));
        }
    }

    static void storeEvent(String str, Session session, String str2) {
        if (str2 == null) {
            if (Global.DEBUG) {
                Utility.zlogD(TAG, "Event \"" + str + "\" has been discarded");
                return;
            }
            return;
        }
        EventSegment eventSegmentBuild = new EventSegment.Builder().withSession(session).withServerId(adk.serverId).withEventName(str).withUrlEncodedJsonPayload(EventPayloadUtility.replacePlaceholderWithMacro(Utility.urlEncode(str2))).withForwardToGrail(true).build();
        getCalloutTable().addOtherEvent();
        saveSegment(eventSegmentBuild);
    }
}
