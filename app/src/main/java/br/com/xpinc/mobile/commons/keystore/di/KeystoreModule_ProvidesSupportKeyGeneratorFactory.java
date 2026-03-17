package br.com.xpinc.mobile.commons.keystore.di;

import dagger.internal.Factory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: classes8.dex */
public final class KeystoreModule_ProvidesSupportKeyGeneratorFactory implements Factory<KeyGenerator> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final KeystoreModule IsEnabledMessage;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() throws NoSuchAlgorithmException, NoSuchProviderException {
        int i = 2 % 2;
        int i2 = FlutterError + 39;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        KeyGenerator keyGeneratorIsEnabledMessage = IsEnabledMessage();
        int i4 = IsEnabledMessageCompanion + 25;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
        return keyGeneratorIsEnabledMessage;
    }

    private KeyGenerator IsEnabledMessage() throws NoSuchAlgorithmException, NoSuchProviderException {
        int i = 2 % 2;
        int i2 = FlutterError + 63;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            return ColorUtils(this.IsEnabledMessage);
        }
        ColorUtils(this.IsEnabledMessage);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static KeyGenerator ColorUtils(KeystoreModule keystoreModule) throws NoSuchAlgorithmException, NoSuchProviderException {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 67;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        KeyGenerator keyGeneratorIsEnabledMessageCompanion = keystoreModule.IsEnabledMessageCompanion();
        if (i3 != 0) {
            int i4 = 62 / 0;
        }
        return keyGeneratorIsEnabledMessageCompanion;
    }
}
