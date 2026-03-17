package com.facetec.sdk;

import java.nio.charset.Charset;
import kotlin.UShort;

/* JADX INFO: loaded from: classes4.dex */
public final class qd {
    public static final Charset e = Charset.forName("UTF-8");

    public static int b(int i) {
        return ((i & 65280) << 8) | (((-16777216) & i) >>> 24) | ((16711680 & i) >>> 8) | ((i & 255) << 24);
    }

    public static short e(short s) {
        return (short) ((((s & UShort.MAX_VALUE) >>> 8) & 255) | ((s & 255) << 8));
    }

    public static void b(long j, long j2, long j3) {
        if ((j2 | j3) < 0 || j2 > j || j - j2 < j3) {
            throw new ArrayIndexOutOfBoundsException(String.format("size=%s offset=%s byteCount=%s", Long.valueOf(j), Long.valueOf(j2), Long.valueOf(j3)));
        }
    }

    public static boolean b(byte[] bArr, int i, byte[] bArr2, int i2, int i3) {
        for (int i4 = 0; i4 < i3; i4++) {
            if (bArr[i4 + i] != bArr2[i4 + i2]) {
                return false;
            }
        }
        return true;
    }

    public static void a(Throwable th) throws Throwable {
        throw th;
    }
}
