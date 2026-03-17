package com.google.android.gms.tasks;

/* JADX INFO: loaded from: classes5.dex */
final class zzg implements Runnable {
    final /* synthetic */ zzh zza;

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.zza.zzb) {
            zzh zzhVar = this.zza;
            if (zzhVar.zzc != null) {
                zzhVar.zzc.onCanceled();
            }
        }
    }

    zzg(zzh zzhVar) {
        this.zza = zzhVar;
    }
}
