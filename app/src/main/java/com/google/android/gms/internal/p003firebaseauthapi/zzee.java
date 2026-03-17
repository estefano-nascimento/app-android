package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzee extends zzcu {
    private final int zza;
    private final int zzb;
    private final int zzc = 16;
    private final zzec zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzee)) {
            return false;
        }
        zzee zzeeVar = (zzee) obj;
        if (zzeeVar.zza == this.zza && zzeeVar.zzb == this.zzb) {
            int i = zzeeVar.zzc;
            if (zzeeVar.zzd == this.zzd) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzee.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), 16, this.zzd});
    }

    public final String toString() {
        return "AesEax Parameters (variant: " + String.valueOf(this.zzd) + ", " + this.zzb + "-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    public final boolean zzc() {
        return this.zzd != zzec.zzc;
    }

    public final zzec zzb() {
        return this.zzd;
    }

    public final int zza() {
        return this.zza;
    }

    /* synthetic */ zzee(int i, int i2, int i3, zzec zzecVar, zzed zzedVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzd = zzecVar;
    }
}
