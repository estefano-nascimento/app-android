package com.tencent.could.component.common.ai.utils;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

/* JADX INFO: loaded from: classes10.dex */
public class GZipUtils {
    public static final String TAG = "GZipUtils";

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0053: MOVE (r0 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:40:0x0053 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0049 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static byte[] compress(java.lang.String r4) throws java.lang.Throwable {
        /*
            r0 = 0
            if (r4 == 0) goto L5f
            int r1 = r4.length()
            if (r1 == 0) goto L5f
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            r1.<init>()     // Catch: java.lang.Throwable -> L40 java.io.IOException -> L42
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.lang.Throwable -> L33
            r2.<init>(r1)     // Catch: java.lang.Throwable -> L33
            java.lang.String r3 = "UTF-8"
            byte[] r4 = r4.getBytes(r3)     // Catch: java.lang.Throwable -> L31
            r2.write(r4)     // Catch: java.lang.Throwable -> L31
            r2.close()     // Catch: java.lang.Throwable -> L31
            byte[] r4 = r1.toByteArray()     // Catch: java.lang.Throwable -> L31
            r1.close()     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L52
            r2.close()     // Catch: java.io.IOException -> L2a
            goto L2e
        L2a:
            r0 = move-exception
            r0.getLocalizedMessage()
        L2e:
            return r4
        L2f:
            r4 = move-exception
            goto L44
        L31:
            r4 = move-exception
            goto L35
        L33:
            r4 = move-exception
            r2 = r0
        L35:
            throw r4     // Catch: java.lang.Throwable -> L36
        L36:
            r3 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L3b
            goto L3f
        L3b:
            r1 = move-exception
            r4.addSuppressed(r1)     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L52
        L3f:
            throw r3     // Catch: java.io.IOException -> L2f java.lang.Throwable -> L52
        L40:
            r4 = move-exception
            goto L54
        L42:
            r4 = move-exception
            r2 = r0
        L44:
            r4.getLocalizedMessage()     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L51
            r2.close()     // Catch: java.io.IOException -> L4d
            goto L51
        L4d:
            r4 = move-exception
            r4.getLocalizedMessage()
        L51:
            return r0
        L52:
            r4 = move-exception
            r0 = r2
        L54:
            if (r0 == 0) goto L5e
            r0.close()     // Catch: java.io.IOException -> L5a
            goto L5e
        L5a:
            r0 = move-exception
            r0.getLocalizedMessage()
        L5e:
            throw r4
        L5f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.could.component.common.ai.utils.GZipUtils.compress(java.lang.String):byte[]");
    }

    public static boolean isGzip(byte[] bArr) {
        return ((bArr[1] & 255) | (bArr[0] << 8)) == 8075;
    }

    public static String uncompressToString(byte[] bArr) {
        GZIPInputStream gZIPInputStream;
        byte[] bArr2;
        String string = null;
        if (bArr != null && bArr.length != 0) {
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
                    try {
                        gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
                        try {
                            bArr2 = new byte[256];
                        } finally {
                        }
                    } finally {
                    }
                    while (true) {
                        int i = gZIPInputStream.read(bArr2);
                        if (i < 0) {
                            string = byteArrayOutputStream.toString("UTF-8");
                            gZIPInputStream.close();
                            byteArrayInputStream.close();
                            byteArrayOutputStream.close();
                            return string;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i);
                    }
                } finally {
                }
            } catch (IOException e) {
                e.getLocalizedMessage();
            }
        }
        return string;
    }
}
