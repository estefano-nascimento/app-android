package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zzii implements Serializable {
    public abstract Object zza();

    public abstract boolean zzb();

    public static zzii zzd(Object obj) {
        return new zzik(obj);
    }

    public static zzii zzc() {
        return zzie.zza;
    }

    zzii() {
    }
}
