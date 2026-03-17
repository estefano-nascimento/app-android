package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class C extends m {
    private String d;
    private Properties e;

    C(String str, String str2, String str3, String str4) {
        super(str, str2, str3);
        this.d = str4;
        this.e = Qualtrics.instance().properties;
    }

    private boolean a(long j) {
        if (j == 0 || j + 15552000000L > System.currentTimeMillis()) {
            return j != 0;
        }
        this.e.removeSurveyHasBeenTaken(this.d);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0034  */
    @Override // com.qualtrics.digital.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean evaluate() {
        /*
            r7 = this;
            r0 = 0
            com.qualtrics.digital.Properties r1 = r7.e     // Catch: java.lang.NullPointerException -> L47
            java.lang.String r2 = r7.d     // Catch: java.lang.NullPointerException -> L47
            long r1 = r1.getSurveyHasBeenTaken(r2)     // Catch: java.lang.NullPointerException -> L47
            java.lang.String r3 = r7.a()     // Catch: java.lang.NullPointerException -> L47
            java.lang.String r3 = r3.toLowerCase()     // Catch: java.lang.NullPointerException -> L47
            int r4 = r3.hashCode()     // Catch: java.lang.NullPointerException -> L47
            r5 = -1493909823(0xffffffffa6f4bec1, float:-1.6982605E-15)
            r6 = 1
            if (r4 == r5) goto L2a
            r5 = 686969410(0x28f25242, float:2.690307E-14)
            if (r4 != r5) goto L34
            java.lang.String r4 = "hasnotbeentaken"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.NullPointerException -> L47
            if (r3 == 0) goto L34
            r3 = r6
            goto L35
        L2a:
            java.lang.String r4 = "hasbeentaken"
            boolean r3 = r3.equals(r4)     // Catch: java.lang.NullPointerException -> L47
            if (r3 == 0) goto L34
            r3 = r0
            goto L35
        L34:
            r3 = -1
        L35:
            if (r3 == 0) goto L43
            if (r3 == r6) goto L3d
            r7.a()     // Catch: java.lang.NullPointerException -> L47
            goto L47
        L3d:
            boolean r0 = r7.a(r1)     // Catch: java.lang.NullPointerException -> L47
            r0 = r0 ^ r6
            return r0
        L43:
            boolean r0 = r7.a(r1)     // Catch: java.lang.NullPointerException -> L47
        L47:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.C.evaluate():boolean");
    }
}
