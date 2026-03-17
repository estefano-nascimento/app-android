package com.github.barteksc.pdfviewer.util;

/* JADX INFO: loaded from: classes4.dex */
public class MathUtils {
    public static int ColorUtils(float f) {
        return ((int) (((double) f) + 16384.999999999996d)) - 16384;
    }

    public static float ColorUtilsCompanion(float f) {
        if (f > 0.0f) {
            return 0.0f;
        }
        return f;
    }

    public static int FlutterError(float f) {
        return ((int) (((double) f) + 16384.0d)) - 16384;
    }

    public static float IsEnabledMessage(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        return f;
    }

    public static float IsEnabledMessageCompanion(float f) {
        if (f < 0.0f) {
            return 0.0f;
        }
        return f;
    }

    private MathUtils() {
    }
}
