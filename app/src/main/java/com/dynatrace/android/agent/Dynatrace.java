package com.dynatrace.android.agent;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.location.Location;
import android.webkit.WebView;
import com.dynatrace.android.agent.comm.HttpConstants;
import com.dynatrace.android.agent.conf.AgentMode;
import com.dynatrace.android.agent.conf.Configuration;
import com.dynatrace.android.agent.conf.DataCollectionLevel;
import com.dynatrace.android.agent.conf.PrivacyRules;
import com.dynatrace.android.agent.conf.UserPrivacyOptions;
import com.dynatrace.android.agent.crash.CrashCatcher;
import com.dynatrace.android.agent.crash.JavaStacktraceProcessor;
import com.dynatrace.android.agent.crash.PlatformType;
import com.dynatrace.android.agent.crash.StacktraceData;
import com.dynatrace.android.agent.crash.StacktraceProcessorFactory;
import com.dynatrace.android.agent.data.Session;
import com.dynatrace.android.agent.util.Utility;
import com.dynatrace.android.internal.api.ProcessAnalyzer;
import com.dynatrace.android.mixed.AgentServiceLocatorImpl;
import com.dynatrace.android.mixed.BasicMetricsProviderImpl;
import java.net.HttpURLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class Dynatrace {
    private static final String HEADER = "x-dynatrace";
    private static final String JS_INTERFACE_NAME = "MobileAgent";
    static final String ILLEGAL_STATE_ERROR = AdkSettings.getADKName() + " not running";
    private static final String LOGTAG = Global.LOG_PREFIX + "Dynatrace";
    private static final Object mOperationPending = new Object();
    private static AtomicBoolean isAlreadyStarted = new AtomicBoolean(false);

    public static String getRequestTagHeader() {
        return HEADER;
    }

    public static void startup(Application application, Configuration configuration) {
        startup(application, null, configuration);
    }

    public static void startup(Activity activity, Configuration configuration) {
        startup((Application) activity.getApplicationContext(), activity, configuration);
    }

    @Deprecated
    public static void startup(Context context, Configuration configuration) {
        if (context instanceof Application) {
            startup((Application) context, configuration);
        } else if (context instanceof Activity) {
            startup((Activity) context, configuration);
        } else {
            startup((Application) context.getApplicationContext(), configuration);
        }
    }

    private static void startup(Application application, Activity activity, Configuration configuration) {
        if (application == null || configuration == null) {
            return;
        }
        if (Utility.isIsolatedProcess()) {
            if (configuration.debugLogLevel) {
                Utility.zlogD(LOGTAG, "Isolated service detected. Monitoring deactivated for this process");
            }
        } else {
            if (new ProcessAnalyzer().isInternalProcess()) {
                return;
            }
            synchronized (mOperationPending) {
                if (isAlreadyStarted.get()) {
                    return;
                }
                try {
                    Core.startup(application, activity, configuration, new AgentServiceLocatorImpl(Version.getFullVersion(), configuration.applicationId, configuration.beaconUrl, application, new BasicMetricsProviderImpl(application)));
                    isAlreadyStarted.set(true);
                } catch (Exception e) {
                    if (Global.DEBUG) {
                        Utility.zlogD(LOGTAG, "unable to start agent", e);
                    }
                }
            }
        }
    }

    public static void shutdown() {
        shutdown(5000L);
    }

    private static void shutdown(long j) {
        synchronized (mOperationPending) {
            if (!isAlreadyStarted.compareAndSet(true, false)) {
                if (Global.DEBUG) {
                    Utility.zlogD(LOGTAG, "Not initialized - skip shutdown");
                }
                return;
            }
            Core.forceCloseActiveActions("agent shutdown");
            CrashCatcher.uninstallUncaughtExceptionHandler();
            CrashCatcher.unregisterUncaughtExceptionListener(Core.getCrashListener());
            Core.communicationManager.stopTimerLoop();
            new Thread() { // from class: com.dynatrace.android.agent.Dynatrace.1
                final /* synthetic */ long val$lStopTimeLimitSec;

                AnonymousClass1(long j2) {
                    j = j2;
                }

                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    synchronized (Dynatrace.mOperationPending) {
                        Core.shutdown(j);
                    }
                }
            }.start();
        }
    }

    /* JADX INFO: renamed from: com.dynatrace.android.agent.Dynatrace$1 */
    class AnonymousClass1 extends Thread {
        final /* synthetic */ long val$lStopTimeLimitSec;

        AnonymousClass1(long j2) {
            j = j2;
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            synchronized (Dynatrace.mOperationPending) {
                Core.shutdown(j);
            }
        }
    }

    protected static void pause() {
        if (Global.isAlive.get()) {
            Core.flushEvents();
        }
    }

    protected static void resume() {
        if (Global.isAlive.get()) {
            if (Core.dao != null) {
                Core.dao.deleteOldEvents(TimeLineProvider.getSystemTime(), AdkSettings.getInstance().getServerConfiguration().isCachingCrashes());
            }
            Core.communicationManager.startTimerLoop(false);
        }
    }

    public static boolean getCaptureStatus() {
        if (Global.isAlive.get()) {
            return Core.getCaptureState();
        }
        return false;
    }

    public static void setGpsLocation(Location location) {
        if (Global.isAlive.get()) {
            Core.setGpsLocation(location);
        }
    }

    public static String getRequestTag() {
        return !Global.isAlive.get() ? "" : WebReqTag.tagToString(Core.getRequestTag());
    }

    @Deprecated
    public static void tagRequest(HttpURLConnection httpURLConnection) {
        if (httpURLConnection == null || !getCaptureStatus()) {
            return;
        }
        try {
            httpURLConnection.setRequestProperty(getRequestTagHeader(), WebReqTag.tagToString(Core.getRequestTag()));
        } catch (Exception e) {
            if (Global.DEBUG) {
                Utility.zlogE(LOGTAG, e.toString());
            }
        }
    }

    public static DTXAction enterAction(String str) {
        if (!Global.isAlive.get()) {
            return NullAction.INSTANCE;
        }
        return DTXActionImpl.createAction(str, null);
    }

    public static DTXAction enterAction(String str, DTXAction dTXAction) {
        if (!Global.isAlive.get() || (dTXAction instanceof NullAction)) {
            return NullAction.INSTANCE;
        }
        return DTXActionImpl.createAction(str, dTXAction);
    }

    public static void endVisit() {
        if (getCaptureStatus()) {
            Core.endVisit();
        }
    }

    public static void reportError(String str, int i) {
        reportError(str, 9, String.valueOf(i));
    }

    public static void reportError(String str, Throwable th) {
        StacktraceData stacktraceDataProcess;
        if (str != null && getCaptureStatus()) {
            int i = AdkSettings.getInstance().getConfiguration().mode == AgentMode.APP_MON ? 10 : Integer.MAX_VALUE;
            if (th == null) {
                stacktraceDataProcess = new StacktraceData(null, null, null, PlatformType.JAVA);
            } else {
                stacktraceDataProcess = new JavaStacktraceProcessor(th, i).process();
            }
            reportError(str, 10, stacktraceDataProcess.getName(), stacktraceDataProcess.getReason(), stacktraceDataProcess.getStacktrace(), stacktraceDataProcess.getType().getProtocolValue());
        }
    }

    static void reportError(PlatformType platformType, String str, String str2, String str3, String str4) {
        if (platformType == null || str == null) {
            return;
        }
        reportError(str, 10, Utility.truncateString(str2, 250), Utility.truncateString(str3, 1000), Utility.truncateString(str4, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH), platformType.getProtocolValue());
    }

    static void reportCrash(PlatformType platformType, String str, String str2, String str3) {
        if (platformType == null || str == null) {
            return;
        }
        reportCrash(str, 11, Utility.truncateString(str2, 1000), Utility.truncateString(str3, StacktraceProcessorFactory.MAX_STACKTRACE_LENGTH), platformType.getProtocolValue());
    }

    static void createNewSession() {
        if (Global.isAlive.get()) {
            Core.startNewSession(true, Session.currentSession().getPrivacyRules());
        }
    }

    private static void reportCrash(String str, int i, String... strArr) {
        if (getCaptureStatus()) {
            Session sessionDetermineActiveSession = Session.determineActiveSession(false);
            if (sessionDetermineActiveSession.getPrivacyRules().shouldCollectEvent(EventType.CRASH)) {
                Core.addEvent(str, i, 0L, null, sessionDetermineActiveSession, AdkSettings.getInstance().serverId, strArr);
            }
        }
    }

    private static void reportError(String str, int i, String... strArr) {
        if (getCaptureStatus()) {
            Core.addEvent(str, i, 0L, null, Session.determineActiveSession(false), AdkSettings.getInstance().serverId, strArr);
        }
    }

    public static void flushEvents() {
        if (Global.isAlive.get()) {
            Core.flushEvents();
        }
    }

    public static void setBeaconHeaders(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            HttpConstants.customBeaconHeaders = null;
            return;
        }
        HttpConstants.customBeaconHeaders = new HashMap(map);
        if (Global.isAlive.get()) {
            Core.communicationManager.scheduleNewBeaconRequest();
        }
    }

    public static WebRequestTiming getWebRequestTiming(String str) {
        return new WebRequestTiming(str);
    }

    public static WebRequestTiming getWebRequestTiming(HttpURLConnection httpURLConnection) {
        return new WebRequestTiming(httpURLConnection);
    }

    public static void identifyUser(String str) {
        if (getCaptureStatus()) {
            Session sessionDetermineActiveSession = Session.determineActiveSession(false);
            if (sessionDetermineActiveSession.getPrivacyRules().shouldCollectEvent(EventType.IDENTIFY_USER)) {
                if (str == null || str.isEmpty()) {
                    str = null;
                }
                sessionDetermineActiveSession.setUserTag(str);
            }
            Core.reportUserTag(sessionDetermineActiveSession);
        }
    }

    @Deprecated
    public static void identifyUser(String str, DTXAction dTXAction) {
        identifyUser(str);
    }

    public static UserPrivacyOptions getUserPrivacyOptions() {
        if (!Global.isAlive.get()) {
            return PrivacyRules.PRIVACY_MODE_DEACTIVATED.getPrivacySettings();
        }
        return Session.currentSession().getPrivacyRules().getPrivacySettings();
    }

    public static void applyUserPrivacyOptions(UserPrivacyOptions userPrivacyOptions) {
        if (Global.isAlive.get() && AdkSettings.getInstance().getConfiguration().userOptIn) {
            if (!userPrivacyOptions.isCrashReportingOptedIn() && userPrivacyOptions.isCrashReplayOptedIn()) {
                userPrivacyOptions = userPrivacyOptions.newBuilder().withCrashReplayOptedIn(false).build();
                if (Global.DEBUG) {
                    Utility.zlogE(LOGTAG, "CrashReplayOptedIn cannot be true when CrashReportOptIn is false");
                }
            }
            if (userPrivacyOptions.equals(getUserPrivacyOptions())) {
                return;
            }
            AdkSettings.getInstance().preferencesManager.storePrivacySettings(userPrivacyOptions);
            Core.startNewSession(true, new PrivacyRules(userPrivacyOptions));
        }
    }

    @Deprecated
    public static boolean isCrashReportingOptedIn() {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        return getUserPrivacyOptions().isCrashReportingOptedIn();
    }

    @Deprecated
    public static void setCrashReportingOptedIn(boolean z) {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        applyUserPrivacyOptions(getUserPrivacyOptions().newBuilder().withCrashReportingOptedIn(z).build());
    }

    @Deprecated
    public static DataCollectionLevel getDataCollectionLevel() {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        return getUserPrivacyOptions().getDataCollectionLevel();
    }

    @Deprecated
    public static void setDataCollectionLevel(DataCollectionLevel dataCollectionLevel) {
        if (!Global.isAlive.get()) {
            throw new IllegalStateException(ILLEGAL_STATE_ERROR);
        }
        applyUserPrivacyOptions(getUserPrivacyOptions().newBuilder().withDataCollectionLevel(dataCollectionLevel).build());
    }

    static DTXAction integrateNewAction(String str) {
        if (!Global.isAlive.get()) {
            return NullAction.INSTANCE;
        }
        DTXAutoAction autoAction = DTXAutoAction.getAutoAction();
        if (autoAction != null) {
            return DTXActionImpl.createAction(str, autoAction);
        }
        DTXAutoAction dTXAutoActionCreateAutoAction = DTXAutoAction.createAutoAction(str, Session.determineActiveSession(false), AdkSettings.getInstance().serverId);
        dTXAutoActionCreateAutoAction.startTimer(1000);
        return dTXAutoActionCreateAutoAction;
    }

    public static void modifyUserAction(UserActionModifier userActionModifier) {
        if (Global.isAlive.get()) {
            Core.modifyUserAction(userActionModifier);
        }
    }

    public static void instrumentWebView(WebView webView) {
        if (webView == null || !AdkSettings.getInstance().hybridApp) {
            return;
        }
        webView.getSettings().setJavaScriptEnabled(true);
        webView.addJavascriptInterface(new JavascriptAgentInterface(), JS_INTERFACE_NAME);
    }

    public static void restoreCookies() {
        if (Global.isAlive.get()) {
            if (Global.DEBUG) {
                Utility.zlogD(LOGTAG, "restore cookies");
            }
            Core.restoreCookies();
        }
    }

    static void sendEvent(String str, JSONObject jSONObject) {
        if (getCaptureStatus()) {
            Core.sendEvent(str, jSONObject);
        }
    }

    public static void sendBizEvent(String str, JSONObject jSONObject) {
        if (getCaptureStatus()) {
            Core.sendBizEvent(str, jSONObject);
        }
    }
}
