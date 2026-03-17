package br.com.xpinc.mobile.commons.analytics.metrics.lifecycle;

import android.app.Application;
import br.com.xpinc.mobile.commons.analytics.v4.Analytics;
import br.com.xpinc.mobile.commons.session.id.data.UserSessionManager;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppMetricsAnalyticsLifecycleObserver_Factory implements Factory<AppMetricsAnalyticsLifecycleObserver> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<UserSessionManager> ColorUtils;
    private final Provider<Analytics> IsEnabledMessage;
    private final Provider<Application> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessage();
        }
        IsEnabledMessage();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AppMetricsAnalyticsLifecycleObserver_Factory(Provider<Application> provider, Provider<Analytics> provider2, Provider<UserSessionManager> provider3) {
        this.IsEnabledMessageCompanion = provider;
        this.IsEnabledMessage = provider2;
        this.ColorUtils = provider3;
    }

    private AppMetricsAnalyticsLifecycleObserver IsEnabledMessage() {
        int i = 2 % 2;
        AppMetricsAnalyticsLifecycleObserver appMetricsAnalyticsLifecycleObserver = new AppMetricsAnalyticsLifecycleObserver(this.IsEnabledMessageCompanion.get(), this.IsEnabledMessage.get(), this.ColorUtils.get());
        int i2 = FlutterError + 45;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return appMetricsAnalyticsLifecycleObserver;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static AppMetricsAnalyticsLifecycleObserver_Factory FlutterError(Provider<Application> provider, Provider<Analytics> provider2, Provider<UserSessionManager> provider3) {
        int i = 2 % 2;
        AppMetricsAnalyticsLifecycleObserver_Factory appMetricsAnalyticsLifecycleObserver_Factory = new AppMetricsAnalyticsLifecycleObserver_Factory(provider, provider2, provider3);
        int i2 = FlutterError + 11;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return appMetricsAnalyticsLifecycleObserver_Factory;
    }
}
