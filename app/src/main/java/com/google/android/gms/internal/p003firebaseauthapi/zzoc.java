package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzoc {
    private final zzbr zza;
    private final int zzb;
    private final String zzc;
    private final String zzd;

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzoc)) {
            return false;
        }
        zzoc zzocVar = (zzoc) obj;
        return this.zza == zzocVar.zza && this.zzb == zzocVar.zzb && this.zzc.equals(zzocVar.zzc) && this.zzd.equals(zzocVar.zzd);
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd});
    }

    public final String toString() {
        return String.format("(status=%s, keyId=%s, keyType='%s', keyPrefix='%s')", this.zza, Integer.valueOf(this.zzb), this.zzc, this.zzd);
    }

    public final int zza() {
        return this.zzb;
    }

    /* synthetic */ zzoc(zzbr zzbrVar, int i, String str, String str2, zzob zzobVar) {
        this.zza = zzbrVar;
        this.zzb = i;
        this.zzc = str;
        this.zzd = str2;
    }
}
