package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import br.com.xpinc.financecomponenents.biometric.modules.PixBiometricModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class PixBiometricModule_Companion_ProvidePixFacialBiometricConfigFactory implements Factory<FacialBiometricConfig> {
    private static int ColorUtils = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final Provider<String> ColorUtilsCompanion;
    private final PixBiometricModule.Companion FlutterError;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 55;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 23;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigIsEnabledMessage;
    }

    private FacialBiometricConfig IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 1;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        FacialBiometricConfig facialBiometricConfigColorUtils = ColorUtils(this.FlutterError, this.ColorUtilsCompanion.get(), this.IsEnabledMessage.get());
        int i3 = IsEnabledMessageCompanion + 75;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        return facialBiometricConfigColorUtils;
    }

    private static FacialBiometricConfig ColorUtils(PixBiometricModule.Companion companion, String str, String str2) {
        int i = 2 % 2;
        int i2 = ColorUtils + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfig = (FacialBiometricConfig) Preconditions.IsEnabledMessage(companion.IsEnabledMessage(str, str2), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 58 / 0;
        }
        return facialBiometricConfig;
    }
}
