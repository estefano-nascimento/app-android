package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.bw;
import com.facetec.sdk.by;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import okhttp3.internal.http.StatusLine;

/* JADX INFO: loaded from: classes4.dex */
public class bq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int e;
    private static int j;
    private boolean b = true;
    boolean d = false;
    cb a = cb.FRONT_AND_BACK;
    bw.c c = bw.c.FRONT;

    static {
        init$0();
        e = 0;
        j = 1;
    }

    public static /* synthetic */ Object c(int i, int i2, int i3, Object[] objArr, int i4, int i5, int i6) {
        int i7 = ~i3;
        int i8 = i6 | i7 | (~i);
        int i9 = ~i6;
        int i10 = (~(i | i7)) | (~(i7 | i9));
        int i11 = i3 + i6 + i5 + ((-92689393) * i4) + (1942122663 * i2);
        int i12 = i11 * i11;
        int i13 = (1048061654 * i3) + 1366922925 + (1048062268 * i6) + (i8 * (-307)) + (i9 * StatusLine.HTTP_TEMP_REDIRECT) + (i10 * StatusLine.HTTP_TEMP_REDIRECT) + (1048061961 * i5) + (439444615 * i4) + ((-1279783457) * i2) + (173867008 * i12);
        return ((((((((((i3 * (-665130586)) - 357761024) + (i6 * (-674687396))) + (i8 * 4778405)) + (i9 * (-4778405))) + (i10 * (-4778405))) + (i5 * (-669908992))) + (i4 * (-1056047104))) + (i2 * (-742522880))) + (i12 * (-592117760))) + ((i13 * i13) * (-1898250240)) != 1 ? e(objArr) : c(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(byte r5, byte r6, short r7, java.lang.Object[] r8) {
        /*
            int r5 = r5 * 2
            int r5 = r5 + 99
            int r7 = r7 * 17
            byte[] r0 = com.facetec.sdk.bq.$$a
            int r6 = r6 * 17
            int r6 = r6 + 4
            int r1 = 18 - r7
            byte[] r1 = new byte[r1]
            int r7 = 17 - r7
            r2 = 0
            if (r0 != 0) goto L19
            r5 = r6
            r4 = r7
            r3 = r2
            goto L2b
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L27
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            r8[r2] = r5
            return
        L27:
            r4 = r0[r6]
            int r3 = r3 + 1
        L2b:
            int r6 = r6 + 1
            int r5 = r5 + r4
            int r5 = r5 + 3
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bq.f(byte, byte, short, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{94, -24, 53, 108, 9, -5, -66, 53, -8, -1, -1, Ascii.FF, -18, -5, -56, 66, -18, 4, -64, 49, Ascii.DC4};
        $$b = 180;
    }

    static bq e(boolean z, cb cbVar, bw.c cVar) {
        bq bqVar = new bq();
        bqVar.b = false;
        bqVar.d = z;
        bqVar.a = cbVar;
        bqVar.c = cVar;
        return bqVar;
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        ((Number) objArr[0]).longValue();
        ((Number) objArr[1]).longValue();
        int i = j;
        int i2 = i & 41;
        int i3 = i2 + ((i ^ 41) | i2);
        e = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            by.e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null);
            obj.hashCode();
            throw null;
        }
        Object obj2 = by.e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null);
        int i4 = e;
        j = ((-2) - (~(((i4 | 62) << 1) - (i4 ^ 62)))) % 128;
        try {
            Object[] objArr2 = {null, obj2};
            byte[] bArr = $$a;
            byte b = (byte) (bArr[9] + 1);
            Object[] objArr3 = new Object[1];
            f(b, b, b, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            byte b2 = (byte) (-bArr[9]);
            Object[] objArr4 = new Object[1];
            f(b2, b2, b2, objArr4);
            Method method = cls.getMethod((String) objArr4[0], Context.class, by.e.class);
            method.setAccessible(true);
            method.invoke(null, objArr2);
            int i5 = e;
            j = ((i5 & 75) + (i5 | 75)) % 128;
            return null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Throwable {
        e = ((-2) - (~(j + 82))) % 128;
        Object obj = by.e.class.getField("b").get(null);
        int i = j;
        int i2 = i & 9;
        int i3 = -(-((i ^ 9) | i2));
        e = (((i2 | i3) << 1) - (i2 ^ i3)) % 128;
        e = (i + 21) % 128;
        try {
            Object[] objArr2 = {null, obj};
            byte[] bArr = $$a;
            byte b = (byte) (bArr[9] + 1);
            Object[] objArr3 = new Object[1];
            f(b, b, b, objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            byte b2 = (byte) (-bArr[9]);
            Object[] objArr4 = new Object[1];
            f(b2, b2, b2, objArr4);
            Method method = cls.getMethod((String) objArr4[0], Context.class, by.e.class);
            method.setAccessible(true);
            method.invoke(null, objArr2);
            int i4 = e;
            int i5 = ((i4 ^ 79) | (i4 & 79)) << 1;
            int i6 = -((i4 & (-80)) | ((~i4) & 79));
            int i7 = (i5 & i6) + (i6 | i5);
            j = i7 % 128;
            if (i7 % 2 == 0) {
                int i8 = 42 / 0;
            }
            return null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public static void d(long j2, long j3) {
        Object[] objArr = {Long.valueOf(j2), Long.valueOf(j3)};
        c(my.b(), my.b(), 435624059, objArr, my.b(), my.b(), -435624058);
    }

    private static void d() {
        int iB = my.b();
        int iB2 = my.b();
        int iB3 = my.b();
        c(iB, my.b(), 439428543, new Object[0], iB3, iB2, -439428543);
    }
}
