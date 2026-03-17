package com.facetec.sdk;

import java.util.TimeZone;

/* JADX INFO: loaded from: classes4.dex */
public final class gm {
    private static final TimeZone e = TimeZone.getTimeZone("UTC");

    /* JADX WARN: Removed duplicated region for block: B:61:0x00ed A[Catch: IllegalArgumentException -> 0x01cf, NumberFormatException -> 0x01d1, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d3, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d3, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:17:0x0055, B:19:0x0065, B:20:0x0067, B:22:0x0073, B:24:0x0077, B:26:0x007d, B:30:0x0087, B:35:0x0097, B:37:0x009f, B:38:0x00a3, B:40:0x00a9, B:45:0x00b6, B:48:0x00c1, B:59:0x00e7, B:61:0x00ed, B:63:0x00f3, B:88:0x0196, B:68:0x00ff, B:69:0x0117, B:70:0x0118, B:74:0x0135, B:76:0x0142, B:79:0x014b, B:81:0x0163, B:84:0x0172, B:85:0x0191, B:87:0x0194, B:73:0x0124, B:90:0x01c7, B:91:0x01ce, B:52:0x00d1, B:53:0x00d4, B:47:0x00bd), top: B:107:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01c7 A[Catch: IllegalArgumentException -> 0x01cf, NumberFormatException -> 0x01d1, IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d3, TryCatch #2 {IndexOutOfBoundsException | NumberFormatException | IllegalArgumentException -> 0x01d3, blocks: (B:3:0x0004, B:5:0x0017, B:6:0x0019, B:8:0x0025, B:9:0x0027, B:11:0x0037, B:13:0x003d, B:17:0x0055, B:19:0x0065, B:20:0x0067, B:22:0x0073, B:24:0x0077, B:26:0x007d, B:30:0x0087, B:35:0x0097, B:37:0x009f, B:38:0x00a3, B:40:0x00a9, B:45:0x00b6, B:48:0x00c1, B:59:0x00e7, B:61:0x00ed, B:63:0x00f3, B:88:0x0196, B:68:0x00ff, B:69:0x0117, B:70:0x0118, B:74:0x0135, B:76:0x0142, B:79:0x014b, B:81:0x0163, B:84:0x0172, B:85:0x0191, B:87:0x0194, B:73:0x0124, B:90:0x01c7, B:91:0x01ce, B:52:0x00d1, B:53:0x00d4, B:47:0x00bd), top: B:107:0x0004 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.Date c(java.lang.String r17, java.text.ParsePosition r18) throws java.text.ParseException {
        /*
            Method dump skipped, instruction units count: 565
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gm.c(java.lang.String, java.text.ParsePosition):java.util.Date");
    }

    private static boolean d(String str, int i, char c) {
        return i < str.length() && str.charAt(i) == c;
    }

    private static int e(String str, int i, int i2) throws NumberFormatException {
        int i3;
        int i4;
        if (i < 0 || i2 > str.length() || i > i2) {
            throw new NumberFormatException(str);
        }
        if (i < i2) {
            i4 = i + 1;
            int iDigit = Character.digit(str.charAt(i), 10);
            if (iDigit < 0) {
                StringBuilder sb = new StringBuilder("Invalid number: ");
                sb.append(str.substring(i, i2));
                throw new NumberFormatException(sb.toString());
            }
            i3 = -iDigit;
        } else {
            i3 = 0;
            i4 = i;
        }
        while (i4 < i2) {
            int iDigit2 = Character.digit(str.charAt(i4), 10);
            if (iDigit2 < 0) {
                StringBuilder sb2 = new StringBuilder("Invalid number: ");
                sb2.append(str.substring(i, i2));
                throw new NumberFormatException(sb2.toString());
            }
            i3 = (i3 * 10) - iDigit2;
            i4++;
        }
        return -i3;
    }
}
