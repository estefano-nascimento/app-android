package br.com.xpinc.mobile.commons.extensions;

import kotlin.Metadata;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Lbr/com/xpinc/mobile/commons/extensions/CNPJUtils;", "", "<init>", "()V", "", "p0", "", "p1", "IsEnabledMessage", "(Ljava/lang/String;)Z"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class CNPJUtils {
    private static int ColorUtils = 1;
    private static int FlutterError = 0;
    public static final CNPJUtils INSTANCE = new CNPJUtils();
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    private CNPJUtils() {
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean IsEnabledMessage(java.lang.String r12) {
        /*
            r0 = 2
            int r1 = r0 % r0
            java.lang.String r1 = ""
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r1)
            java.lang.String r2 = "00000000000000"
            java.lang.String r3 = "11111111111111"
            java.lang.String r4 = "22222222222222"
            java.lang.String r5 = "33333333333333"
            java.lang.String r6 = "44444444444444"
            java.lang.String r7 = "55555555555555"
            java.lang.String r8 = "66666666666666"
            java.lang.String r9 = "77777777777777"
            java.lang.String r10 = "88888888888888"
            java.lang.String r11 = "99999999999999"
            java.lang.String[] r1 = new java.lang.String[]{r2, r3, r4, r5, r6, r7, r8, r9, r10, r11}
            boolean r1 = kotlin.collections.ArraysKt.contains(r1, r12)
            r2 = 0
            if (r1 != 0) goto Lbf
            int r1 = r12.length()
            r3 = 14
            if (r1 == r3) goto L31
            goto Lbf
        L31:
            r1 = 11
            r5 = r0
            r3 = r1
            r4 = r2
        L36:
            r6 = 10
            r7 = 48
            r8 = 1
            if (r3 < 0) goto L4b
            char r9 = r12.charAt(r3)     // Catch: java.util.InputMismatchException -> Lbf
            int r9 = r9 - r7
            int r9 = r9 * r5
            int r4 = r4 + r9
            int r5 = r5 + r8
            if (r5 != r6) goto L48
            r5 = r0
        L48:
            int r3 = r3 + (-1)
            goto L36
        L4b:
            int r4 = r4 % r1
            if (r4 == 0) goto L62
            int r3 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.FlutterError
            int r3 = r3 + 117
            int r5 = r3 % 128
            br.com.xpinc.mobile.commons.extensions.CNPJUtils.ColorUtils = r5
            int r3 = r3 % r0
            if (r3 != 0) goto L5c
            if (r4 == r8) goto L62
            goto L5e
        L5c:
            if (r4 == r8) goto L62
        L5e:
            int r3 = 59 - r4
            char r3 = (char) r3
            goto L63
        L62:
            r3 = r7
        L63:
            r4 = 12
            r10 = r0
            r9 = r2
            r5 = r4
        L68:
            if (r5 < 0) goto L86
            char r11 = r12.charAt(r5)     // Catch: java.util.InputMismatchException -> Lbf
            int r11 = r11 - r7
            int r11 = r11 * r10
            int r9 = r9 + r11
            int r10 = r10 + r8
            if (r10 != r6) goto L83
            int r10 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.ColorUtils
            int r10 = r10 + 75
            int r11 = r10 % 128
            br.com.xpinc.mobile.commons.extensions.CNPJUtils.FlutterError = r11
            int r10 = r10 % 2
            if (r10 == 0) goto L82
            r10 = 4
            goto L83
        L82:
            r10 = r0
        L83:
            int r5 = r5 + (-1)
            goto L68
        L86:
            int r9 = r9 % r1
            if (r9 == 0) goto La4
            int r1 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.FlutterError
            int r1 = r1 + 69
            int r5 = r1 % 128
            br.com.xpinc.mobile.commons.extensions.CNPJUtils.ColorUtils = r5
            int r1 = r1 % r0
            if (r9 == r8) goto La4
            int r5 = r5 + 123
            int r1 = r5 % 128
            br.com.xpinc.mobile.commons.extensions.CNPJUtils.FlutterError = r1
            int r5 = r5 % r0
            if (r5 == 0) goto La1
            r1 = 22
            int r1 = r1 >> r9
            goto La3
        La1:
            int r1 = 59 - r9
        La3:
            char r7 = (char) r1
        La4:
            char r1 = r12.charAt(r4)     // Catch: java.util.InputMismatchException -> Lbf
            if (r3 != r1) goto Lbf
            r1 = 13
            char r12 = r12.charAt(r1)     // Catch: java.util.InputMismatchException -> Lbf
            if (r7 != r12) goto Lbf
            int r12 = br.com.xpinc.mobile.commons.extensions.CNPJUtils.FlutterError
            int r12 = r12 + 35
            int r1 = r12 % 128
            br.com.xpinc.mobile.commons.extensions.CNPJUtils.ColorUtils = r1
            int r12 = r12 % r0
            if (r12 != 0) goto Lbe
            goto Lbf
        Lbe:
            r2 = r8
        Lbf:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.xpinc.mobile.commons.extensions.CNPJUtils.IsEnabledMessage(java.lang.String):boolean");
    }

    static {
        int i = IsEnabledMessage + 47;
        IsEnabledMessageCompanion = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
