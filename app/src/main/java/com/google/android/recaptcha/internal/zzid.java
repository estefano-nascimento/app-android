package com.google.android.recaptcha.internal;

import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
abstract class zzid {
    private static final zzid zza = new zzhz(null);
    private static final zzid zzb = new zzib(0 == true ? 1 : 0);

    abstract List zza(Object obj, long j);

    abstract void zzb(Object obj, long j);

    abstract void zzc(Object obj, Object obj2, long j);

    static zzid zze() {
        return zzb;
    }

    static zzid zzd() {
        return zza;
    }

    /* synthetic */ zzid(zzic zzicVar) {
    }
}
