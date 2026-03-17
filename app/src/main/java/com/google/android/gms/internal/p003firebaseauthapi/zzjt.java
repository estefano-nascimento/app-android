package com.google.android.gms.internal.p003firebaseauthapi;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes9.dex */
public final class zzjt {
    public static byte[] zza(BigInteger bigInteger) {
        if (bigInteger.signum() != -1) {
            return bigInteger.toByteArray();
        }
        throw new IllegalArgumentException("n must not be negative");
    }
}
