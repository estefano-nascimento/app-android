package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes9.dex */
public final class zzco {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = Logger.getLogger(zzco.class.getName());
    private static final AtomicReference zzc = new AtomicReference(new zzbq());
    private static final ConcurrentMap zzd = new ConcurrentHashMap();
    private static final ConcurrentMap zze = new ConcurrentHashMap();
    private static final ConcurrentMap zzf = new ConcurrentHashMap();
    private static final ConcurrentMap zzg = new ConcurrentHashMap();

    public static zzbk zza(String str) throws GeneralSecurityException {
        return ((zzbq) zzc.get()).zzb(str);
    }

    public static zzsn zzb(zzss zzssVar) throws GeneralSecurityException {
        zzsn zzsnVarZza;
        synchronized (zzco.class) {
            zzbk zzbkVarZza = zza(zzssVar.zzf());
            if (!((Boolean) zze.get(zzssVar.zzf())).booleanValue()) {
                throw new GeneralSecurityException("newKey-operation not permitted for key type ".concat(String.valueOf(zzssVar.zzf())));
            }
            zzsnVarZza = zzbkVarZza.zza(zzssVar.zze());
        }
        return zzsnVarZza;
    }

    public static zzahp zzc(zzss zzssVar) throws GeneralSecurityException {
        zzahp zzahpVarZzb;
        synchronized (zzco.class) {
            zzbk zzbkVarZza = zza(zzssVar.zzf());
            if (!((Boolean) zze.get(zzssVar.zzf())).booleanValue()) {
                throw new GeneralSecurityException("newKey-operation not permitted for key type ".concat(String.valueOf(zzssVar.zzf())));
            }
            zzahpVarZzb = zzbkVarZza.zzb(zzssVar.zze());
        }
        return zzahpVarZzb;
    }

    @Nullable
    public static Class zzd(Class cls) {
        try {
            return zzkq.zza().zzb(cls);
        } catch (GeneralSecurityException unused) {
            return null;
        }
    }

    public static Object zze(String str, zzaff zzaffVar, Class cls) throws GeneralSecurityException {
        return ((zzbq) zzc.get()).zza(str, cls).zzc(zzaffVar);
    }

    public static Object zzf(String str, zzahp zzahpVar, Class cls) throws GeneralSecurityException {
        return ((zzbq) zzc.get()).zza(str, cls).zzd(zzahpVar);
    }

    static Map zzg() {
        Map mapUnmodifiableMap;
        synchronized (zzco.class) {
            mapUnmodifiableMap = Collections.unmodifiableMap(zzg);
        }
        return mapUnmodifiableMap;
    }

    public static void zzh(zzlk zzlkVar, zzkh zzkhVar, boolean z) throws GeneralSecurityException {
        synchronized (zzco.class) {
            AtomicReference atomicReference = zzc;
            zzbq zzbqVar = new zzbq((zzbq) atomicReference.get());
            zzbqVar.zzc(zzlkVar, zzkhVar);
            Map mapZzc = zzlkVar.zza().zzc();
            String strZzd = zzlkVar.zzd();
            zzk(strZzd, mapZzc, true);
            String strZzd2 = zzkhVar.zzd();
            zzk(strZzd2, Collections.emptyMap(), false);
            if (!((zzbq) atomicReference.get()).zze(strZzd)) {
                zzd.put(strZzd, new zzcn(zzlkVar));
                zzl(zzlkVar.zzd(), zzlkVar.zza().zzc());
            }
            ConcurrentMap concurrentMap = zze;
            concurrentMap.put(strZzd, true);
            concurrentMap.put(strZzd2, false);
            atomicReference.set(zzbqVar);
        }
    }

    public static void zzi(zzkh zzkhVar, boolean z) throws GeneralSecurityException {
        synchronized (zzco.class) {
            AtomicReference atomicReference = zzc;
            zzbq zzbqVar = new zzbq((zzbq) atomicReference.get());
            zzbqVar.zzd(zzkhVar);
            Map mapZzc = zzkhVar.zza().zzc();
            String strZzd = zzkhVar.zzd();
            zzk(strZzd, mapZzc, true);
            if (!((zzbq) atomicReference.get()).zze(strZzd)) {
                zzd.put(strZzd, new zzcn(zzkhVar));
                zzl(strZzd, zzkhVar.zza().zzc());
            }
            zze.put(strZzd, true);
            atomicReference.set(zzbqVar);
        }
    }

    public static void zzj(zzck zzckVar) throws GeneralSecurityException {
        synchronized (zzco.class) {
            zzkq.zza().zzf(zzckVar);
        }
    }

    private static void zzk(String str, Map map, boolean z) throws GeneralSecurityException {
        synchronized (zzco.class) {
            if (z) {
                ConcurrentMap concurrentMap = zze;
                if (concurrentMap.containsKey(str) && !((Boolean) concurrentMap.get(str)).booleanValue()) {
                    throw new GeneralSecurityException("New keys are already disallowed for key type ".concat(str));
                }
                if (((zzbq) zzc.get()).zze(str)) {
                    for (Map.Entry entry : map.entrySet()) {
                        if (!zzg.containsKey(entry.getKey())) {
                            throw new GeneralSecurityException("Attempted to register a new key template " + ((String) entry.getKey()) + " from an existing key manager of type " + str);
                        }
                    }
                } else {
                    for (Map.Entry entry2 : map.entrySet()) {
                        if (zzg.containsKey(entry2.getKey())) {
                            throw new GeneralSecurityException("Attempted overwrite of a registered key template ".concat(String.valueOf((String) entry2.getKey())));
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [com.google.android.gms.internal.firebase-auth-api.zzahp, java.lang.Object] */
    private static void zzl(String str, Map map) {
        for (Map.Entry entry : map.entrySet()) {
            zzg.put((String) entry.getKey(), zzbs.zze(str, ((zzkf) entry.getValue()).zza.zzq(), ((zzkf) entry.getValue()).zzb));
        }
    }

    private zzco() {
    }
}
