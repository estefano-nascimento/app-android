package com.microsoft.appcenter.analytics;

import android.app.Activity;
import android.os.SystemClock;
import com.microsoft.appcenter.AbstractAppCenterService;
import com.microsoft.appcenter.analytics.channel.AnalyticsListener;
import com.microsoft.appcenter.analytics.channel.SessionTracker;
import com.microsoft.appcenter.analytics.ingestion.models.EventLog;
import com.microsoft.appcenter.analytics.ingestion.models.PageLog;
import com.microsoft.appcenter.analytics.ingestion.models.StartSessionLog;
import com.microsoft.appcenter.analytics.ingestion.models.json.EventLogFactory;
import com.microsoft.appcenter.analytics.ingestion.models.json.PageLogFactory;
import com.microsoft.appcenter.analytics.ingestion.models.json.StartSessionLogFactory;
import com.microsoft.appcenter.channel.Channel;
import com.microsoft.appcenter.ingestion.models.json.LogFactory;
import com.microsoft.appcenter.utils.AppCenterLog;
import com.microsoft.appcenter.utils.UUIDUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class Analytics extends AbstractAppCenterService {
    private static Analytics FlutterError;
    private boolean ColorUtilsCompanion = false;
    private AnalyticsListener IsEnabledMessage;
    private WeakReference<Activity> IsEnabledMessageCompanion;
    private final Map<String, LogFactory> ToggleMessageCompanion;
    private SessionTracker WakelockPlusApiCompanion;

    static /* synthetic */ void IsEnabledMessage(Analytics analytics, Activity activity) {
        SessionTracker sessionTracker = analytics.WakelockPlusApiCompanion;
        AppCenterLog.FlutterError();
        sessionTracker.ColorUtilsCompanion = Long.valueOf(SystemClock.elapsedRealtime());
        sessionTracker.FlutterError();
        if (analytics.ColorUtilsCompanion) {
            String strIsEnabledMessage = IsEnabledMessage(activity.getClass());
            PageLog pageLog = new PageLog();
            pageLog.setName(strIsEnabledMessage);
            pageLog.setProperties(null);
            analytics.ColorUtils.ColorUtilsCompanion(pageLog, "group_analytics");
        }
    }

    private Analytics() {
        HashMap map = new HashMap();
        this.ToggleMessageCompanion = map;
        map.put(StartSessionLog.TYPE, new StartSessionLogFactory());
        map.put(PageLog.TYPE, new PageLogFactory());
        map.put("event", new EventLogFactory());
    }

    public static Analytics getInstance() {
        Analytics analytics;
        synchronized (Analytics.class) {
            if (FlutterError == null) {
                FlutterError = new Analytics();
            }
            analytics = FlutterError;
        }
        return analytics;
    }

    private static String IsEnabledMessage(Class<?> cls) {
        String simpleName = cls.getSimpleName();
        return (!simpleName.endsWith("Activity") || simpleName.length() <= 8) ? simpleName : simpleName.substring(0, simpleName.length() - 8);
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(final Activity activity) {
        synchronized (this) {
            final Runnable runnable = new Runnable() { // from class: com.microsoft.appcenter.analytics.Analytics.1
                @Override // java.lang.Runnable
                public void run() {
                    Analytics.this.IsEnabledMessageCompanion = new WeakReference(activity);
                }
            };
            IsEnabledMessage(new Runnable() { // from class: com.microsoft.appcenter.analytics.Analytics.2
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                    Analytics.IsEnabledMessage(Analytics.this, activity);
                }
            }, runnable, runnable);
        }
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        synchronized (this) {
            final Runnable runnable = new Runnable() { // from class: com.microsoft.appcenter.analytics.Analytics.3
                @Override // java.lang.Runnable
                public void run() {
                    Analytics.this.IsEnabledMessageCompanion = null;
                }
            };
            IsEnabledMessage(new Runnable() { // from class: com.microsoft.appcenter.analytics.Analytics.4
                @Override // java.lang.Runnable
                public void run() {
                    runnable.run();
                    SessionTracker sessionTracker = Analytics.this.WakelockPlusApiCompanion;
                    AppCenterLog.FlutterError();
                    sessionTracker.FlutterError = Long.valueOf(SystemClock.elapsedRealtime());
                }
            }, runnable, runnable);
        }
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService
    public final Channel.GroupListener IsEnabledMessageCompanion() {
        return new Channel.GroupListener() { // from class: com.microsoft.appcenter.analytics.Analytics.5
            @Override // com.microsoft.appcenter.channel.Channel.GroupListener
            public final void IsEnabledMessage() {
                if (Analytics.this.IsEnabledMessage != null) {
                    AnalyticsListener unused = Analytics.this.IsEnabledMessage;
                }
            }

            @Override // com.microsoft.appcenter.channel.Channel.GroupListener
            public final void ColorUtils() {
                if (Analytics.this.IsEnabledMessage != null) {
                    AnalyticsListener unused = Analytics.this.IsEnabledMessage;
                }
            }

            @Override // com.microsoft.appcenter.channel.Channel.GroupListener
            public final void ColorUtilsCompanion() {
                if (Analytics.this.IsEnabledMessage != null) {
                    AnalyticsListener unused = Analytics.this.IsEnabledMessage;
                }
            }
        };
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService
    public final void FlutterError(boolean z) {
        Activity activity;
        synchronized (this) {
            if (z) {
                this.WakelockPlusApiCompanion = new SessionTracker(this.ColorUtils, "group_analytics");
                this.ColorUtils.ColorUtilsCompanion(this.WakelockPlusApiCompanion);
                WeakReference<Activity> weakReference = this.IsEnabledMessageCompanion;
                if (weakReference != null && (activity = weakReference.get()) != null) {
                    SessionTracker sessionTracker = this.WakelockPlusApiCompanion;
                    AppCenterLog.FlutterError();
                    sessionTracker.ColorUtilsCompanion = Long.valueOf(SystemClock.elapsedRealtime());
                    sessionTracker.FlutterError();
                    if (this.ColorUtilsCompanion) {
                        String strIsEnabledMessage = IsEnabledMessage(activity.getClass());
                        PageLog pageLog = new PageLog();
                        pageLog.setName(strIsEnabledMessage);
                        pageLog.setProperties(null);
                        this.ColorUtils.ColorUtilsCompanion(pageLog, "group_analytics");
                    }
                }
            } else if (this.WakelockPlusApiCompanion != null) {
                this.ColorUtils.IsEnabledMessageCompanion(this.WakelockPlusApiCompanion);
                SessionTracker.ColorUtils();
                this.WakelockPlusApiCompanion = null;
            }
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.analytics.Analytics$6, reason: invalid class name */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ String ColorUtils;
        final /* synthetic */ Map ColorUtilsCompanion;
        final /* synthetic */ Analytics FlutterError;

        @Override // java.lang.Runnable
        public void run() {
            Analytics.ColorUtilsCompanion(this.FlutterError, this.ColorUtils, this.ColorUtilsCompanion);
        }
    }

    /* JADX INFO: renamed from: com.microsoft.appcenter.analytics.Analytics$7, reason: invalid class name */
    class AnonymousClass7 implements Runnable {
        final /* synthetic */ Map ColorUtilsCompanion;
        final /* synthetic */ Analytics FlutterError;
        final /* synthetic */ String IsEnabledMessage;

        @Override // java.lang.Runnable
        public void run() {
            EventLog eventLog = new EventLog();
            eventLog.setId(UUIDUtils.IsEnabledMessageCompanion());
            eventLog.setName(this.IsEnabledMessage);
            eventLog.setProperties(this.ColorUtilsCompanion);
            this.FlutterError.ColorUtils.ColorUtilsCompanion(eventLog, "group_analytics");
        }
    }

    static /* synthetic */ void ColorUtilsCompanion(Analytics analytics, String str, Map map) {
        PageLog pageLog = new PageLog();
        pageLog.setName(str);
        pageLog.setProperties(map);
        analytics.ColorUtils.ColorUtilsCompanion(pageLog, "group_analytics");
    }

    @Override // com.microsoft.appcenter.AppCenterService
    public final String ToggleMessageCompanion() {
        return "Analytics";
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService
    public final String ColorUtils() {
        return "AppCenterAnalytics";
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService, com.microsoft.appcenter.AppCenterService
    public final Map<String, LogFactory> IsEnabledMessage() {
        return this.ToggleMessageCompanion;
    }

    @Override // com.microsoft.appcenter.AbstractAppCenterService
    public final String ColorUtilsCompanion() {
        return "group_analytics";
    }
}
