package androidx.media3.common;

import androidx.media3.common.util.Util;

/* JADX INFO: loaded from: classes6.dex */
public final class VideoSize {
    public final int ColorUtils;
    public final float ColorUtilsCompanion;
    public final int IsEnabledMessage;
    public final int IsEnabledMessageCompanion;
    public static final VideoSize FlutterError = new VideoSize();
    private static final String ToggleMessageCompanion = Util.WakelockPlusApi(0);
    private static final String ToggleMessage = Util.WakelockPlusApi(1);
    private static final String Messages_gKt = Util.WakelockPlusApi(2);
    private static final String WakelockPlusApiCompanion = Util.WakelockPlusApi(3);

    private VideoSize() {
        this(0, 0, 0, 1.0f);
    }

    public VideoSize(int i, int i2, int i3, float f) {
        this.IsEnabledMessage = i;
        this.ColorUtils = i2;
        this.IsEnabledMessageCompanion = i3;
        this.ColorUtilsCompanion = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VideoSize)) {
            return false;
        }
        VideoSize videoSize = (VideoSize) obj;
        return this.IsEnabledMessage == videoSize.IsEnabledMessage && this.ColorUtils == videoSize.ColorUtils && this.IsEnabledMessageCompanion == videoSize.IsEnabledMessageCompanion && this.ColorUtilsCompanion == videoSize.ColorUtilsCompanion;
    }

    public final int hashCode() {
        int i = this.IsEnabledMessage;
        int i2 = this.ColorUtils;
        return ((((((i + 217) * 31) + i2) * 31) + this.IsEnabledMessageCompanion) * 31) + Float.floatToRawIntBits(this.ColorUtilsCompanion);
    }
}
