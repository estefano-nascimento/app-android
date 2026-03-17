package com.google.android.gms.internal.p003firebaseauthapi;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes9.dex */
final class zzcq {
    public static final Charset zza = Charset.forName("UTF-8");

    public static zztf zza(zzta zztaVar) {
        zztc zztcVarZza = zztf.zza();
        zztcVarZza.zzb(zztaVar.zzb());
        for (zzsz zzszVar : zztaVar.zzh()) {
            zztd zztdVarZzb = zzte.zzb();
            zztdVarZzb.zzc(zzszVar.zzb().zzf());
            zztdVarZzb.zzd(zzszVar.zzk());
            zztdVarZzb.zzb(zzszVar.zze());
            zztdVarZzb.zza(zzszVar.zza());
            zztcVarZza.zza((zzte) zztdVarZzb.zzi());
        }
        return (zztf) zztcVarZza.zzi();
    }
}
