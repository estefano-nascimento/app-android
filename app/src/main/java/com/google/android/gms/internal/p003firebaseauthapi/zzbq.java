package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes9.dex */
final class zzbq {
    private static final Logger zza = Logger.getLogger(zzbq.class.getName());
    private final ConcurrentMap zzb;

    zzbq() {
        this.zzb = new ConcurrentHashMap();
    }

    private final zzbp zzf(String str) throws GeneralSecurityException {
        zzbp zzbpVar;
        synchronized (this) {
            if (!this.zzb.containsKey(str)) {
                throw new GeneralSecurityException("No key manager found for key type ".concat(String.valueOf(str)));
            }
            zzbpVar = (zzbp) this.zzb.get(str);
        }
        return zzbpVar;
    }

    private final void zzg(zzbp zzbpVar, boolean z) throws GeneralSecurityException {
        synchronized (this) {
            String strZze = zzbpVar.zzb().zze();
            zzbp zzbpVar2 = (zzbp) this.zzb.get(strZze);
            if (zzbpVar2 != null && !zzbpVar2.zzc().equals(zzbpVar.zzc())) {
                zza.logp(Level.WARNING, "com.google.crypto.tink.KeyManagerRegistry", "registerKeyManagerContainer", "Attempted overwrite of a registered key manager for key type ".concat(strZze));
                throw new GeneralSecurityException(String.format("typeUrl (%s) is already registered with %s, cannot be re-registered with %s", strZze, zzbpVar2.zzc().getName(), zzbpVar.zzc().getName()));
            }
            if (z) {
                this.zzb.put(strZze, zzbpVar);
            } else {
                this.zzb.putIfAbsent(strZze, zzbpVar);
            }
        }
    }

    final zzbk zza(String str, Class cls) throws GeneralSecurityException {
        zzbp zzbpVarZzf = zzf(str);
        if (zzbpVarZzf.zze().contains(cls)) {
            return zzbpVarZzf.zza(cls);
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(zzbpVarZzf.zzc());
        Set<Class> setZze = zzbpVarZzf.zze();
        StringBuilder sb = new StringBuilder();
        boolean z = true;
        for (Class cls2 : setZze) {
            if (!z) {
                sb.append(", ");
            }
            sb.append(cls2.getCanonicalName());
            z = false;
        }
        throw new GeneralSecurityException("Primitive type " + name + " not supported by key manager of type " + strValueOf + ", supported primitives: " + sb.toString());
    }

    final zzbk zzb(String str) throws GeneralSecurityException {
        return zzf(str).zzb();
    }

    final void zzc(zzlk zzlkVar, zzkh zzkhVar) throws GeneralSecurityException {
        Class clsZzd;
        synchronized (this) {
            if (!zzhh.zza(1)) {
                throw new GeneralSecurityException("failed to register key manager " + String.valueOf(zzlkVar.getClass()) + " as it is not FIPS compatible.");
            }
            if (!zzhh.zza(zzkhVar.zzf())) {
                throw new GeneralSecurityException("failed to register key manager " + String.valueOf(zzkhVar.getClass()) + " as it is not FIPS compatible.");
            }
            String strZzd = zzlkVar.zzd();
            String strZzd2 = zzkhVar.zzd();
            if (this.zzb.containsKey(strZzd) && ((zzbp) this.zzb.get(strZzd)).zzd() != null && (clsZzd = ((zzbp) this.zzb.get(strZzd)).zzd()) != null && !clsZzd.getName().equals(zzkhVar.getClass().getName())) {
                zza.logp(Level.WARNING, "com.google.crypto.tink.KeyManagerRegistry", "registerAsymmetricKeyManagers", "Attempted overwrite of a registered key manager for key type " + strZzd + " with inconsistent public key type " + strZzd2);
                throw new GeneralSecurityException(String.format("public key manager corresponding to %s is already registered with %s, cannot be re-registered with %s", zzlkVar.getClass().getName(), clsZzd.getName(), zzkhVar.getClass().getName()));
            }
            zzg(new zzbo(zzlkVar, zzkhVar), true);
            zzg(new zzbn(zzkhVar), false);
        }
    }

    final void zzd(zzkh zzkhVar) throws GeneralSecurityException {
        synchronized (this) {
            if (!zzhh.zza(zzkhVar.zzf())) {
                throw new GeneralSecurityException("failed to register key manager " + String.valueOf(zzkhVar.getClass()) + " as it is not FIPS compatible.");
            }
            zzg(new zzbn(zzkhVar), false);
        }
    }

    final boolean zze(String str) {
        return this.zzb.containsKey(str);
    }

    zzbq(zzbq zzbqVar) {
        this.zzb = new ConcurrentHashMap(zzbqVar.zzb);
    }
}
