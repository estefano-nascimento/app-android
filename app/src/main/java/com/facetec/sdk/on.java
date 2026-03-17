package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class on {
    static final pq e = pq.d("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    private static final String[] b = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    private static String[] a = new String[64];
    private static String[] c = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = c;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = nh.c("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = a;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        for (int i3 = 0; i3 <= 0; i3++) {
            int i4 = iArr[i3];
            String[] strArr3 = a;
            StringBuilder sb = new StringBuilder();
            sb.append(a[i4]);
            sb.append("|PADDED");
            strArr3[i4 | 8] = sb.toString();
        }
        String[] strArr4 = a;
        strArr4[4] = "END_HEADERS";
        strArr4[32] = "PRIORITY";
        strArr4[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i5 = 0; i5 < 3; i5++) {
            int i6 = iArr2[i5];
            for (int i7 = 0; i7 <= 0; i7++) {
                int i8 = iArr[i7];
                String[] strArr5 = a;
                int i9 = i8 | i6;
                StringBuilder sb2 = new StringBuilder();
                sb2.append(a[i8]);
                sb2.append('|');
                sb2.append(a[i6]);
                strArr5[i9] = sb2.toString();
                String[] strArr6 = a;
                StringBuilder sb3 = new StringBuilder();
                sb3.append(a[i8]);
                sb3.append('|');
                sb3.append(a[i6]);
                sb3.append("|PADDED");
                strArr6[i9 | 8] = sb3.toString();
            }
        }
        while (true) {
            String[] strArr7 = a;
            if (i >= strArr7.length) {
                return;
            }
            if (strArr7[i] == null) {
                strArr7[i] = c[i];
            }
            i++;
        }
    }

    private on() {
    }

    static IllegalArgumentException c(String str, Object... objArr) {
        throw new IllegalArgumentException(nh.c(str, objArr));
    }

    static IOException a(String str, Object... objArr) throws IOException {
        throw new IOException(nh.c(str, objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String d(boolean r9, int r10, int r11, byte r12, byte r13) {
        /*
            java.lang.String[] r0 = com.facetec.sdk.on.b
            int r1 = r0.length
            r2 = 0
            r3 = 1
            if (r12 >= r1) goto La
            r0 = r0[r12]
            goto L18
        La:
            java.lang.Byte r0 = java.lang.Byte.valueOf(r12)
            java.lang.Object[] r1 = new java.lang.Object[r3]
            r1[r2] = r0
            java.lang.String r0 = "0x%02x"
            java.lang.String r0 = com.facetec.sdk.nh.c(r0, r1)
        L18:
            r1 = 5
            r4 = 3
            r5 = 2
            r6 = 4
            if (r13 != 0) goto L21
            java.lang.String r12 = ""
            goto L6b
        L21:
            if (r12 == r5) goto L67
            if (r12 == r4) goto L67
            if (r12 == r6) goto L5d
            r7 = 6
            if (r12 == r7) goto L5d
            r7 = 7
            if (r12 == r7) goto L67
            r7 = 8
            if (r12 == r7) goto L67
            java.lang.String[] r7 = com.facetec.sdk.on.a
            int r8 = r7.length
            if (r13 >= r8) goto L39
            r7 = r7[r13]
            goto L3d
        L39:
            java.lang.String[] r7 = com.facetec.sdk.on.c
            r7 = r7[r13]
        L3d:
            if (r12 != r1) goto L4c
            r8 = r13 & 4
            if (r8 == 0) goto L4c
            java.lang.String r12 = "HEADERS"
            java.lang.String r13 = "PUSH_PROMISE"
            java.lang.String r12 = r7.replace(r12, r13)
            goto L6b
        L4c:
            if (r12 != 0) goto L5b
            r12 = r13 & 32
            if (r12 == 0) goto L5b
            java.lang.String r12 = "PRIORITY"
            java.lang.String r13 = "COMPRESSED"
            java.lang.String r12 = r7.replace(r12, r13)
            goto L6b
        L5b:
            r12 = r7
            goto L6b
        L5d:
            if (r13 != r3) goto L62
            java.lang.String r12 = "ACK"
            goto L6b
        L62:
            java.lang.String[] r12 = com.facetec.sdk.on.c
            r12 = r12[r13]
            goto L6b
        L67:
            java.lang.String[] r12 = com.facetec.sdk.on.c
            r12 = r12[r13]
        L6b:
            java.lang.Object[] r13 = new java.lang.Object[r1]
            if (r9 == 0) goto L72
            java.lang.String r9 = "<<"
            goto L74
        L72:
            java.lang.String r9 = ">>"
        L74:
            r13[r2] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r10)
            r13[r3] = r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r13[r5] = r9
            r13[r4] = r0
            r13[r6] = r12
            java.lang.String r9 = "%s 0x%08x %5d %-13s %s"
            java.lang.String r9 = com.facetec.sdk.nh.c(r9, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.on.d(boolean, int, int, byte, byte):java.lang.String");
    }
}
