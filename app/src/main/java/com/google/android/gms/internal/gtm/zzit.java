package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzit implements Runnable {
    final /* synthetic */ String zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzje zzc;

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.zza;
        StringBuilder sb = new StringBuilder(str.length() + 28);
        sb.append("Starting to load container ");
        sb.append(str);
        sb.append(".");
        zzhl.zzd(sb.toString());
        if (this.zzc.zzo != 1) {
            zzgt.zzc("Unexpected state - container loading already initiated.", this.zzc.zzd);
        } else {
            this.zzc.zzo = 2;
            this.zzc.zzg.zzc(this.zza, this.zzb, null, new zzjc(this.zzc, null));
        }
    }

    zzit(zzje zzjeVar, String str, String str2, String str3) {
        this.zzc = zzjeVar;
        this.zza = str;
        this.zzb = str2;
    }
}
