package androidx.constraintlayout.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public abstract class CurveFit {
    public abstract double ColorUtils(double d);

    public abstract double[] ColorUtils();

    public abstract void ColorUtilsCompanion(double d, double[] dArr);

    public abstract double FlutterError(double d);

    public abstract void FlutterError(double d, double[] dArr);

    public abstract void IsEnabledMessageCompanion(double d, float[] fArr);

    public static CurveFit ColorUtilsCompanion(int i, double[] dArr, double[][] dArr2) {
        if (dArr.length == 1) {
            i = 2;
        }
        if (i == 0) {
            return new MonotonicCurveFit(dArr, dArr2);
        }
        if (i == 2) {
            return new Constant(dArr[0], dArr2[0]);
        }
        return new LinearCurveFit(dArr, dArr2);
    }

    public static CurveFit ColorUtils(int[] iArr, double[] dArr, double[][] dArr2) {
        return new ArcCurveFit(iArr, dArr, dArr2);
    }

    static class Constant extends CurveFit {
        double FlutterError;
        double[] IsEnabledMessageCompanion;

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        public final double ColorUtils(double d) {
            return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }

        Constant(double d, double[] dArr) {
            this.FlutterError = d;
            this.IsEnabledMessageCompanion = dArr;
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        public final void ColorUtilsCompanion(double d, double[] dArr) {
            double[] dArr2 = this.IsEnabledMessageCompanion;
            System.arraycopy(dArr2, 0, dArr, 0, dArr2.length);
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        public final void IsEnabledMessageCompanion(double d, float[] fArr) {
            int i = 0;
            while (true) {
                double[] dArr = this.IsEnabledMessageCompanion;
                if (i >= dArr.length) {
                    return;
                }
                fArr[i] = (float) dArr[i];
                i++;
            }
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        public final double FlutterError(double d) {
            return this.IsEnabledMessageCompanion[0];
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        public final void FlutterError(double d, double[] dArr) {
            for (int i = 0; i < this.IsEnabledMessageCompanion.length; i++) {
                dArr[i] = 0.0d;
            }
        }

        @Override // androidx.constraintlayout.motion.utils.CurveFit
        public final double[] ColorUtils() {
            return new double[]{this.FlutterError};
        }
    }
}
