package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzeq extends zzkh {
    zzeq() {
        super(zzpp.class, new zzeo(zzbb.class));
    }

    static /* synthetic */ zzkf zzg(int i, int i2) {
        zzpr zzprVarZzb = zzps.zzb();
        zzprVarZzb.zza(i);
        return new zzkf((zzps) zzprVarZzb.zzi(), i2);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzpp.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzpp zzppVar = (zzpp) zzahpVar;
        zzvs.zzc(zzppVar.zza(), 0);
        zzvs.zzb(zzppVar.zze().zzd());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final int zzf() {
        return 2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesGcmKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzep(this, zzps.class);
    }
}
