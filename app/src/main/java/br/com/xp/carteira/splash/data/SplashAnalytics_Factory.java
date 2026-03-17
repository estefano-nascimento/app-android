package br.com.xp.carteira.splash.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes6.dex */
public final class SplashAnalytics_Factory implements Factory<SplashAnalytics> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> analyticsProvider;
    private final Provider<IReporter> reporterProvider;

    @Override // javax.inject.Provider
    public final /* bridge */ /* synthetic */ Object get() {
        SplashAnalytics splashAnalytics;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 89;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            splashAnalytics = get();
            int i3 = 10 / 0;
        } else {
            splashAnalytics = get();
        }
        int i4 = FlutterError + 77;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 35 / 0;
        }
        return splashAnalytics;
    }

    public SplashAnalytics_Factory(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        this.analyticsProvider = provider;
        this.reporterProvider = provider2;
    }

    @Override // javax.inject.Provider
    public final SplashAnalytics get() {
        int i = 2 % 2;
        SplashAnalytics splashAnalytics = new SplashAnalytics(this.analyticsProvider.get(), this.reporterProvider.get());
        int i2 = IsEnabledMessageCompanion + 111;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return splashAnalytics;
        }
        throw null;
    }

    public static SplashAnalytics_Factory create(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        int i = 2 % 2;
        SplashAnalytics_Factory splashAnalytics_Factory = new SplashAnalytics_Factory(provider, provider2);
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return splashAnalytics_Factory;
        }
        throw null;
    }

    public static SplashAnalytics newInstance(IAnalytics iAnalytics, IReporter iReporter) {
        int i = 2 % 2;
        SplashAnalytics splashAnalytics = new SplashAnalytics(iAnalytics, iReporter);
        int i2 = IsEnabledMessageCompanion + 105;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return splashAnalytics;
    }
}
