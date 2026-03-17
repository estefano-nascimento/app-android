package com.google.firebase.auth.internal;

import com.google.android.gms.common.api.internal.BackgroundDetector;

/* JADX INFO: loaded from: classes10.dex */
final class zzby implements BackgroundDetector.BackgroundStateChangeListener {
    final /* synthetic */ zzbz zza;

    @Override // com.google.android.gms.common.api.internal.BackgroundDetector.BackgroundStateChangeListener
    public final void onBackgroundStateChanged(boolean z) {
        if (z) {
            this.zza.zzc = true;
            this.zza.zzc();
        } else {
            this.zza.zzc = false;
            if (this.zza.zzg()) {
                this.zza.zzb.zzc();
            }
        }
    }

    zzby(zzbz zzbzVar) {
        this.zza = zzbzVar;
    }
}
