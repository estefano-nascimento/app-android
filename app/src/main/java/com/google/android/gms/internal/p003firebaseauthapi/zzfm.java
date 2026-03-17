package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfm extends zzcu {
    private final int zza;
    private final zzfk zzb;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzfm)) {
            return false;
        }
        zzfm zzfmVar = (zzfm) obj;
        return zzfmVar.zza == this.zza && zzfmVar.zzb == this.zzb;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzfm.class, Integer.valueOf(this.zza), this.zzb});
    }

    public final String toString() {
        return "AesGcmSiv Parameters (variant: " + String.valueOf(this.zzb) + ", " + this.zza + "-byte key)";
    }

    public final boolean zzc() {
        return this.zzb != zzfk.zzc;
    }

    public final zzfk zzb() {
        return this.zzb;
    }

    public final int zza() {
        return this.zza;
    }

    /* synthetic */ zzfm(int i, zzfk zzfkVar, zzfl zzflVar) {
        this.zza = i;
        this.zzb = zzfkVar;
    }
}
