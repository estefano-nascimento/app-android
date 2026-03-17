package br.com.xpinc.security.antifraud;

import br.com.xpinc.mobile.commons.analytics.IAnalytics;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class FacialBiometricAnalyticsImpl_Factory implements Factory<FacialBiometricAnalyticsImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<IAnalytics> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        FacialBiometricAnalyticsImpl facialBiometricAnalyticsImplIsEnabledMessageCompanion;
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 7;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            facialBiometricAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
            int i3 = 16 / 0;
        } else {
            facialBiometricAnalyticsImplIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        }
        int i4 = IsEnabledMessageCompanion + 13;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 36 / 0;
        }
        return facialBiometricAnalyticsImplIsEnabledMessageCompanion;
    }

    private FacialBiometricAnalyticsImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        FacialBiometricAnalyticsImpl facialBiometricAnalyticsImpl = new FacialBiometricAnalyticsImpl(this.FlutterError.get());
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        return facialBiometricAnalyticsImpl;
    }
}
