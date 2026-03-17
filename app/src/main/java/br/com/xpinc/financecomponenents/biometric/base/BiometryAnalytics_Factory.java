package br.com.xpinc.financecomponenents.biometric.base;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes.dex */
public final class BiometryAnalytics_Factory implements Factory<BiometryAnalytics> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<IAnalytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 109;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            IsEnabledMessageCompanion();
            throw null;
        }
        BiometryAnalytics biometryAnalyticsIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i3 = FlutterError + 1;
        IsEnabledMessageCompanion = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 38 / 0;
        }
        return biometryAnalyticsIsEnabledMessageCompanion;
    }

    private BiometryAnalytics_Factory(Provider<IAnalytics> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private BiometryAnalytics IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BiometryAnalytics biometryAnalytics = new BiometryAnalytics(this.ColorUtilsCompanion.get());
        int i2 = FlutterError + 67;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return biometryAnalytics;
        }
        throw null;
    }

    public static BiometryAnalytics_Factory IsEnabledMessageCompanion(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        BiometryAnalytics_Factory biometryAnalytics_Factory = new BiometryAnalytics_Factory(provider);
        int i2 = IsEnabledMessageCompanion + 17;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return biometryAnalytics_Factory;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
