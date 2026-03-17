package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzdr extends zzkg {
    final /* synthetic */ zzds zza;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzdr(zzds zzdsVar, Class cls) {
        super(cls);
        this.zza = zzdsVar;
    }

    public static final zzox zzf(zzpa zzpaVar) throws GeneralSecurityException {
        zzow zzowVarZzb = zzox.zzb();
        zzowVarZzb.zzb(zzpaVar.zzf());
        byte[] bArrZza = zzvq.zza(zzpaVar.zza());
        zzowVarZzb.zza(zzaff.zzn(bArrZza, 0, bArrZza.length));
        zzowVarZzb.zzc(0);
        return (zzox) zzowVarZzb.zzi();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zza(zzahp zzahpVar) throws GeneralSecurityException {
        return zzf((zzpa) zzahpVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    public final /* synthetic */ zzahp zzb(zzaff zzaffVar) throws zzags {
        return zzpa.zze(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkg
    /* JADX INFO: renamed from: zze, reason: merged with bridge method [inline-methods] */
    public final void zzd(zzpa zzpaVar) throws GeneralSecurityException {
        zzvs.zzb(zzpaVar.zza());
        zzds zzdsVar = this.zza;
        zzds.zzi(zzpaVar.zzf());
    }
}
