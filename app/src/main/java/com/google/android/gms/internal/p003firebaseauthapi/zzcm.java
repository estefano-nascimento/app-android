package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzcm extends zzbm implements zzcl {
    private final zzlk zza;
    private final zzkh zzb;

    public zzcm(zzlk zzlkVar, zzkh zzkhVar, Class cls) {
        super(zzlkVar, cls);
        this.zza = zzlkVar;
        this.zzb = zzkhVar;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzcl
    public final zzsn zzf(zzaff zzaffVar) throws GeneralSecurityException {
        try {
            zzahp zzahpVarZzc = this.zza.zzc(zzaffVar);
            this.zza.zze(zzahpVarZzc);
            zzahp zzahpVarZzg = this.zza.zzg(zzahpVarZzc);
            this.zzb.zze(zzahpVarZzg);
            zzsk zzskVarZza = zzsn.zza();
            zzskVarZza.zzb(this.zzb.zzd());
            zzskVarZza.zzc(zzahpVarZzg.zzo());
            zzskVarZza.zza(this.zzb.zzb());
            return (zzsn) zzskVarZza.zzi();
        } catch (zzags e) {
            throw new GeneralSecurityException("expected serialized proto of type ", e);
        }
    }
}
