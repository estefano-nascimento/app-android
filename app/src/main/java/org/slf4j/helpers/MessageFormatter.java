package org.slf4j.helpers;

import com.google.maps.android.BuildConfig;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public final class MessageFormatter {
    public static final FormattingTuple FlutterError(String str, Object obj, Object obj2) {
        return ColorUtils(str, new Object[]{obj, obj2});
    }

    private static void ColorUtilsCompanion(StringBuilder sb, Object obj, Map<Object[], Object> map) {
        if (obj == null) {
            sb.append(BuildConfig.TRAVIS);
            return;
        }
        if (!obj.getClass().isArray()) {
            ColorUtils(sb, obj);
            return;
        }
        if (obj instanceof boolean[]) {
            ColorUtilsCompanion(sb, (boolean[]) obj);
            return;
        }
        if (obj instanceof byte[]) {
            IsEnabledMessageCompanion(sb, (byte[]) obj);
            return;
        }
        if (obj instanceof char[]) {
            ColorUtilsCompanion(sb, (char[]) obj);
            return;
        }
        if (obj instanceof short[]) {
            FlutterError(sb, (short[]) obj);
            return;
        }
        if (obj instanceof int[]) {
            IsEnabledMessage(sb, (int[]) obj);
            return;
        }
        if (obj instanceof long[]) {
            ColorUtilsCompanion(sb, (long[]) obj);
            return;
        }
        if (obj instanceof float[]) {
            ColorUtilsCompanion(sb, (float[]) obj);
        } else if (obj instanceof double[]) {
            ColorUtils(sb, (double[]) obj);
        } else {
            ColorUtilsCompanion(sb, (Object[]) obj, map);
        }
    }

    private static void ColorUtils(StringBuilder sb, Object obj) {
        try {
            sb.append(obj.toString());
        } catch (Throwable th) {
            StringBuilder sb2 = new StringBuilder("SLF4J: Failed toString() invocation on an object of type [");
            sb2.append(obj.getClass().getName());
            sb2.append("]");
            Util.FlutterError(sb2.toString(), th);
            sb.append("[FAILED toString()]");
        }
    }

    private static void ColorUtilsCompanion(StringBuilder sb, Object[] objArr, Map<Object[], Object> map) {
        sb.append('[');
        if (!map.containsKey(objArr)) {
            map.put(objArr, null);
            int length = objArr.length;
            for (int i = 0; i < length; i++) {
                ColorUtilsCompanion(sb, objArr[i], map);
                if (i != length - 1) {
                    sb.append(", ");
                }
            }
            map.remove(objArr);
        } else {
            sb.append("...");
        }
        sb.append(']');
    }

    private static void ColorUtilsCompanion(StringBuilder sb, boolean[] zArr) {
        sb.append('[');
        int length = zArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(zArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void IsEnabledMessageCompanion(StringBuilder sb, byte[] bArr) {
        sb.append('[');
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            sb.append((int) bArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void ColorUtilsCompanion(StringBuilder sb, char[] cArr) {
        sb.append('[');
        int length = cArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(cArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void FlutterError(StringBuilder sb, short[] sArr) {
        sb.append('[');
        int length = sArr.length;
        for (int i = 0; i < length; i++) {
            sb.append((int) sArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void IsEnabledMessage(StringBuilder sb, int[] iArr) {
        sb.append('[');
        int length = iArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(iArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void ColorUtilsCompanion(StringBuilder sb, long[] jArr) {
        sb.append('[');
        int length = jArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(jArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void ColorUtilsCompanion(StringBuilder sb, float[] fArr) {
        sb.append('[');
        int length = fArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(fArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    private static void ColorUtils(StringBuilder sb, double[] dArr) {
        sb.append('[');
        int length = dArr.length;
        for (int i = 0; i < length; i++) {
            sb.append(dArr[i]);
            if (i != length - 1) {
                sb.append(", ");
            }
        }
        sb.append(']');
    }

    public static Throwable ColorUtilsCompanion(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            return null;
        }
        Object obj = objArr[objArr.length - 1];
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        return null;
    }

    public static Object[] IsEnabledMessageCompanion(Object[] objArr) {
        if (objArr == null || objArr.length == 0) {
            throw new IllegalStateException("non-sensical empty or null argument array");
        }
        int length = objArr.length - 1;
        Object[] objArr2 = new Object[length];
        if (length > 0) {
            System.arraycopy(objArr, 0, objArr2, 0, length);
        }
        return objArr2;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0012  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final org.slf4j.helpers.FormattingTuple ColorUtils(java.lang.String r7, java.lang.Object[] r8) {
        /*
            r0 = 0
            if (r8 == 0) goto L12
            int r1 = r8.length
            if (r1 == 0) goto L12
            int r1 = r8.length
            int r1 = r1 + (-1)
            r1 = r8[r1]
            boolean r2 = r1 instanceof java.lang.Throwable
            if (r2 == 0) goto L12
            java.lang.Throwable r1 = (java.lang.Throwable) r1
            goto L13
        L12:
            r1 = r0
        L13:
            if (r1 == 0) goto L19
            java.lang.Object[] r8 = IsEnabledMessageCompanion(r8)
        L19:
            if (r7 != 0) goto L21
            org.slf4j.helpers.FormattingTuple r7 = new org.slf4j.helpers.FormattingTuple
            r7.<init>(r0, r8, r1)
            return r7
        L21:
            if (r8 != 0) goto L29
            org.slf4j.helpers.FormattingTuple r8 = new org.slf4j.helpers.FormattingTuple
            r8.<init>(r7)
            return r8
        L29:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r2 = r7.length()
            int r2 = r2 + 50
            r0.<init>(r2)
            r2 = 0
            r3 = r2
        L36:
            int r4 = r8.length
            if (r2 >= r4) goto La4
            java.lang.String r4 = "{}"
            int r4 = r7.indexOf(r4, r3)
            r5 = -1
            if (r4 != r5) goto L5b
            if (r3 != 0) goto L4a
            org.slf4j.helpers.FormattingTuple r0 = new org.slf4j.helpers.FormattingTuple
            r0.<init>(r7, r8, r1)
            return r0
        L4a:
            int r2 = r7.length()
            r0.append(r7, r3, r2)
            org.slf4j.helpers.FormattingTuple r7 = new org.slf4j.helpers.FormattingTuple
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r8, r1)
            return r7
        L5b:
            if (r4 == 0) goto L91
            int r5 = r4 + (-1)
            char r5 = r7.charAt(r5)
            r6 = 92
            if (r5 != r6) goto L91
            r5 = 2
            if (r4 < r5) goto L82
            int r5 = r4 + (-2)
            char r5 = r7.charAt(r5)
            if (r5 != r6) goto L82
            int r5 = r4 + (-1)
            r0.append(r7, r3, r5)
            r3 = r8[r2]
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            ColorUtilsCompanion(r0, r3, r5)
            goto L9e
        L82:
            int r2 = r2 + (-1)
            int r5 = r4 + (-1)
            r0.append(r7, r3, r5)
            r3 = 123(0x7b, float:1.72E-43)
            r0.append(r3)
            int r4 = r4 + 1
            goto La0
        L91:
            r0.append(r7, r3, r4)
            r3 = r8[r2]
            java.util.HashMap r5 = new java.util.HashMap
            r5.<init>()
            ColorUtilsCompanion(r0, r3, r5)
        L9e:
            int r4 = r4 + 2
        La0:
            r3 = r4
            int r2 = r2 + 1
            goto L36
        La4:
            int r2 = r7.length()
            r0.append(r7, r3, r2)
            org.slf4j.helpers.FormattingTuple r7 = new org.slf4j.helpers.FormattingTuple
            java.lang.String r0 = r0.toString()
            r7.<init>(r0, r8, r1)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: org.slf4j.helpers.MessageFormatter.ColorUtils(java.lang.String, java.lang.Object[]):org.slf4j.helpers.FormattingTuple");
    }
}
