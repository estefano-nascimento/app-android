package androidx.core.graphics;

import android.graphics.Color;
import com.google.android.flexbox.FlexItem;

/* JADX INFO: loaded from: classes.dex */
public final class ColorUtils {
    private static final ThreadLocal<double[]> ColorUtilsCompanion = new ThreadLocal<>();

    private ColorUtils() {
    }

    public static int ColorUtilsCompanion(int i, int i2) {
        int iAlpha = Color.alpha(i2);
        int iAlpha2 = Color.alpha(i);
        int i3 = 255 - iAlpha2;
        int i4 = 255 - (((255 - iAlpha) * i3) / 255);
        return Color.argb(i4, i4 == 0 ? 0 : (((Color.red(i) * 255) * iAlpha2) + ((Color.red(i2) * iAlpha) * i3)) / (i4 * 255), i4 == 0 ? 0 : (((Color.green(i) * 255) * iAlpha2) + ((Color.green(i2) * iAlpha) * i3)) / (i4 * 255), i4 != 0 ? (((Color.blue(i) * 255) * iAlpha2) + ((Color.blue(i2) * iAlpha) * i3)) / (i4 * 255) : 0);
    }

    /* JADX INFO: loaded from: classes6.dex */
    static class Api26Impl {
        private Api26Impl() {
        }
    }

    public static double ColorUtils(int i) {
        ThreadLocal<double[]> threadLocal = ColorUtilsCompanion;
        double[] dArr = threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        ColorUtils(Color.red(i), Color.green(i), Color.blue(i), dArr);
        return dArr[1] / 100.0d;
    }

    public static double IsEnabledMessage(int i, int i2) {
        if (Color.alpha(i2) != 255) {
            StringBuilder sb = new StringBuilder("background can not be translucent: #");
            sb.append(Integer.toHexString(i2));
            throw new IllegalArgumentException(sb.toString());
        }
        if (Color.alpha(i) < 255) {
            i = ColorUtilsCompanion(i, i2);
        }
        ThreadLocal<double[]> threadLocal = ColorUtilsCompanion;
        double[] dArr = threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        ColorUtils(Color.red(i), Color.green(i), Color.blue(i), dArr);
        double d = (dArr[1] / 100.0d) + 0.05d;
        double[] dArr2 = threadLocal.get();
        if (dArr2 == null) {
            dArr2 = new double[3];
            threadLocal.set(dArr2);
        }
        ColorUtils(Color.red(i2), Color.green(i2), Color.blue(i2), dArr2);
        double d2 = (dArr2[1] / 100.0d) + 0.05d;
        return Math.max(d, d2) / Math.min(d, d2);
    }

    public static int IsEnabledMessageCompanion(int i, int i2) {
        if (i2 < 0 || i2 > 255) {
            throw new IllegalArgumentException("alpha must be between 0 and 255.");
        }
        return (i & FlexItem.MAX_SIZE) | (i2 << 24);
    }

    private static void ColorUtils(int i, int i2, int i3, double[] dArr) {
        if (dArr.length != 3) {
            throw new IllegalArgumentException("outXyz must have a length of 3.");
        }
        double d = ((double) i) / 255.0d;
        double dPow = d < 0.04045d ? d / 12.92d : Math.pow((d + 0.055d) / 1.055d, 2.4d);
        double d2 = ((double) i2) / 255.0d;
        double dPow2 = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) i3) / 255.0d;
        double dPow3 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.4124d * dPow) + (0.3576d * dPow2) + (0.1805d * dPow3)) * 100.0d;
        dArr[1] = ((0.2126d * dPow) + (0.7152d * dPow2) + (0.0722d * dPow3)) * 100.0d;
        dArr[2] = ((dPow * 0.0193d) + (dPow2 * 0.1192d) + (dPow3 * 0.9505d)) * 100.0d;
    }

    public static int ColorUtilsCompanion(double d, double d2, double d3) {
        double d4 = (((3.2406d * d) + ((-1.5372d) * d2)) + ((-0.4986d) * d3)) / 100.0d;
        double d5 = ((((-0.9689d) * d) + (1.8758d * d2)) + (0.0415d * d3)) / 100.0d;
        double d6 = (((0.0557d * d) + ((-0.204d) * d2)) + (1.057d * d3)) / 100.0d;
        double dPow = d4 > 0.0031308d ? (Math.pow(d4, 0.4166666666666667d) * 1.055d) - 0.055d : d4 * 12.92d;
        double dPow2 = d5 > 0.0031308d ? (Math.pow(d5, 0.4166666666666667d) * 1.055d) - 0.055d : d5 * 12.92d;
        double dPow3 = d6 > 0.0031308d ? (Math.pow(d6, 0.4166666666666667d) * 1.055d) - 0.055d : d6 * 12.92d;
        int iRound = (int) Math.round(dPow * 255.0d);
        int iMin = iRound >= 0 ? Math.min(iRound, 255) : 0;
        int iRound2 = (int) Math.round(dPow2 * 255.0d);
        int iMin2 = iRound2 >= 0 ? Math.min(iRound2, 255) : 0;
        int iRound3 = (int) Math.round(dPow3 * 255.0d);
        return Color.rgb(iMin, iMin2, iRound3 >= 0 ? Math.min(iRound3, 255) : 0);
    }

    public static int FlutterError(int i, int i2, float f) {
        float f2 = 1.0f - f;
        return Color.argb((int) ((Color.alpha(i) * f2) + (Color.alpha(i2) * f)), (int) ((Color.red(i) * f2) + (Color.red(i2) * f)), (int) ((Color.green(i) * f2) + (Color.green(i2) * f)), (int) ((Color.blue(i) * f2) + (Color.blue(i2) * f)));
    }
}
