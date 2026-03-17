package br.com.xpinc.mobile.commons.keystore.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import javax.crypto.Cipher;

/* JADX INFO: loaded from: classes8.dex */
public final class KeystoreModule_ProvidesCipherFactory implements Factory<Cipher> {
    private static int ColorUtils = 0;
    private static int FlutterError = 1;
    private final KeystoreModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 121;
        ColorUtils = i2 % 128;
        int i3 = i2 % 2;
        Cipher cipherIsEnabledMessage = IsEnabledMessage();
        int i4 = FlutterError + 109;
        ColorUtils = i4 % 128;
        int i5 = i4 % 2;
        return cipherIsEnabledMessage;
    }

    private Cipher IsEnabledMessage() {
        int i = 2 % 2;
        int i2 = ColorUtils + 23;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtilsCompanion(this.ColorUtilsCompanion);
        }
        int i3 = 39 / 0;
        return ColorUtilsCompanion(this.ColorUtilsCompanion);
    }

    private static Cipher ColorUtilsCompanion(KeystoreModule keystoreModule) {
        int i = 2 % 2;
        int i2 = ColorUtils + 109;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        Object objIsEnabledMessage = Preconditions.IsEnabledMessage(keystoreModule.ColorUtils(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 != 0) {
            return (Cipher) objIsEnabledMessage;
        }
        throw null;
    }
}
