package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes9.dex */
final class zzkd implements Runnable {
    final /* synthetic */ zzlg zza;
    final /* synthetic */ Runnable zzb;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzA();
        this.zza.zzz(this.zzb);
        this.zza.zzX();
    }

    zzkd(zzkf zzkfVar, zzlg zzlgVar, Runnable runnable) {
        this.zza = zzlgVar;
        this.zzb = runnable;
    }
}
