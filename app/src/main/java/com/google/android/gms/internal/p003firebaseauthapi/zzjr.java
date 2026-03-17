package com.google.android.gms.internal.p003firebaseauthapi;

import android.security.keystore.KeyGenParameterSpec;
import android.util.Log;
import com.google.android.gms.stats.CodePackage;
import com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.util.Arrays;
import java.util.Locale;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjr implements zzbz {
    private static final Object zza = new Object();
    private static final String zzb = "zzjr";
    private KeyStore zzc;

    public zzjr() throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            this.zzc = keyStore;
        } catch (IOException | GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    static boolean zzc(String str) throws GeneralSecurityException {
        zzjr zzjrVar = new zzjr();
        synchronized (zza) {
            if (zzjrVar.zzd(str)) {
                return false;
            }
            String strZza = zzvs.zza(AndroidKeystoreKmsClient.PREFIX, str);
            KeyGenerator keyGenerator = KeyGenerator.getInstance("AES", "AndroidKeyStore");
            keyGenerator.init(new KeyGenParameterSpec.Builder(strZza, 3).setKeySize(256).setBlockModes(CodePackage.GCM).setEncryptionPaddings("NoPadding").build());
            keyGenerator.generateKey();
            return true;
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbz
    public final zzbb zza(String str) throws GeneralSecurityException {
        zzjq zzjqVar;
        synchronized (this) {
            zzjqVar = new zzjq(zzvs.zza(AndroidKeystoreKmsClient.PREFIX, str), this.zzc);
            byte[] bArrZza = zzvq.zza(10);
            byte[] bArr = new byte[0];
            if (!Arrays.equals(bArrZza, zzjqVar.zza(zzjqVar.zzb(bArrZza, bArr), bArr))) {
                throw new KeyStoreException("cannot use Android Keystore: encryption/decryption of non-empty message and empty aad returns an incorrect result");
            }
        }
        return zzjqVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzbz
    public final boolean zzb(String str) {
        boolean zStartsWith;
        synchronized (this) {
            zStartsWith = str.toLowerCase(Locale.US).startsWith(AndroidKeystoreKmsClient.PREFIX);
        }
        return zStartsWith;
    }

    final boolean zzd(String str) throws GeneralSecurityException {
        boolean zContainsAlias;
        synchronized (this) {
            String strZza = zzvs.zza(AndroidKeystoreKmsClient.PREFIX, str);
            try {
                zContainsAlias = this.zzc.containsAlias(strZza);
            } catch (NullPointerException unused) {
                Log.w(zzb, "Keystore is temporarily unavailable, wait, reinitialize Keystore and try again.");
                try {
                    try {
                        Thread.sleep((int) (Math.random() * 40.0d));
                    } catch (InterruptedException unused2) {
                    }
                    KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
                    this.zzc = keyStore;
                    keyStore.load(null);
                    return this.zzc.containsAlias(strZza);
                } catch (IOException e) {
                    throw new GeneralSecurityException(e);
                }
            }
        }
        return zContainsAlias;
    }
}
