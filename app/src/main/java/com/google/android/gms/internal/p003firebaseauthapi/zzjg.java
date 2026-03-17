package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjg extends zzkh {
    public zzjg() {
        super(zzsi.class, new zzjf(zzbi.class));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.ASYMMETRIC_PUBLIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzsi.zzf(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzsi zzsiVar = (zzsi) zzahpVar;
        zzvs.zzc(zzsiVar.zza(), 0);
        if (!zzsiVar.zzl()) {
            throw new GeneralSecurityException("Missing HPKE key params.");
        }
        zzjh.zza(zzsiVar.zzb());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.HpkePublicKey";
    }
}
