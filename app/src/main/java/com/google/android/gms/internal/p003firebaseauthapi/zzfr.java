package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzfr {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfn
        }, zzfm.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfo
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfp
        }, zzfe.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfq
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zzfk zzfkVar;
                int i = zzfr.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.AesGcmSivKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesGcmSivParameters.parseParameters");
                }
                try {
                    zzpv zzpvVarZzd = zzpv.zzd(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zzpvVarZzd.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zzfj zzfjVar = new zzfj(null);
                    zzfjVar.zza(zzpvVarZzd.zze().zzd());
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzfkVar = zzfk.zza;
                    } else if (iOrdinal == 2) {
                        zzfkVar = zzfk.zzb;
                    } else if (iOrdinal == 3) {
                        zzfkVar = zzfk.zzc;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzfkVar = zzfk.zzb;
                    }
                    zzfjVar.zzb(zzfkVar);
                    zzfm zzfmVarZzc = zzfjVar.zzc();
                    zzfc zzfcVar = new zzfc(null);
                    zzfcVar.zzc(zzfmVarZzc);
                    zzfcVar.zzb(zzvw.zzb(zzpvVarZzd.zze().zzq(), zzcpVar));
                    zzfcVar.zza(((zzll) zzlnVar).zzf());
                    return zzfcVar.zzd();
                } catch (zzags unused) {
                    throw new GeneralSecurityException("Parsing AesGcmSivKey failed");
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
