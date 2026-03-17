package com.google.android.gms.measurement.internal;

import com.appsamurai.storyly.exoplayer2.core.ExoPlayer;

/* JADX INFO: loaded from: classes5.dex */
final class zzkk {
    final /* synthetic */ zzko zza;
    private zzkj zzb;

    final void zza(long j) {
        this.zzb = new zzkj(this, this.zza.zzt.zzax().currentTimeMillis(), j);
        this.zza.zzd.postDelayed(this.zzb, ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
    }

    final void zzb() {
        this.zza.zzg();
        zzkj zzkjVar = this.zzb;
        if (zzkjVar != null) {
            this.zza.zzd.removeCallbacks(zzkjVar);
        }
        this.zza.zzt.zzm().zzm.zza(false);
    }

    zzkk(zzko zzkoVar) {
        this.zza = zzkoVar;
    }
}
