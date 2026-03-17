package com.google.android.gms.internal.p003firebaseauthapi;

import java.util.Arrays;

/* JADX INFO: loaded from: classes9.dex */
public final class zzvv {
    private final byte[] zza;

    private zzvv(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        this.zza = bArr2;
        System.arraycopy(bArr, 0, bArr2, 0, i2);
    }

    public static zzvv zzb(byte[] bArr) {
        if (bArr != null) {
            return new zzvv(bArr, 0, bArr.length);
        }
        throw new NullPointerException("data must be non-null");
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzvv) {
            return Arrays.equals(((zzvv) obj).zza, this.zza);
        }
        return false;
    }

    public final int hashCode() {
        return Arrays.hashCode(this.zza);
    }

    public final String toString() {
        return "Bytes(" + zzvj.zza(this.zza) + ")";
    }

    public final byte[] zzc() {
        byte[] bArr = this.zza;
        int length = bArr.length;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArr, 0, bArr2, 0, length);
        return bArr2;
    }

    public final int zza() {
        return this.zza.length;
    }
}
