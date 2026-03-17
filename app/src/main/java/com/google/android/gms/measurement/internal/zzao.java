package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes5.dex */
final class zzao implements Runnable {
    final /* synthetic */ zzgz zza;
    final /* synthetic */ zzap zzb;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzay();
        if (zzab.zza()) {
            this.zza.zzaB().zzp(this);
            return;
        }
        boolean zZze = this.zzb.zze();
        this.zzb.zzd = 0L;
        if (zZze) {
            this.zzb.zzc();
        }
    }

    zzao(zzap zzapVar, zzgz zzgzVar) {
        this.zzb = zzapVar;
        this.zza = zzgzVar;
    }
}
