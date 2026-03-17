package com.google.android.gms.internal.gtm;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;

/* JADX INFO: loaded from: classes9.dex */
public final class zzps implements Result {
    private final Status zza;
    private final int zzb;
    private final zzpr zzc;
    private final zzqp zzd;

    public final String zzd() {
        int i = this.zzb;
        if (i == 0) {
            return "Network";
        }
        if (i == 1) {
            return "Saved file on disk";
        }
        if (i == 2) {
            return "Default resource";
        }
        throw new IllegalStateException("Resource source is unknown.");
    }

    public final zzqp zzc() {
        return this.zzd;
    }

    public final zzpr zzb() {
        return this.zzc;
    }

    public final int zza() {
        return this.zzb;
    }

    @Override // com.google.android.gms.common.api.Result
    public final Status getStatus() {
        return this.zza;
    }

    public zzps(Status status, int i, zzpr zzprVar, zzqp zzqpVar) {
        this.zza = status;
        this.zzb = i;
        this.zzc = zzprVar;
        this.zzd = zzqpVar;
    }
}
