package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzik {

    @Deprecated
    static final zztw zza;

    @Deprecated
    static final zztw zzb;

    @Deprecated
    static final zztw zzc;

    static {
        new zzij();
        new zzih();
        zza = zztw.zzb();
        zzb = zztw.zzb();
        zzc = zztw.zzb();
        try {
            zza();
        } catch (GeneralSecurityException e) {
            throw new ExceptionInInitializerError(e);
        }
    }

    public static void zza() throws GeneralSecurityException {
        zzim.zze();
        zzio.zzd();
        zzcr.zza();
        if (zzhi.zzb()) {
            return;
        }
        zzco.zzh(new zzih(), new zzij(), true);
        zzco.zzh(new zzje(), new zzjg(), true);
    }
}
