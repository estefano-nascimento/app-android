package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzde extends zzkh {
    zzde() {
        super(zzor.class, new zzdc(zzbb.class));
    }

    static /* synthetic */ zzkf zzg(int i, int i2, int i3, int i4, int i5, int i6) {
        zzoz zzozVarZzb = zzpa.zzb();
        zzpc zzpcVarZzb = zzpd.zzb();
        zzpcVarZzb.zza(16);
        zzozVarZzb.zzb((zzpd) zzpcVarZzb.zzi());
        zzozVarZzb.zza(i);
        zzpa zzpaVar = (zzpa) zzozVarZzb.zzi();
        zzrq zzrqVarZzb = zzrr.zzb();
        zzrt zzrtVarZzb = zzru.zzb();
        zzrtVarZzb.zzb(5);
        zzrtVarZzb.zza(i4);
        zzrqVarZzb.zzb((zzru) zzrtVarZzb.zzi());
        zzrqVarZzb.zza(32);
        zzrr zzrrVar = (zzrr) zzrqVarZzb.zzi();
        zzot zzotVarZza = zzou.zza();
        zzotVarZza.zza(zzpaVar);
        zzotVarZza.zzb(zzrrVar);
        return new zzkf((zzou) zzotVarZza.zzi(), i6);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzor.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzor zzorVar = (zzor) zzahpVar;
        zzvs.zzc(zzorVar.zza(), 0);
        new zzds();
        zzds.zzh(zzorVar.zze());
        new zzna();
        zzna.zzi(zzorVar.zzf());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final int zzf() {
        return 2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzdd(this, zzou.class);
    }
}
