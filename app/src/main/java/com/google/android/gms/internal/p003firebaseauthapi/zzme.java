package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzme extends zzkh {
    private static final zzld zza = zzld.zzb(new zzlb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmb
        @Override // com.google.android.gms.internal.p003firebaseauthapi.zzlb
        public final Object zza(zzbj zzbjVar) {
            return new zznt((zzma) zzbjVar);
        }
    }, zzma.class, zzmp.class);

    zzme() {
        super(zzoi.class, new zzmc(zzcb.class));
    }

    public static void zzi(boolean z) throws GeneralSecurityException {
        zzco.zzi(new zzme(), true);
        int i = zzmo.zza;
        zzmo.zza(zzkr.zzb());
        zzkq.zza().zze(zza);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzn(zzoo zzooVar) throws GeneralSecurityException {
        if (zzooVar.zza() < 10) {
            throw new GeneralSecurityException("tag size too short");
        }
        if (zzooVar.zza() > 16) {
            throw new GeneralSecurityException("tag size too long");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzo(int i) throws GeneralSecurityException {
        if (i != 32) {
            throw new GeneralSecurityException("AesCmacKey size wrong, must be 32 bytes");
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzoi.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzoi zzoiVar = (zzoi) zzahpVar;
        zzvs.zzc(zzoiVar.zza(), 0);
        zzo(zzoiVar.zzf().zzd());
        zzn(zzoiVar.zze());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesCmacKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzmd(this, zzol.class);
    }
}
