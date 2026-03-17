package androidx.constraintlayout.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public class Oscillator {
    public double[] IsEnabledMessage;
    public int WakelockPlusApiCompanion;
    public float[] ColorUtilsCompanion = new float[0];
    public double[] IsEnabledMessageCompanion = new double[0];
    double FlutterError = 6.283185307179586d;
    public boolean ColorUtils = false;

    public String toString() {
        StringBuilder sb = new StringBuilder("pos =");
        sb.append(Arrays.toString(this.IsEnabledMessageCompanion));
        sb.append(" period=");
        sb.append(Arrays.toString(this.ColorUtilsCompanion));
        return sb.toString();
    }

    public final void IsEnabledMessageCompanion(double d, float f) {
        int length = this.ColorUtilsCompanion.length + 1;
        int iBinarySearch = Arrays.binarySearch(this.IsEnabledMessageCompanion, d);
        if (iBinarySearch < 0) {
            iBinarySearch = (-iBinarySearch) - 1;
        }
        this.IsEnabledMessageCompanion = Arrays.copyOf(this.IsEnabledMessageCompanion, length);
        this.ColorUtilsCompanion = Arrays.copyOf(this.ColorUtilsCompanion, length);
        this.IsEnabledMessage = new double[length];
        double[] dArr = this.IsEnabledMessageCompanion;
        System.arraycopy(dArr, iBinarySearch, dArr, iBinarySearch + 1, (length - iBinarySearch) - 1);
        this.IsEnabledMessageCompanion[iBinarySearch] = d;
        this.ColorUtilsCompanion[iBinarySearch] = f;
        this.ColorUtils = false;
    }

    private double FlutterError(double d) {
        if (d < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d = 0.0d;
        } else if (d > 1.0d) {
            d = 1.0d;
        }
        int iBinarySearch = Arrays.binarySearch(this.IsEnabledMessageCompanion, d);
        if (iBinarySearch > 0) {
            return 1.0d;
        }
        if (iBinarySearch == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i = -iBinarySearch;
        int i2 = i - 1;
        float[] fArr = this.ColorUtilsCompanion;
        float f = fArr[i2];
        int i3 = i - 2;
        float f2 = fArr[i3];
        double[] dArr = this.IsEnabledMessageCompanion;
        double d2 = dArr[i2];
        double d3 = dArr[i3];
        double d4 = ((double) (f - f2)) / (d2 - d3);
        return this.IsEnabledMessage[i3] + ((((double) f2) - (d4 * d3)) * (d - d3)) + ((d4 * ((d * d) - (d3 * d3))) / 2.0d);
    }

    public final double IsEnabledMessageCompanion(double d) {
        double dAbs;
        switch (this.WakelockPlusApiCompanion) {
            case 1:
                return Math.signum(0.5d - (FlutterError(d) % 1.0d));
            case 2:
                dAbs = Math.abs((((FlutterError(d) * 4.0d) + 1.0d) % 4.0d) - 2.0d);
                break;
            case 3:
                return (((FlutterError(d) * 2.0d) + 1.0d) % 2.0d) - 1.0d;
            case 4:
                dAbs = ((FlutterError(d) * 2.0d) + 1.0d) % 2.0d;
                break;
            case 5:
                return Math.cos(this.FlutterError * FlutterError(d));
            case 6:
                double dAbs2 = 1.0d - Math.abs(((FlutterError(d) * 4.0d) % 4.0d) - 2.0d);
                dAbs = dAbs2 * dAbs2;
                break;
            default:
                return Math.sin(this.FlutterError * FlutterError(d));
        }
        return 1.0d - dAbs;
    }

    private double IsEnabledMessage(double d) {
        if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
            d = 1.0E-5d;
        } else if (d >= 1.0d) {
            d = 0.999999d;
        }
        int iBinarySearch = Arrays.binarySearch(this.IsEnabledMessageCompanion, d);
        if (iBinarySearch > 0 || iBinarySearch == 0) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
        int i = -iBinarySearch;
        int i2 = i - 1;
        float[] fArr = this.ColorUtilsCompanion;
        float f = fArr[i2];
        int i3 = i - 2;
        float f2 = fArr[i3];
        double[] dArr = this.IsEnabledMessageCompanion;
        double d2 = dArr[i2];
        double d3 = dArr[i3];
        double d4 = ((double) (f - f2)) / (d2 - d3);
        return (d * d4) + (((double) f2) - (d4 * d3));
    }

    public final double ColorUtils(double d) {
        double dIsEnabledMessage;
        double dSignum;
        double dIsEnabledMessage2;
        double dIsEnabledMessage3;
        double dSin;
        switch (this.WakelockPlusApiCompanion) {
            case 1:
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            case 2:
                dIsEnabledMessage = IsEnabledMessage(d) * 4.0d;
                dSignum = Math.signum((((FlutterError(d) * 4.0d) + 3.0d) % 4.0d) - 2.0d);
                return dIsEnabledMessage * dSignum;
            case 3:
                dIsEnabledMessage2 = IsEnabledMessage(d);
                return dIsEnabledMessage2 * 2.0d;
            case 4:
                dIsEnabledMessage2 = -IsEnabledMessage(d);
                return dIsEnabledMessage2 * 2.0d;
            case 5:
                dIsEnabledMessage3 = (-this.FlutterError) * IsEnabledMessage(d);
                dSin = Math.sin(this.FlutterError * FlutterError(d));
                return dIsEnabledMessage3 * dSin;
            case 6:
                dIsEnabledMessage = IsEnabledMessage(d) * 4.0d;
                dSignum = (((FlutterError(d) * 4.0d) + 2.0d) % 4.0d) - 2.0d;
                return dIsEnabledMessage * dSignum;
            default:
                dIsEnabledMessage3 = this.FlutterError * IsEnabledMessage(d);
                dSin = Math.cos(this.FlutterError * FlutterError(d));
                return dIsEnabledMessage3 * dSin;
        }
    }
}
