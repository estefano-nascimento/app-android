package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzgu {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgq
        }, zzgp.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgr
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgs
        }, zzgk.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgt
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zzgo zzgoVar;
                int i = zzgu.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to XChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    zztz zztzVarZzd = zztz.zzd(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zztzVarZzd.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzgoVar = zzgo.zza;
                    } else if (iOrdinal == 2) {
                        zzgoVar = zzgo.zzb;
                    } else if (iOrdinal == 3) {
                        zzgoVar = zzgo.zzc;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzgoVar = zzgo.zzb;
                    }
                    return zzgk.zza(zzgoVar, zzvw.zzb(zztzVarZzd.zze().zzq(), zzcpVar), ((zzll) zzlnVar).zzf());
                } catch (zzags unused) {
                    throw new GeneralSecurityException("Parsing XChaCha20Poly1305Key failed");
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
