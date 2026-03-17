package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zziv implements Runnable {
    final /* synthetic */ zzje zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzh.execute(new zziu(this));
    }

    zziv(zzje zzjeVar) {
        this.zza = zzjeVar;
    }
}
