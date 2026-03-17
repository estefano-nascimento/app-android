package br.com.xpinc.commons.biometric.utils;

import br.com.xpinc.commons.biometric.Biometric;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BiometricCompat_Factory implements Factory<BiometricCompat> {
    private static int ColorUtils = 1;
    private static int IsEnabledMessage;
    private final Provider<Biometric> ColorUtilsCompanion;
    private final Provider<IReporter> IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtils + 49;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        BiometricCompat biometricCompatFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 7;
        ColorUtils = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 14 / 0;
        }
        return biometricCompatFlutterError;
    }

    private BiometricCompat FlutterError() {
        int i = 2 % 2;
        BiometricCompat biometricCompat = new BiometricCompat(this.ColorUtilsCompanion.get(), this.IsEnabledMessageCompanion.get());
        int i2 = IsEnabledMessage + 1;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        return biometricCompat;
    }
}
