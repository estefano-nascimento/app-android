package br.com.xpinc.mobile.soma.toggle;

import android.os.SystemClock;

/* JADX INFO: loaded from: classes3.dex */
public final class BuildConfig {
    public static int ColorUtils;
    public static int FlutterError;

    public static int ColorUtilsCompanion() {
        int i = ColorUtils;
        int i2 = i % 9631569;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return FlutterError;
        }
        int iUptimeMillis = (int) SystemClock.uptimeMillis();
        FlutterError = iUptimeMillis;
        return iUptimeMillis;
    }
}
