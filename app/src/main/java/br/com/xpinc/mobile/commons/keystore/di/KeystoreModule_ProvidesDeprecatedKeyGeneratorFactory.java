package br.com.xpinc.mobile.commons.keystore.di;

import dagger.internal.Factory;
import dagger.internal.Preconditions;
import java.security.KeyPairGenerator;

/* JADX INFO: loaded from: classes8.dex */
public final class KeystoreModule_ProvidesDeprecatedKeyGeneratorFactory implements Factory<KeyPairGenerator> {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;
    private final KeystoreModule ColorUtilsCompanion;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = FlutterError + 89;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        KeyPairGenerator keyPairGeneratorColorUtilsCompanion = ColorUtilsCompanion();
        int i4 = FlutterError + 27;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            return keyPairGeneratorColorUtilsCompanion;
        }
        throw null;
    }

    private KeyPairGenerator ColorUtilsCompanion() {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 59;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return ColorUtils(this.ColorUtilsCompanion);
        }
        ColorUtils(this.ColorUtilsCompanion);
        throw null;
    }

    private static KeyPairGenerator ColorUtils(KeystoreModule keystoreModule) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 35;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        KeyPairGenerator keyPairGenerator = (KeyPairGenerator) Preconditions.IsEnabledMessage(keystoreModule.IsEnabledMessage(), "Cannot return null from a non-@Nullable @Provides method");
        int i4 = FlutterError + 7;
        IsEnabledMessageCompanion = i4 % 128;
        int i5 = i4 % 2;
        return keyPairGenerator;
    }
}
