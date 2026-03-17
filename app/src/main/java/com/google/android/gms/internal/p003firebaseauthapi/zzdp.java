package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;

/* JADX INFO: loaded from: classes9.dex */
final class zzdp {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdl
        }, zzdk.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdm
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdn
        }, zzdb.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzdo
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) throws GeneralSecurityException {
                zzdh zzdhVar;
                zzdi zzdiVar;
                int i = zzdp.zza;
                if (!((zzll) zzlnVar).zzg().equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
                    throw new IllegalArgumentException("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
                }
                try {
                    zzor zzorVarZzd = zzor.zzd(((zzll) zzlnVar).zze(), zzafx.zza());
                    if (zzorVarZzd.zza() != 0) {
                        throw new GeneralSecurityException("Only version 0 keys are accepted");
                    }
                    zzdg zzdgVar = new zzdg(null);
                    zzdgVar.zza(zzorVarZzd.zze().zzg().zzd());
                    zzdgVar.zzc(zzorVarZzd.zzf().zzg().zzd());
                    zzdgVar.zzd(zzorVarZzd.zzf().zzf().zza());
                    int iZzf = zzorVarZzd.zzf().zzf().zzf();
                    zztt zzttVar = zztt.UNKNOWN_PREFIX;
                    int i2 = iZzf - 2;
                    if (i2 == 1) {
                        zzdhVar = zzdh.zza;
                    } else if (i2 == 2) {
                        zzdhVar = zzdh.zzd;
                    } else if (i2 == 3) {
                        zzdhVar = zzdh.zzc;
                    } else if (i2 == 4) {
                        zzdhVar = zzdh.zze;
                    } else {
                        if (i2 != 5) {
                            throw new GeneralSecurityException("Unable to parse HashType: " + zzrl.zza(iZzf));
                        }
                        zzdhVar = zzdh.zzb;
                    }
                    zzdgVar.zzb(zzdhVar);
                    zztt zzttVarZzc = ((zzll) zzlnVar).zzc();
                    int iOrdinal = zzttVarZzc.ordinal();
                    if (iOrdinal == 1) {
                        zzdiVar = zzdi.zza;
                    } else if (iOrdinal == 2) {
                        zzdiVar = zzdi.zzb;
                    } else if (iOrdinal == 3) {
                        zzdiVar = zzdi.zzc;
                    } else {
                        if (iOrdinal != 4) {
                            throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
                        }
                        zzdiVar = zzdi.zzb;
                    }
                    zzdgVar.zze(zzdiVar);
                    zzdk zzdkVarZzf = zzdgVar.zzf();
                    zzcz zzczVar = new zzcz(null);
                    zzczVar.zzd(zzdkVarZzf);
                    zzczVar.zza(zzvw.zzb(zzorVarZzd.zze().zzg().zzq(), zzcpVar));
                    zzczVar.zzb(zzvw.zzb(zzorVarZzd.zzf().zzg().zzq(), zzcpVar));
                    zzczVar.zzc(((zzll) zzlnVar).zzf());
                    return zzczVar.zze();
                } catch (zzags unused) {
                    throw new GeneralSecurityException("Parsing AesCtrHmacAeadKey failed");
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
