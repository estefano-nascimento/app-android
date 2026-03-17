package com.qualtrics.digital.resolvers;

import com.qualtrics.digital.Properties;
import com.qualtrics.digital.Qualtrics;

/* JADX INFO: loaded from: classes10.dex */
public class CustomPropertyResolver {
    private static Properties a = Qualtrics.instance().properties;

    private static boolean a(String str, String str2) {
        String string = a.getString(str);
        return string != null && string.equals(str2);
    }

    private static boolean b(String str, String str2) {
        String string = a.getString(str);
        return (string == null || string.equals(str2)) ? false : true;
    }

    private static boolean c(String str) {
        return a.getDateTime(str) != null;
    }

    private static boolean d(String str) {
        return a.getString(str) != null;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateCustomProperty(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = -1359722156(0xffffffffaef44954, float:-1.1108861E-10)
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r1) goto L2e
            r1 = -1359241517(0xffffffffaefb9ed3, float:-1.14423714E-10)
            if (r0 == r1) goto L24
            r1 = -718380177(0xffffffffd52e636f, float:-1.198388E13)
            if (r0 == r1) goto L1a
            goto L38
        L1a:
            java.lang.String r0 = "CustomPropertyNumber"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L38
            r5 = r3
            goto L39
        L24:
            java.lang.String r0 = "CustomPropertyText"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L38
            r5 = r4
            goto L39
        L2e:
            java.lang.String r0 = "CustomPropertyDate"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L38
            r5 = r2
            goto L39
        L38:
            r5 = -1
        L39:
            if (r5 == 0) goto L4a
            if (r5 == r4) goto L45
            if (r5 == r3) goto L40
            return r2
        L40:
            boolean r5 = evaluateCustomPropertyNumber(r6, r7, r8)
            return r5
        L45:
            boolean r5 = evaluateCustomPropertyText(r6, r7, r8)
            return r5
        L4a:
            boolean r5 = a(r6, r7, r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.CustomPropertyResolver.evaluateCustomProperty(java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateCustomPropertyNumber(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            Method dump skipped, instruction units count: 260
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.CustomPropertyResolver.evaluateCustomPropertyNumber(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateCustomPropertyText(java.lang.String r3, java.lang.String r4, java.lang.String r5) {
        /*
            Method dump skipped, instruction units count: 216
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.CustomPropertyResolver.evaluateCustomPropertyText(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    private static boolean a(String str) {
        return a.getDateTime(str) == null;
    }

    private static boolean b(String str) {
        return a.getString(str) == null;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean a(java.lang.String r9, java.lang.String r10, java.lang.String r11) {
        /*
            Method dump skipped, instruction units count: 243
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.CustomPropertyResolver.a(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    private static long b(Long l) {
        return ((l.longValue() / 60) / 60) / 24;
    }

    private static Long a(Long l) {
        return Long.valueOf(l.longValue() * 86400);
    }
}
