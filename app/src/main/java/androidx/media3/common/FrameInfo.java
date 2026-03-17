package androidx.media3.common;

import androidx.media3.common.util.Assertions;

/* JADX INFO: loaded from: classes6.dex */
public class FrameInfo {
    public final int ColorUtils;
    public final int ColorUtilsCompanion;
    public final float FlutterError;
    public final ColorInfo IsEnabledMessage;
    public final long IsEnabledMessageCompanion;

    public /* synthetic */ FrameInfo(ColorInfo colorInfo, int i, int i2, float f, long j, byte b) {
        this(colorInfo, i, i2, f, j);
    }

    public static final class Builder {
        public long ColorUtils;
        public int ColorUtilsCompanion;
        public float FlutterError = 1.0f;
        public int IsEnabledMessage;
        public ColorInfo IsEnabledMessageCompanion;

        public Builder(ColorInfo colorInfo, int i, int i2) {
            this.IsEnabledMessageCompanion = colorInfo;
            this.IsEnabledMessage = i;
            this.ColorUtilsCompanion = i2;
        }
    }

    private FrameInfo(ColorInfo colorInfo, int i, int i2, float f, long j) {
        boolean z = i > 0;
        StringBuilder sb = new StringBuilder("width must be positive, but is: ");
        sb.append(i);
        Assertions.FlutterError(z, sb.toString());
        boolean z2 = i2 > 0;
        StringBuilder sb2 = new StringBuilder("height must be positive, but is: ");
        sb2.append(i2);
        Assertions.FlutterError(z2, sb2.toString());
        this.IsEnabledMessage = colorInfo;
        this.ColorUtilsCompanion = i;
        this.ColorUtils = i2;
        this.FlutterError = f;
        this.IsEnabledMessageCompanion = j;
    }
}
