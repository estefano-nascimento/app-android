package br.com.xpinc.credit.network.security;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_ProvideCreditAntifraudBiometricConfigFactory implements Factory<FacialBiometricConfig> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<String> FlutterError;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 25;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessage + 85;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricConfigIsEnabledMessage;
        }
        throw null;
    }

    private FacialBiometricConfig IsEnabledMessage() {
        FacialBiometricConfig facialBiometricConfigFlutterError;
        int i = 2 % 2;
        int i2 = ColorUtils + 67;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            facialBiometricConfigFlutterError = FlutterError(this.FlutterError.get());
            int i3 = 15 / 0;
        } else {
            facialBiometricConfigFlutterError = FlutterError(this.FlutterError.get());
        }
        int i4 = IsEnabledMessage + 97;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return facialBiometricConfigFlutterError;
        }
        throw null;
    }

    private static FacialBiometricConfig FlutterError(String str) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 23;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(CreditAntifraudModule.FlutterError(str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (FacialBiometricConfig) objIsEnabledMessage;
        }
        int i4 = 92 / 0;
        return (FacialBiometricConfig) objIsEnabledMessage;
    }
}
