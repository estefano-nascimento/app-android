package com.qualtrics.digital;

/* JADX INFO: renamed from: com.qualtrics.digital.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes10.dex */
class C0379h extends m {
    private String d;
    private String e;

    C0379h(String str, String str2, String str3, String str4, String str5) {
        super(str, str2, str3);
        this.d = str4;
        this.e = str5;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0054 A[Catch: NumberFormatException -> 0x0090, TryCatch #0 {NumberFormatException -> 0x0090, blocks: (B:3:0x0001, B:9:0x001c, B:23:0x0042, B:26:0x005d, B:28:0x0071, B:32:0x0079, B:34:0x0085, B:38:0x008d, B:24:0x004b, B:25:0x0054, B:12:0x0026, B:15:0x0030), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0071 A[Catch: NumberFormatException -> 0x0090, TryCatch #0 {NumberFormatException -> 0x0090, blocks: (B:3:0x0001, B:9:0x001c, B:23:0x0042, B:26:0x005d, B:28:0x0071, B:32:0x0079, B:34:0x0085, B:38:0x008d, B:24:0x004b, B:25:0x0054, B:12:0x0026, B:15:0x0030), top: B:41:0x0001 }] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0079 A[Catch: NumberFormatException -> 0x0090, TryCatch #0 {NumberFormatException -> 0x0090, blocks: (B:3:0x0001, B:9:0x001c, B:23:0x0042, B:26:0x005d, B:28:0x0071, B:32:0x0079, B:34:0x0085, B:38:0x008d, B:24:0x004b, B:25:0x0054, B:12:0x0026, B:15:0x0030), top: B:41:0x0001 }] */
    @Override // com.qualtrics.digital.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean evaluate() {
        /*
            r10 = this;
            r0 = 0
            java.lang.String r1 = r10.e     // Catch: java.lang.NumberFormatException -> L90
            java.lang.String r1 = r1.toLowerCase()     // Catch: java.lang.NumberFormatException -> L90
            int r2 = r1.hashCode()     // Catch: java.lang.NumberFormatException -> L90
            r3 = 99469071(0x5edc70f, float:2.2360495E-35)
            r4 = 2
            r5 = 1
            if (r2 == r3) goto L30
            r3 = 1064901855(0x3f791cdf, float:0.9730968)
            if (r2 == r3) goto L26
            r3 = 1970096767(0x756d4a7f, float:3.0080208E32)
            if (r2 != r3) goto L3a
            java.lang.String r2 = "seconds"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.NumberFormatException -> L90
            if (r1 == 0) goto L3a
            r1 = r0
            goto L3b
        L26:
            java.lang.String r2 = "minutes"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.NumberFormatException -> L90
            if (r1 == 0) goto L3a
            r1 = r5
            goto L3b
        L30:
            java.lang.String r2 = "hours"
            boolean r1 = r1.equals(r2)     // Catch: java.lang.NumberFormatException -> L90
            if (r1 == 0) goto L3a
            r1 = r4
            goto L3b
        L3a:
            r1 = -1
        L3b:
            if (r1 == 0) goto L54
            if (r1 == r5) goto L4b
            if (r1 == r4) goto L42
            return r0
        L42:
            com.qualtrics.digital.DurationTimer r1 = com.qualtrics.digital.DurationTimer.instance()     // Catch: java.lang.NumberFormatException -> L90
            double r1 = r1.b()     // Catch: java.lang.NumberFormatException -> L90
            goto L5d
        L4b:
            com.qualtrics.digital.DurationTimer r1 = com.qualtrics.digital.DurationTimer.instance()     // Catch: java.lang.NumberFormatException -> L90
            double r1 = r1.c()     // Catch: java.lang.NumberFormatException -> L90
            goto L5d
        L54:
            com.qualtrics.digital.DurationTimer r1 = com.qualtrics.digital.DurationTimer.instance()     // Catch: java.lang.NumberFormatException -> L90
            long r1 = r1.getElapsedSeconds()     // Catch: java.lang.NumberFormatException -> L90
            double r1 = (double) r1     // Catch: java.lang.NumberFormatException -> L90
        L5d:
            java.lang.String r3 = r10.d     // Catch: java.lang.NumberFormatException -> L90
            long r3 = java.lang.Long.parseLong(r3)     // Catch: java.lang.NumberFormatException -> L90
            java.lang.String r6 = r10.a()     // Catch: java.lang.NumberFormatException -> L90
            java.lang.String r7 = "greaterthan"
            boolean r6 = r6.equalsIgnoreCase(r7)     // Catch: java.lang.NumberFormatException -> L90
            r7 = 0
            if (r6 == 0) goto L79
            double r3 = (double) r3     // Catch: java.lang.NumberFormatException -> L90
            double r1 = r1 - r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 <= 0) goto L78
            return r5
        L78:
            return r0
        L79:
            java.lang.String r6 = r10.a()     // Catch: java.lang.NumberFormatException -> L90
            java.lang.String r9 = "lessthan"
            boolean r6 = r6.equalsIgnoreCase(r9)     // Catch: java.lang.NumberFormatException -> L90
            if (r6 == 0) goto L8d
            double r3 = (double) r3     // Catch: java.lang.NumberFormatException -> L90
            double r1 = r1 - r3
            int r1 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r1 >= 0) goto L8c
            return r5
        L8c:
            return r0
        L8d:
            r10.a()     // Catch: java.lang.NumberFormatException -> L90
        L90:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.C0379h.evaluate():boolean");
    }
}
