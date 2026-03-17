package androidx.vectordrawable.graphics.drawable;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes6.dex */
public class PathInterpolatorCompat implements Interpolator {
    private float[] ColorUtils;
    private float[] IsEnabledMessage;

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f <= 0.0f) {
            return 0.0f;
        }
        if (f >= 1.0f) {
            return 1.0f;
        }
        int length = this.ColorUtils.length - 1;
        int i = 0;
        while (length - i > 1) {
            int i2 = (i + length) / 2;
            if (f < this.ColorUtils[i2]) {
                length = i2;
            } else {
                i = i2;
            }
        }
        float[] fArr = this.ColorUtils;
        float f2 = fArr[length];
        float f3 = fArr[i];
        float f4 = f2 - f3;
        if (f4 == 0.0f) {
            return this.IsEnabledMessage[i];
        }
        float f5 = (f - f3) / f4;
        float[] fArr2 = this.IsEnabledMessage;
        float f6 = fArr2[i];
        return f6 + (f5 * (fArr2[length] - f6));
    }
}
