package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.InvalidKeyException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhp extends zzkh {
    zzhp() {
        super(zzqb.class, new zzhn(zzbg.class));
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzqb.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzqb zzqbVar = (zzqb) zzahpVar;
        zzvs.zzc(zzqbVar.zza(), 0);
        if (zzqbVar.zze().zzd() == 64) {
            return;
        }
        throw new InvalidKeyException("invalid key size: " + zzqbVar.zze().zzd() + ". Valid keys must have 64 bytes.");
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesSivKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzho(this, zzqe.class);
    }
}
