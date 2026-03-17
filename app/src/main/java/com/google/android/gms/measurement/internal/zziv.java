package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zziv implements Runnable {
    final /* synthetic */ long zza;
    final /* synthetic */ zziy zzb;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zzt.zzd().zzf(this.zza);
        this.zzb.zza = null;
    }

    zziv(zziy zziyVar, long j) {
        this.zzb = zziyVar;
        this.zza = j;
    }
}
