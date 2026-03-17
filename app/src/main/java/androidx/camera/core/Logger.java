package androidx.camera.core;

import android.os.Build;
import android.util.Log;

/* JADX INFO: loaded from: classes2.dex */
public final class Logger {
    private static int ColorUtils = 3;

    public static void ColorUtilsCompanion() {
    }

    public static void ColorUtilsCompanion(String str) {
    }

    public static void FlutterError() {
    }

    public static void IsEnabledMessage() {
    }

    public static void IsEnabledMessage(String str) {
    }

    public static void IsEnabledMessageCompanion() {
    }

    public static void IsEnabledMessageCompanion(String str) {
    }

    private Logger() {
    }

    public static boolean FlutterError(String str) {
        if (ColorUtils > 3) {
            if (23 < str.length() && Build.VERSION.SDK_INT < 24) {
                str = str.substring(0, 23);
            }
            if (!Log.isLoggable(str, 3)) {
                return false;
            }
        }
        return true;
    }

    static void ColorUtils(int i) {
        ColorUtils = i;
    }
}
