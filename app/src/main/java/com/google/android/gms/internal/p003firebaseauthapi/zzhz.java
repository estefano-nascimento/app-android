package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
final class zzhz {
    public static final /* synthetic */ int zza = 0;
    private static final zzvv zzb;
    private static final zzkz zzc;
    private static final zzkv zzd;
    private static final zzke zze;
    private static final zzka zzf;
    private static final Map zzg;
    private static final Map zzh;

    static {
        zzvv zzvvVarZzb = zzlw.zzb("type.googleapis.com/google.crypto.tink.AesSivKey");
        zzb = zzvvVarZzb;
        zzc = zzkz.zza(new zzkx() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhv
        }, zzhu.class, zzlm.class);
        zzd = zzkv.zza(new zzkt() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhw
        }, zzvvVarZzb, zzlm.class);
        zze = zzke.zza(new zzkc() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhx
        }, zzhm.class, zzll.class);
        zzf = zzka.zzb(new zzjy() { // from class: com.google.android.gms.internal.firebase-auth-api.zzhy
            @Override // com.google.android.gms.internal.p003firebaseauthapi.zzjy
            public final zzbj zza(zzln zzlnVar, zzcp zzcpVar) {
                return zzhz.zza((zzll) zzlnVar, zzcpVar);
            }
        }, zzvvVarZzb, zzll.class);
        HashMap map = new HashMap();
        map.put(zzhs.zzc, zztt.RAW);
        map.put(zzhs.zza, zztt.TINK);
        map.put(zzhs.zzb, zztt.CRUNCHY);
        zzg = Collections.unmodifiableMap(map);
        EnumMap enumMap = new EnumMap(zztt.class);
        enumMap.put(zztt.RAW, zzhs.zzc);
        enumMap.put(zztt.TINK, zzhs.zza);
        enumMap.put(zztt.CRUNCHY, zzhs.zzb);
        enumMap.put(zztt.LEGACY, zzhs.zzb);
        zzh = Collections.unmodifiableMap(enumMap);
    }

    public static /* synthetic */ zzhm zza(zzll zzllVar, zzcp zzcpVar) throws GeneralSecurityException {
        if (!zzllVar.zzg().equals("type.googleapis.com/google.crypto.tink.AesSivKey")) {
            throw new IllegalArgumentException("Wrong type URL in call to AesSivParameters.parseParameters");
        }
        try {
            zzqb zzqbVarZzd = zzqb.zzd(zzllVar.zze(), zzafx.zza());
            if (zzqbVarZzd.zza() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            zzhr zzhrVar = new zzhr(null);
            zzhrVar.zza(zzqbVarZzd.zze().zzd());
            zztt zzttVarZzc = zzllVar.zzc();
            Map map = zzh;
            if (!map.containsKey(zzttVarZzc)) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: " + zzttVarZzc.zza());
            }
            zzhrVar.zzb((zzhs) map.get(zzttVarZzc));
            zzhu zzhuVarZzc = zzhrVar.zzc();
            zzhk zzhkVar = new zzhk(null);
            zzhkVar.zzc(zzhuVarZzc);
            zzhkVar.zzb(zzvw.zzb(zzqbVarZzd.zze().zzq(), zzcpVar));
            zzhkVar.zza(zzllVar.zzf());
            return zzhkVar.zzd();
        } catch (zzags unused) {
            throw new GeneralSecurityException("Parsing AesSivKey failed");
        }
    }

    public static void zzb(zzkr zzkrVar) throws GeneralSecurityException {
        zzkrVar.zzf(zzc);
        zzkrVar.zze(zzd);
        zzkrVar.zzd(zze);
        zzkrVar.zzc(zzf);
    }
}
