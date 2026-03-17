package br.com.xpinc.mobile.commons.analytics.metrics.lifecycle;

import android.app.Application;
import android.content.pm.ApplicationInfo;
import androidx.view.Lifecycle;
import androidx.view.LifecycleObserver;
import androidx.view.OnLifecycleEvent;
import br.com.xpinc.mobile.commons.analytics.metrics.model.AppMetricsAnalyticsEvent;
import br.com.xpinc.mobile.commons.analytics.metrics.model.entries.AppInstallLocationMetric;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.analytics.v4.builders.CustomAnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.analytics.v4.builders.base.AnalyticsEventBuilder;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u000b\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B!\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\r\u001a\u00020\u00048\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00068\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/lifecycle/AppMetricsAnalyticsLifecycleObserver;", "Landroidx/lifecycle/LifecycleObserver;", "Landroid/app/Application;", "p0", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "p1", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "p2", "<init>", "(Landroid/app/Application;Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;)V", "", "onCreate", "()V", "IsEnabledMessageCompanion", "Landroid/app/Application;", "FlutterError", "IsEnabledMessage", "Lbr/com/xpinc/mobile/commons/analytics/v4/Analytics;", "ColorUtils", "Lbr/com/xpinc/mobile/commons/session/id/data/UserSessionManager;", "ColorUtilsCompanion", "Companion"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class AppMetricsAnalyticsLifecycleObserver implements LifecycleObserver {
    private static int ColorUtilsCompanion = 1;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static int FlutterError = 0;
    private static int ToggleMessage = 0;
    private static int ToggleMessageCompanion = 1;

    /* JADX INFO: renamed from: ColorUtils, reason: from kotlin metadata */
    private final UserSessionManager ColorUtilsCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final Analytics IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final Application FlutterError;

    @Inject
    public AppMetricsAnalyticsLifecycleObserver(Application application, Analytics analytics, UserSessionManager userSessionManager) {
        Intrinsics.checkNotNullParameter(application, "");
        Intrinsics.checkNotNullParameter(analytics, "");
        Intrinsics.checkNotNullParameter(userSessionManager, "");
        this.FlutterError = application;
        this.IsEnabledMessageCompanion = analytics;
        this.ColorUtilsCompanion = userSessionManager;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        int i = 2 % 2;
        try {
            AppInstallLocationMetric.Companion companion = AppInstallLocationMetric.INSTANCE;
            ApplicationInfo applicationInfo = this.FlutterError.getApplicationInfo();
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "");
            final AppMetricsAnalyticsEvent appMetricsAnalyticsEvent = new AppMetricsAnalyticsEvent(null, null, companion.IsEnabledMessage(applicationInfo), 3, null);
            this.IsEnabledMessageCompanion.IsEnabledMessage(appMetricsAnalyticsEvent.getName(), new Function1() { // from class: br.com.xpinc.mobile.commons.analytics.metrics.lifecycle.AppMetricsAnalyticsLifecycleObserver$$ExternalSyntheticLambda0
                private static int FlutterError = 1;
                private static int IsEnabledMessage;

                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    AnalyticsEventBuilder analyticsEventBuilderIsEnabledMessageCompanion;
                    int i2 = 2 % 2;
                    int i3 = IsEnabledMessage + 103;
                    FlutterError = i3 % 128;
                    if (i3 % 2 == 0) {
                        analyticsEventBuilderIsEnabledMessageCompanion = AppMetricsAnalyticsLifecycleObserver.IsEnabledMessageCompanion(appMetricsAnalyticsEvent, this, (CustomAnalyticsEventBuilder) obj);
                        int i4 = 25 / 0;
                    } else {
                        analyticsEventBuilderIsEnabledMessageCompanion = AppMetricsAnalyticsLifecycleObserver.IsEnabledMessageCompanion(appMetricsAnalyticsEvent, this, (CustomAnalyticsEventBuilder) obj);
                    }
                    int i5 = FlutterError + 3;
                    IsEnabledMessage = i5 % 128;
                    if (i5 % 2 == 0) {
                        return analyticsEventBuilderIsEnabledMessageCompanion;
                    }
                    Object obj2 = null;
                    obj2.hashCode();
                    throw null;
                }
            });
            int i2 = FlutterError + 41;
            ColorUtilsCompanion = i2 % 128;
            int i3 = i2 % 2;
        } catch (Exception unused) {
        }
    }

    private static final AnalyticsEventBuilder ColorUtilsCompanion(AppMetricsAnalyticsEvent appMetricsAnalyticsEvent, AppMetricsAnalyticsLifecycleObserver appMetricsAnalyticsLifecycleObserver, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 103;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(appMetricsAnalyticsEvent, "");
        Intrinsics.checkNotNullParameter(appMetricsAnalyticsLifecycleObserver, "");
        Intrinsics.checkNotNullParameter(customAnalyticsEventBuilder, "");
        customAnalyticsEventBuilder.WakelockPlusApi(appMetricsAnalyticsEvent.getTaggingVersion());
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = customAnalyticsEventBuilder.ColorUtilsCompanion(MapsKt.plus(MapsKt.plus(appMetricsAnalyticsEvent.getMetric().getParams(), TuplesKt.to("session_id", appMetricsAnalyticsLifecycleObserver.ColorUtilsCompanion.ColorUtilsCompanion())), TuplesKt.to("installation_id", appMetricsAnalyticsLifecycleObserver.ColorUtilsCompanion.ColorUtils())));
        int i4 = ColorUtilsCompanion + 65;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }

    /* JADX INFO: loaded from: classes2.dex */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lbr/com/xpinc/mobile/commons/analytics/metrics/lifecycle/AppMetricsAnalyticsLifecycleObserver$Companion;", "", "<init>", "()V"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        int i = ToggleMessage + 55;
        ToggleMessageCompanion = i % 128;
        int i2 = i % 2;
    }

    public static /* synthetic */ AnalyticsEventBuilder IsEnabledMessageCompanion(AppMetricsAnalyticsEvent appMetricsAnalyticsEvent, AppMetricsAnalyticsLifecycleObserver appMetricsAnalyticsLifecycleObserver, CustomAnalyticsEventBuilder customAnalyticsEventBuilder) {
        int i = 2 % 2;
        int i2 = FlutterError + 21;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtilsCompanion(appMetricsAnalyticsEvent, appMetricsAnalyticsLifecycleObserver, customAnalyticsEventBuilder);
            throw null;
        }
        AnalyticsEventBuilder analyticsEventBuilderColorUtilsCompanion = ColorUtilsCompanion(appMetricsAnalyticsEvent, appMetricsAnalyticsLifecycleObserver, customAnalyticsEventBuilder);
        int i3 = ColorUtilsCompanion + 29;
        FlutterError = i3 % 128;
        int i4 = i3 % 2;
        return analyticsEventBuilderColorUtilsCompanion;
    }
}
