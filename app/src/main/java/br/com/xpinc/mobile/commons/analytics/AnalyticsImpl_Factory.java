package br.com.xpinc.mobile.commons.analytics;

import br.com.xpinc.mobile.commons.environment.SelectedEnvironment;
import com.google.firebase.analytics.FirebaseAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class AnalyticsImpl_Factory implements Factory<AnalyticsImpl> {
    private static int IsEnabledMessage = 0;
    private static int WakelockPlusApi = 1;
    private final Provider<SelectedEnvironment> ColorUtils;
    private final Provider<AnalyticsRemoteConfig> ColorUtilsCompanion;
    private final Provider<FirebaseAnalytics> FlutterError;
    private final Provider<LogAnalytics> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = WakelockPlusApi + 125;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        AnalyticsImpl analyticsImplFlutterError = FlutterError();
        int i4 = WakelockPlusApi + 79;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return analyticsImplFlutterError;
    }

    private AnalyticsImpl_Factory(Provider<FirebaseAnalytics> provider, Provider<SelectedEnvironment> provider2, Provider<AnalyticsRemoteConfig> provider3, Provider<LogAnalytics> provider4) {
        this.FlutterError = provider;
        this.ColorUtils = provider2;
        this.ColorUtilsCompanion = provider3;
        this.IsEnabledMessageCompanion = provider4;
    }

    private AnalyticsImpl FlutterError() {
        int i = 2 % 2;
        AnalyticsImpl analyticsImpl = new AnalyticsImpl(this.FlutterError.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = WakelockPlusApi + 55;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsImpl;
    }

    public static AnalyticsImpl_Factory IsEnabledMessageCompanion(Provider<FirebaseAnalytics> provider, Provider<SelectedEnvironment> provider2, Provider<AnalyticsRemoteConfig> provider3, Provider<LogAnalytics> provider4) {
        int i = 2 % 2;
        AnalyticsImpl_Factory analyticsImpl_Factory = new AnalyticsImpl_Factory(provider, provider2, provider3, provider4);
        int i2 = WakelockPlusApi + 7;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return analyticsImpl_Factory;
    }
}
