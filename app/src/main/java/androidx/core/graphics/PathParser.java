package androidx.core.graphics;

import android.graphics.Path;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import io.ktor.util.date.GMTDateParser;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public final class PathParser {
    static float[] IsEnabledMessage(float[] fArr, int i) {
        if (i < 0) {
            throw new IllegalArgumentException();
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i, length);
        float[] fArr2 = new float[i];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    public static Path FlutterError(String str) {
        Path path = new Path();
        try {
            PathDataNode.ColorUtilsCompanion(ColorUtilsCompanion(str), path);
            return path;
        } catch (RuntimeException e) {
            StringBuilder sb = new StringBuilder("Error in parsing ");
            sb.append(str);
            throw new RuntimeException(sb.toString(), e);
        }
    }

    public static PathDataNode[] ColorUtilsCompanion(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        int i2 = 1;
        while (i2 < str.length()) {
            while (i2 < str.length()) {
                char cCharAt = str.charAt(i2);
                if (((cCharAt - 'A') * (cCharAt - 'Z') <= 0 || (cCharAt - 'a') * (cCharAt - 'z') <= 0) && cCharAt != 'e' && cCharAt != 'E') {
                    break;
                }
                i2++;
            }
            String strTrim = str.substring(i, i2).trim();
            if (!strTrim.isEmpty()) {
                arrayList.add(new PathDataNode(strTrim.charAt(0), IsEnabledMessage(strTrim)));
            }
            i = i2;
            i2++;
        }
        if (i2 - i == 1 && i < str.length()) {
            arrayList.add(new PathDataNode(str.charAt(i), new float[0]));
        }
        return (PathDataNode[]) arrayList.toArray(new PathDataNode[0]);
    }

    public static PathDataNode[] ColorUtils(PathDataNode[] pathDataNodeArr) {
        PathDataNode[] pathDataNodeArr2 = new PathDataNode[pathDataNodeArr.length];
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            pathDataNodeArr2[i] = new PathDataNode(pathDataNodeArr[i]);
        }
        return pathDataNodeArr2;
    }

    public static boolean ColorUtilsCompanion(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        if (pathDataNodeArr == null || pathDataNodeArr2 == null || pathDataNodeArr.length != pathDataNodeArr2.length) {
            return false;
        }
        for (int i = 0; i < pathDataNodeArr.length; i++) {
            if (pathDataNodeArr[i].IsEnabledMessageCompanion != pathDataNodeArr2[i].IsEnabledMessageCompanion || pathDataNodeArr[i].IsEnabledMessage.length != pathDataNodeArr2[i].IsEnabledMessage.length) {
                return false;
            }
        }
        return true;
    }

    public static void IsEnabledMessageCompanion(PathDataNode[] pathDataNodeArr, PathDataNode[] pathDataNodeArr2) {
        for (int i = 0; i < pathDataNodeArr2.length; i++) {
            pathDataNodeArr[i].IsEnabledMessageCompanion = pathDataNodeArr2[i].IsEnabledMessageCompanion;
            for (int i2 = 0; i2 < pathDataNodeArr2[i].IsEnabledMessage.length; i2++) {
                pathDataNodeArr[i].IsEnabledMessage[i2] = pathDataNodeArr2[i].IsEnabledMessage[i2];
            }
        }
    }

    static class ExtractFloatResult {
        int FlutterError;
        boolean IsEnabledMessage;

        ExtractFloatResult() {
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005c A[Catch: NumberFormatException -> 0x007f, LOOP:1: B:9:0x002b->B:29:0x005c, LOOP_END, TryCatch #0 {NumberFormatException -> 0x007f, blocks: (B:6:0x0011, B:8:0x0025, B:9:0x002b, B:11:0x0031, B:17:0x0041, B:29:0x005c, B:21:0x004a, B:24:0x0051, B:30:0x005f, B:32:0x0065, B:33:0x0071, B:36:0x0077, B:37:0x007a), top: B:44:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0065 A[Catch: NumberFormatException -> 0x007f, TryCatch #0 {NumberFormatException -> 0x007f, blocks: (B:6:0x0011, B:8:0x0025, B:9:0x002b, B:11:0x0031, B:17:0x0041, B:29:0x005c, B:21:0x004a, B:24:0x0051, B:30:0x005f, B:32:0x0065, B:33:0x0071, B:36:0x0077, B:37:0x007a), top: B:44:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0075 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x005f A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static float[] IsEnabledMessage(java.lang.String r13) {
        /*
            r0 = 0
            char r1 = r13.charAt(r0)
            r2 = 122(0x7a, float:1.71E-43)
            if (r1 == r2) goto L99
            char r1 = r13.charAt(r0)
            r2 = 90
            if (r1 == r2) goto L99
            int r1 = r13.length()     // Catch: java.lang.NumberFormatException -> L7f
            float[] r1 = new float[r1]     // Catch: java.lang.NumberFormatException -> L7f
            androidx.core.graphics.PathParser$ExtractFloatResult r2 = new androidx.core.graphics.PathParser$ExtractFloatResult     // Catch: java.lang.NumberFormatException -> L7f
            r2.<init>()     // Catch: java.lang.NumberFormatException -> L7f
            int r3 = r13.length()     // Catch: java.lang.NumberFormatException -> L7f
            r4 = 1
            r6 = r0
            r5 = r4
        L23:
            if (r5 >= r3) goto L7a
            r2.IsEnabledMessage = r0     // Catch: java.lang.NumberFormatException -> L7f
            r8 = r0
            r9 = r8
            r10 = r9
            r7 = r5
        L2b:
            int r11 = r13.length()     // Catch: java.lang.NumberFormatException -> L7f
            if (r7 >= r11) goto L5f
            char r11 = r13.charAt(r7)     // Catch: java.lang.NumberFormatException -> L7f
            r12 = 32
            if (r11 == r12) goto L58
            r12 = 69
            if (r11 == r12) goto L56
            r12 = 101(0x65, float:1.42E-43)
            if (r11 == r12) goto L56
            switch(r11) {
                case 44: goto L58;
                case 45: goto L4d;
                case 46: goto L45;
                default: goto L44;
            }     // Catch: java.lang.NumberFormatException -> L7f
        L44:
            goto L54
        L45:
            if (r8 != 0) goto L4a
            r9 = r0
            r8 = r4
            goto L5a
        L4a:
            r2.IsEnabledMessage = r4     // Catch: java.lang.NumberFormatException -> L7f
            goto L58
        L4d:
            if (r7 == r5) goto L54
            if (r9 != 0) goto L54
            r2.IsEnabledMessage = r4     // Catch: java.lang.NumberFormatException -> L7f
            goto L58
        L54:
            r9 = r0
            goto L5a
        L56:
            r9 = r4
            goto L5a
        L58:
            r9 = r0
            r10 = r4
        L5a:
            if (r10 != 0) goto L5f
            int r7 = r7 + 1
            goto L2b
        L5f:
            r2.FlutterError = r7     // Catch: java.lang.NumberFormatException -> L7f
            int r7 = r2.FlutterError     // Catch: java.lang.NumberFormatException -> L7f
            if (r5 >= r7) goto L71
            java.lang.String r5 = r13.substring(r5, r7)     // Catch: java.lang.NumberFormatException -> L7f
            float r5 = java.lang.Float.parseFloat(r5)     // Catch: java.lang.NumberFormatException -> L7f
            r1[r6] = r5     // Catch: java.lang.NumberFormatException -> L7f
            int r6 = r6 + 1
        L71:
            boolean r5 = r2.IsEnabledMessage     // Catch: java.lang.NumberFormatException -> L7f
            if (r5 == 0) goto L77
            r5 = r7
            goto L23
        L77:
            int r5 = r7 + 1
            goto L23
        L7a:
            float[] r13 = IsEnabledMessage(r1, r6)     // Catch: java.lang.NumberFormatException -> L7f
            return r13
        L7f:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "error in parsing \""
            r1.<init>(r2)
            r1.append(r13)
            java.lang.String r13 = "\""
            r1.append(r13)
            java.lang.RuntimeException r13 = new java.lang.RuntimeException
            java.lang.String r1 = r1.toString()
            r13.<init>(r1, r0)
            throw r13
        L99:
            float[] r13 = new float[r0]
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.core.graphics.PathParser.IsEnabledMessage(java.lang.String):float[]");
    }

    public static void ColorUtilsCompanion(PathDataNode[] pathDataNodeArr, Path path) {
        float[] fArr = new float[6];
        char c = GMTDateParser.MINUTES;
        for (PathDataNode pathDataNode : pathDataNodeArr) {
            PathDataNode.IsEnabledMessage(path, fArr, c, pathDataNode.IsEnabledMessageCompanion, pathDataNode.IsEnabledMessage);
            c = pathDataNode.IsEnabledMessageCompanion;
        }
    }

    public static class PathDataNode {
        public final float[] IsEnabledMessage;
        public char IsEnabledMessageCompanion;

        PathDataNode(char c, float[] fArr) {
            this.IsEnabledMessageCompanion = c;
            this.IsEnabledMessage = fArr;
        }

        PathDataNode(PathDataNode pathDataNode) {
            this.IsEnabledMessageCompanion = pathDataNode.IsEnabledMessageCompanion;
            float[] fArr = pathDataNode.IsEnabledMessage;
            this.IsEnabledMessage = PathParser.IsEnabledMessage(fArr, fArr.length);
        }

        @Deprecated
        public static void ColorUtilsCompanion(PathDataNode[] pathDataNodeArr, Path path) {
            PathParser.ColorUtilsCompanion(pathDataNodeArr, path);
        }

        private static void ColorUtilsCompanion(Path path, float f, float f2, float f3, float f4, float f5, float f6, float f7, boolean z, boolean z2) {
            double d;
            double d2;
            float f8 = f;
            float f9 = f5;
            float f10 = f6;
            float f11 = f7;
            while (true) {
                double radians = Math.toRadians(f11);
                double dCos = Math.cos(radians);
                double dSin = Math.sin(radians);
                double d3 = f8;
                double d4 = f2;
                double d5 = f9;
                double d6 = ((d3 * dCos) + (d4 * dSin)) / d5;
                double d7 = f10;
                double d8 = ((((double) (-f8)) * dSin) + (d4 * dCos)) / d7;
                float f12 = f10;
                double d9 = f4;
                double d10 = ((((double) f3) * dCos) + (d9 * dSin)) / d5;
                double d11 = ((((double) (-f3)) * dSin) + (d9 * dCos)) / d7;
                double d12 = d6 - d10;
                double d13 = d8 - d11;
                double d14 = (d6 + d10) / 2.0d;
                double d15 = (d8 + d11) / 2.0d;
                double d16 = (d12 * d12) + (d13 * d13);
                if (d16 == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    return;
                }
                double d17 = (1.0d / d16) - 0.25d;
                if (d17 < FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE) {
                    float fSqrt = (float) (Math.sqrt(d16) / 1.99999d);
                    f9 *= fSqrt;
                    f10 = f12 * fSqrt;
                    f8 = f;
                    f11 = f7;
                } else {
                    double dSqrt = Math.sqrt(d17);
                    double d18 = d12 * dSqrt;
                    double d19 = dSqrt * d13;
                    if (z == z2) {
                        d = d14 - d19;
                        d2 = d15 + d18;
                    } else {
                        d = d14 + d19;
                        d2 = d15 - d18;
                    }
                    double dAtan2 = Math.atan2(d8 - d2, d6 - d);
                    double dAtan22 = Math.atan2(d11 - d2, d10 - d) - dAtan2;
                    if (z2 != (dAtan22 >= FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE)) {
                        dAtan22 = dAtan22 > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? dAtan22 - 6.283185307179586d : dAtan22 + 6.283185307179586d;
                    }
                    double d20 = d * d5;
                    double d21 = d2 * d7;
                    ColorUtils(path, (d20 * dCos) - (d21 * dSin), (d20 * dSin) + (d21 * dCos), d5, d7, d3, d4, radians, dAtan2, dAtan22);
                    return;
                }
            }
        }

        private static void ColorUtils(Path path, double d, double d2, double d3, double d4, double d5, double d6, double d7, double d8, double d9) {
            double d10 = d3;
            int iCeil = (int) Math.ceil(Math.abs((d9 * 4.0d) / 3.141592653589793d));
            double dCos = Math.cos(d7);
            double dSin = Math.sin(d7);
            double dCos2 = Math.cos(d8);
            double dSin2 = Math.sin(d8);
            double d11 = -d10;
            double d12 = d11 * dCos;
            double d13 = d4 * dSin;
            double d14 = d11 * dSin;
            double d15 = d4 * dCos;
            double d16 = d9 / ((double) iCeil);
            double d17 = d6;
            double d18 = (dSin2 * d12) - (dCos2 * d13);
            double d19 = (dSin2 * d14) + (dCos2 * d15);
            double d20 = d8;
            int i = 0;
            double d21 = d5;
            while (i < iCeil) {
                double d22 = d20 + d16;
                double dSin3 = Math.sin(d22);
                double dCos3 = Math.cos(d22);
                double d23 = d16;
                double d24 = (d + ((d10 * dCos) * dCos3)) - (d13 * dSin3);
                double d25 = d2 + (d10 * dSin * dCos3) + (d15 * dSin3);
                double d26 = (d12 * dSin3) - (d13 * dCos3);
                double d27 = (dSin3 * d14) + (dCos3 * d15);
                double d28 = d22 - d20;
                double dTan = Math.tan(d28 / 2.0d);
                double dSin4 = (Math.sin(d28) * (Math.sqrt(((dTan * 3.0d) * dTan) + 4.0d) - 1.0d)) / 3.0d;
                path.rLineTo(0.0f, 0.0f);
                path.cubicTo((float) (d21 + (d18 * dSin4)), (float) (d17 + (d19 * dSin4)), (float) (d24 - (dSin4 * d26)), (float) (d25 - (dSin4 * d27)), (float) d24, (float) d25);
                i++;
                d17 = d25;
                d21 = d24;
                dSin = dSin;
                d20 = d22;
                d19 = d27;
                iCeil = iCeil;
                d18 = d26;
                dCos = dCos;
                d10 = d3;
                d16 = d23;
            }
        }

        static /* synthetic */ void IsEnabledMessage(Path path, float[] fArr, char c, char c2, float[] fArr2) {
            int i;
            int i2;
            int i3;
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            char c3 = c2;
            boolean z = false;
            float f9 = fArr[0];
            float f10 = fArr[1];
            float f11 = fArr[2];
            float f12 = fArr[3];
            float f13 = fArr[4];
            float f14 = fArr[5];
            switch (c3) {
                case 'A':
                case 'a':
                    i2 = 7;
                    i = i2;
                    break;
                case 'C':
                case 'c':
                    i2 = 6;
                    i = i2;
                    break;
                case 'H':
                case 'V':
                case 'h':
                case 'v':
                    i = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i = 4;
                    break;
                case 'Z':
                case 'z':
                    path.close();
                    path.moveTo(f13, f14);
                    f9 = f13;
                    f11 = f9;
                    f10 = f14;
                    f12 = f10;
                default:
                    i = 2;
                    break;
            }
            float f15 = f9;
            float f16 = f10;
            float f17 = f13;
            float f18 = f14;
            int i4 = 0;
            char c4 = c;
            while (i4 < fArr2.length) {
                if (c3 != 'A') {
                    if (c3 == 'C') {
                        i3 = i4;
                        int i5 = i3 + 2;
                        int i6 = i3 + 3;
                        int i7 = i3 + 4;
                        int i8 = i3 + 5;
                        path.cubicTo(fArr2[i3], fArr2[i3 + 1], fArr2[i5], fArr2[i6], fArr2[i7], fArr2[i8]);
                        f15 = fArr2[i7];
                        float f19 = fArr2[i8];
                        float f20 = fArr2[i5];
                        float f21 = fArr2[i6];
                        f16 = f19;
                        f12 = f21;
                        f11 = f20;
                    } else if (c3 == 'H') {
                        i3 = i4;
                        path.lineTo(fArr2[i3], f16);
                        f15 = fArr2[i3];
                    } else if (c3 == 'Q') {
                        i3 = i4;
                        int i9 = i3 + 1;
                        int i10 = i3 + 2;
                        int i11 = i3 + 3;
                        path.quadTo(fArr2[i3], fArr2[i9], fArr2[i10], fArr2[i11]);
                        float f22 = fArr2[i3];
                        float f23 = fArr2[i9];
                        f15 = fArr2[i10];
                        f16 = fArr2[i11];
                        f11 = f22;
                        f12 = f23;
                    } else if (c3 == 'V') {
                        i3 = i4;
                        path.lineTo(f15, fArr2[i3]);
                        f16 = fArr2[i3];
                    } else if (c3 != 'a') {
                        if (c3 != 'c') {
                            if (c3 == 'h') {
                                path.rLineTo(fArr2[i4], 0.0f);
                                f15 += fArr2[i4];
                            } else if (c3 != 'q') {
                                if (c3 == 'v') {
                                    path.rLineTo(0.0f, fArr2[i4]);
                                    f4 = fArr2[i4];
                                } else if (c3 == 'L') {
                                    int i12 = i4 + 1;
                                    path.lineTo(fArr2[i4], fArr2[i12]);
                                    f15 = fArr2[i4];
                                    f16 = fArr2[i12];
                                } else if (c3 == 'M') {
                                    f15 = fArr2[i4];
                                    f16 = fArr2[i4 + 1];
                                    if (i4 > 0) {
                                        path.lineTo(f15, f16);
                                    } else {
                                        path.moveTo(f15, f16);
                                        i3 = i4;
                                        f18 = f16;
                                        f17 = f15;
                                    }
                                } else if (c3 == 'S') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f15 = (f15 * 2.0f) - f11;
                                        f16 = (f16 * 2.0f) - f12;
                                    }
                                    float f24 = f15;
                                    int i13 = i4 + 1;
                                    int i14 = i4 + 2;
                                    int i15 = i4 + 3;
                                    path.cubicTo(f24, f16, fArr2[i4], fArr2[i13], fArr2[i14], fArr2[i15]);
                                    f = fArr2[i4];
                                    f2 = fArr2[i13];
                                    f15 = fArr2[i14];
                                    f16 = fArr2[i15];
                                    f11 = f;
                                    f12 = f2;
                                } else if (c3 == 'T') {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f15 = (f15 * 2.0f) - f11;
                                        f16 = (f16 * 2.0f) - f12;
                                    }
                                    int i16 = i4 + 1;
                                    path.quadTo(f15, f16, fArr2[i4], fArr2[i16]);
                                    i3 = i4;
                                    f12 = f16;
                                    f11 = f15;
                                    f15 = fArr2[i4];
                                    f16 = fArr2[i16];
                                } else if (c3 == 'l') {
                                    int i17 = i4 + 1;
                                    path.rLineTo(fArr2[i4], fArr2[i17]);
                                    f15 += fArr2[i4];
                                    f4 = fArr2[i17];
                                } else if (c3 == 'm') {
                                    float f25 = fArr2[i4];
                                    f15 += f25;
                                    float f26 = fArr2[i4 + 1];
                                    f16 += f26;
                                    if (i4 > 0) {
                                        path.rLineTo(f25, f26);
                                    } else {
                                        path.rMoveTo(f25, f26);
                                        i3 = i4;
                                        f18 = f16;
                                        f17 = f15;
                                    }
                                } else if (c3 == 's') {
                                    if (c4 == 'c' || c4 == 's' || c4 == 'C' || c4 == 'S') {
                                        f5 = f15 - f11;
                                        f6 = f16 - f12;
                                    } else {
                                        f5 = 0.0f;
                                        f6 = 0.0f;
                                    }
                                    int i18 = i4 + 1;
                                    int i19 = i4 + 2;
                                    int i20 = i4 + 3;
                                    path.rCubicTo(f5, f6, fArr2[i4], fArr2[i18], fArr2[i19], fArr2[i20]);
                                    f = fArr2[i4] + f15;
                                    f2 = fArr2[i18] + f16;
                                    f15 += fArr2[i19];
                                    f3 = fArr2[i20];
                                } else if (c3 == 't') {
                                    if (c4 == 'q' || c4 == 't' || c4 == 'Q' || c4 == 'T') {
                                        f7 = f15 - f11;
                                        f8 = f16 - f12;
                                    } else {
                                        f8 = 0.0f;
                                        f7 = 0.0f;
                                    }
                                    int i21 = i4 + 1;
                                    path.rQuadTo(f7, f8, fArr2[i4], fArr2[i21]);
                                    float f27 = f7 + f15;
                                    f12 = f8 + f16;
                                    f15 = fArr2[i4] + f15;
                                    f16 = fArr2[i21] + f16;
                                    f11 = f27;
                                }
                                f16 += f4;
                            } else {
                                int i22 = i4 + 1;
                                int i23 = i4 + 2;
                                int i24 = i4 + 3;
                                path.rQuadTo(fArr2[i4], fArr2[i22], fArr2[i23], fArr2[i24]);
                                f = fArr2[i4] + f15;
                                f2 = fArr2[i22] + f16;
                                f15 += fArr2[i23];
                                f3 = fArr2[i24];
                            }
                            i3 = i4;
                        } else {
                            int i25 = i4 + 2;
                            int i26 = i4 + 3;
                            int i27 = i4 + 4;
                            int i28 = i4 + 5;
                            path.rCubicTo(fArr2[i4], fArr2[i4 + 1], fArr2[i25], fArr2[i26], fArr2[i27], fArr2[i28]);
                            f = fArr2[i25] + f15;
                            f2 = fArr2[i26] + f16;
                            f15 += fArr2[i27];
                            f3 = fArr2[i28];
                        }
                        f16 += f3;
                        f11 = f;
                        f12 = f2;
                        i3 = i4;
                    } else {
                        int i29 = i4 + 5;
                        int i30 = i4 + 6;
                        i3 = i4;
                        ColorUtilsCompanion(path, f15, f16, fArr2[i29] + f15, fArr2[i30] + f16, fArr2[i4], fArr2[i4 + 1], fArr2[i4 + 2], fArr2[i4 + 3] != 0.0f, fArr2[i4 + 4] != 0.0f);
                        f15 += fArr2[i29];
                        f16 += fArr2[i30];
                    }
                    i4 = i3 + i;
                    c4 = c2;
                    c3 = c4;
                    z = false;
                } else {
                    i3 = i4;
                    int i31 = i3 + 5;
                    int i32 = i3 + 6;
                    ColorUtilsCompanion(path, f15, f16, fArr2[i31], fArr2[i32], fArr2[i3], fArr2[i3 + 1], fArr2[i3 + 2], fArr2[i3 + 3] != 0.0f, fArr2[i3 + 4] != 0.0f);
                    f15 = fArr2[i31];
                    f16 = fArr2[i32];
                }
                f12 = f16;
                f11 = f15;
                i4 = i3 + i;
                c4 = c2;
                c3 = c4;
                z = false;
            }
            fArr[z ? 1 : 0] = f15;
            fArr[1] = f16;
            fArr[2] = f11;
            fArr[3] = f12;
            fArr[4] = f17;
            fArr[5] = f18;
        }
    }

    private PathParser() {
    }
}
