package androidx.constraintlayout.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
class ArcCurveFit extends CurveFit {
    Arc[] ColorUtilsCompanion;
    private final double[] IsEnabledMessageCompanion;

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void ColorUtilsCompanion(double d, double[] dArr) {
        if (d < this.ColorUtilsCompanion[0].Messages_gKt) {
            d = this.ColorUtilsCompanion[0].Messages_gKt;
        }
        Arc[] arcArr = this.ColorUtilsCompanion;
        if (d > arcArr[arcArr.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0) {
            Arc[] arcArr2 = this.ColorUtilsCompanion;
            d = arcArr2[arcArr2.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        int i = 0;
        while (true) {
            Arc[] arcArr3 = this.ColorUtilsCompanion;
            if (i >= arcArr3.length) {
                return;
            }
            if (d <= arcArr3[i].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                if (this.ColorUtilsCompanion[i].ColorUtilsCompanion) {
                    dArr[0] = this.ColorUtilsCompanion[i].IsEnabledMessage(d);
                    dArr[1] = this.ColorUtilsCompanion[i].ColorUtils(d);
                    return;
                }
                this.ColorUtilsCompanion[i].IsEnabledMessageCompanion(d);
                Arc arc = this.ColorUtilsCompanion[i];
                dArr[0] = arc.WakelockPlusApiCompanion + (arc.IsEnabledMessageCompanion * arc.ArtificialStackFrames);
                Arc arc2 = this.ColorUtilsCompanion[i];
                dArr[1] = arc2.ToggleMessage + (arc2.IsEnabledMessage * arc2.WakelockPlusApiCompanionExternalSyntheticLambda1);
                return;
            }
            i++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void IsEnabledMessageCompanion(double d, float[] fArr) {
        if (d < this.ColorUtilsCompanion[0].Messages_gKt) {
            d = this.ColorUtilsCompanion[0].Messages_gKt;
        } else {
            Arc[] arcArr = this.ColorUtilsCompanion;
            if (d > arcArr[arcArr.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                Arc[] arcArr2 = this.ColorUtilsCompanion;
                d = arcArr2[arcArr2.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        }
        int i = 0;
        while (true) {
            Arc[] arcArr3 = this.ColorUtilsCompanion;
            if (i >= arcArr3.length) {
                return;
            }
            if (d <= arcArr3[i].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                if (this.ColorUtilsCompanion[i].ColorUtilsCompanion) {
                    fArr[0] = (float) this.ColorUtilsCompanion[i].IsEnabledMessage(d);
                    fArr[1] = (float) this.ColorUtilsCompanion[i].ColorUtils(d);
                    return;
                }
                this.ColorUtilsCompanion[i].IsEnabledMessageCompanion(d);
                Arc arc = this.ColorUtilsCompanion[i];
                fArr[0] = (float) (arc.WakelockPlusApiCompanion + (arc.IsEnabledMessageCompanion * arc.ArtificialStackFrames));
                Arc arc2 = this.ColorUtilsCompanion[i];
                fArr[1] = (float) (arc2.ToggleMessage + (arc2.IsEnabledMessage * arc2.WakelockPlusApiCompanionExternalSyntheticLambda1));
                return;
            }
            i++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final void FlutterError(double d, double[] dArr) {
        if (d < this.ColorUtilsCompanion[0].Messages_gKt) {
            d = this.ColorUtilsCompanion[0].Messages_gKt;
        } else {
            Arc[] arcArr = this.ColorUtilsCompanion;
            if (d > arcArr[arcArr.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                Arc[] arcArr2 = this.ColorUtilsCompanion;
                d = arcArr2[arcArr2.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        }
        int i = 0;
        while (true) {
            Arc[] arcArr3 = this.ColorUtilsCompanion;
            if (i >= arcArr3.length) {
                return;
            }
            if (d <= arcArr3[i].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                if (this.ColorUtilsCompanion[i].ColorUtilsCompanion) {
                    dArr[0] = this.ColorUtilsCompanion[i].WakelockPlusApiCompanion;
                    dArr[1] = this.ColorUtilsCompanion[i].ToggleMessage;
                    return;
                }
                this.ColorUtilsCompanion[i].IsEnabledMessageCompanion(d);
                dArr[0] = this.ColorUtilsCompanion[i].FlutterError();
                Arc arc = this.ColorUtilsCompanion[i];
                double d2 = arc.IsEnabledMessageCompanion;
                double d3 = arc.WakelockPlusApiCompanionExternalSyntheticLambda1;
                double d4 = (-arc.IsEnabledMessage) * arc.ArtificialStackFrames;
                double dHypot = arc.ColorUtils / Math.hypot(d2 * d3, d4);
                dArr[1] = arc.WakelockPlusApiCodec ? (-d4) * dHypot : d4 * dHypot;
                return;
            }
            i++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double FlutterError(double d) {
        int i = 0;
        if (d < this.ColorUtilsCompanion[0].Messages_gKt) {
            d = this.ColorUtilsCompanion[0].Messages_gKt;
        } else {
            if (d > this.ColorUtilsCompanion[r0.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                d = this.ColorUtilsCompanion[r5.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0;
            }
        }
        while (true) {
            Arc[] arcArr = this.ColorUtilsCompanion;
            if (i >= arcArr.length) {
                return Double.NaN;
            }
            if (d <= arcArr[i].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                if (this.ColorUtilsCompanion[i].ColorUtilsCompanion) {
                    return this.ColorUtilsCompanion[i].IsEnabledMessage(d);
                }
                this.ColorUtilsCompanion[i].IsEnabledMessageCompanion(d);
                Arc arc = this.ColorUtilsCompanion[i];
                return arc.WakelockPlusApiCompanion + (arc.IsEnabledMessageCompanion * arc.ArtificialStackFrames);
            }
            i++;
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double ColorUtils(double d) {
        int i = 0;
        if (d < this.ColorUtilsCompanion[0].Messages_gKt) {
            d = this.ColorUtilsCompanion[0].Messages_gKt;
        }
        if (d > this.ColorUtilsCompanion[r0.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0) {
            d = this.ColorUtilsCompanion[r5.length - 1].WakelockPlusApiCompanionExternalSyntheticLambda0;
        }
        while (true) {
            Arc[] arcArr = this.ColorUtilsCompanion;
            if (i >= arcArr.length) {
                return Double.NaN;
            }
            if (d <= arcArr[i].WakelockPlusApiCompanionExternalSyntheticLambda0) {
                if (!this.ColorUtilsCompanion[i].ColorUtilsCompanion) {
                    this.ColorUtilsCompanion[i].IsEnabledMessageCompanion(d);
                    return this.ColorUtilsCompanion[i].FlutterError();
                }
                return this.ColorUtilsCompanion[i].WakelockPlusApiCompanion;
            }
            i++;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public ArcCurveFit(int[] r25, double[] r26, double[][] r27) {
        /*
            r24 = this;
            r0 = r24
            r1 = r26
            r24.<init>()
            r0.IsEnabledMessageCompanion = r1
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc[] r2 = new androidx.constraintlayout.motion.utils.ArcCurveFit.Arc[r2]
            r0.ColorUtilsCompanion = r2
            r2 = 0
            r4 = r2
            r5 = r3
            r6 = r5
        L14:
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc[] r7 = r0.ColorUtilsCompanion
            int r8 = r7.length
            if (r4 >= r8) goto L4c
            r8 = r25[r4]
            r9 = 3
            if (r8 == 0) goto L2c
            if (r8 == r3) goto L29
            r10 = 2
            if (r8 == r10) goto L27
            if (r8 != r9) goto L2d
            if (r6 != r3) goto L29
        L27:
            r5 = r10
            goto L2a
        L29:
            r5 = r3
        L2a:
            r6 = r5
            goto L2d
        L2c:
            r5 = r9
        L2d:
            r10 = r1[r4]
            int r22 = r4 + 1
            r12 = r1[r22]
            r8 = r27[r4]
            r14 = r8[r2]
            r16 = r8[r3]
            r8 = r27[r22]
            androidx.constraintlayout.motion.utils.ArcCurveFit$Arc r23 = new androidx.constraintlayout.motion.utils.ArcCurveFit$Arc
            r18 = r8[r2]
            r20 = r8[r3]
            r8 = r23
            r9 = r5
            r8.<init>(r9, r10, r12, r14, r16, r18, r20)
            r7[r4] = r23
            r4 = r22
            goto L14
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.ArcCurveFit.<init>(int[], double[], double[][]):void");
    }

    static class Arc {
        private static double[] ICustomTabsCallbackDefault = new double[91];
        double ArtificialStackFrames;
        double ColorUtils;
        boolean ColorUtilsCompanion;
        double CoroutineDebuggingKt;
        double FlutterError;
        double ICustomTabsCallback;
        double IsEnabledMessage;
        double IsEnabledMessageCompanion;
        double Messages_gKt;
        double ToggleMessage;
        double ToggleMessageCompanion;
        double[] WakelockPlusApi;
        boolean WakelockPlusApiCodec;
        double WakelockPlusApiCompanion;
        double WakelockPlusApiCompanionExternalSyntheticLambda0;
        double WakelockPlusApiCompanionExternalSyntheticLambda1;
        double WakelockPlusApiCompanioncodec2;
        double _CREATION;

        Arc(int i, double d, double d2, double d3, double d4, double d5, double d6) {
            double d7;
            double d8 = d3;
            this.ColorUtilsCompanion = false;
            int i2 = 1;
            this.WakelockPlusApiCodec = i == 1;
            this.Messages_gKt = d;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = d2;
            this.ToggleMessageCompanion = 1.0d / (d2 - d);
            if (3 == i) {
                this.ColorUtilsCompanion = true;
            }
            double d9 = d5 - d8;
            double d10 = d6 - d4;
            if (this.ColorUtilsCompanion || Math.abs(d9) < 0.001d || Math.abs(d10) < 0.001d) {
                this.ColorUtilsCompanion = true;
                this.WakelockPlusApiCompanioncodec2 = d8;
                this.CoroutineDebuggingKt = d5;
                this.ICustomTabsCallback = d4;
                this._CREATION = d6;
                double dHypot = Math.hypot(d10, d9);
                this.FlutterError = dHypot;
                this.ColorUtils = dHypot * this.ToggleMessageCompanion;
                double d11 = this.WakelockPlusApiCompanionExternalSyntheticLambda0 - this.Messages_gKt;
                this.WakelockPlusApiCompanion = d9 / d11;
                this.ToggleMessage = d10 / d11;
                return;
            }
            this.WakelockPlusApi = new double[101];
            boolean z = this.WakelockPlusApiCodec;
            this.IsEnabledMessageCompanion = ((double) (z ? -1 : 1)) * d9;
            this.IsEnabledMessage = d10 * ((double) (z ? 1 : -1));
            this.WakelockPlusApiCompanion = z ? d5 : d8;
            this.ToggleMessage = z ? d4 : d6;
            int i3 = 0;
            double dHypot2 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d12 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            double d13 = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            while (true) {
                double[] dArr = ICustomTabsCallbackDefault;
                if (i3 >= dArr.length) {
                    break;
                }
                double radians = Math.toRadians((((double) i3) * 90.0d) / ((double) (dArr.length - i2)));
                double dSin = Math.sin(radians) * d9;
                double dCos = Math.cos(radians) * (d4 - d6);
                if (i3 > 0) {
                    d7 = dSin;
                    dHypot2 += Math.hypot(dSin - d12, dCos - d13);
                    ICustomTabsCallbackDefault[i3] = dHypot2;
                } else {
                    d7 = dSin;
                }
                i3++;
                d12 = d7;
                d13 = dCos;
                i2 = 1;
            }
            this.FlutterError = dHypot2;
            int i4 = 0;
            while (true) {
                double[] dArr2 = ICustomTabsCallbackDefault;
                if (i4 >= dArr2.length) {
                    break;
                }
                dArr2[i4] = dArr2[i4] / dHypot2;
                i4++;
            }
            int i5 = 0;
            while (true) {
                double[] dArr3 = this.WakelockPlusApi;
                if (i5 >= dArr3.length) {
                    this.ColorUtils = this.FlutterError * this.ToggleMessageCompanion;
                    return;
                }
                double length = ((double) i5) / ((double) (dArr3.length - 1));
                int iBinarySearch = Arrays.binarySearch(ICustomTabsCallbackDefault, length);
                if (iBinarySearch >= 0) {
                    this.WakelockPlusApi[i5] = iBinarySearch / (ICustomTabsCallbackDefault.length - 1);
                } else if (iBinarySearch == -1) {
                    this.WakelockPlusApi[i5] = 0.0d;
                } else {
                    int i6 = -iBinarySearch;
                    int i7 = i6 - 2;
                    double[] dArr4 = ICustomTabsCallbackDefault;
                    double d14 = dArr4[i7];
                    this.WakelockPlusApi[i5] = (((double) i7) + ((length - d14) / (dArr4[i6 - 1] - d14))) / ((double) (dArr4.length - 1));
                }
                i5++;
            }
        }

        final void IsEnabledMessageCompanion(double d) {
            double dColorUtilsCompanion = ColorUtilsCompanion((this.WakelockPlusApiCodec ? this.WakelockPlusApiCompanionExternalSyntheticLambda0 - d : d - this.Messages_gKt) * this.ToggleMessageCompanion) * 1.5707963267948966d;
            this.ArtificialStackFrames = Math.sin(dColorUtilsCompanion);
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = Math.cos(dColorUtilsCompanion);
        }

        final double FlutterError() {
            double d = this.IsEnabledMessageCompanion * this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            double dHypot = this.ColorUtils / Math.hypot(d, (-this.IsEnabledMessage) * this.ArtificialStackFrames);
            if (this.WakelockPlusApiCodec) {
                d = -d;
            }
            return d * dHypot;
        }

        private double ColorUtilsCompanion(double d) {
            if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double[] dArr = this.WakelockPlusApi;
            double length = d * ((double) (dArr.length - 1));
            int i = (int) length;
            double d2 = dArr[i];
            return d2 + ((length - ((double) i)) * (dArr[i + 1] - d2));
        }

        public final double ColorUtils(double d) {
            double d2 = this.Messages_gKt;
            double d3 = this.ToggleMessageCompanion;
            double d4 = this.ICustomTabsCallback;
            return d4 + ((d - d2) * d3 * (this._CREATION - d4));
        }

        public final double IsEnabledMessage(double d) {
            double d2 = this.Messages_gKt;
            double d3 = this.ToggleMessageCompanion;
            double d4 = this.WakelockPlusApiCompanioncodec2;
            return d4 + ((d - d2) * d3 * (this.CoroutineDebuggingKt - d4));
        }
    }

    @Override // androidx.constraintlayout.motion.utils.CurveFit
    public final double[] ColorUtils() {
        return this.IsEnabledMessageCompanion;
    }
}
