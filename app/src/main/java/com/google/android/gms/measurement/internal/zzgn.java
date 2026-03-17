package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
final class zzgn implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ zzgw zzb;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzb.zza.zzA();
        zzlg zzlgVar = this.zzb.zza;
        zzq zzqVar = this.zza;
        zzlgVar.zzaB().zzg();
        zzlgVar.zzB();
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzlgVar.zzd(zzqVar);
    }

    zzgn(zzgw zzgwVar, zzq zzqVar) {
        this.zzb = zzgwVar;
        this.zza = zzqVar;
    }
}
