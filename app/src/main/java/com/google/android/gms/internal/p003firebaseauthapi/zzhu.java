package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzhu extends zzic {
    private final int zza;
    private final zzhs zzb;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzhu)) {
            return false;
        }
        zzhu zzhuVar = (zzhu) obj;
        return zzhuVar.zza == this.zza && zzhuVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzhu.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return "AesSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    public final boolean zzc() {
        return this.zzb != zzhs.zzc;
    }

    public final zzhs zzb() {
        return this.zzb;
    }

    public final int zza() {
        return this.zza;
    }

    /* synthetic */ zzhu(int i, zzhs zzhsVar, zzht zzhtVar) {
        this.zza = i;
        this.zzb = zzhsVar;
    }
}
