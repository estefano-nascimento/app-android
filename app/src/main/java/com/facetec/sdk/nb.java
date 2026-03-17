package com.facetec.sdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public enum nb {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    final String c;

    nb(String str) {
        this.c = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.facetec.sdk.nb c(java.lang.String r6) {
        /*
            int r0 = r6.hashCode()
            r1 = 79201641(0x4b88569, float:4.338071E-36)
            r2 = 2
            r3 = 1
            r4 = 3
            r5 = 4
            if (r0 == r1) goto L3e
            r1 = 79923350(0x4c38896, float:4.5969714E-36)
            if (r0 == r1) goto L34
            switch(r0) {
                case -503070503: goto L2a;
                case -503070502: goto L20;
                case -503070501: goto L16;
                default: goto L15;
            }
        L15:
            goto L48
        L16:
            java.lang.String r0 = "TLSv1.3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = 0
            goto L49
        L20:
            java.lang.String r0 = "TLSv1.2"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = r3
            goto L49
        L2a:
            java.lang.String r0 = "TLSv1.1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = r2
            goto L49
        L34:
            java.lang.String r0 = "TLSv1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = r4
            goto L49
        L3e:
            java.lang.String r0 = "SSLv3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L48
            r0 = r5
            goto L49
        L48:
            r0 = -1
        L49:
            if (r0 == 0) goto L6f
            if (r0 == r3) goto L6c
            if (r0 == r2) goto L69
            if (r0 == r4) goto L66
            if (r0 != r5) goto L56
            com.facetec.sdk.nb r6 = com.facetec.sdk.nb.SSL_3_0
            return r6
        L56:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Unexpected TLS version: "
            java.lang.String r6 = java.lang.String.valueOf(r6)
            java.lang.String r6 = r1.concat(r6)
            r0.<init>(r6)
            throw r0
        L66:
            com.facetec.sdk.nb r6 = com.facetec.sdk.nb.TLS_1_0
            return r6
        L69:
            com.facetec.sdk.nb r6 = com.facetec.sdk.nb.TLS_1_1
            return r6
        L6c:
            com.facetec.sdk.nb r6 = com.facetec.sdk.nb.TLS_1_2
            return r6
        L6f:
            com.facetec.sdk.nb r6 = com.facetec.sdk.nb.TLS_1_3
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.nb.c(java.lang.String):com.facetec.sdk.nb");
    }

    static List<nb> b(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(c(str));
        }
        return Collections.unmodifiableList(arrayList);
    }
}
