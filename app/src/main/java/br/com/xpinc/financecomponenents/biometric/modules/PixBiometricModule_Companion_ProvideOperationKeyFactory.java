package br.com.xpinc.financecomponenents.biometric.modules;

import br.com.xpinc.financecomponenents.biometric.modules.PixBiometricModule;
import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class PixBiometricModule_Companion_ProvideOperationKeyFactory implements Factory<String> {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;
    private final PixBiometricModule.Companion IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 69;
        ColorUtils = i2 % 128;
        if (i2 % 2 == 0) {
            ColorUtils();
            throw null;
        }
        String strColorUtils = ColorUtils();
        int i3 = ColorUtils + 71;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return strColorUtils;
    }

    private String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 29;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion(this.IsEnabledMessageCompanion);
        int i4 = ColorUtilsCompanion + 47;
        ColorUtils = i4 % 128;
        if (i4 % 2 != 0) {
            return strIsEnabledMessageCompanion;
        }
        throw null;
    }

    private static String IsEnabledMessageCompanion(PixBiometricModule.Companion companion) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        String str = (String) Preconditions.IsEnabledMessage(companion.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            int i4 = 88 / 0;
        }
        int i5 = ColorUtils + 45;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            return str;
        }
        throw null;
    }
}
