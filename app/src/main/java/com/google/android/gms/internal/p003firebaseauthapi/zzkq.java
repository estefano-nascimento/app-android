package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkq {
    private static final zzkq zza = new zzkq();
    private final AtomicReference zzb = new AtomicReference(new zzlj(new zzlf(), null));

    zzkq() {
    }

    public final Class zzb(Class cls) throws GeneralSecurityException {
        return ((zzlj) this.zzb.get()).zza(cls);
    }

    public final Object zzc(zzbj zzbjVar, Class cls) throws GeneralSecurityException {
        return ((zzlj) this.zzb.get()).zzb(zzbjVar, cls);
    }

    public final Object zzd(zzcj zzcjVar, Class cls) throws GeneralSecurityException {
        return ((zzlj) this.zzb.get()).zzc(zzcjVar, cls);
    }

    public final void zze(zzld zzldVar) throws GeneralSecurityException {
        synchronized (this) {
            zzlf zzlfVar = new zzlf((zzlj) this.zzb.get());
            zzlfVar.zza(zzldVar);
            this.zzb.set(new zzlj(zzlfVar, null));
        }
    }

    public final void zzf(zzck zzckVar) throws GeneralSecurityException {
        synchronized (this) {
            zzlf zzlfVar = new zzlf((zzlj) this.zzb.get());
            zzlfVar.zzb(zzckVar);
            this.zzb.set(new zzlj(zzlfVar, null));
        }
    }

    public static zzkq zza() {
        return zza;
    }
}
