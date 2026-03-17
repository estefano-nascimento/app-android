package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
public final class zzih extends zzlk {
    private static final byte[] zza = new byte[0];

    zzih() {
        super(zzqy.class, zzrb.class, new zzif(zzbh.class));
    }

    static /* synthetic */ zzkf zzi(int i, int i2, int i3, zzbs zzbsVar, byte[] bArr, int i4) {
        zzqr zzqrVarZza = zzqs.zza();
        zzrd zzrdVarZza = zzre.zza();
        zzrdVarZza.zzb(4);
        zzrdVarZza.zzc(5);
        zzrdVarZza.zza(zzaff.zzn(bArr, 0, 0));
        zzre zzreVar = (zzre) zzrdVarZza.zzi();
        zzsr zzsrVarZza = zzss.zza();
        zzsrVarZza.zzb(zzbsVar.zzb());
        byte[] bArrZzc = zzbsVar.zzc();
        zzsrVarZza.zzc(zzaff.zzn(bArrZzc, 0, bArrZzc.length));
        int iZzd = zzbsVar.zzd() - 1;
        zzsrVarZza.zza(iZzd != 0 ? iZzd != 1 ? iZzd != 2 ? zztt.CRUNCHY : zztt.RAW : zztt.LEGACY : zztt.TINK);
        zzss zzssVar = (zzss) zzsrVarZza.zzi();
        zzqo zzqoVarZza = zzqp.zza();
        zzqoVarZza.zza(zzssVar);
        zzqp zzqpVar = (zzqp) zzqoVarZza.zzi();
        zzqu zzquVarZzb = zzqv.zzb();
        zzquVarZzb.zzb(zzreVar);
        zzquVarZzb.zza(zzqpVar);
        zzquVarZzb.zzc(i3);
        zzqrVarZza.zza((zzqv) zzquVarZzb.zzi());
        return new zzkf((zzqs) zzqrVarZza.zzi(), i4);
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzsm zzb() {
        return zzsm.ASYMMETRIC_PRIVATE;
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ zzahp zzc(zzaff zzaffVar) throws zzags {
        return zzqy.zzd(zzaffVar, zzafx.zza());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final /* synthetic */ void zze(zzahp zzahpVar) throws GeneralSecurityException {
        zzqy zzqyVar = (zzqy) zzahpVar;
        if (zzqyVar.zzf().zzp()) {
            throw new GeneralSecurityException("invalid ECIES private key");
        }
        zzvs.zzc(zzqyVar.zza(), 0);
        zziq.zza(zzqyVar.zze().zzb());
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzlk
    public final /* synthetic */ zzahp zzg(zzahp zzahpVar) throws GeneralSecurityException {
        return ((zzqy) zzahpVar).zze();
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final String zzd() {
        return "type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey";
    }

    @Override // com.google.android.gms.internal.p003firebaseauthapi.zzkh
    public final zzkg zza() {
        return new zzig(this, zzqs.class);
    }
}
