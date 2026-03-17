package com.tencent.turingface.sdk.mfa_pri;

import android.content.Context;

/* JADX INFO: loaded from: classes10.dex */
public class ShGzN {

    public static class spXPg implements wmqhz {
        public final String[] a;
        public volatile int b = 0;

        public spXPg(String[] strArr) {
            this.a = strArr;
        }

        /* JADX WARN: Removed duplicated region for block: B:31:0x0060  */
        @Override // com.tencent.turingface.sdk.mfa_pri.wmqhz
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public com.tencent.turingface.sdk.mfa_pri.wmqhz.spXPg onHttpPost(byte[] r11) {
            /*
                Method dump skipped, instruction units count: 533
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tencent.turingface.sdk.mfa_pri.ShGzN.spXPg.onHttpPost(byte[]):com.tencent.turingface.sdk.mfa_pri.wmqhz$spXPg");
        }
    }

    public static String a(Context context) {
        return System.getProperty("http.proxyHost");
    }

    public static int b(Context context) {
        try {
            return Integer.parseInt(System.getProperty("http.proxyPort"));
        } catch (NumberFormatException unused) {
            return -1;
        }
    }
}
