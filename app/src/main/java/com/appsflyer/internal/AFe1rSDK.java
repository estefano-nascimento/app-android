package com.appsflyer.internal;

/* JADX INFO: loaded from: classes4.dex */
public final class AFe1rSDK {
    private final int values;

    public AFe1rSDK(int i) {
        this.values = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x024f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.appsflyer.internal.AFe1pSDK<java.lang.String> values(com.appsflyer.internal.AFe1nSDK r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 595
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1rSDK.values(com.appsflyer.internal.AFe1nSDK):com.appsflyer.internal.AFe1pSDK");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String AFKeystoreWrapper(java.net.HttpURLConnection r3, boolean r4) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r4 == 0) goto L8
            java.io.InputStream r3 = com.dynatrace.android.callback.Callback.getInputStream(r3)     // Catch: java.lang.Throwable -> L49
            goto Lc
        L8:
            java.io.InputStream r3 = r3.getErrorStream()     // Catch: java.lang.Throwable -> L49
        Lc:
            if (r3 != 0) goto L11
            java.lang.String r3 = ""
            return r3
        L11:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L49
            r4.<init>()     // Catch: java.lang.Throwable -> L49
            java.io.InputStreamReader r1 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L49
            java.nio.charset.Charset r2 = java.nio.charset.Charset.defaultCharset()     // Catch: java.lang.Throwable -> L49
            r1.<init>(r3, r2)     // Catch: java.lang.Throwable -> L49
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L44
            r3.<init>(r1)     // Catch: java.lang.Throwable -> L44
            r0 = 1
        L25:
            java.lang.String r2 = r3.readLine()     // Catch: java.lang.Throwable -> L42
            if (r2 == 0) goto L37
            if (r0 != 0) goto L32
            r0 = 10
            r4.append(r0)     // Catch: java.lang.Throwable -> L42
        L32:
            r4.append(r2)     // Catch: java.lang.Throwable -> L42
            r0 = 0
            goto L25
        L37:
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> L42
            r1.close()
            r3.close()
            return r4
        L42:
            r4 = move-exception
            goto L47
        L44:
            r3 = move-exception
            r4 = r3
            r3 = r0
        L47:
            r0 = r1
            goto L4c
        L49:
            r3 = move-exception
            r4 = r3
            r3 = r0
        L4c:
            if (r0 == 0) goto L51
            r0.close()
        L51:
            if (r3 == 0) goto L56
            r3.close()
        L56:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.AFe1rSDK.AFKeystoreWrapper(java.net.HttpURLConnection, boolean):java.lang.String");
    }
}
