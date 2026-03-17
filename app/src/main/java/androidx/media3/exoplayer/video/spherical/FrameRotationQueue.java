package androidx.media3.exoplayer.video.spherical;

import androidx.media3.common.util.GlUtil;
import androidx.media3.common.util.TimedValueQueue;

/* JADX INFO: loaded from: classes6.dex */
final class FrameRotationQueue {
    boolean ColorUtilsCompanion;
    final float[] FlutterError = new float[16];
    final float[] IsEnabledMessage = new float[16];
    final TimedValueQueue<float[]> ColorUtils = new TimedValueQueue<>();

    public static void ColorUtilsCompanion(float[] fArr, float[] fArr2) {
        GlUtil.IsEnabledMessage(fArr);
        float f = fArr2[10];
        float f2 = fArr2[8];
        float fSqrt = (float) Math.sqrt((f * f) + (f2 * f2));
        float f3 = fArr2[10] / fSqrt;
        fArr[0] = f3;
        float f4 = fArr2[8];
        fArr[2] = f4 / fSqrt;
        fArr[8] = (-f4) / fSqrt;
        fArr[10] = f3;
    }
}
