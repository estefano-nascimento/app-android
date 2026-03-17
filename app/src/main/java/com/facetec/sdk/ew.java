package com.facetec.sdk;

import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;

/* JADX INFO: loaded from: classes4.dex */
public class ew extends RuntimeException {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int a;
    private static int e;

    static {
        init$0();
        e = 0;
        a = 1;
    }

    static void init$0() {
        $$d = new byte[]{35, -62, -43, -26, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -20};
        $$e = 38;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void k(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.ew.$$d
            int r8 = r8 * 17
            int r8 = 20 - r8
            int r6 = r6 * 2
            int r6 = 101 - r6
            int r7 = r7 * 17
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r6 = r7
            r3 = r8
            r4 = r2
            goto L2f
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L25:
            int r8 = r8 + 1
            r4 = r0[r8]
            int r3 = r3 + 1
            r5 = r3
            r3 = r8
            r8 = r4
            r4 = r5
        L2f:
            int r8 = -r8
            int r6 = r6 + r8
            int r6 = r6 + 3
            r8 = r3
            r3 = r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ew.k(short, short, byte, java.lang.Object[]):void");
    }

    public ew(String str) {
        super(str);
    }

    public ew(String str, Throwable th) {
        super(str, th);
    }

    public ew(Throwable th) {
        super(th);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0020, code lost:
    
        r7 = com.facetec.sdk.by.e.class.getField("j").get(null);
        r0 = com.facetec.sdk.ew.a;
        r1 = (r0 & 104) + (r0 | 104);
        com.facetec.sdk.ew.e = ((~r1) + (r1 << 1)) % 128;
        r1 = r0 & 65;
        r2 = ((r0 ^ 65) | r1) << 1;
        r0 = -((r0 | 65) & (~r1));
        com.facetec.sdk.ew.e = ((r2 & r0) + (r0 | r2)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x004f, code lost:
    
        r0 = new java.lang.Object[]{r6, r7};
        r6 = com.facetec.sdk.ew.$$d;
        r1 = r6[9];
        r2 = r1;
        r5 = new java.lang.Object[1];
        k(r1, r2, r2, r5);
        r1 = java.lang.Class.forName((java.lang.String) r5[0]);
        r6 = (byte) (r6[9] - 1);
        r7 = r6;
        r4 = new java.lang.Object[1];
        k(r6, r7, r7, r4);
        r6 = r1.getMethod((java.lang.String) r4[0], android.content.Context.class, com.facetec.sdk.by.e.class);
        r6.setAccessible(true);
        r6.invoke(null, r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x008e, code lost:
    
        com.facetec.sdk.ew.e = (com.facetec.sdk.ew.a + 69) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0096, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0097, code lost:
    
        r6 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0098, code lost:
    
        r7 = r6.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x009c, code lost:
    
        if (r7 != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x009e, code lost:
    
        throw r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x009f, code lost:
    
        throw r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0010, code lost:
    
        if (r6 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r6 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0015, code lost:
    
        r6 = r7 & 35;
        com.facetec.sdk.ew.a = (r6 + ((r7 ^ 35) | r6)) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(android.content.Context r6, long r7, long r9) throws java.lang.Throwable {
        /*
            int r7 = com.facetec.sdk.ew.e
            int r8 = r7 + 85
            int r9 = r8 % 128
            com.facetec.sdk.ew.a = r9
            r9 = 2
            int r8 = r8 % r9
            r10 = 0
            if (r8 != 0) goto L13
            r8 = 97
            int r8 = r8 / r10
            if (r6 != 0) goto L20
            goto L15
        L13:
            if (r6 != 0) goto L20
        L15:
            r6 = r7 & 35
            r7 = r7 ^ 35
            r7 = r7 | r6
            int r6 = r6 + r7
            int r6 = r6 % 128
            com.facetec.sdk.ew.a = r6
            return
        L20:
            java.lang.Class<com.facetec.sdk.by$e> r7 = com.facetec.sdk.by.e.class
            java.lang.String r8 = "j"
            java.lang.reflect.Field r7 = r7.getField(r8)
            r8 = 0
            java.lang.Object r7 = r7.get(r8)
            int r0 = com.facetec.sdk.ew.a
            r1 = r0 & 104(0x68, float:1.46E-43)
            r2 = r0 | 104(0x68, float:1.46E-43)
            int r1 = r1 + r2
            int r2 = ~r1
            r3 = 1
            int r1 = r1 << r3
            int r2 = r2 + r1
            int r2 = r2 % 128
            com.facetec.sdk.ew.e = r2
            r1 = r0 & 65
            r2 = r0 ^ 65
            r2 = r2 | r1
            int r2 = r2 << r3
            r0 = r0 | 65
            int r1 = ~r1
            r0 = r0 & r1
            int r0 = -r0
            r1 = r2 & r0
            r0 = r0 | r2
            int r1 = r1 + r0
            int r1 = r1 % 128
            com.facetec.sdk.ew.e = r1
            java.lang.Object[] r0 = new java.lang.Object[r9]     // Catch: java.lang.Throwable -> L97
            r0[r10] = r6     // Catch: java.lang.Throwable -> L97
            r0[r3] = r7     // Catch: java.lang.Throwable -> L97
            byte[] r6 = com.facetec.sdk.ew.$$d     // Catch: java.lang.Throwable -> L97
            r7 = 9
            r1 = r6[r7]     // Catch: java.lang.Throwable -> L97
            byte r1 = (byte) r1     // Catch: java.lang.Throwable -> L97
            byte r2 = (byte) r1     // Catch: java.lang.Throwable -> L97
            byte r4 = (byte) r2     // Catch: java.lang.Throwable -> L97
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L97
            k(r1, r2, r4, r5)     // Catch: java.lang.Throwable -> L97
            r1 = r5[r10]     // Catch: java.lang.Throwable -> L97
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Throwable -> L97
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L97
            r6 = r6[r7]     // Catch: java.lang.Throwable -> L97
            int r6 = r6 - r3
            byte r6 = (byte) r6     // Catch: java.lang.Throwable -> L97
            byte r7 = (byte) r6     // Catch: java.lang.Throwable -> L97
            byte r2 = (byte) r7     // Catch: java.lang.Throwable -> L97
            java.lang.Object[] r4 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L97
            k(r6, r7, r2, r4)     // Catch: java.lang.Throwable -> L97
            r6 = r4[r10]     // Catch: java.lang.Throwable -> L97
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L97
            java.lang.Class[] r7 = new java.lang.Class[r9]     // Catch: java.lang.Throwable -> L97
            java.lang.Class<android.content.Context> r9 = android.content.Context.class
            r7[r10] = r9     // Catch: java.lang.Throwable -> L97
            java.lang.Class<com.facetec.sdk.by$e> r9 = com.facetec.sdk.by.e.class
            r7[r3] = r9     // Catch: java.lang.Throwable -> L97
            java.lang.reflect.Method r6 = r1.getMethod(r6, r7)     // Catch: java.lang.Throwable -> L97
            r6.setAccessible(r3)     // Catch: java.lang.Throwable -> L97
            r6.invoke(r8, r0)     // Catch: java.lang.Throwable -> L97
            int r6 = com.facetec.sdk.ew.a
            int r6 = r6 + 69
            int r6 = r6 % 128
            com.facetec.sdk.ew.e = r6
            return
        L97:
            r6 = move-exception
            java.lang.Throwable r7 = r6.getCause()
            if (r7 == 0) goto L9f
            throw r7
        L9f:
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ew.e(android.content.Context, long, long):void");
    }
}
