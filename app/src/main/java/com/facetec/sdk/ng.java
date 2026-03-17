package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.by;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class ng {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int a;
    private static int d;

    static {
        init$0();
        a = 0;
        d = 1;
    }

    public static String a() {
        return "okhttp/3.12.13";
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void b(byte r5, short r6, byte r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 17
            int r7 = r7 * 2
            int r7 = 101 - r7
            byte[] r0 = com.facetec.sdk.ng.$$a
            int r6 = r6 * 17
            int r6 = 21 - r6
            int r1 = 18 - r5
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L2a
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = 17 - r5
            if (r3 != r4) goto L26
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L26:
            int r3 = r3 + 1
            r4 = r0[r6]
        L2a:
            int r6 = r6 + 1
            int r7 = r7 + r4
            int r7 = r7 + 3
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ng.b(byte, short, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{43, 4, 36, -84, 9, -5, -66, 53, -8, -1, -1, Ascii.FF, -18, -5, -56, 66, -18, 4, -64, 49, Ascii.DC4};
        $$b = 213;
    }

    public static void e(long j, long j2) throws Throwable {
        int i = d;
        a = (((i | 21) << 1) - (i ^ 21)) % 128;
        Object obj = by.e.class.getField("a").get(null);
        int i2 = (d + 93) % 128;
        a = i2;
        int i3 = (i2 | 97) << 1;
        int i4 = -((i2 & (-98)) | ((~i2) & 97));
        d = (((i3 | i4) << 1) - (i4 ^ i3)) % 128;
        try {
            Object[] objArr = {null, obj};
            byte[] bArr = $$a;
            byte b = bArr[9];
            byte b2 = (byte) (b + 1);
            byte b3 = (byte) (-b);
            Object[] objArr2 = new Object[1];
            b(b2, b3, b3, objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            byte b4 = (byte) (-bArr[9]);
            byte b5 = (byte) (b4 - 1);
            Object[] objArr3 = new Object[1];
            b(b4, b5, b5, objArr3);
            Method method = cls.getMethod((String) objArr3[0], Context.class, by.e.class);
            method.setAccessible(true);
            method.invoke(null, objArr);
            a = (d + 79) % 128;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }
}
