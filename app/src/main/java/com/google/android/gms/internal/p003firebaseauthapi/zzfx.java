package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzfx extends zzcu {
    private final zzfw zza;

    public final boolean equals(Object obj) {
        return (obj instanceof zzfx) && ((zzfx) obj).zza == this.zza;
    }

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{zzfx.class, this.zza});
    }

    public final String toString() {
        return "ChaCha20Poly1305 Parameters (variant: " + this.zza.toString() + ")";
    }

    public final zzfw zza() {
        return this.zza;
    }

    public static zzfx zzb(zzfw zzfwVar) {
        return new zzfx(zzfwVar);
    }

    private zzfx(zzfw zzfwVar) {
        this.zza = zzfwVar;
    }
}
