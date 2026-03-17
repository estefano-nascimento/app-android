package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzgc {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfy
        }, zzfx.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzfz
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzga
        }, zzfs.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzgb
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zzfw zzfwVar;
                int i = zzgc.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key")) {
                    throw new IllegalArgumentException("Wrong type URL in call to ChaCha20Poly1305Parameters.parseParameters");
                }
                try {
                    zzqh zzqhVarZzd = zzqh.zzd(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zzqhVarZzd.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzfwVar = zzfw.zza;
                    } else if (iOrdinal == 2) {
                        zzfwVar = zzfw.zzb;
                    } else if (iOrdinal == 3) {
                        zzfwVar = zzfw.zzc;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzfwVar = zzfw.zzb;
                    }
                    return zzfs.zza(zzfwVar, zzvw.zzb(zzqhVarZzd.zze().zzq(), zzcpVar), ((zzll) zzlnVar).zzf());
                } catch (zzags unused) {
                    throw new GeneralSecurityException("Parsing ChaCha20Poly1305Key failed");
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
