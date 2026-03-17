package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.NoSuchPaddingException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfh extends zzkh {
    zzfh() {
        super(zzpv.class, new zzff(zzbb.class));
    }

    public static void zzg(boolean z) throws GeneralSecurityException {
        if (zzi()) {
            zzco.zzi(new zzfh(), true);
            int i = zzfr.zza;
            zzfr.zza(zzkr.zzb());
        }
    }

    static /* synthetic */ zzkf zzh(int i, int i2) {
        zzpx zzpxVarZzb = zzpy.zzb();
        zzpxVarZzb.zza(i);
        return new zzkf((zzpy) zzpxVarZzb.zzi(), i2);
    }

    private static boolean zzi() {
        try {
            Cipher.getInstance("AES/GCM-SIV/NoPadding");
            return true;
        } catch (NoSuchAlgorithmException | NoSuchPaddingException unused) {
            return false;
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzpv.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzpv zzpvVar = (zzpv) zzahpVar;
        zzvs.zzc(zzpvVar.zza(), 0);
        zzvs.zzb(zzpvVar.zze().zzd());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesGcmSivKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzfg(this, zzpy.class);
    }
}
