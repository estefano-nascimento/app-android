package com.facetec.sdk;

/* JADX INFO: loaded from: classes9.dex */
public class hq {
    public static void a(byte[] bArr, byte b, long j) {
        for (int i = 0; i < bArr.length; i++) {
            if (((1 << i) & j) != 0) {
                bArr[i] = (byte) (bArr[i] ^ b);
            }
        }
    }
}
