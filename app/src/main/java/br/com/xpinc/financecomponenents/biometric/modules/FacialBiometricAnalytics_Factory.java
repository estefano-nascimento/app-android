package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes3.dex */
public final class FacialBiometricAnalytics_Factory implements Factory<FacialBiometricAnalytics> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessage = 1;
    private final Provider<IAnalytics> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricAnalytics facialBiometricAnalyticsIsEnabledMessage = IsEnabledMessage();
        int i4 = ColorUtils + 15;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricAnalyticsIsEnabledMessage;
    }

    private FacialBiometricAnalytics_Factory(Provider<IAnalytics> provider) {
        this.ColorUtilsCompanion = provider;
    }

    private FacialBiometricAnalytics IsEnabledMessage() {
        int i = 2 % 2;
        FacialBiometricAnalytics facialBiometricAnalytics = new FacialBiometricAnalytics(this.ColorUtilsCompanion.get());
        int i2 = IsEnabledMessage + 119;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricAnalytics;
    }

    public static FacialBiometricAnalytics_Factory IsEnabledMessageCompanion(Provider<IAnalytics> provider) {
        int i = 2 % 2;
        FacialBiometricAnalytics_Factory facialBiometricAnalytics_Factory = new FacialBiometricAnalytics_Factory(provider);
        int i2 = ColorUtils + 73;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricAnalytics_Factory;
    }
}
