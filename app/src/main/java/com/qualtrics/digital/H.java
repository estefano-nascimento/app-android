package com.qualtrics.digital;

/* JADX INFO: loaded from: classes10.dex */
class H extends m {
    private Properties d;
    private String e;
    private String f;
    private String g;

    H(String str, String str2, String str3, String str4, String str5, String str6) {
        super(str, str2, str3);
        this.e = str4;
        this.f = str5;
        this.g = str6;
        this.d = Qualtrics.instance().properties;
    }

    private double a(double d) {
        return d * 24.0d * 60.0d * 60.0d * 1000.0d;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private boolean b() {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.H.b():boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0097  */
    @Override // com.qualtrics.digital.p
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean evaluate() {
        /*
            Method dump skipped, instruction units count: 496
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qualtrics.digital.H.evaluate():boolean");
    }

    private double b(double d) {
        return Math.floor((((((((d * 1.0d) / 1000.0d) * 1.0d) / 60.0d) * 1.0d) / 60.0d) * 1.0d) / 24.0d);
    }
}
