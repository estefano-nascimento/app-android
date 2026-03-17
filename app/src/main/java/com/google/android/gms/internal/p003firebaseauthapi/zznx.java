package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Map;

/* JADX INFO: loaded from: classes9.dex */
public final class zznx {
    public static final zznx zza = new zznv().zza();
    private final Map zzb;

    public final boolean equals(Object obj) {
        if (obj instanceof zznx) {
            return this.zzb.equals(((zznx) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final String toString() {
        return this.zzb.toString();
    }

    public final Map zza() {
        return this.zzb;
    }
}
