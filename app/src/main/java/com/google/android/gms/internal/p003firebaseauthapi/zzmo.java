package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzmo {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.AesCmacKey");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmk
        }, zzmj.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzml
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmm
        }, zzma.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzmn
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zzmh zzmhVar;
                int i = zzmo.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.AesCmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCmacParameters.parseParameters");
                }
                try {
                    zzoi zzoiVarZzd = zzoi.zzd(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zzoiVarZzd.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zzmg zzmgVar = new zzmg(null);
                    zzmgVar.zza(zzoiVarZzd.zzf().zzd());
                    zzmgVar.zzb(zzoiVarZzd.zze().zza());
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzmhVar = zzmh.zza;
                    } else if (iOrdinal == 2) {
                        zzmhVar = zzmh.zzc;
                    } else if (iOrdinal == 3) {
                        zzmhVar = zzmh.zzd;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzmhVar = zzmh.zzb;
                    }
                    zzmgVar.zzc(zzmhVar);
                    zzmj zzmjVarZzd = zzmgVar.zzd();
                    zzly zzlyVar = new zzly(null);
                    zzlyVar.zzc(zzmjVarZzd);
                    zzlyVar.zza(zzvw.zzb(zzoiVarZzd.zzf().zzq(), zzcpVar));
                    zzlyVar.zzb(((zzll) zzlnVar).zzf());
                    return zzlyVar.zzd();
                } catch (zzags | IllegalArgumentException unused) {
                    throw new GeneralSecurityException("Parsing AesCmacKey failed");
                }
            }
        }, zzvvVarZzb, zzll.class);
    }

    public static void zza(zzkr zzkrVar) throws GeneralSecurityException {
        zzkrVar.zzf(zzc);
        zzkrVar.zze(zzd);
        zzkrVar.zzd(zze);
        zzkrVar.zzc(zzf);
    }
}
