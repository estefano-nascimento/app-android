package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzfl implements zzcz {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ zzfn zzb;

    @Override // com.google.android.gms.internal.gtm.zzcz
    public final void zza(Throwable th) {
        this.zzb.zzb.post(this.zza);
    }

    zzfl(zzfn zzfnVar, Runnable runnable) {
        this.zzb = zzfnVar;
        this.zza = runnable;
    }
}
