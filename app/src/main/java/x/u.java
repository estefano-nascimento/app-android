package x;

import android.os.Process;

/* JADX INFO: loaded from: classes6.dex */
public final class u {
    public static int ColorUtils;
    public static int ColorUtilsCompanion;

    public static final int FlutterError(boolean z) {
        return z ? 1 : 0;
    }

    public static int IsEnabledMessageCompanion() {
        int i = ColorUtils;
        int i2 = i % 8502292;
        ColorUtils = i + 1;
        if (i2 != 0) {
            return ColorUtilsCompanion;
        }
        int elapsedCpuTime = (int) Process.getElapsedCpuTime();
        ColorUtilsCompanion = elapsedCpuTime;
        return elapsedCpuTime;
    }
}
