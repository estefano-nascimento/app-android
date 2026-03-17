package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzdk extends zzcu {
    private final int zza;
    private final int zzb;
    private final int zzc;
    private final zzdi zzd;
    private final zzdh zze;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzdk)) {
            return false;
        }
        zzdk zzdkVar = (zzdk) obj;
        return zzdkVar.zza == this.zza && zzdkVar.zzb == this.zzb && zzdkVar.zzb() == zzb() && zzdkVar.zzd == this.zzd && zzdkVar.zze == this.zze;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzdk.class, Integer.valueOf(this.zza), Integer.valueOf(this.zzb), Integer.valueOf(this.zzc), this.zzd, this.zze});
    }

    public final String toString() {
        return "AesCtrHmacAead Parameters (variant: " + String.valueOf(this.zzd) + ", hashType: " + String.valueOf(this.zze) + ", " + this.zzc + "-byte tags, and " + this.zza + "-byte AES key, and " + this.zzb + "-byte HMAC key)";
    }

    public final int zzb() {
        zzdi zzdiVar = this.zzd;
        if (zzdiVar == zzdi.zzc) {
            return this.zzc + 16;
        }
        if (zzdiVar == zzdi.zza || zzdiVar == zzdi.zzb) {
            return this.zzc + 21;
        }
        throw new IllegalStateException("Unknown variant");
    }

    public final boolean zze() {
        return this.zzd != zzdi.zzc;
    }

    public final zzdi zzd() {
        return this.zzd;
    }

    public final int zzc() {
        return this.zzb;
    }

    public final int zza() {
        return this.zza;
    }

    /* synthetic */ zzdk(int i, int i2, int i3, zzdi zzdiVar, zzdh zzdhVar, zzdj zzdjVar) {
        this.zza = i;
        this.zzb = i2;
        this.zzc = i3;
        this.zzd = zzdiVar;
        this.zze = zzdhVar;
    }
}
