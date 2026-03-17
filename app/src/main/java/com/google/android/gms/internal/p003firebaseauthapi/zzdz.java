package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdz extends zzkh {
    zzdz() {
        super(zzpg.class, new zzdx(zzbb.class));
    }

    static /* synthetic */ zzkf zzg(int i, int i2, int i3) {
        zzpi zzpiVarZzb = zzpj.zzb();
        zzpiVarZzb.zza(i);
        zzpl zzplVarZzb = zzpm.zzb();
        zzplVarZzb.zza(16);
        zzpiVarZzb.zzb((zzpm) zzplVarZzb.zzi());
        return new zzkf((zzpj) zzpiVarZzb.zzi(), i3);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.SYMMETRIC;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzpg.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzpg zzpgVar = (zzpg) zzahpVar;
        zzvs.zzc(zzpgVar.zza(), 0);
        zzvs.zzb(zzpgVar.zzf().zzd());
        if (zzpgVar.zze().zza() != 12 && zzpgVar.zze().zza() != 16) {
            throw new GeneralSecurityException("invalid IV size; acceptable values have 12 or 16 bytes");
        }
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.AesEaxKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzdy(this, zzpj.class);
    }
}
