package br.com.xpinc.preferencecenter.core.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class PreferenceCenterAnalyticsImpl_Factory implements Factory<PreferenceCenterAnalyticsImpl> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> ColorUtils;
    private final Provider<IReporter> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 95;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        PreferenceCenterAnalyticsImpl preferenceCenterAnalyticsImplColorUtilsCompanion = ColorUtilsCompanion();
        if (i3 != 0) {
            int i4 = 28 / 0;
        }
        return preferenceCenterAnalyticsImplColorUtilsCompanion;
    }

    private PreferenceCenterAnalyticsImpl_Factory(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        this.ColorUtils = provider;
        this.ColorUtilsCompanion = provider2;
    }

    private PreferenceCenterAnalyticsImpl ColorUtilsCompanion() {
        int i = 2 % 2;
        PreferenceCenterAnalyticsImpl preferenceCenterAnalyticsImpl = new PreferenceCenterAnalyticsImpl(this.ColorUtils.get(), this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 111;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterAnalyticsImpl;
    }

    public static PreferenceCenterAnalyticsImpl_Factory FlutterError(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        int i = 2 % 2;
        PreferenceCenterAnalyticsImpl_Factory preferenceCenterAnalyticsImpl_Factory = new PreferenceCenterAnalyticsImpl_Factory(provider, provider2);
        int i2 = FlutterError + 61;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return preferenceCenterAnalyticsImpl_Factory;
    }
}
