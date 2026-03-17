package com.google.android.gms.internal.p003firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjn {
    private Context zza = null;
    private String zzb = null;
    private String zzc = null;
    private String zzd = null;
    private zzbb zze = null;
    private zzbs zzf = null;
    private zzbx zzg;

    private final zzbb zzj() throws GeneralSecurityException {
        if (!zzjp.zzd()) {
            Log.w(zzjp.zzc, "Android Keystore requires at least Android M");
            return null;
        }
        zzjr zzjrVar = new zzjr();
        try {
            boolean zZzc = zzjr.zzc(this.zzd);
            try {
                return zzjrVar.zza(this.zzd);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!zZzc) {
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.zzd), e);
                }
                Log.w(zzjp.zzc, "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            Log.w(zzjp.zzc, "cannot use Android Keystore, it'll be disabled", e2);
            return null;
        }
    }

    private final zzbx zzk(byte[] bArr) throws GeneralSecurityException, IOException {
        try {
            this.zze = new zzjr().zza(this.zzd);
            try {
                return zzbx.zzf(zzbw.zzh(zzbc.zzc(bArr), this.zze));
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return zzl(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            try {
                zzbx zzbxVarZzl = zzl(bArr);
                Log.w(zzjp.zzc, "cannot use Android Keystore, it'll be disabled", e2);
                return zzbxVarZzl;
            } catch (IOException unused2) {
                throw e2;
            }
        }
    }

    private static final zzbx zzl(byte[] bArr) throws GeneralSecurityException, IOException {
        return zzbx.zzf(zzbe.zzb(zzbc.zzc(bArr)));
    }

    public final zzjn zzd(zzss zzssVar) {
        String strZzf = zzssVar.zzf();
        byte[] bArrZzq = zzssVar.zze().zzq();
        zztt zzttVarZzd = zzssVar.zzd();
        int i = zzjp.zza;
        zztt zzttVar = zztt.UNKNOWN_PREFIX;
        int iOrdinal = zzttVarZzd.ordinal();
        int i2 = 1;
        if (iOrdinal != 1) {
            i2 = 2;
            if (iOrdinal != 2) {
                i2 = 3;
                if (iOrdinal != 3) {
                    i2 = 4;
                    if (iOrdinal != 4) {
                        throw new IllegalArgumentException("Unknown output prefix type");
                    }
                }
            }
        }
        this.zzf = zzbs.zze(strZzf, bArrZzq, i2);
        return this;
    }

    public final zzjn zze(String str) {
        if (!str.startsWith(AndroidKeystoreKmsClient.PREFIX)) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        this.zzd = str;
        return this;
    }

    public final zzjn zzf(Context context, String str, String str2) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        this.zza = context;
        this.zzb = "GenericIdpKeyset";
        this.zzc = str2;
        return this;
    }

    public final zzjp zzg() throws GeneralSecurityException, IOException {
        byte[] bArr;
        zzjp zzjpVar;
        synchronized (this) {
            if (this.zzb == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            synchronized (zzjp.zzb) {
                Context context = this.zza;
                String str = this.zzb;
                String str2 = this.zzc;
                if (str == null) {
                    throw new IllegalArgumentException("keysetName cannot be null");
                }
                Context applicationContext = context.getApplicationContext();
                SharedPreferences defaultSharedPreferences = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0);
                zzjo zzjoVar = null;
                try {
                    String string = defaultSharedPreferences.getString(str, null);
                    if (string == null) {
                        bArr = null;
                    } else {
                        if (string.length() % 2 != 0) {
                            throw new IllegalArgumentException("Expected a string of even length");
                        }
                        int length = string.length() / 2;
                        bArr = new byte[length];
                        for (int i = 0; i < length; i++) {
                            int i2 = i + i;
                            int iDigit = Character.digit(string.charAt(i2), 16);
                            int iDigit2 = Character.digit(string.charAt(i2 + 1), 16);
                            if (iDigit == -1 || iDigit2 == -1) {
                                throw new IllegalArgumentException("input is not hexadecimal");
                            }
                            bArr[i] = (byte) ((iDigit * 16) + iDigit2);
                        }
                    }
                    if (bArr == null) {
                        if (this.zzd != null) {
                            this.zze = zzj();
                        }
                        if (this.zzf == null) {
                            throw new GeneralSecurityException("cannot read or generate keyset");
                        }
                        zzbx zzbxVarZze = zzbx.zze();
                        zzbxVarZze.zzc(this.zzf);
                        zzbxVarZze.zzd(zzbxVarZze.zzb().zzd().zzb(0).zza());
                        zzjs zzjsVar = new zzjs(this.zza, this.zzb, this.zzc);
                        if (this.zze != null) {
                            zzbxVarZze.zzb().zzf(zzjsVar, this.zze);
                        } else {
                            zzbe.zza(zzbxVarZze.zzb(), zzjsVar);
                        }
                        this.zzg = zzbxVarZze;
                    } else if (this.zzd == null || !zzjp.zzd()) {
                        this.zzg = zzl(bArr);
                    } else {
                        this.zzg = zzk(bArr);
                    }
                    zzjpVar = new zzjp(this, zzjoVar);
                } catch (ClassCastException | IllegalArgumentException unused) {
                    throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
                }
            }
        }
        return zzjpVar;
    }
}
