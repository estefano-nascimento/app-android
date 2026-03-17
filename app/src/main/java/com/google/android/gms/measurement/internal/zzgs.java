package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes9.dex */
final class zzgs implements Runnable {
    final /* synthetic */ zzlj zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgw zzc;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzc.zza.zzA();
        if (this.zza.zza() == null) {
            this.zzc.zza.zzP(this.zza.zzb, this.zzb);
        } else {
            this.zzc.zza.zzW(this.zza, this.zzb);
        }
    }

    zzgs(zzgw zzgwVar, zzlj zzljVar, zzq zzqVar) {
        this.zzc = zzgwVar;
        this.zza = zzljVar;
        this.zzb = zzqVar;
    }
}
