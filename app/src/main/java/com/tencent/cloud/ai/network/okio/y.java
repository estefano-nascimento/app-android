package com.tencent.cloud.ai.network.okio;

import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes10.dex */
public final class y {
    public static final Charset IsEnabledMessageCompanion = Charset.forName("UTF-8");

    public static int ColorUtils(int i) {
        return ((i & 65280) << 8) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((i & 255) << 24);
    }

    public static short ColorUtilsCompanion(short s) {
        return (short) (((s & 65280) >>> 8) | ((s & 255) << 8));
    }

    public static void IsEnabledMessage(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    public static void IsEnabledMessageCompanion(Throwable th) throws Throwable {
        throw th;
    }

    public static boolean IsEnabledMessageCompanion(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }
}
