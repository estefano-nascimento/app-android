package androidx.camera.core.impl.utils;

import androidx.camera.core.Logger;
import com.dynatrace.android.agent.conf.SessionSplitConfiguration;

/* JADX INFO: loaded from: classes2.dex */
public final class CameraOrientationUtil {
    private CameraOrientationUtil() {
    }

    public static int ColorUtilsCompanion(int i, int i2, boolean z) {
        int i3;
        if (z) {
            i3 = ((i2 - i) + SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
        } else {
            i3 = (i2 + i) % SessionSplitConfiguration.DEFAULT_MAX_SESSION_DURATION_MINS;
        }
        if (Logger.FlutterError("CameraOrientationUtil")) {
            Integer.valueOf(i);
            Integer.valueOf(i2);
            Boolean.valueOf(z);
            Integer.valueOf(i3);
            Logger.ColorUtilsCompanion();
        }
        return i3;
    }

    public static int IsEnabledMessageCompanion(int i) {
        if (i == 0) {
            return 0;
        }
        if (i == 1) {
            return 90;
        }
        if (i == 2) {
            return 180;
        }
        if (i == 3) {
            return 270;
        }
        StringBuilder sb = new StringBuilder("Unsupported surface rotation: ");
        sb.append(i);
        throw new IllegalArgumentException(sb.toString());
    }
}
