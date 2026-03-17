package com.google.android.gms.internal.gtm;

/* JADX INFO: loaded from: classes9.dex */
final class zzja implements Runnable {
    final /* synthetic */ boolean zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ zzjc zzc;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.zzc.zza.zzo != 2) {
            zzhl.zze("Container load callback completed after timeout");
            return;
        }
        if (this.zza) {
            this.zzc.zza.zzo = 3;
            String str = this.zzb;
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + 18);
            sb.append("Container ");
            sb.append(str);
            sb.append(" loaded.");
            zzhl.zzd(sb.toString());
        } else {
            this.zzc.zza.zzo = 4;
            String strValueOf = String.valueOf(this.zzb);
            zzhl.zza(strValueOf.length() != 0 ? "Error loading container:".concat(strValueOf) : new String("Error loading container:"));
        }
        while (!this.zzc.zza.zzp.isEmpty()) {
            this.zzc.zza.zzh.execute((Runnable) this.zzc.zza.zzp.remove());
        }
    }

    zzja(zzjc zzjcVar, boolean z, String str) {
        this.zzc = zzjcVar;
        this.zza = z;
        this.zzb = str;
    }
}
