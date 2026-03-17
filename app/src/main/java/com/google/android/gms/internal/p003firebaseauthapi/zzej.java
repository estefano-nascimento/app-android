package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzej {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzef
        }, zzee.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzeg
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzeh
        }, zzdw.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzei
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zzec zzecVar;
                int i = zzej.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.AesEaxKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesEaxParameters.parseParameters");
                }
                try {
                    zzpg zzpgVarZzd = zzpg.zzd(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zzpgVarZzd.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zzeb zzebVar = new zzeb(null);
                    zzebVar.zzb(zzpgVarZzd.zzf().zzd());
                    zzebVar.zza(zzpgVarZzd.zze().zza());
                    zzebVar.zzc(16);
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzecVar = zzec.zza;
                    } else if (iOrdinal == 2) {
                        zzecVar = zzec.zzb;
                    } else if (iOrdinal == 3) {
                        zzecVar = zzec.zzc;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzecVar = zzec.zzb;
                    }
                    zzebVar.zzd(zzecVar);
                    zzee zzeeVarZze = zzebVar.zze();
                    zzdu zzduVar = new zzdu(null);
                    zzduVar.zzc(zzeeVarZze);
                    zzduVar.zzb(zzvw.zzb(zzpgVarZzd.zzf().zzq(), zzcpVar));
                    zzduVar.zza(((zzll) zzlnVar).zzf());
                    return zzduVar.zzd();
                } catch (zzags unused) {
                    throw new GeneralSecurityException("Parsing AesEaxcKey failed");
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
