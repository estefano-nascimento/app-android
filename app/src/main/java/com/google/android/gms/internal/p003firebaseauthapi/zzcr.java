package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzcr {
    public static final String zza;
    public static final String zzb;

    @Deprecated
    static final zztw zzc;

    @Deprecated
    static final zztw zzd;

    @Deprecated
    static final zztw zze;

    static {
        new zzde();
        zza = "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
        new zzeq();
        zzb = "type.googleapis.com/google.crypto.tink.AesGcmKey";
        new zzfh();
        new zzdz();
        new zzgf();
        new zzgj();
        new zzfv();
        new zzgn();
        zztw zztwVarZzb = zztw.zzb();
        zzc = zztwVarZzb;
        zzd = zztwVarZzb;
        zze = zztwVarZzb;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzcx.zze();
        zznm.zza();
        zzco.zzi(new zzde(), true);
        int i = zzdp.zza;
        zzdp.zza(zzkr.zzb());
        zzco.zzi(new zzeq(), true);
        int i2 = zzfa.zza;
        zzfa.zza(zzkr.zzb());
        if (zzhi.zzb()) {
            return;
        }
        zzco.zzi(new zzdz(), true);
        int i3 = zzej.zza;
        zzej.zza(zzkr.zzb());
        zzfh.zzg(true);
        zzco.zzi(new zzfv(), true);
        int i4 = zzgc.zza;
        zzgc.zza(zzkr.zzb());
        zzco.zzi(new zzgf(), true);
        zzco.zzi(new zzgj(), true);
        zzco.zzi(new zzgn(), true);
        int i5 = zzgu.zza;
        zzgu.zza(zzkr.zzb());
    }
}
