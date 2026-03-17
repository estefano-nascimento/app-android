package com.bumptech.glide.util;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes4.dex */
public final class LogTime {
    private static final double ColorUtils = 1.0d / Math.pow(10.0d, 6.0d);

    private LogTime() {
    }

    public static long FlutterError() {
        return SystemClock.elapsedRealtimeNanos();
    }

    public static double IsEnabledMessage(long j) {
        return (SystemClock.elapsedRealtimeNanos() - j) * ColorUtils;
    }
}
