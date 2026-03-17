package androidx.media3.extractor;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class WavUtil {
    public static int FlutterError(int i) {
        if (i == 2 || i == 3) {
            return 1;
        }
        if (i == 4) {
            return 3;
        }
        if (i == 21 || i == 22) {
            return 1;
        }
        throw new IllegalArgumentException();
    }

    public static int IsEnabledMessageCompanion(int i, int i2) {
        if (i != 1) {
            if (i == 3) {
                return i2 == 32 ? 4 : 0;
            }
            if (i != 65534) {
                return 0;
            }
        }
        return Util.FlutterError(i2);
    }

    private WavUtil() {
    }
}
