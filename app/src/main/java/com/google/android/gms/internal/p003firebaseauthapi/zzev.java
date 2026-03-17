package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzev extends zzcu {
    private final int zza;
    private final int zzb = 12;
    private final int zzc = 16;
    private final zzet zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzev)) {
            return false;
        }
        zzev zzevVar = (zzev) obj;
        if (zzevVar.zza == this.zza) {
            int i = zzevVar.zzb;
            int i2 = zzevVar.zzc;
            if (zzevVar.zzd == this.zzd) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzev.class, Integer.valueOf(this.zza), 12, 16, this.zzd});
    }

    public final String toString() {
        return "AesGcm Parameters (variant: " + String.valueOf(this.zzd) + ", 12-byte IV, 16-byte tag, and " + this.zza + "-byte key)";
    }

    public final boolean zzc() {
        return this.zzd != zzet.zzc;
    }

    public final zzet zzb() {
        return this.zzd;
    }

    public final int zza() {
        return this.zza;
    }

    /* synthetic */ zzev(int i, int i2, int i3, zzet zzetVar, zzeu zzeuVar) {
        this.zza = i;
        this.zzd = zzetVar;
    }
}
