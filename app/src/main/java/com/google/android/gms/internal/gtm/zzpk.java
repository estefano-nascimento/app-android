package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes9.dex */
final class zzpk<T> {
    private Status zza;
    private T zzb;
    private long zzc;

    public final void zzd(Status status) {
        this.zza = status;
    }

    public final void zzc(long j) {
        this.zzc = j;
    }

    public final void zzb(T t) {
        this.zzb = t;
    }

    public final long zza() {
        return this.zzc;
    }

    public zzpk(Status status, T t, long j) {
        this.zza = status;
        this.zzb = t;
        this.zzc = j;
    }
}
