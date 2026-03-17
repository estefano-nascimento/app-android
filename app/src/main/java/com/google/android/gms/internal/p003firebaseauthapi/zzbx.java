package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes9.dex */
public final class zzbx {
    private final zzsx zza;

    public static zzbx zze() {
        return new zzbx(zzta.zzc());
    }

    public static zzbx zzf(zzbw zzbwVar) {
        return new zzbx((zzsx) zzbwVar.zzc().zzu());
    }

    private final int zzg() {
        int iZza;
        synchronized (this) {
            iZza = zzlw.zza();
            while (zzj(iZza)) {
                iZza = zzlw.zza();
            }
        }
        return iZza;
    }

    private final zzsz zzh(zzsn zzsnVar, zztt zzttVar) throws GeneralSecurityException {
        zzsz zzszVar;
        synchronized (this) {
            int iZzg = zzg();
            if (zzttVar == zztt.UNKNOWN_PREFIX) {
                throw new GeneralSecurityException("unknown output prefix type");
            }
            zzsy zzsyVarZzc = zzsz.zzc();
            zzsyVarZzc.zza(zzsnVar);
            zzsyVarZzc.zzb(iZzg);
            zzsyVarZzc.zzd(3);
            zzsyVarZzc.zzc(zzttVar);
            zzszVar = (zzsz) zzsyVarZzc.zzi();
        }
        return zzszVar;
    }

    private final zzsz zzi(zzss zzssVar) throws GeneralSecurityException {
        zzsz zzszVarZzh;
        synchronized (this) {
            zzszVarZzh = zzh(zzco.zzb(zzssVar), zzssVar.zzd());
        }
        return zzszVarZzh;
    }

    private final boolean zzj(int i) {
        synchronized (this) {
            Iterator it = this.zza.zze().iterator();
            while (it.hasNext()) {
                if (((zzsz) it.next()).zza() == i) {
                    return true;
                }
            }
            return false;
        }
    }

    public final int zza(zzss zzssVar, boolean z) throws GeneralSecurityException {
        int iZza;
        synchronized (this) {
            zzsz zzszVarZzi = zzi(zzssVar);
            this.zza.zzb(zzszVarZzi);
            iZza = zzszVarZzi.zza();
        }
        return iZza;
    }

    public final zzbw zzb() throws GeneralSecurityException {
        zzbw zzbwVarZza;
        synchronized (this) {
            zzbwVarZza = zzbw.zza((zzta) this.zza.zzi());
        }
        return zzbwVarZza;
    }

    public final zzbx zzc(zzbs zzbsVar) throws GeneralSecurityException {
        synchronized (this) {
            zza(zzbsVar.zza(), false);
        }
        return this;
    }

    public final zzbx zzd(int i) throws GeneralSecurityException {
        synchronized (this) {
            for (int i2 = 0; i2 < this.zza.zza(); i2++) {
                zzsz zzszVarZzd = this.zza.zzd(i2);
                if (zzszVarZzd.zza() == i) {
                    if (zzszVarZzd.zzk() != 3) {
                        throw new GeneralSecurityException("cannot set key as primary because it's not enabled: " + i);
                    }
                    this.zza.zzc(i);
                }
            }
            throw new GeneralSecurityException("key not found: " + i);
        }
        return this;
    }

    private zzbx(zzsx zzsxVar) {
        this.zza = zzsxVar;
    }
}
