package okhttp3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes5.dex */
public enum TlsVersion {
    TLS_1_3("TLSv1.3"),
    TLS_1_2("TLSv1.2"),
    TLS_1_1("TLSv1.1"),
    TLS_1_0("TLSv1"),
    SSL_3_0("SSLv3");

    final String javaName;

    TlsVersion(String str) {
        this.javaName = str;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static okhttp3.TlsVersion forJavaName(java.lang.String r6) {
        /*
            r6.hashCode()
            int r0 = r6.hashCode()
            r1 = 79201641(0x4b88569, float:4.338071E-36)
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r0 == r1) goto L41
            r1 = 79923350(0x4c38896, float:4.5969714E-36)
            if (r0 == r1) goto L37
            switch(r0) {
                case -503070503: goto L2d;
                case -503070502: goto L23;
                case -503070501: goto L19;
                default: goto L18;
            }
        L18:
            goto L4b
        L19:
            java.lang.String r0 = "TLSv1.3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4b
            r0 = r4
            goto L4c
        L23:
            java.lang.String r0 = "TLSv1.2"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4b
            r0 = r5
            goto L4c
        L2d:
            java.lang.String r0 = "TLSv1.1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4b
            r0 = 0
            goto L4c
        L37:
            java.lang.String r0 = "TLSv1"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4b
            r0 = r2
            goto L4c
        L41:
            java.lang.String r0 = "SSLv3"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L4b
            r0 = r3
            goto L4c
        L4b:
            r0 = -1
        L4c:
            if (r0 == 0) goto L76
            if (r0 == r5) goto L73
            if (r0 == r4) goto L70
            if (r0 == r3) goto L6d
            if (r0 != r2) goto L59
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_0
            return r6
        L59:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Unexpected TLS version: "
            r0.<init>(r1)
            r0.append(r6)
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r0 = r0.toString()
            r6.<init>(r0)
            throw r6
        L6d:
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.SSL_3_0
            return r6
        L70:
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_3
            return r6
        L73:
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_2
            return r6
        L76:
            okhttp3.TlsVersion r6 = okhttp3.TlsVersion.TLS_1_1
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: okhttp3.TlsVersion.forJavaName(java.lang.String):okhttp3.TlsVersion");
    }

    static List<TlsVersion> forJavaNames(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(forJavaName(str));
        }
        return Collections.unmodifiableList(arrayList);
    }

    public final String javaName() {
        return this.javaName;
    }
}
