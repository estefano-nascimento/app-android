package br.com.xpinc.mobile.commons.keystore;

import android.content.Context;
import dagger.internal.Factory;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.util.Date;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.inject.Provider;

/* JADX INFO: loaded from: classes8.dex */
public final class KeystoreImp_Factory implements Factory<KeystoreImp> {
    private static int Messages_gKt = 0;
    private static int ToggleMessage = 1;
    private final Provider<KeyPairGenerator> ColorUtils;
    private final Provider<Cipher> ColorUtilsCompanion;
    private final Provider<Date> FlutterError;
    private final Provider<KeyGenerator> IsEnabledMessage;
    private final Provider<Context> IsEnabledMessageCompanion;
    private final Provider<Date> ToggleMessageCompanion;
    private final Provider<KeyStore> WakelockPlusApi;

    @Override // javax.inject.Provider
    public final /* synthetic */ Object get() {
        int i = 2 % 2;
        int i2 = Messages_gKt + 37;
        ToggleMessage = i2 % 128;
        int i3 = i2 % 2;
        KeystoreImp keystoreImpIsEnabledMessageCompanion = IsEnabledMessageCompanion();
        int i4 = ToggleMessage + 41;
        Messages_gKt = i4 % 128;
        int i5 = i4 % 2;
        return keystoreImpIsEnabledMessageCompanion;
    }

    private KeystoreImp IsEnabledMessageCompanion() {
        int i = 2 % 2;
        KeystoreImp keystoreImp = new KeystoreImp(this.IsEnabledMessage.get(), this.ColorUtils.get(), this.ColorUtilsCompanion.get(), this.WakelockPlusApi.get(), this.IsEnabledMessageCompanion.get(), this.ToggleMessageCompanion.get(), this.FlutterError.get());
        int i2 = ToggleMessage + 77;
        Messages_gKt = i2 % 128;
        if (i2 % 2 == 0) {
            return keystoreImp;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
