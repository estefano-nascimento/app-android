package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzng extends zzno {
    private final int zza;
    private final int zzb;
    private final zzne zzc;
    private final zznd zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzng)) {
            return false;
        }
        zzng zzngVar = (zzng) obj;
        return zzngVar.zza == this.zza && zzngVar.zzb() == zzb() && zzngVar.zzc == this.zzc && zzngVar.zzd == this.zzd;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzng.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        return "HMAC Parameters (variant: " + String.valueOf(this.zzc) + ", hashType: " + String.valueOf(this.zzd) + ", " + this.zzb + "-byte tags, and " + this.zza + "-byte key)";
    }

    public final int zzb() {
        zzne zzneVar = this.zzc;
        if (zzneVar == zzne.zzd) {
            return this.zzb;
        }
        if (zzneVar == zzne.zza || zzneVar == zzne.zzb || zzneVar == zzne.zzc) {
            return this.zzb + 5;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean zzd() {
        return this.zzc != zzne.zzd;
    }

    public final zzne zzc() {
        return this.zzc;
    }

    public final int zza() {
        return this.zza;
    }

    /* synthetic */ zzng(int i, int i2, zzne zzneVar, zznd zzndVar, zznf zznfVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = zzneVar;
        this.zzd = zzndVar;
    }
}
