package androidx.constraintlayout.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Array;

/* JADX INFO: loaded from: classes2.dex */
public class MonotonicCurveFit extends CurveFit {
    private double[] ColorUtils;
    private double[][] ColorUtilsCompanion;
    private double[][] IsEnabledMessage;

    private static double FlutterError(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d2 * d2;
        double d8 = d2 * 6.0d;
        double d9 = 3.0d * d;
        return ((((((((((-6.0d) * d7) * d4) + (d8 * d4)) + ((6.0d * d7) * d3)) - (d8 * d3)) + ((d9 * d6) * d7)) + ((d9 * d5) * d7)) - (((2.0d * d) * d6) * d2)) - (((4.0d * d) * d5) * d2)) + (d * d5);
    }

    private static double IsEnabledMessage(double d, double d2, double d3, double d4, double d5, double d6) {
        double d7 = d2 * d2;
        double d8 = d7 * d2;
        double d9 = 3.0d * d7;
        double d10 = d * d6;
        double d11 = d * d5;
        return (((((((((((-2.0d) * d8) * d4) + (d9 * d4)) + ((d8 * 2.0d) * d3)) - (d9 * d3)) + d3) + (d10 * d8)) + (d8 * d11)) - (d10 * d7)) - (((d * 2.0d) * d5) * d7)) + (d11 * d2);
    }

