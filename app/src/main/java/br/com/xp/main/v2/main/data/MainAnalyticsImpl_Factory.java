package br.com.xp.main.v2.main.data;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes2.dex */
public final class MainAnalyticsImpl_Factory implements Factory<MainAnalyticsImpl> {
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError;
    private final Provider<IAnalytics> IsEnabledMessage;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        MainAnalyticsImpl mainAnalyticsImplColorUtils = ColorUtils();
        int i4 = ColorUtilsCompanion + 81;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return mainAnalyticsImplColorUtils;
    }

    private MainAnalyticsImpl_Factory(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        this.IsEnabledMessage = provider;
        this.IsEnabledMessageCompanion = provider2;
    }

    private MainAnalyticsImpl ColorUtils() {
        int i = 2 % 2;
        MainAnalyticsImpl mainAnalyticsImpl = new MainAnalyticsImpl(this.IsEnabledMessage.get(), this.IsEnabledMessageCompanion.get());
        int i2 = FlutterError + 117;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        return mainAnalyticsImpl;
    }

    public static MainAnalyticsImpl_Factory ColorUtilsCompanion(Provider<IAnalytics> provider, Provider<IReporter> provider2) {
        int i = 2 % 2;
        MainAnalyticsImpl_Factory mainAnalyticsImpl_Factory = new MainAnalyticsImpl_Factory(provider, provider2);
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return mainAnalyticsImpl_Factory;
    }
}
