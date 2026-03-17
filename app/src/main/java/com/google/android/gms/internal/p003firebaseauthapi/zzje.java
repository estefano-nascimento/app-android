package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzje extends zzlk {
    public zzje() {
        super(zzsf.class, zzsi.class, new zzjc(zzbh.class));
    }

    static /* synthetic */ zzkf zzh(int i, int i2, int i3, int i4) {
        zzsb zzsbVarZza = zzsc.zza();
        zzsbVarZza.zzc(i);
        zzsbVarZza.zzb(i2);
        zzsbVarZza.zza(i3);
        zzsc zzscVar = (zzsc) zzsbVarZza.zzi();
        zzry zzryVarZza = zzrz.zza();
        zzryVarZza.zza(zzscVar);
        return new zzkf((zzrz) zzryVarZza.zzi(), i4);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzsf.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzsf zzsfVar = (zzsf) zzahpVar;
        if (zzsfVar.zzf().zzp()) {
            throw new GeneralSecurityException("Private key is empty.");
        }
        if (!zzsfVar.zzk()) {
            throw new GeneralSecurityException("Missing public key.");
        }
        zzvs.zzc(zzsfVar.zza(), 0);
        zzjh.zza(zzsfVar.zze().zzb());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzlk
    public final /* synthetic */ zzahp zzg(zzahp zzahpVar) throws GeneralSecurityException {
        return ((zzsf) zzahpVar).zze();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.HpkePrivateKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzjd(this, zzrz.class);
    }
}
