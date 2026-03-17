package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzgp extends zzcu {
    private final zzgo zza;

    public final boolean equals(Object obj) {
        return (obj instanceof zzgp) && ((zzgp) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzgp.class, this.zza});
    }

    public final String toString() {
        return "XChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ")";
    }

    public final zzgo zza() {
        return this.zza;
    }

    public static zzgp zzb(zzgo zzgoVar) {
        return new zzgp(zzgoVar);
    }

    private zzgp(zzgo zzgoVar) {
        this.zza = zzgoVar;
    }
}
