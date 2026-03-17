package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes9.dex */
public final class zzkr {
    private static final zzkr zza = new zzkr();
    private final AtomicReference zzb = new AtomicReference(new zzlu(new zzlo(), null));

    public final zzbj zza(zzll zzllVar, zzcp zzcpVar) throws GeneralSecurityException {
        if (((zzlu) this.zzb.get()).zzf(zzllVar)) {
            return ((zzlu) this.zzb.get()).zza(zzllVar, zzcpVar);
        }
        try {
            return new zzkj(zzllVar, zzcpVar);
        } catch (GeneralSecurityException e) {
            throw new zzlv("Creating a LegacyProtoKey failed", e);
        }
    }

    public final void zzc(zzka zzkaVar) throws GeneralSecurityException {
        synchronized (this) {
            zzlo zzloVar = new zzlo((zzlu) this.zzb.get());
            zzloVar.zza(zzkaVar);
            this.zzb.set(new zzlu(zzloVar, null));
        }
    }

    public final void zzd(zzke zzkeVar) throws GeneralSecurityException {
        synchronized (this) {
            zzlo zzloVar = new zzlo((zzlu) this.zzb.get());
            zzloVar.zzb(zzkeVar);
            this.zzb.set(new zzlu(zzloVar, null));
        }
    }

    public final void zze(zzkv zzkvVar) throws GeneralSecurityException {
        synchronized (this) {
            zzlo zzloVar = new zzlo((zzlu) this.zzb.get());
            zzloVar.zzc(zzkvVar);
            this.zzb.set(new zzlu(zzloVar, null));
        }
    }

    public final void zzf(zzkz zzkzVar) throws GeneralSecurityException {
        synchronized (this) {
            zzlo zzloVar = new zzlo((zzlu) this.zzb.get());
            zzloVar.zzd(zzkzVar);
            this.zzb.set(new zzlu(zzloVar, null));
        }
    }

    public static zzkr zzb() {
        return zza;
    }
}
