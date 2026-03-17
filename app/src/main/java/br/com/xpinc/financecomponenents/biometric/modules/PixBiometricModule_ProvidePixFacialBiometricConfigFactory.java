package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixBiometricModule_ProvidePixFacialBiometricConfigFactory implements Factory<FacialBiometricConfig> {
    private static int FlutterError = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<String> ColorUtils;
    private final Provider<String> ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 7;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigColorUtils = ColorUtils();
        int i4 = FlutterError + 115;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigColorUtils;
    }

    private FacialBiometricConfig ColorUtils() {
        int i = 2 % 2;
        int i2 = FlutterError + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigColorUtils = ColorUtils(this.ColorUtilsCompanion.get(), this.ColorUtils.get());
        int i4 = FlutterError + 123;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return facialBiometricConfigColorUtils;
        }
        throw null;
    }

    private static FacialBiometricConfig ColorUtils(String str, String str2) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 61;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfig = (FacialBiometricConfig) Preconditions.IsEnabledMessage(PixBiometricModule.IsEnabledMessage(str, str2), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = IsEnabledMessageCompanion + 41;
        FlutterError = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricConfig;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
