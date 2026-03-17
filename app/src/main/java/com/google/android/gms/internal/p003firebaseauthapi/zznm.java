package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zznm {

    @Deprecated
    static final zztw zza;

    @Deprecated
    static final zztw zzb;

    @Deprecated
    static final zztw zzc;

    static {
        new zzna();
        zztw zztwVarZzb = zztw.zzb();
        zza = zztwVarZzb;
        zzb = zztwVarZzb;
        zzc = zztwVarZzb;
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zznr.zze();
        zzms.zzd();
        zzna.zzh(true);
        if (zzhi.zzb()) {
            return;
        }
        zzme.zzi(true);
    }
}
