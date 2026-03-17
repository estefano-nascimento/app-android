package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public abstract class zzkg {
    private final Class zza;

    public abstract zzahp zza(zzahp zzahpVar) throws GeneralSecurityException;

    public abstract zzahp zzb(zzaff zzaffVar) throws zzags;

    public Map zzc() throws GeneralSecurityException {
        return Collections.emptyMap();
    }

    public abstract void zzd(zzahp zzahpVar) throws GeneralSecurityException;

    public final Class zzg() {
        return this.zza;
    }

    public zzkg(Class cls) {
        this.zza = cls;
    }
}
