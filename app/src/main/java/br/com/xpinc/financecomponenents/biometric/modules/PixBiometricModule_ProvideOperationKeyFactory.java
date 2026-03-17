package br.com.xpinc.financecomponenents.biometric.modules;

import dagger.internal.Factory;
import dagger.internal.Preconditions;

/* JADX INFO: loaded from: classes7.dex */
public final class PixBiometricModule_ProvideOperationKeyFactory implements Factory<String> {
    private static final PixBiometricModule_ProvideOperationKeyFactory ColorUtils = new PixBiometricModule_ProvideOperationKeyFactory();
    private static int ColorUtilsCompanion = 1;
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 75;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils();
        }
        ColorUtils();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static {
        int i = FlutterError + 113;
        IsEnabledMessage = i % 128;
        int i2 = i % 2;
    }

    private static String ColorUtils() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 17;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        String strIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ColorUtilsCompanion + 65;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 23 / 0;
        }
        return strIsEnabledMessageCompanion;
    }

    private static String IsEnabledMessageCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return (String) Preconditions.IsEnabledMessage(PixBiometricModule.FlutterError(), "Cannot return null from a non-@Nullable @Provides method");
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
