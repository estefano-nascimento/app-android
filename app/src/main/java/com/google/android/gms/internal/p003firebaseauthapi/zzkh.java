package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzkh {
    private final Class zza;
    private final Map zzb;
    private final Class zzc;

    @SafeVarargs
    protected zzkh(Class cls, zzle... zzleVarArr) {
        this.zza = cls;
        HashMap map = new HashMap();
        for (int i = 0; i <= 0; i++) {
            zzle zzleVar = zzleVarArr[i];
            if (map.containsKey(zzleVar.zzb())) {
                throw new IllegalArgumentException("KeyTypeManager constructed with duplicate factories for primitive ".concat(String.valueOf(zzleVar.zzb().getCanonicalName())));
            }
            map.put(zzleVar.zzb(), zzleVar);
        }
        this.zzc = zzleVarArr[0].zzb();
        this.zzb = Collections.unmodifiableMap(map);
    }

    public zzkg zza() {
        throw new UnsupportedOperationException("Creating keys is not supported.");
    }

    public abstract zzsm zzb();

    public abstract zzahp zzc(zzaff zzaffVar) throws zzags;

    public abstract String zzd();

    public abstract void zze(zzahp zzahpVar) throws GeneralSecurityException;

    public int zzf() {
        return 1;
    }

    public final Object zzl(zzahp zzahpVar, Class cls) throws GeneralSecurityException {
        zzle zzleVar = (zzle) this.zzb.get(cls);
        if (zzleVar != null) {
            return zzleVar.zza(zzahpVar);
        }
        throw new IllegalArgumentException("Requested primitive class " + cls.getCanonicalName() + " not supported.");
    }

    public final Set zzm() {
        return this.zzb.keySet();
    }

    public final Class zzk() {
        return this.zza;
    }

    public final Class zzj() {
        return this.zzc;
    }
}
