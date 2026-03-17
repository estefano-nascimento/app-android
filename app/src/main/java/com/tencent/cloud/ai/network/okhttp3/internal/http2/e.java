package com.tencent.cloud.ai.network.okhttp3.internal.http2;

import com.tencent.cloud.ai.network.okio.ByteString;
import java.io.IOException;

/* JADX INFO: loaded from: classes10.dex */
public final class e {
    public static final ByteString ColorUtilsCompanion = ByteString.IsEnabledMessageCompanion("PRI * HTTP/2.0\r\n\r\nSM\r\n\r\n");
    public static final String[] IsEnabledMessageCompanion = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};
    public static final String[] FlutterError = new String[64];
    public static final String[] ColorUtils = new String[256];

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = ColorUtils;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion("%8s", Integer.toBinaryString(i2)).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = FlutterError;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i3 = iArr[0];
        StringBuilder sb = new StringBuilder();
        sb.append(strArr2[i3]);
        sb.append("|PADDED");
        strArr2[i3 | 8] = sb.toString();
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            int i6 = iArr[0];
            String[] strArr3 = FlutterError;
            int i7 = i6 | i5;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(strArr3[i6]);
            sb2.append('|');
            sb2.append(strArr3[i5]);
            strArr3[i7] = sb2.toString();
            StringBuilder sb3 = new StringBuilder();
            sb3.append(strArr3[i6]);
            sb3.append('|');
            sb3.append(strArr3[i5]);
            sb3.append("|PADDED");
            strArr3[i7 | 8] = sb3.toString();
        }
        while (true) {
            String[] strArr4 = FlutterError;
            if (i >= strArr4.length) {
                return;
            }
            if (strArr4[i] == null) {
                strArr4[i] = ColorUtils[i];
            }
            i++;
        }
    }

    public static IOException ColorUtilsCompanion(String str, Object... objArr) throws IOException {
        throw new IOException(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(str, objArr));
    }

    public static IllegalArgumentException IsEnabledMessageCompanion(String str, Object... objArr) {
        throw new IllegalArgumentException(com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(str, objArr));
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String ColorUtilsCompanion(boolean r9, int r10, int r11, byte r12, byte r13) {
        /*
            java.lang.String[] r0 = com.tencent.cloud.ai.network.okhttp3.internal.http2.e.IsEnabledMessageCompanion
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
            java.lang.String r0 = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(r0, r1)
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
            java.lang.String[] r7 = com.tencent.cloud.ai.network.okhttp3.internal.http2.e.FlutterError
            int r8 = r7.length
            if (r13 >= r8) goto L39
            r7 = r7[r13]
            goto L3d
        L39:
            java.lang.String[] r7 = com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtils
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
            java.lang.String[] r12 = com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtils
            r12 = r12[r13]
            goto L6b
        L67:
            java.lang.String[] r12 = com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtils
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
            java.lang.String r9 = com.tencent.cloud.ai.network.okhttp3.internal.c.IsEnabledMessageCompanion(r9, r13)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.cloud.ai.network.okhttp3.internal.http2.e.ColorUtilsCompanion(boolean, int, int, byte, byte):java.lang.String");
    }
}
