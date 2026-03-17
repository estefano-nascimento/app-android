package com.google.firebase.auth.internal;

import android.content.Context;
import android.util.Base64;
import com.google.android.gms.internal.p003firebaseauthapi.zzik;
import com.google.android.gms.internal.p003firebaseauthapi.zzip;
import com.google.android.gms.internal.p003firebaseauthapi.zzjn;
import com.google.android.gms.internal.p003firebaseauthapi.zzjp;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes10.dex */
public final class zzm {
    private static zzm zza;
    private final String zzb;
    private final zzjp zzc;

    private zzm(Context context, String str, boolean z) {
        zzjp zzjpVarZzg;
        this.zzb = str;
        try {
            zzik.zza();
            zzjn zzjnVar = new zzjn();
            zzjnVar.zzf(context, "GenericIdpKeyset", String.format("com.google.firebase.auth.api.crypto.%s", str));
            zzjnVar.zzd(zzip.zza);
            zzjnVar.zze(String.format("android-keystore://firebear_master_key_id.%s", str));
            zzjpVarZzg = zzjnVar.zzg();
        } catch (IOException | GeneralSecurityException e) {
            e.getMessage();
            zzjpVarZzg = null;
        }
        this.zzc = zzjpVarZzg;
    }

    public static zzm zza(Context context, String str) {
        zzm zzmVar = zza;
        if (zzmVar == null || !com.google.android.gms.internal.p003firebaseauthapi.zzu.zza(zzmVar.zzb, str)) {
            zza = new zzm(context, str, true);
        }
        return zza;
    }

    public final String zzb(String str) {
        String str2;
        zzjp zzjpVar = this.zzc;
        if (zzjpVar != null) {
            try {
                synchronized (zzjpVar) {
                    str2 = new String(((com.google.android.gms.internal.p003firebaseauthapi.zzbh) this.zzc.zza().zze(com.google.android.gms.internal.p003firebaseauthapi.zzbh.class)).zza(Base64.decode(str, 8), null), "UTF-8");
                }
                return str2;
            } catch (UnsupportedEncodingException | GeneralSecurityException e) {
                e.getMessage();
            }
        }
        return null;
    }

    public final String zzc() {
        if (this.zzc == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        com.google.android.gms.internal.p003firebaseauthapi.zzby zzbyVarZza = com.google.android.gms.internal.p003firebaseauthapi.zzbd.zza(byteArrayOutputStream);
        try {
            synchronized (this.zzc) {
                this.zzc.zza().zzb().zzg(zzbyVarZza);
            }
            return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 8);
        } catch (IOException | GeneralSecurityException e) {
            e.getMessage();
            return null;
        }
    }
}
