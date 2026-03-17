package com.google.android.gms.internal.p003firebaseauthapi;

import java.security.SecureRandom;

/* JADX INFO: loaded from: classes9.dex */
public final class zzvq {
    private static final ThreadLocal zza = new zzvp();

    public static byte[] zza(int i) {
        byte[] bArr = new byte[i];
        ((SecureRandom) zza.get()).nextBytes(bArr);
        return bArr;
    }
}
