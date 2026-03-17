package androidx.constraintlayout.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public class LinearCurveFit extends CurveFit {
    private double FlutterError;
    private double[] IsEnabledMessage;
    private double[][] IsEnabledMessageCompanion;

    public LinearCurveFit(double[] dArr, double[][] dArr2) {
        this.FlutterError = Double.NaN;
        int length = dArr.length;
        int length2 = dArr2[0].length;
        this.IsEnabledMessage = dArr;
        this.IsEnabledMessageCompanion = dArr2;
        if (length2 > 2) {
            for (int i = 0; i < dArr.length; i++) {
                double d = dArr2[i][0];
            }
            this.FlutterError = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void ColorUtilsCompanion(double d, double[] dArr) {
        double[] dArr2 = this.IsEnabledMessage;
        int length = dArr2.length;
        int i = 0;
        int length2 = this.IsEnabledMessageCompanion[0].length;
        if (d <= dArr2[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                dArr[i2] = this.IsEnabledMessageCompanion[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr2[i3]) {
            while (i < length2) {
                dArr[i] = this.IsEnabledMessageCompanion[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.IsEnabledMessage[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    dArr[i5] = this.IsEnabledMessageCompanion[i4][i5];
                }
            }
            double[] dArr3 = this.IsEnabledMessage;
            int i6 = i4 + 1;
            double d2 = dArr3[i6];
            if (d < d2) {
                double d3 = dArr3[i4];
                double d4 = (d - d3) / (d2 - d3);
                while (i < length2) {
                    double[][] dArr4 = this.IsEnabledMessageCompanion;
                    dArr[i] = (dArr4[i4][i] * (1.0d - d4)) + (dArr4[i6][i] * d4);
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void IsEnabledMessageCompanion(double d, float[] fArr) {
        double[] dArr = this.IsEnabledMessage;
        int length = dArr.length;
        int i = 0;
        int length2 = this.IsEnabledMessageCompanion[0].length;
        if (d <= dArr[0]) {
            for (int i2 = 0; i2 < length2; i2++) {
                fArr[i2] = (float) this.IsEnabledMessageCompanion[0][i2];
            }
            return;
        }
        int i3 = length - 1;
        if (d >= dArr[i3]) {
            while (i < length2) {
                fArr[i] = (float) this.IsEnabledMessageCompanion[i3][i];
                i++;
            }
            return;
        }
        int i4 = 0;
        while (i4 < i3) {
            if (d == this.IsEnabledMessage[i4]) {
                for (int i5 = 0; i5 < length2; i5++) {
                    fArr[i5] = (float) this.IsEnabledMessageCompanion[i4][i5];
                }
            }
            double[] dArr2 = this.IsEnabledMessage;
            int i6 = i4 + 1;
            double d2 = dArr2[i6];
            if (d < d2) {
                double d3 = dArr2[i4];
                double d4 = (d - d3) / (d2 - d3);
                while (i < length2) {
                    double[][] dArr3 = this.IsEnabledMessageCompanion;
                    fArr[i] = (float) ((dArr3[i4][i] * (1.0d - d4)) + (dArr3[i6][i] * d4));
                    i++;
                }
                return;
            }
            i4 = i6;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double FlutterError(double d) {
        double[] dArr = this.IsEnabledMessage;
        int length = dArr.length;
        if (d <= dArr[0]) {
            return this.IsEnabledMessageCompanion[0][0];
        }
        int i = length - 1;
        if (d >= dArr[i]) {
            return this.IsEnabledMessageCompanion[i][0];
        }
        int i2 = 0;
        while (i2 < i) {
            double[] dArr2 = this.IsEnabledMessage;
            double d2 = dArr2[i2];
            if (d == d2) {
                return this.IsEnabledMessageCompanion[i2][0];
            }
            int i3 = i2 + 1;
            double d3 = dArr2[i3];
            if (d < d3) {
                double d4 = (d - d2) / (d3 - d2);
                double[][] dArr3 = this.IsEnabledMessageCompanion;
                return (dArr3[i2][0] * (1.0d - d4)) + (dArr3[i3][0] * d4);
            }
            i2 = i3;
        }
        return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000f A[PHI: r4
      0x000f: PHI (r4v6 double) = (r4v0 double), (r4v2 double) binds: [B:3:0x000d, B:6:0x0017] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void FlutterError(double r13, double[] r15) {
        /*
            r12 = this;
            double[] r0 = r12.IsEnabledMessage
            int r1 = r0.length
            double[][] r2 = r12.IsEnabledMessageCompanion
            r3 = 0
            r2 = r2[r3]
            int r2 = r2.length
            r4 = r0[r3]
            int r6 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r6 > 0) goto L11
        Lf:
            r13 = r4
            goto L1a
        L11:
            int r4 = r1 + (-1)
            r4 = r0[r4]
            int r0 = (r13 > r4 ? 1 : (r13 == r4 ? 0 : -1))
            if (r0 < 0) goto L1a
            goto Lf
        L1a:
            r0 = r3
        L1b:
            int r4 = r1 + (-1)
            if (r0 >= r4) goto L42
            double[] r4 = r12.IsEnabledMessage
            int r5 = r0 + 1
            r6 = r4[r5]
            int r8 = (r13 > r6 ? 1 : (r13 == r6 ? 0 : -1))
            if (r8 > 0) goto L40
            r13 = r4[r0]
        L2b:
            if (r3 >= r2) goto L42
            double[][] r1 = r12.IsEnabledMessageCompanion
            r4 = r1[r0]
            r8 = r4[r3]
            r1 = r1[r5]
            r10 = r1[r3]
            double r10 = r10 - r8
            double r8 = r6 - r13
            double r10 = r10 / r8
            r15[r3] = r10
            int r3 = r3 + 1
            goto L2b
        L40:
            r0 = r5
            goto L1b
        L42:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.LinearCurveFit.FlutterError(double, double[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:4:0x000a A[PHI: r3
      0x000a: PHI (r3v5 double) = (r3v0 double), (r3v2 double) binds: [B:3:0x0008, B:6:0x0012] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.constraintlayout.motion.utils.CurveFit
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final double ColorUtils(double r10) {
        /*
            r9 = this;
            double[] r0 = r9.IsEnabledMessage
            int r1 = r0.length
            r2 = 0
            r3 = r0[r2]
            int r5 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r5 >= 0) goto Lc
        La:
            r10 = r3
            goto L15
        Lc:
            int r3 = r1 + (-1)
            r3 = r0[r3]
            int r0 = (r10 > r3 ? 1 : (r10 == r3 ? 0 : -1))
            if (r0 < 0) goto L15
            goto La
        L15:
            r0 = r2
        L16:
            int r3 = r1 + (-1)
            if (r0 >= r3) goto L36
            double[] r3 = r9.IsEnabledMessage
            int r4 = r0 + 1
            r5 = r3[r4]
            int r7 = (r10 > r5 ? 1 : (r10 == r5 ? 0 : -1))
            if (r7 > 0) goto L34
            r10 = r3[r0]
            double[][] r1 = r9.IsEnabledMessageCompanion
            r0 = r1[r0]
            r7 = r0[r2]
            r0 = r1[r4]
            r1 = r0[r2]
            double r1 = r1 - r7
            double r5 = r5 - r10
            double r1 = r1 / r5
            return r1
        L34:
            r0 = r4
            goto L16
        L36:
            r10 = 0
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.LinearCurveFit.ColorUtils(double):double");
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double[] ColorUtils() {
        return this.IsEnabledMessage;
    }
}
