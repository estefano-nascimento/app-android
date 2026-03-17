package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zznl {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.HmacKey");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zznh
        }, zzng.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzni
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zznj
        }, zzmw.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zznk
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zznd zzndVar;
                zzne zzneVar;
                int i = zznl.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.HmacKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to HmacProtoSerialization.parseKey");
                }
                try {
                    zzro zzroVarZze = zzro.zze(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zzroVarZze.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zznc zzncVar = new zznc(null);
                    zzncVar.zzb(zzroVarZze.zzg().zzd());
                    zzncVar.zzc(zzroVarZze.zzf().zza());
                    int iZzf = zzroVarZze.zzf().zzf();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int i2 = iZzf - 2;
                    if (i2 == 1) {
                        zzndVar = zznd.zza;
                    } else if (i2 == 2) {
                        zzndVar = zznd.zzd;
                    } else if (i2 == 3) {
                        zzndVar = zznd.zzc;
                    } else if (i2 == 4) {
                        zzndVar = zznd.zze;
                    } else {
                        if (i2 != 5) {
                            throw new GeneralSecurityException("Unable to parse HashType: " + zzrl.zza(iZzf));
                        }
                        zzndVar = zznd.zzb;
                    }
                    zzncVar.zza(zzndVar);
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzneVar = zzne.zza;
                    } else if (iOrdinal == 2) {
                        zzneVar = zzne.zzc;
                    } else if (iOrdinal == 3) {
                        zzneVar = zzne.zzd;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzneVar = zzne.zzb;
                    }
                    zzncVar.zzd(zzneVar);
                    zzng zzngVarZze = zzncVar.zze();
                    zzmu zzmuVar = new zzmu(null);
                    zzmuVar.zzc(zzngVarZze);
                    zzmuVar.zzb(zzvw.zzb(zzroVarZze.zzg().zzq(), zzcpVar));
                    zzmuVar.zza(((zzll) zzlnVar).zzf());
                    return zzmuVar.zzd();
                } catch (zzags | IllegalArgumentException unused) {
                    throw new GeneralSecurityException("Parsing HmacKey failed");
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
