package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zziw implements Runnable {
    final /* synthetic */ zziq zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zziy zzc;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zzB(this.zza, false, this.zzb);
        zziy zziyVar = this.zzc;
        zziyVar.zza = null;
        zziyVar.zzt.zzt().zzG(null);
    }

    zziw(zziy zziyVar, zziq zziqVar, long j) {
        this.zzc = zziyVar;
        this.zza = zziqVar;
        this.zzb = j;
    }
}
