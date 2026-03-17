package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzna extends zzkh {
    private static final zzld zza = zzld.zzb(new zzlb() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmx
        @Override // com.google.android.gms.internal.p003firebaseauthapi.zzlb
        public final Object zza(zzbj zzbjVar) {
            return new zznu((zzmw) zzbjVar);
        }
    }, zzmw.class, zzmp.class);

    public zzna() {
        super(zzro.class, new zzmy(zzcb.class));
    }

    public static void zzh(boolean z) throws GeneralSecurityException {
        zzco.zzi(new zzna(), true);
        int i = zznl.zza;
        zznl.zza(zzkr.zzb());
        zzkq.zza().zze(zza);
    }

    public static final void zzi(zzro zzroVar) throws GeneralSecurityException {
        zzvs.zzc(zzroVar.zza(), 0);
        if (zzroVar.zzg().zzd() < 16) {
            throw new GeneralSecurityException("key too short");
        }
        zzo(zzroVar.zzf());
    }

    static /* synthetic */ zzkf zzn(int i, int i2, int i3, int i4) {
        zzrq zzrqVarZzb = zzrr.zzb();
        zzrt zzrtVarZzb = zzru.zzb();
        zzrtVarZzb.zzb(i3);
        zzrtVarZzb.zza(i2);
        zzrqVarZzb.zzb((zzru) zzrtVarZzb.zzi());
        zzrqVarZzb.zza(i);
        return new zzkf((zzrr) zzrqVarZzb.zzi(), i4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void zzo(zzru zzruVar) throws GeneralSecurityException {
        if (zzruVar.zza() < 10) {
            throw new GeneralSecurityException("tag size too small");
        }
        int iZzf = zzruVar.zzf() - 2;
        if (iZzf == 1) {
            if (zzruVar.zza() > 20) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iZzf == 2) {
            if (zzruVar.zza() > 48) {
                throw new GeneralSecurityException("tag size too big");
            }
            return;
        }
        if (iZzf == 3) {
            if (zzruVar.zza() > 32) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else if (iZzf == 4) {
            if (zzruVar.zza() > 64) {
                throw new GeneralSecurityException("tag size too big");
            }
        } else {
            if (iZzf != 5) {
                throw new GeneralSecurityException("unknown hash type");
            }
            if (zzruVar.zza() > 28) {
                throw new GeneralSecurityException("tag size too big");
            }
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzro.zze(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzi((zzro) zzahpVar);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final int zzf() {
        return 2;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.HmacKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzmz(this, zzrr.class);
    }
}
