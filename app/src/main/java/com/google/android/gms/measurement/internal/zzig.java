package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes9.dex */
final class zzig implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzij zzb;

    @Override // java.lang.Runnable
    public final void run() {
        boolean zZzJ = this.zzb.zzt.zzJ();
        boolean zZzI = this.zzb.zzt.zzI();
        this.zzb.zzt.zzF(this.zza);
        if (zZzI == this.zza) {
            this.zzb.zzt.zzaA().zzj().zzb("Default data collection state already set to", Boolean.valueOf(this.zza));
        }
        if (this.zzb.zzt.zzJ() == zZzJ || this.zzb.zzt.zzJ() != this.zzb.zzt.zzI()) {
            this.zzb.zzt.zzaA().zzl().zzc("Default data collection is different than actual status", Boolean.valueOf(this.zza), Boolean.valueOf(zZzJ));
        }
        this.zzb.zzab();
    }

    zzig(zzij zzijVar, boolean z) {
        this.zzb = zzijVar;
        this.zza = z;
    }
}
