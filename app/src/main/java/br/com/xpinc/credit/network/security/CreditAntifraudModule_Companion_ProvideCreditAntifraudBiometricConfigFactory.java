package br.com.xpinc.credit.network.security;

import br.com.xpinc.credit.network.security.CreditAntifraudModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class CreditAntifraudModule_Companion_ProvideCreditAntifraudBiometricConfigFactory implements Factory<FacialBiometricConfig> {
    private static int ColorUtils = 0;
    private static int ColorUtilsCompanion = 1;
    private final Provider<String> FlutterError;
    private final CreditAntifraudModule.Companion IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 91;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion();
        }
        ColorUtilsCompanion();
        throw null;
    }

    private FacialBiometricConfig ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfigColorUtils = ColorUtils(this.IsEnabledMessage, this.FlutterError.get());
        int i4 = ColorUtils + 75;
        ColorUtilsCompanion = i4 % 128;
        int i5 = i4 % 2;
        return facialBiometricConfigColorUtils;
    }

    private static FacialBiometricConfig ColorUtils(CreditAntifraudModule.Companion companion, String str) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        FacialBiometricConfig facialBiometricConfig = (FacialBiometricConfig) Preconditions.IsEnabledMessage(companion.FlutterError(str), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 10 / 0;
        }
        return facialBiometricConfig;
    }
}
