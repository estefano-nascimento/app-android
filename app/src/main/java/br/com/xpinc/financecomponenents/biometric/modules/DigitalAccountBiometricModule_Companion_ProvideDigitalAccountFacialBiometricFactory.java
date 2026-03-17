package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.financecomponenents.biometric.modules.DigitalAccountBiometricModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountBiometricModule_Companion_ProvideDigitalAccountFacialBiometricFactory implements Factory<FacialBiometricConfig> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final DigitalAccountBiometricModule.Companion ColorUtils;
    private final Provider<String> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 73;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return FlutterError();
        }
        FlutterError();
        throw null;
    }

    private FacialBiometricConfig FlutterError() {
        int i = 2 % 2;
        int i2 = FlutterError + 35;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigFlutterError = FlutterError(this.ColorUtils, this.IsEnabledMessageCompanion.get());
        int i4 = FlutterError + 11;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigFlutterError;
    }

    private static FacialBiometricConfig FlutterError(DigitalAccountBiometricModule.Companion companion, String str) {
        int i = 2 % 2;
        int i2 = FlutterError + 79;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfig = (FacialBiometricConfig) Preconditions.IsEnabledMessage(companion.ColorUtilsCompanion(str), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 15;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfig;
    }
}
