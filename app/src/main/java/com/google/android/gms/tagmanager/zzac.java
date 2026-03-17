package com.google.android.gms.tagmanager;

/* JADX INFO: loaded from: classes9.dex */
final class zzac {
    final /* synthetic */ boolean zza;
    final /* synthetic */ zzal zzb;
    private Long zzc;

    public final boolean zza(Container container) {
        if (!this.zza) {
            return !container.isDefault();
        }
        long lastRefreshTime = container.getLastRefreshTime();
        if (this.zzc == null) {
            this.zzc = Long.valueOf(this.zzb.zzi.zza());
        }
        return lastRefreshTime + this.zzc.longValue() >= this.zzb.zza.currentTimeMillis();
    }

    zzac(zzal zzalVar, boolean z) {
        this.zzb = zzalVar;
        this.zza = z;
    }
}
