package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzpv implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzph zzc;
    final /* synthetic */ zzpx zzd;

    @Override // java.lang.Runnable
    public final void run() {
        this.zzd.zzd(this.zza, this.zzb, this.zzc);
    }

    zzpv(zzpx zzpxVar, String str, String str2, zzph zzphVar) {
        this.zzd = zzpxVar;
        this.zza = str;
        this.zzb = str2;
        this.zzc = zzphVar;
    }
}
