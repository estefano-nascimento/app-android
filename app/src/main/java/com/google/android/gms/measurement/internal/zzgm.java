package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes9.dex */
final class zzgm implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ zzgw zzb;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.zzb.zza.zzA();
        this.zzb.zza.zzQ(this.zza);
    }

    zzgm(zzgw zzgwVar, zzq zzqVar) {
        this.zzb = zzgwVar;
        this.zza = zzqVar;
    }
}
