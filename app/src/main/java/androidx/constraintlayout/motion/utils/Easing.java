package androidx.constraintlayout.motion.utils;

import com.google.firebase.remoteconfig.FirebaseRemoteConfig;

/* JADX INFO: loaded from: classes2.dex */
public class Easing {
    static Easing ColorUtils = new Easing();
    public static String[] FlutterError = {"standard", "accelerate", "decelerate", "linear"};
    String IsEnabledMessageCompanion = "identity";

    public double ColorUtilsCompanion(double d) {
        return d;
    }

    public double FlutterError(double d) {
        return 1.0d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static androidx.constraintlayout.motion.utils.Easing FlutterError(java.lang.String r4) {
        /*
            if (r4 != 0) goto L4
            r4 = 0
            return r4
        L4:
            java.lang.String r0 = "cubic"
            boolean r0 = r4.startsWith(r0)
            if (r0 == 0) goto L12
            androidx.constraintlayout.motion.utils.Easing$CubicEasing r0 = new androidx.constraintlayout.motion.utils.Easing$CubicEasing
            r0.<init>(r4)
            return r0
        L12:
            r4.hashCode()
            int r0 = r4.hashCode()
            r1 = 3
            r2 = 2
            r3 = 1
            switch(r0) {
                case -1354466595: goto L3e;
                case -1263948740: goto L34;
                case -1102672091: goto L2a;
                case 1312628413: goto L20;
                default: goto L1f;
            }
        L1f:
            goto L48
        L20:
            java.lang.String r0 = "standard"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L48
            r4 = r1
            goto L49
        L2a:
            java.lang.String r0 = "linear"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L48
            r4 = r2
            goto L49
        L34:
            java.lang.String r0 = "decelerate"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L48
            r4 = r3
            goto L49
        L3e:
            java.lang.String r0 = "accelerate"
            boolean r4 = r4.equals(r0)
            if (r4 == 0) goto L48
            r4 = 0
            goto L49
        L48:
            r4 = -1
        L49:
            if (r4 == 0) goto L71
            if (r4 == r3) goto L69
            if (r4 == r2) goto L61
            if (r4 == r1) goto L59
            java.lang.String[] r4 = androidx.constraintlayout.motion.utils.Easing.FlutterError
            java.util.Arrays.toString(r4)
            androidx.constraintlayout.motion.utils.Easing r4 = androidx.constraintlayout.motion.utils.Easing.ColorUtils
            return r4
        L59:
            androidx.constraintlayout.motion.utils.Easing$CubicEasing r4 = new androidx.constraintlayout.motion.utils.Easing$CubicEasing
            java.lang.String r0 = "cubic(0.4, 0.0, 0.2, 1)"
            r4.<init>(r0)
            return r4
        L61:
            androidx.constraintlayout.motion.utils.Easing$CubicEasing r4 = new androidx.constraintlayout.motion.utils.Easing$CubicEasing
            java.lang.String r0 = "cubic(1, 1, 0, 0)"
            r4.<init>(r0)
            return r4
        L69:
            androidx.constraintlayout.motion.utils.Easing$CubicEasing r4 = new androidx.constraintlayout.motion.utils.Easing$CubicEasing
            java.lang.String r0 = "cubic(0.0, 0.0, 0.2, 0.95)"
            r4.<init>(r0)
            return r4
        L71:
            androidx.constraintlayout.motion.utils.Easing$CubicEasing r4 = new androidx.constraintlayout.motion.utils.Easing$CubicEasing
            java.lang.String r0 = "cubic(0.4, 0.05, 0.8, 0.7)"
            r4.<init>(r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.constraintlayout.motion.utils.Easing.FlutterError(java.lang.String):androidx.constraintlayout.motion.utils.Easing");
    }

    static class CubicEasing extends Easing {
        private static double ToggleMessage = 0.01d;
        private static double WakelockPlusApi = 1.0E-4d;
        double ColorUtilsCompanion;
        double IsEnabledMessage;
        double Messages_gKt;
        double WakelockPlusApiCompanion;

        CubicEasing(String str) {
            this.IsEnabledMessageCompanion = str;
            int iIndexOf = str.indexOf(40);
            int iIndexOf2 = str.indexOf(44, iIndexOf);
            this.IsEnabledMessage = Double.parseDouble(str.substring(iIndexOf + 1, iIndexOf2).trim());
            int i = iIndexOf2 + 1;
            int iIndexOf3 = str.indexOf(44, i);
            this.Messages_gKt = Double.parseDouble(str.substring(i, iIndexOf3).trim());
            int i2 = iIndexOf3 + 1;
            int iIndexOf4 = str.indexOf(44, i2);
            this.ColorUtilsCompanion = Double.parseDouble(str.substring(i2, iIndexOf4).trim());
            int i3 = iIndexOf4 + 1;
            this.WakelockPlusApiCompanion = Double.parseDouble(str.substring(i3, str.indexOf(41, i3)).trim());
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        public final double FlutterError(double d) {
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > WakelockPlusApi) {
                d2 *= 0.5d;
                d3 = IsEnabledMessage(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double d5 = d3 + d2;
            return (ColorUtils(d5) - ColorUtils(d4)) / (IsEnabledMessage(d5) - IsEnabledMessage(d4));
        }

        @Override // androidx.constraintlayout.motion.utils.Easing
        public final double ColorUtilsCompanion(double d) {
            if (d <= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                return FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            }
            if (d >= 1.0d) {
                return 1.0d;
            }
            double d2 = 0.5d;
            double d3 = 0.5d;
            while (d2 > ToggleMessage) {
                d2 *= 0.5d;
                d3 = IsEnabledMessage(d3) < d ? d3 + d2 : d3 - d2;
            }
            double d4 = d3 - d2;
            double dIsEnabledMessage = IsEnabledMessage(d4);
            double d5 = d3 + d2;
            double dIsEnabledMessage2 = IsEnabledMessage(d5);
            double dColorUtils = ColorUtils(d4);
            return (((ColorUtils(d5) - dColorUtils) * (d - dIsEnabledMessage)) / (dIsEnabledMessage2 - dIsEnabledMessage)) + dColorUtils;
        }

        private double ColorUtils(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.Messages_gKt * d2 * d3 * d) + (this.WakelockPlusApiCompanion * d3 * d * d) + (d * d * d);
        }

        private double IsEnabledMessage(double d) {
            double d2 = 1.0d - d;
            double d3 = 3.0d * d2;
            return (this.IsEnabledMessage * d2 * d3 * d) + (this.ColorUtilsCompanion * d3 * d * d) + (d * d * d);
        }
    }

    public String toString() {
        return this.IsEnabledMessageCompanion;
    }
}
