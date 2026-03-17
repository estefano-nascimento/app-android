package br.com.xpinc.mobile.commons.keystore.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.security.KeyStore;

/* JADX INFO: loaded from: classes8.dex */
public final class KeystoreModule_ProvidesKeyStoreFactory implements Factory<KeyStore> {
    private static int ColorUtilsCompanion = 0;
    private static int IsEnabledMessage = 1;
    private final KeystoreModule IsEnabledMessageCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 19;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        KeyStore keyStoreFlutterError = FlutterError();
        int i4 = IsEnabledMessage + 9;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 93 / 0;
        }
        return keyStoreFlutterError;
    }

    private KeyStore FlutterError() {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 83;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        KeyStore keyStoreColorUtilsCompanion = ColorUtilsCompanion(this.IsEnabledMessageCompanion);
        int i4 = IsEnabledMessage + 33;
        ColorUtilsCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            return keyStoreColorUtilsCompanion;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static KeyStore ColorUtilsCompanion(KeystoreModule keystoreModule) {
        int i = 2 % 2;
        int i2 = ColorUtilsCompanion + 59;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        KeyStore keyStore = (KeyStore) Preconditions.IsEnabledMessage(keystoreModule.ColorUtilsCompanion(), "Cannot return null from a non-@Nullable @Provides method");
        if (i3 == 0) {
            int i4 = 31 / 0;
        }
        return keyStore;
    }
}
