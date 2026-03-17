package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzgh implements Runnable {
    final /* synthetic */ zzgq zza;

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.zzg.execute(new zzgo(this.zza, null));
    }

    zzgh(zzgq zzgqVar) {
        this.zza = zzgqVar;
    }
}
