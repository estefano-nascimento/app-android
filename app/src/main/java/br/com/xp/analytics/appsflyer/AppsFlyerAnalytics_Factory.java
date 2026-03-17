package br.com.xp.analytics.appsflyer;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AppsFlyerAnalytics_Factory implements Factory<AppsFlyerAnalytics> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 105;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AppsFlyerAnalytics appsFlyerAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return appsFlyerAnalyticsIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private AppsFlyerAnalytics_Factory(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        this.ColorUtils = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private AppsFlyerAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        AppsFlyerAnalytics appsFlyerAnalytics = new AppsFlyerAnalytics(this.ColorUtils.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return appsFlyerAnalytics;
    }

    public static AppsFlyerAnalytics_Factory ColorUtilsCompanion(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        int i = 2 % 2;
        AppsFlyerAnalytics_Factory appsFlyerAnalytics_Factory = new AppsFlyerAnalytics_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return appsFlyerAnalytics_Factory;
    }
}
