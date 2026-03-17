package androidx.interpolator.view.animation;

import android.view.animation.Interpolator;

/* JADX INFO: loaded from: classes2.dex */
abstract class LookupTableInterpolator implements Interpolator {
    private final float ColorUtils;
    private final float[] FlutterError;

    protected LookupTableInterpolator(float[] fArr) {
        this.FlutterError = fArr;
        this.ColorUtils = 1.0f / (fArr.length - 1);
    }

    @Override // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        if (f >= 1.0f) {
            return 1.0f;
        }
        if (f <= 0.0f) {
            return 0.0f;
        }
        float[] fArr = this.FlutterError;
        int iMin = Math.min((int) ((fArr.length - 1) * f), fArr.length - 2);
        float f2 = this.ColorUtils;
        float f3 = (f - (iMin * f2)) / f2;
        float[] fArr2 = this.FlutterError;
        float f4 = fArr2[iMin];
        return f4 + (f3 * (fArr2[iMin + 1] - f4));
    }
}
