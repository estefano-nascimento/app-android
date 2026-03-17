package com.google.android.gms.measurement.internal;

/* JADX INFO: loaded from: classes9.dex */
final class zzkw implements Runnable {
    final /* synthetic */ zzlh zza;
    final /* synthetic */ zzlg zzb;

    @Override // java.lang.Runnable
    public final void run() {
        zzlg.zzy(this.zzb, this.zza);
        this.zzb.zzS();
    }

    zzkw(zzlg zzlgVar, zzlh zzlhVar) {
        this.zzb = zzlgVar;
        this.zza = zzlhVar;
    }
}
