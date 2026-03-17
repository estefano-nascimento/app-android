package com.qualtrics.digital.resolvers;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes10.dex */
public class DateTimeTypeResolvers {
    private static SimpleDateFormat a = new SimpleDateFormat("yyyy-MM-dd");
    public static SimpleDateFormat dayFormat = new SimpleDateFormat("EEE");

    private static TimeZone a(String str) {
        if (str.equals("Pacific/Samoa")) {
            str = "Pacific/Apia";
        }
        return TimeZone.getTimeZone(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateDateTime(java.lang.String r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            r5.hashCode()
            int r0 = r5.hashCode()
            r1 = 773825033(0x2e1fa209, float:3.629633E-11)
            r2 = 0
            r3 = 2
            r4 = 1
            if (r0 == r1) goto L2e
            r1 = 774309160(0x2e270528, float:3.7975983E-11)
            if (r0 == r1) goto L24
            r1 = 1548982753(0x5c5399e1, float:2.3824165E17)
            if (r0 == r1) goto L1a
            goto L38
        L1a:
            java.lang.String r0 = "DateTimeDay"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L38
            r5 = r3
            goto L39
        L24:
            java.lang.String r0 = "DateTimeTime"
            boolean r5 = r5.equals(r0)
            if (r5 == 0) goto L38
            r5 = r4
            goto L39
        L2e:
            java.lang.String r0 = "DateTimeDate"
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
            boolean r5 = evaluateDateTime_Day(r6, r7, r8)
            return r5
        L45:
            boolean r5 = evaluateDateTime_Time(r6, r7, r8)
            return r5
        L4a:
            boolean r5 = evaluateDateTime_Date(r6, r7, r8)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.DateTimeTypeResolvers.evaluateDateTime(java.lang.String, java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateDateTime_Date(java.lang.String r8, java.lang.String r9, java.lang.String r10) {
        /*
            r0 = 0
            if (r10 == 0) goto L8
            java.util.TimeZone r10 = a(r10)     // Catch: java.text.ParseException -> Lc5
            goto L9
        L8:
            r10 = 0
        L9:
            java.util.Calendar r1 = a(r10)     // Catch: java.text.ParseException -> Lc5
            java.util.Calendar r10 = a(r10)     // Catch: java.text.ParseException -> Lc5
            java.text.SimpleDateFormat r2 = com.qualtrics.digital.resolvers.DateTimeTypeResolvers.a     // Catch: java.text.ParseException -> Lc5
            java.util.Date r9 = r2.parse(r9)     // Catch: java.text.ParseException -> Lc5
            r10.setTime(r9)     // Catch: java.text.ParseException -> Lc5
            r9 = 1
            int r2 = r10.get(r9)     // Catch: java.text.ParseException -> Lc5
            int r3 = r1.get(r9)     // Catch: java.text.ParseException -> Lc5
            int r2 = r2 - r3
            r3 = 6
            int r10 = r10.get(r3)     // Catch: java.text.ParseException -> Lc5
            int r1 = r1.get(r3)     // Catch: java.text.ParseException -> Lc5
            int r10 = r10 - r1
            int r1 = r8.hashCode()     // Catch: java.text.ParseException -> Lc5
            r3 = 2220(0x8ac, float:3.111E-42)
            r4 = 5
            r5 = 3
            r6 = 4
            r7 = 2
            if (r1 == r3) goto L83
            r3 = 2285(0x8ed, float:3.202E-42)
            if (r1 == r3) goto L79
            r3 = 2440(0x988, float:3.419E-42)
            if (r1 == r3) goto L6f
            r3 = 70904(0x114f8, float:9.9358E-41)
            if (r1 == r3) goto L65
            r3 = 75709(0x127bd, float:1.06091E-40)
            if (r1 == r3) goto L5b
            r3 = 77178(0x12d7a, float:1.0815E-40)
            if (r1 != r3) goto L8d
            java.lang.String r1 = "NEQ"
            boolean r8 = r8.equals(r1)     // Catch: java.text.ParseException -> Lc5
            if (r8 == 0) goto L8d
            r8 = r4
            goto L8e
        L5b:
            java.lang.String r1 = "LTE"
            boolean r8 = r8.equals(r1)     // Catch: java.text.ParseException -> Lc5
            if (r8 == 0) goto L8d
            r8 = r5
            goto L8e
        L65:
            java.lang.String r1 = "GTE"
            boolean r8 = r8.equals(r1)     // Catch: java.text.ParseException -> Lc5
            if (r8 == 0) goto L8d
            r8 = r6
            goto L8e
        L6f:
            java.lang.String r1 = "LT"
            boolean r8 = r8.equals(r1)     // Catch: java.text.ParseException -> Lc5
            if (r8 == 0) goto L8d
            r8 = r9
            goto L8e
        L79:
            java.lang.String r1 = "GT"
            boolean r8 = r8.equals(r1)     // Catch: java.text.ParseException -> Lc5
            if (r8 == 0) goto L8d
            r8 = r7
            goto L8e
        L83:
            java.lang.String r1 = "EQ"
            boolean r8 = r8.equals(r1)     // Catch: java.text.ParseException -> Lc5
            if (r8 == 0) goto L8d
            r8 = r0
            goto L8e
        L8d:
            r8 = -1
        L8e:
            if (r8 == 0) goto Lc0
            if (r8 == r9) goto Lb8
            if (r8 == r7) goto Lb0
            if (r8 == r5) goto La8
            if (r8 == r6) goto La0
            if (r8 != r4) goto Lc5
            if (r2 != 0) goto L9f
            if (r10 != 0) goto L9f
            return r0
        L9f:
            return r9
        La0:
            if (r2 < 0) goto La7
            if (r2 != 0) goto La6
            if (r10 <= 0) goto La7
        La6:
            return r0
        La7:
            return r9
        La8:
            if (r2 > 0) goto Laf
            if (r2 != 0) goto Lae
            if (r10 >= 0) goto Laf
        Lae:
            return r0
        Laf:
            return r9
        Lb0:
            if (r2 < 0) goto Lb7
            if (r2 != 0) goto Lb6
            if (r10 < 0) goto Lb7
        Lb6:
            return r0
        Lb7:
            return r9
        Lb8:
            if (r2 > 0) goto Lbf
            if (r2 != 0) goto Lbe
            if (r10 > 0) goto Lbf
        Lbe:
            return r0
        Lbf:
            return r9
        Lc0:
            if (r2 != 0) goto Lc5
            if (r10 != 0) goto Lc5
            return r9
        Lc5:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.DateTimeTypeResolvers.evaluateDateTime_Date(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    public static boolean evaluateDateTime_Day(String str, String str2, String str3) {
        boolean zEquals = str2.equals(dayFormat.format(a(str3 != null ? a(str3) : null).getTime()));
        if (str.equals("EQ")) {
            return zEquals;
        }
        if (str.equals("NEQ")) {
            return !zEquals;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean evaluateDateTime_Time(java.lang.String r5, java.lang.String r6, java.lang.String r7) {
        /*
            r0 = 0
            if (r7 == 0) goto L8
            java.util.TimeZone r7 = a(r7)     // Catch: java.lang.NumberFormatException -> L6b
            goto L9
        L8:
            r7 = 0
        L9:
            java.lang.String r1 = ":"
            java.lang.String[] r6 = r6.split(r1)     // Catch: java.lang.NumberFormatException -> L6b
            java.util.Calendar r1 = a(r7)     // Catch: java.lang.NumberFormatException -> L6b
            java.util.Calendar r7 = a(r7)     // Catch: java.lang.NumberFormatException -> L6b
            r2 = r6[r0]     // Catch: java.lang.NumberFormatException -> L6b
            int r2 = java.lang.Integer.parseInt(r2)     // Catch: java.lang.NumberFormatException -> L6b
            r3 = 11
            r1.set(r3, r2)     // Catch: java.lang.NumberFormatException -> L6b
            r2 = 1
            r6 = r6[r2]     // Catch: java.lang.NumberFormatException -> L6b
            int r6 = java.lang.Integer.parseInt(r6)     // Catch: java.lang.NumberFormatException -> L6b
            r3 = 12
            r1.set(r3, r6)     // Catch: java.lang.NumberFormatException -> L6b
            long r3 = r1.getTimeInMillis()     // Catch: java.lang.NumberFormatException -> L6b
            long r6 = r7.getTimeInMillis()     // Catch: java.lang.NumberFormatException -> L6b
            long r3 = r3 - r6
            int r6 = r5.hashCode()     // Catch: java.lang.NumberFormatException -> L6b
            r7 = 2285(0x8ed, float:3.202E-42)
            if (r6 == r7) goto L4d
            r7 = 2440(0x988, float:3.419E-42)
            if (r6 != r7) goto L57
            java.lang.String r6 = "LT"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.NumberFormatException -> L6b
            if (r5 == 0) goto L57
            r5 = r0
            goto L58
        L4d:
            java.lang.String r6 = "GT"
            boolean r5 = r5.equals(r6)     // Catch: java.lang.NumberFormatException -> L6b
            if (r5 == 0) goto L57
            r5 = r2
            goto L58
        L57:
            r5 = -1
        L58:
            if (r5 == 0) goto L64
            if (r5 != r2) goto L6b
            r5 = -1000(0xfffffffffffffc18, double:NaN)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 >= 0) goto L63
            return r2
        L63:
            return r0
        L64:
            r5 = 1000(0x3e8, double:4.94E-321)
            int r5 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r5 <= 0) goto L6b
            return r2
        L6b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.resolvers.DateTimeTypeResolvers.evaluateDateTime_Time(java.lang.String, java.lang.String, java.lang.String):boolean");
    }

    private static Calendar a(TimeZone timeZone) {
        if (timeZone != null) {
            return Calendar.getInstance(timeZone);
        }
        return Calendar.getInstance();
    }
}