    public MonotonicCurveFit(double[] dArr, double[][] dArr2) {
        int length = dArr.length;
        int length2 = dArr2[0].length;
        int i = length - 1;
        double[][] dArr3 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, i, length2);
        double[][] dArr4 = (double[][]) Array.newInstance((Class<?>) Double.TYPE, length, length2);
        for (int i2 = 0; i2 < length2; i2++) {
            int i3 = 0;
            while (i3 < i) {
                int i4 = i3 + 1;
                double d = dArr[i4];
                double d2 = dArr[i3];
                double[] dArr5 = dArr3[i3];
                double d3 = (dArr2[i4][i2] - dArr2[i3][i2]) / (d - d2);
                dArr5[i2] = d3;
                if (i3 == 0) {
                    dArr4[i3][i2] = d3;
                } else {
                    dArr4[i3][i2] = (dArr3[i3 - 1][i2] + d3) * 0.5d;
                }
                i3 = i4;
            }
            dArr4[i][i2] = dArr3[length - 2][i2];
        }
        for (int i5 = 0; i5 < i; i5++) {
            for (int i6 = 0; i6 < length2; i6++) {
                double d4 = dArr3[i5][i6];
                if (d4 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    dArr4[i5][i6] = 0.0d;
                    dArr4[i5 + 1][i6] = 0.0d;
                } else {
                    double d5 = dArr4[i5][i6] / d4;
                    int i7 = i5 + 1;
                    double d6 = dArr4[i7][i6] / d4;
                    double dHypot = Math.hypot(d5, d6);
                    if (dHypot > 9.0d) {
                        double d7 = 3.0d / dHypot;
                        double[] dArr6 = dArr4[i5];
                        double[] dArr7 = dArr3[i5];
                        dArr6[i6] = d5 * d7 * dArr7[i6];
                        dArr4[i7][i6] = d7 * d6 * dArr7[i6];
                    }
                }
            }
        }
        this.ColorUtils = dArr;
        this.IsEnabledMessage = dArr2;
        this.ColorUtilsCompanion = dArr4;
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void ColorUtilsCompanion(double d, double[] dArr) {
        double[] dArr2 = this.ColorUtils;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.IsEnabledMessage[0].length;
        if (d <= dArr2[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                dArr[i2] = this.IsEnabledMessage[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr2[i3]) {
            while (i < length2) {
                dArr[i] = this.IsEnabledMessage[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.ColorUtils[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.IsEnabledMessage[i4][i5];
                }
            }
            double[] dArr3 = this.ColorUtils;
            int i6 = i4 + 1;
            double d2 = dArr3[i6];
            if (d < d2) {
                double d3 = dArr3[i4];
                double d4 = d2 - d3;
                double d5 = (d - d3) / d4;
                while (i < length2) {
                    double[][] dArr4 = this.IsEnabledMessage;
                    double d6 = dArr4[i4][i];
                    double d7 = dArr4[i6][i];
                    double[][] dArr5 = this.ColorUtilsCompanion;
                    dArr[i] = IsEnabledMessage(d4, d5, d6, d7, dArr5[i4][i], dArr5[i6][i]);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void IsEnabledMessageCompanion(double d, float[] fArr) {
        double[] dArr = this.ColorUtils;
        int length = dArr.length;
        int i = 0;
        int length2 = this.IsEnabledMessage[0].length;
        if (d <= dArr[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                fArr[i2] = (float) this.IsEnabledMessage[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr[i3]) {
            while (i < length2) {
                fArr[i] = (float) this.IsEnabledMessage[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.ColorUtils[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.IsEnabledMessage[i4][i5];
                }
            }
            double[] dArr2 = this.ColorUtils;
            int i6 = i4 + 1;
            double d2 = dArr2[i6];
            if (d < d2) {
                double d3 = dArr2[i4];
                double d4 = d2 - d3;
                double d5 = (d - d3) / d4;
                while (i < length2) {
                    double[][] dArr3 = this.IsEnabledMessage;
                    double d6 = dArr3[i4][i];
                    double d7 = dArr3[i6][i];
                    double[][] dArr4 = this.ColorUtilsCompanion;
                    fArr[i] = (float) IsEnabledMessage(d4, d5, d6, d7, dArr4[i4][i], dArr4[i6][i]);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double FlutterError(double d) {
        double[] dArr = this.ColorUtils;
        int length = dArr.length;
        if (d <= dArr[0]) {
            return this.IsEnabledMessage[0][0];
        }
        int i = length - 1;
        if (d >= dArr[i]) {
            return this.IsEnabledMessage[i][0];
        }
        int i2 = 0;
        while (i2 < i) {
            double[] dArr2 = this.ColorUtils;
            double d2 = dArr2[i2];
            if (d == d2) {
                return this.IsEnabledMessage[i2][0];
            }
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d < d3) {
                double d4 = d3 - d2;
                double d5 = (d - d2) / d4;
                double[][] dArr3 = this.IsEnabledMessage;
                double d6 = dArr3[i2][0];
                double d7 = dArr3[i3][0];
                double[][] dArr4 = this.ColorUtilsCompanion;
                return IsEnabledMessage(d4, d5, d6, d7, dArr4[i2][0], dArr4[i3][0]);
            }
            i2 = i3;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void FlutterError(double d, double[] dArr) {
        double[] dArr2 = this.ColorUtils;
        int length = dArr2.length;
        int length2 = this.IsEnabledMessage[0].length;
        double d2 = dArr2[0];
        if (d > d2) {
            d2 = dArr2[length - 1];
            if (d < d2) {
                d2 = d;
            }
        }
        int i = 0;
        while (i < length - 1) {
            double[] dArr3 = this.ColorUtils;
            int i2 = i + 1;
            double d3 = dArr3[i2];
            if (d2 <= d3) {
                double d4 = dArr3[i];
                double d5 = d3 - d4;
                double d6 = (d2 - d4) / d5;
                for (int i3 = 0; i3 < length2; i3++) {
                    double[][] dArr4 = this.IsEnabledMessage;
                    double d7 = dArr4[i][i3];
                    double d8 = dArr4[i2][i3];
                    double[][] dArr5 = this.ColorUtilsCompanion;
                    dArr[i3] = FlutterError(d5, d6, d7, d8, dArr5[i][i3], dArr5[i2][i3]) / d5;
                }
                return;
            }
            i = i2;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double ColorUtils(double d) {
        double[] dArr = this.ColorUtils;
        int length = dArr.length;
        double d2 = dArr[0];
        if (d >= d2) {
            d2 = dArr[length - 1];
            if (d < d2) {
                d2 = d;
            }
        }
        int i = 0;
        while (i < length - 1) {
            double[] dArr2 = this.ColorUtils;
            int i2 = i + 1;
            double d3 = dArr2[i2];
            if (d2 <= d3) {
                double d4 = dArr2[i];
                double d5 = d3 - d4;
                double d6 = (d2 - d4) / d5;
                double[][] dArr3 = this.IsEnabledMessage;
                double d7 = dArr3[i][0];
                double d8 = dArr3[i2][0];
                double[][] dArr4 = this.ColorUtilsCompanion;
                return FlutterError(d5, d6, d7, d8, dArr4[i][0], dArr4[i2][0]) / d5;
            }
            i = i2;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double[] ColorUtils() {
        return this.ColorUtils;
    }
}
