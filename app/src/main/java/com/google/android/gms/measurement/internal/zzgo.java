package com.google.android.gms.measurement.internal;

import com.google.android.gms.common.internal.Preconditions;

/* JADX INFO: loaded from: classes9.dex */
final class zzgo implements Runnable {
    final /* synthetic */ zzq zza;
    final /* synthetic */ zzgw zzb;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        this.zzb.zza.zzA();
        zzlg zzlgVar = this.zzb.zza;
        zzq zzqVar = this.zza;
        zzlgVar.zzaB().zzg();
        zzlgVar.zzB();
        Preconditions.checkNotEmpty(zzqVar.zza);
        zzai zzaiVarZzb = zzai.zzb(zzqVar.zzv);
        zzai zzaiVarZzh = zzlgVar.zzh(zzqVar.zza);
        zzlgVar.zzaA().zzj().zzc("Setting consent, package, consent", zzqVar.zza, zzaiVarZzb);
        zzlgVar.zzV(zzqVar.zza, zzaiVarZzb);
        if (zzaiVarZzb.zzk(zzaiVarZzh)) {
            zzlgVar.zzQ(zzqVar);
        }
    }

    zzgo(zzgw zzgwVar, zzq zzqVar) {
        this.zzb = zzgwVar;
        this.zza = zzqVar;
    }
}
