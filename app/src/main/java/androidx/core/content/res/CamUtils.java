package androidx.core.content.res;

import android.graphics.Color;
import androidx.core.graphics.ColorUtils;

/* JADX INFO: loaded from: classes2.dex */
final class CamUtils {
    static final float[][] ColorUtilsCompanion = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    static final float[][] IsEnabledMessageCompanion = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    static final float[] FlutterError = {95.047f, 100.0f, 108.883f};
    static final float[][] ColorUtils = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};

    static float ColorUtils(float f, float f2, float f3) {
        return 0.69f;
    }

    private CamUtils() {
    }

    static int FlutterError(float f) {
        if (f < 1.0f) {
            return -16777216;
        }
        if (f > 99.0f) {
            return -1;
        }
        float f2 = (f + 16.0f) / 116.0f;
        float f3 = f > 8.0f ? f2 * f2 * f2 : f / 903.2963f;
        float f4 = f2 * f2 * f2;
        boolean z = f4 > 0.008856452f;
        float f5 = z ? f4 : ((f2 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f4 = ((f2 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = FlutterError;
        return ColorUtils.ColorUtilsCompanion(f5 * fArr[0], f3 * fArr[1], f4 * fArr[2]);
    }

    static void ColorUtils(int i, float[] fArr) {
        float fColorUtils = ColorUtils(Color.red(i));
        float fColorUtils2 = ColorUtils(Color.green(i));
        float fColorUtils3 = ColorUtils(Color.blue(i));
        float[][] fArr2 = ColorUtils;
        float[] fArr3 = fArr2[0];
        fArr[0] = (fArr3[0] * fColorUtils) + (fArr3[1] * fColorUtils2) + (fArr3[2] * fColorUtils3);
        float[] fArr4 = fArr2[1];
        fArr[1] = (fArr4[0] * fColorUtils) + (fArr4[1] * fColorUtils2) + (fArr4[2] * fColorUtils3);
        float[] fArr5 = fArr2[2];
        fArr[2] = (fColorUtils * fArr5[0]) + (fColorUtils2 * fArr5[1]) + (fColorUtils3 * fArr5[2]);
    }

    static float IsEnabledMessageCompanion(float f) {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    private static float ColorUtils(int i) {
        float f = i / 255.0f;
        return (f <= 0.04045f ? f / 12.92f : (float) Math.pow((f + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
    }

    static float ColorUtilsCompanion(int i) {
        float fColorUtils = ColorUtils(Color.red(i));
        float fColorUtils2 = ColorUtils(Color.green(i));
        float fColorUtils3 = ColorUtils(Color.blue(i));
        float[] fArr = ColorUtils[1];
        float f = (((fColorUtils * fArr[0]) + (fColorUtils2 * fArr[1])) + (fColorUtils3 * fArr[2])) / 100.0f;
        return f <= 0.008856452f ? f * 903.2963f : (((float) Math.cbrt(f)) * 116.0f) - 16.0f;
    }
}
