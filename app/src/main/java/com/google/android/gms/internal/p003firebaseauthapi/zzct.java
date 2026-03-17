package com.google.android.gms.internal.p003firebaseauthapi;

/* JADX INFO: loaded from: classes9.dex */
public final class zzct {
    public static final zzss zza = zzb(16);
    public static final zzss zzb = zzb(32);
    public static final zzss zzc = zza(16, 16);
    public static final zzss zzd = zza(32, 16);
    public static final zzss zze = zzc(16, 16, 32, 16, 5);
    public static final zzss zzf = zzc(32, 16, 32, 32, 5);
    public static final zzss zzg;
    public static final zzss zzh;

    static {
        zzsr zzsrVarZza = zzss.zza();
        new zzfv();
        zzsrVarZza.zzb("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        zzsrVarZza.zza(zztt.TINK);
        zzg = (zzss) zzsrVarZza.zzi();
        zzsr zzsrVarZza2 = zzss.zza();
        new zzgn();
        zzsrVarZza2.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zzsrVarZza2.zza(zztt.TINK);
        zzh = (zzss) zzsrVarZza2.zzi();
    }

    public static zzss zza(int i, int i2) {
        zzpi zzpiVarZzb = zzpj.zzb();
        zzpiVarZzb.zza(i);
        zzpl zzplVarZzb = zzpm.zzb();
        zzplVarZzb.zza(16);
        zzpiVarZzb.zzb((zzpm) zzplVarZzb.zzi());
        zzpj zzpjVar = (zzpj) zzpiVarZzb.zzi();
        zzsr zzsrVarZza = zzss.zza();
        zzsrVarZza.zzc(zzpjVar.zzo());
        new zzdz();
        zzsrVarZza.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzsrVarZza.zza(zztt.TINK);
        return (zzss) zzsrVarZza.zzi();
    }

    public static zzss zzb(int i) {
        zzpr zzprVarZzb = zzps.zzb();
        zzprVarZzb.zza(i);
        zzps zzpsVar = (zzps) zzprVarZzb.zzi();
        zzsr zzsrVarZza = zzss.zza();
        zzsrVarZza.zzc(zzpsVar.zzo());
        new zzeq();
        zzsrVarZza.zzb("type.googleapis.com/google.crypto.tink.AesGcmKey");
        zzsrVarZza.zza(zztt.TINK);
        return (zzss) zzsrVarZza.zzi();
    }

    public static zzss zzc(int i, int i2, int i3, int i4, int i5) {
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
        zzou zzouVar = (zzou) zzotVarZza.zzi();
        zzsr zzsrVarZza = zzss.zza();
        zzsrVarZza.zzc(zzouVar.zzo());
        new zzde();
        zzsrVarZza.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzsrVarZza.zza(zztt.TINK);
        return (zzss) zzsrVarZza.zzi();
    }
}
