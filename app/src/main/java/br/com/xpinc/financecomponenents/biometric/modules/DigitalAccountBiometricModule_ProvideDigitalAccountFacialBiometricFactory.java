package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.FacialBiometricConfig;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class DigitalAccountBiometricModule_ProvideDigitalAccountFacialBiometricFactory implements Factory<FacialBiometricConfig> {
    private static int ColorUtilsCompanion = 1;
    private static int IsEnabledMessageCompanion;
    private final Provider<String> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        FacialBiometricConfig facialBiometricConfigIsEnabledMessage;
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 117;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            facialBiometricConfigIsEnabledMessage = IsEnabledMessage();
            int i3 = 29 / 0;
        } else {
            facialBiometricConfigIsEnabledMessage = IsEnabledMessage();
        }
        int i4 = IsEnabledMessageCompanion + 87;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigIsEnabledMessage;
    }

    private FacialBiometricConfig IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 11;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtilsCompanion(this.IsEnabledMessage.get());
        }
        ColorUtilsCompanion(this.IsEnabledMessage.get());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static FacialBiometricConfig ColorUtilsCompanion(String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(DigitalAccountBiometricModule.ColorUtilsCompanion(str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            return (FacialBiometricConfig) objIsEnabledMessage;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
