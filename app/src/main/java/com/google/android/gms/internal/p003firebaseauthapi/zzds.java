package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzds extends zzkh {
    zzds() {
        super(zzox.class, new zzdq(zzvk.class));
    }

    public static final void zzh(zzox zzoxVar) throws GeneralSecurityException {
        zzvs.zzc(zzoxVar.zza(), 0);
        zzvs.zzb(zzoxVar.zzg().zzd());
        zzi(zzoxVar.zzf());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void zzi(zzpd zzpdVar) throws GeneralSecurityException {
        if (zzpdVar.zza() < 12 || zzpdVar.zza() > 16) {
            throw new GeneralSecurityException("invalid IV size");
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzox.zze(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzh((zzox) zzahpVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCtrKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzdr(this, zzpa.class);
    }
}
