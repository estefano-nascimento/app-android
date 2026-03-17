package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzif implements Runnable {
    final /* synthetic */ zzik zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg = false;
        this.zza.zzd.zza();
    }

    zzif(zzik zzikVar) {
        this.zza = zzikVar;
    }
}
