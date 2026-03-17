package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes5.dex */
final class zzjb implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ zzlj zzc;
    final /* synthetic */ zzjy zzd;

    @Override // java.lang.Runnable
    public final void run() {
        zzjy zzjyVar = this.zzd;
        zzek zzekVar = zzjyVar.zzb;
        if (zzekVar == null) {
            zzjyVar.zzt.zzaA().zzd().zza("Discarding data. Failed to set user property");
            return;
        }
        Preconditions.checkNotNull(this.zza);
        this.zzd.zzD(zzekVar, this.zzb ? null : this.zzc, this.zza);
        this.zzd.zzQ();
    }

    zzjb(zzjy zzjyVar, zzq zzqVar, boolean z, zzlj zzljVar) {
        this.zzd = zzjyVar;
        this.zza = zzqVar;
        this.zzb = z;
        this.zzc = zzljVar;
    }
}
