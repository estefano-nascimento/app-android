package com.google.android.recaptcha.internal;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final class zzae {
    private final String zza;
    private final long zzb;
    private final int zzc;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzae)) {
            return false;
        }
        zzae zzaeVar = (zzae) obj;
        return Intrinsics.areEqual(zzaeVar.zza, this.zza) && zzaeVar.zzb == this.zzb && zzaeVar.zzc == this.zzc;
    }

    public final String zzc() {
        return this.zza;
    }

    public final long zzb() {
        return this.zzb;
    }

    public final int zza() {
        return this.zzc;
    }

    public zzae(String str, long j, int i) {
        this.zza = str;
        this.zzb = j;
        this.zzc = i;
    }
}
