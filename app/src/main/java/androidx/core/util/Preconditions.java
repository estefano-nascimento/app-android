package androidx.core.util;

import java.util.Locale;

/* JADX INFO: loaded from: classes2.dex */
public final class Preconditions {
    public static <T> T IsEnabledMessage(T t) {
        return t;
    }

    public static void ColorUtils(boolean z) {
        if (!z) {
            throw new IllegalArgumentException();
        }
    }

    public static void FlutterError(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void ColorUtilsCompanion(boolean z, String str, Object... objArr) {
        if (!z) {
            throw new IllegalArgumentException(String.format(str, objArr));
        }
    }

    public static <T> T IsEnabledMessageCompanion(T t, Object obj) {
        if (t != null) {
            return t;
        }
        throw new NullPointerException(String.valueOf(obj));
    }

    public static void IsEnabledMessage(boolean z, String str) {
        if (!z) {
            throw new IllegalStateException(str);
        }
    }

    public static int ColorUtilsCompanion(int i) {
        if ((i & 1) == i) {
            return i;
        }
        StringBuilder sb = new StringBuilder("Requested flags 0x");
        sb.append(Integer.toHexString(i));
        sb.append(", but only 0x");
        sb.append(Integer.toHexString(1));
        sb.append(" are allowed");
        throw new IllegalArgumentException(sb.toString());
    }

    public static int ColorUtilsCompanion(int i, String str) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException(str);
    }

    public static int FlutterError(int i) {
        if (i >= 0) {
            return i;
        }
        throw new IllegalArgumentException();
    }

    public static int IsEnabledMessageCompanion(int i, int i2, String str) {
        if (i < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, 0, Integer.valueOf(i2)));
        }
        if (i <= i2) {
            return i;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, 0, Integer.valueOf(i2)));
    }

    public static long IsEnabledMessage(long j, String str) {
        if (j < 0) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too low)", str, 0L, Long.MAX_VALUE));
        }
        if (j <= Long.MAX_VALUE) {
            return j;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%d, %d] (too high)", str, 0L, Long.MAX_VALUE));
    }

    public static float ColorUtils(float f, String str) {
        Float fValueOf = Float.valueOf(0.0f);
        Float fValueOf2 = Float.valueOf(Float.MAX_VALUE);
        if (f < 0.0f) {
            throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too low)", str, fValueOf, fValueOf2));
        }
        if (f <= Float.MAX_VALUE) {
            return f;
        }
        throw new IllegalArgumentException(String.format(Locale.US, "%s is out of range of [%f, %f] (too high)", str, fValueOf, fValueOf2));
    }

    public static float IsEnabledMessageCompanion(float f, String str) {
        if (Float.isNaN(f)) {
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(" must not be NaN");
            throw new IllegalArgumentException(sb.toString());
        }
        if (!Float.isInfinite(f)) {
            return f;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(" must not be infinite");
        throw new IllegalArgumentException(sb2.toString());
    }

    private Preconditions() {
    }

    public static void ColorUtilsCompanion(boolean z) {
        if (!z) {
            throw new IllegalStateException((String) null);
        }
    }
}
