package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.facetec.sdk.by;
import com.facetec.sdk.gh;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public class bm {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static boolean a;
    private static boolean b;
    private static int c;
    private static int d;
    private static char[] e;
    private static int g;

    private static String $$g(int i, byte b2, byte b3) {
        int i2 = b2 * 3;
        byte[] bArr = $$c;
        int i3 = 3 - (i * 2);
        int i4 = 122 - b3;
        byte[] bArr2 = new byte[1 - i2];
        int i5 = 0 - i2;
        int i6 = -1;
        if (bArr == null) {
            i4 = i5 + (-i4);
        }
        while (true) {
            i6++;
            bArr2[i6] = (byte) i4;
            i3++;
            if (i6 == i5) {
                return new String(bArr2, 0);
            }
            i4 += -bArr[i3];
        }
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        d = 0;
        g = 1;
        e = new char[]{6025, 6042, 6020, 6038, 6043, 6017, 6106, 6023, 6036, 6021, 6055, 6032, 6019, 6057, 6040, 6044, 6049, 6018, 6045, 6039, 6107, 6047, 6109, 6022, 6037, 6105};
        c = -1919674392;
        a = true;
        b = true;
    }

    public static /* synthetic */ Object c(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = i7 | i2;
        int i9 = ~i5;
        int i10 = (~i8) | (~(i9 | i2));
        int i11 = i8 | i9;
        int i12 = (~(i5 | i2)) | (~(i7 | (~i2)));
        int i13 = i2 + i4 + i6 + ((-1311665080) * i3) + (1761575915 * i);
        int i14 = i13 * i13;
        int i15 = ((1226044109 * i2) - 1701849991) + (1226043089 * i4) + (i10 * 510) + (i11 * AppToAppConstants.ERROR_AUTHENTICATION_CLOSED) + (i12 * 510) + (1226043599 * i6) + ((-858626504) * i3) + (1069087493 * i) + (1627848704 * i14);
        int i16 = (i2 * (-2073022045)) + 412680192 + (i4 * 1917570655) + (i10 * (-1995296350)) + (i11 * 1995296350) + (i12 * (-1995296350)) + (i6 * (-77725696)) + (i3 * 175112192) + (i * (-649461760)) + (i14 * 1783169024) + (i15 * i15 * 739704832);
        return i16 != 1 ? i16 != 2 ? d(objArr) : e(objArr) : b(objArr);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x002f). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h(byte r6, byte r7, int r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.bm.$$a
            int r8 = r8 * 4
            int r8 = 3 - r8
            int r7 = r7 + 97
            int r6 = r6 * 2
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L2f
        L14:
            r3 = r2
        L15:
            int r8 = r8 + 1
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = 0 - r6
            if (r3 != r4) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L26:
            r4 = r0[r8]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r4
            r4 = r3
            r3 = r5
        L2f:
            int r7 = -r7
            int r7 = r7 + r8
            r8 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bm.h(byte, byte, int, java.lang.Object[]):void");
    }

    private static void i(byte b2, short s, short s2, Object[] objArr) {
        byte[] bArr = $$d;
        int i = 21 - (b2 * 17);
        int i2 = s2 * 17;
        int i3 = 101 - (s * 2);
        byte[] bArr2 = new byte[18 - i2];
        int i4 = -1;
        if (bArr == null) {
            i++;
            i3 = i + i3 + 3;
        }
        while (true) {
            int i5 = i3;
            int i6 = i;
            i4++;
            bArr2[i4] = (byte) i5;
            if (i4 == 17 - i2) {
                objArr[0] = new String(bArr2, 0);
                return;
            } else {
                i = i6 + 1;
                i3 = i5 + bArr[i6] + 3;
            }
        }
    }

    static void init$0() {
        $$a = new byte[]{Ascii.US, 122, -78, 88};
        $$b = 235;
    }

    static void init$1() {
        $$d = new byte[]{89, 125, 6, 47, 9, -5, -66, 53, -8, -1, -1, Ascii.FF, -18, -5, -56, 66, -18, 4, -64, 49, Ascii.DC4};
        $$e = TsExtractor.TS_STREAM_TYPE_SPLICE_INFO;
    }

    static void init$2() {
        $$c = new byte[]{80, -114, -63, 91};
        $$f = 44;
    }

    bm() {
    }

    private static byte[] b(File file) throws IOException {
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            byte[] bArrB = b(fileInputStream);
            fileInputStream.close();
            g = (d + 9) % 128;
            return bArrB;
        } catch (Throwable th) {
            fileInputStream.close();
            throw th;
        }
    }

    static byte[] a(Context context, String str) throws Exception {
        int i = g + 125;
        d = i % 128;
        FileInputStream fileInputStreamOpenFileInput = context.openFileInput(str);
        try {
            if (i % 2 == 0) {
                byte[] bArrB = b(fileInputStreamOpenFileInput);
                if (fileInputStreamOpenFileInput != null) {
                    fileInputStreamOpenFileInput.close();
                    g = (d + 47) % 128;
                }
                return bArrB;
            }
            b(fileInputStreamOpenFileInput);
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (Throwable th) {
            if (fileInputStreamOpenFileInput != null) {
                try {
                    fileInputStreamOpenFileInput.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    private static byte[] b(FileInputStream fileInputStream) throws IOException {
        int i;
        int i2;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[(int) fileInputStream.getChannel().size()];
        while (fileInputStream.available() > 0) {
            int i3 = d + 81;
            g = i3 % 128;
            if (i3 % 2 == 0) {
                i = fileInputStream.read(bArr);
                i2 = 1;
            } else {
                i = fileInputStream.read(bArr);
                i2 = 0;
            }
            byteArrayOutputStream.write(bArr, i2, i);
        }
        return byteArrayOutputStream.toByteArray();
    }

    static byte c(Context context, String str) throws Exception {
        int i = d + 13;
        g = i % 128;
        if (i % 2 != 0) {
            return (byte) context.openFileInput(str).read();
        }
        context.openFileInput(str).read();
        throw null;
    }

    static void e(Context context, String str, byte[] bArr) throws IOException {
        d = (g + 101) % 128;
        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
        fileOutputStreamOpenFileOutput.write(bArr);
        fileOutputStreamOpenFileOutput.close();
        d = (g + 65) % 128;
    }

    static void b(Context context, String str, byte b2) throws IOException {
        g = (d + 123) % 128;
        FileOutputStream fileOutputStreamOpenFileOutput = context.openFileOutput(str, 0);
        fileOutputStreamOpenFileOutput.write(b2);
        fileOutputStreamOpenFileOutput.close();
        int i = d + 83;
        g = i % 128;
        if (i % 2 == 0) {
            throw null;
        }
    }

    static void b(File file, byte[] bArr, byte[] bArr2) throws Exception {
        byte[] bArrA = new ae(bArr).a(bArr2);
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        try {
            fileOutputStream.write(bArrA);
            fileOutputStream.close();
            g = (d + 93) % 128;
        } catch (IOException e2) {
            throw e2;
        } catch (Throwable th) {
            fileOutputStream.close();
            throw th;
        }
    }

    static void d(Context context, String str, byte[] bArr, byte[] bArr2) throws Exception {
        e(context, str, new ae(bArr).a(bArr2));
        g = (d + 59) % 128;
    }

    private static /* synthetic */ Object b(Object[] objArr) throws Exception {
        File file = (File) objArr[0];
        byte[] bArr = (byte[]) objArr[1];
        byte[] bArrB = new ae(bArr).b(b(file));
        int i = g + 29;
        d = i % 128;
        if (i % 2 == 0) {
            return bArrB;
        }
        throw null;
    }

    private static /* synthetic */ Object e(Object[] objArr) throws Exception {
        Context context = (Context) objArr[0];
        String str = (String) objArr[1];
        byte[] bArr = (byte[]) objArr[2];
        byte[] bArrB = new ae(bArr).b(a(context, str));
        int i = d + 73;
        g = i % 128;
        if (i % 2 != 0) {
            return bArrB;
        }
        throw null;
    }

    private static void f(int[] iArr, String str, int i, String str2, Object[] objArr) throws Throwable {
        int i2;
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            $11 = ($10 + 55) % 128;
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        hn hnVar = new hn();
        char[] cArr = e;
        int i3 = 1;
        int i4 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = new Object[i3];
                    objArr2[i4] = Integer.valueOf(cArr[i5]);
                    Object objD = al.d(484843984);
                    if (objD == null) {
                        byte b2 = (byte) i4;
                        byte b3 = b2;
                        objD = al.c((char) (ViewConfiguration.getEdgeSlop() >> 16), Process.getGidForName("") + 1812, (ViewConfiguration.getEdgeSlop() >> 16) + 23, -1157014744, false, $$g(b2, b3, (byte) (b3 | 57)), new Class[]{Integer.TYPE});
                    }
                    cArr2[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i5++;
                    i3 = 1;
                    i4 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objD2 = al.d(-1796435875);
        if (objD2 == null) {
            byte b4 = (byte) 0;
            byte b5 = b4;
            objD2 = al.c((char) (TextUtils.lastIndexOf("", '0') + 1), 662 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), Color.argb(0, 0, 0, 0) + 23, 855894693, false, $$g(b4, b5, (byte) (b5 | 56)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
        if (b) {
            $11 = ($10 + 13) % 128;
            hnVar.c = bArr.length;
            char[] cArr3 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                cArr3[hnVar.a] = (char) (cArr[bArr[(hnVar.c - 1) - hnVar.a] + i] - iIntValue);
                Object[] objArr4 = {hnVar, hnVar};
                Object objD3 = al.d(870267758);
                if (objD3 == null) {
                    byte b6 = (byte) 0;
                    byte b7 = b6;
                    objD3 = al.c((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), TextUtils.getCapsMode("", 0, 0) + 1236, 23 - Process.getGidForName(""), -1808776810, false, $$g(b6, b7, b7), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr3);
            return;
        }
        if (!a) {
            hnVar.c = iArr.length;
            char[] cArr4 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                int i6 = $11 + 115;
                $10 = i6 % 128;
                if (i6 % 2 != 0) {
                    cArr4[hnVar.a] = (char) (cArr[iArr[hnVar.c >> hnVar.a] * i] % iIntValue);
                    i2 = hnVar.a;
                } else {
                    cArr4[hnVar.a] = (char) (cArr[iArr[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
                    i2 = hnVar.a + 1;
                }
                hnVar.a = i2;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        $10 = ($11 + 41) % 128;
        hnVar.c = charArray.length;
        char[] cArr5 = new char[hnVar.c];
        hnVar.a = 0;
        while (hnVar.a < hnVar.c) {
            $10 = ($11 + 7) % 128;
            cArr5[hnVar.a] = (char) (cArr[charArray[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
            Object[] objArr5 = {hnVar, hnVar};
            Object objD4 = al.d(870267758);
            if (objD4 == null) {
                byte b8 = (byte) 0;
                byte b9 = b8;
                objD4 = al.c((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), 1236 - View.resolveSize(0, 0), View.resolveSizeAndState(0, 0, 0) + 24, -1808776810, false, $$g(b8, b9, b9), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
            $10 = ($11 + 95) % 128;
        }
        objArr[0] = new String(cArr5);
    }

    private static /* synthetic */ Object d(Object[] objArr) throws Throwable {
        ((Number) objArr[0]).longValue();
        ((Number) objArr[1]).longValue();
        int i = d;
        g = (((i | 3) << 1) - (i ^ 3)) % 128;
        Object obj = by.e.class.getField("b").get(null);
        int i2 = g;
        int i3 = ((i2 ^ 83) | (i2 & 83)) << 1;
        int i4 = -((i2 & (-84)) | ((~i2) & 83));
        d = ((i3 ^ i4) + ((i3 & i4) << 1)) % 128;
        int i5 = i2 ^ 121;
        int i6 = -(-((i2 & 121) << 1));
        d = ((i5 & i6) + (i6 | i5)) % 128;
        try {
            Object[] objArr2 = {null, obj};
            byte[] bArr = $$d;
            byte b2 = (byte) (-bArr[9]);
            Object[] objArr3 = new Object[1];
            i(b2, b2, (byte) (b2 - 1), objArr3);
            Class<?> cls = Class.forName((String) objArr3[0]);
            byte b3 = bArr[9];
            byte b4 = (byte) (b3 + 1);
            Object[] objArr4 = new Object[1];
            i(b4, b4, (byte) (-b3), objArr4);
            Method method = cls.getMethod((String) objArr4[0], Context.class, by.e.class);
            method.setAccessible(true);
            method.invoke(null, objArr2);
            int i7 = g;
            int i8 = (i7 & (-76)) | ((~i7) & 75);
            int i9 = (i7 & 75) << 1;
            int i10 = (i8 ^ i9) + ((i9 & i8) << 1);
            d = i10 % 128;
            if (i10 % 2 != 0) {
                int i11 = 55 / 0;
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

    public static void b(long j, long j2) {
        c(new Object[]{Long.valueOf(j), Long.valueOf(j2)}, gh.b.d(), 947509604, gh.b.d(), -947509604, gh.b.d(), gh.b.d());
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x049f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] c(android.content.Context r26, int r27, int r28, int r29) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2284
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bm.c(android.content.Context, int, int, int):java.lang.Object[]");
    }

    static byte[] b(Context context, String str, byte[] bArr) throws Exception {
        return (byte[]) c(new Object[]{context, str, bArr}, gh.b.d(), 1741551005, gh.b.d(), -1741551003, gh.b.d(), gh.b.d());
    }

    static byte[] e(File file, byte[] bArr) throws Exception {
        return (byte[]) c(new Object[]{file, bArr}, gh.b.d(), -1300678471, gh.b.d(), 1300678472, gh.b.d(), gh.b.d());
    }
}
