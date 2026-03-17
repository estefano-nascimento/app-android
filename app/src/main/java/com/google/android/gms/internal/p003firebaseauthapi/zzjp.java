package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjp {
    public static final /* synthetic */ int zza = 0;
    private static final Object zzb = new Object();
    private static final String zzc = "zzjp";
    private final zzby zzd;
    private final zzbb zze;
    private final zzbx zzf;

    /* synthetic */ zzjp(zzjn zzjnVar, zzjo zzjoVar) {
        this.zzd = new zzjs(zzjnVar.zza, zzjnVar.zzb, zzjnVar.zzc);
        this.zze = zzjnVar.zze;
        this.zzf = zzjnVar.zzg;
    }

    static /* bridge */ /* synthetic */ boolean zzd() {
        return true;
    }

    public final zzbw zza() throws GeneralSecurityException {
        zzbw zzbwVarZzb;
        synchronized (this) {
            zzbwVarZzb = this.zzf.zzb();
        }
        return zzbwVarZzb;
    }
}
