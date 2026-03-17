package com.appsflyer.internal;

import io.flutter.embedding.android.KeyboardMap;

/* JADX INFO: loaded from: classes4.dex */
public final class AFj1wSDK {
    static long[] AFInAppEventType(int i, int i2) {
        long[] jArr = new long[4];
        jArr[0] = (((long) i2) & KeyboardMap.kValueMask) | ((((long) i) & KeyboardMap.kValueMask) << 32);
        for (int i3 = 1; i3 < 4; i3++) {
            long j = jArr[i3 - 1];
            jArr[i3] = ((j ^ (j >> 30)) * 1812433253) + ((long) i3);
        }
        return jArr;
    }
}
