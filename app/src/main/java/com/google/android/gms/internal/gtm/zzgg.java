package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzgg implements Runnable {
    final /* synthetic */ zzgq zza;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zza.zzm == 2) {
            this.zza.zzl.zze();
        }
    }

    zzgg(zzgq zzgqVar) {
        this.zza = zzgqVar;
    }
}
