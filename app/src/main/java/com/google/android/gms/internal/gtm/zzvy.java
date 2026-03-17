package com.google.android.gms.internal.gtm;

import java.util.List;

/* JADX INFO: loaded from: classes9.dex */
abstract class zzvy {
    private static final zzvy zza = new zzvu(null);
    private static final zzvy zzb = new zzvw(0 == true ? 1 : 0);

    abstract <L> List<L> zza(Object obj, long j);

    abstract void zzb(Object obj, long j);

    abstract <L> void zzc(Object obj, Object obj2, long j);

    static zzvy zze() {
        return zzb;
    }

    static zzvy zzd() {
        return zza;
    }

    /* synthetic */ zzvy(zzvx zzvxVar) {
    }
}
