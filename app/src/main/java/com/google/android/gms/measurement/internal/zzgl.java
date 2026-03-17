package com.google.android.gms.measurement.internal;

import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes9.dex */
final class zzgl implements Callable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgw zzd;

    @Override // java.util.concurrent.Callable
    public final /* synthetic */ Object call() throws Exception {
        this.zzd.zza.zzA();
        return this.zzd.zza.zzi().zzs(this.zza, this.zzb, this.zzc);
    }

    zzgl(zzgw zzgwVar, String str, String str2, String str3) {
        this.zzd = zzgwVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = str3;
    }
}
