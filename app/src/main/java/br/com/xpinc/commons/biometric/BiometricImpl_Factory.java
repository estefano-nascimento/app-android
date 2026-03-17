package br.com.xpinc.commons.biometric;

import android.content.Context;
import br.com.xpinc.mobile.commons.reporter.IReporter;
import dagger.internal.Factory;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes7.dex */
public final class BiometricImpl_Factory implements Factory<BiometricImpl> {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;
    private final Provider<Context> ColorUtils;
    private final Provider<IReporter> IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 5;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return IsEnabledMessageCompanion();
        }
        IsEnabledMessageCompanion();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private BiometricImpl IsEnabledMessageCompanion() {
        int i = 2 % 2;
        BiometricImpl biometricImpl = new BiometricImpl(this.ColorUtils.get(), this.IsEnabledMessage.get());
        int i2 = ColorUtilsCompanion + 7;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        return biometricImpl;
    }
}
