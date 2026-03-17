package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzip {
    public static final zzss zza;
    public static final zzss zzb;
    public static final zzss zzc;
    private static final byte[] zzd;

    static {
        byte[] bArr = new byte[0];
        zzd = bArr;
        zza = zza(4, 5, 3, zzct.zza, zztt.TINK, bArr);
        zzb = zza(4, 5, 4, zzct.zza, zztt.RAW, bArr);
        zzc = zza(4, 5, 3, zzct.zze, zztt.TINK, bArr);
    }

    public static zzss zza(int i, int i2, int i3, zzss zzssVar, zztt zzttVar, byte[] bArr) {
        zzqr zzqrVarZza = zzqs.zza();
        zzrd zzrdVarZza = zzre.zza();
        zzrdVarZza.zzb(4);
        zzrdVarZza.zzc(5);
        zzrdVarZza.zza(zzaff.zzn(bArr, 0, 0));
        zzre zzreVar = (zzre) zzrdVarZza.zzi();
        zzqo zzqoVarZza = zzqp.zza();
        zzqoVarZza.zza(zzssVar);
        zzqp zzqpVar = (zzqp) zzqoVarZza.zzi();
        zzqu zzquVarZzb = zzqv.zzb();
        zzquVarZzb.zzb(zzreVar);
        zzquVarZzb.zza(zzqpVar);
        zzquVarZzb.zzc(i3);
        zzqrVarZza.zza((zzqv) zzquVarZzb.zzi());
        zzqs zzqsVar = (zzqs) zzqrVarZza.zzi();
        zzsr zzsrVarZza = zzss.zza();
        new zzih();
        zzsrVarZza.zzb("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        zzsrVarZza.zza(zzttVar);
        zzsrVarZza.zzc(zzqsVar.zzo());
        return (zzss) zzsrVarZza.zzi();
    }
}
