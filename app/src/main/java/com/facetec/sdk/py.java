package com.facetec.sdk;

import android.graphics.PointF;
import android.os.Process;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import javax.annotation.Nullable;
import org.bouncycastle.crypto.signers.PSSSigner;

/* JADX INFO: loaded from: classes4.dex */
public final class py {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;

    @Nullable
    private static qc a;
    private static long b;
    private static long c;
    private static int d;
    private static int e;
    private static int f;
    private static int g;
    private static int h;
    private static byte[] i;
    private static short[] j;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, int r8, byte r9) {
        /*
            byte[] r0 = com.facetec.sdk.py.$$c
            int r7 = r7 + 4
            int r9 = r9 + 68
            int r8 = r8 * 4
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r9 = r7
            r3 = r8
            r4 = r2
            goto L29
        L13:
            r3 = r2
        L14:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            int r7 = r7 + 1
            if (r4 != r8) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r7]
            r6 = r9
            r9 = r7
            r7 = r3
            r3 = r6
        L29:
            int r7 = -r7
            int r7 = r7 + r3
            r3 = r4
            r6 = r9
            r9 = r7
            r7 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.py.$$e(byte, int, byte):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        g = 0;
        f = 1;
        b = -4868387428396492544L;
        e = -1361452393;
        d = -1358030257;
        h = -1366402754;
        i = new byte[]{-117, -118, -126, 114, -118, 104, -109, 46, -48, -34, 34, 50, 33, -40, -46, 36, 46, -41, Ascii.FS, -30, 43, -46, 34, -39, 37, 102, -103, 50, -51, 50, -42, -34, 33, 97, -100, -34, -107, 73, -4, 113, 65, -78, -71, 66, -72, 74, -85, 69, -71, -113, 113, 65, 71, -72, -123, 3, -77, 67, -67, -126, 116, 87, -73, -114, -114, -119, -119, 103, -119, 127, -114, -115, 112, -120, -27, Ascii.SUB, -27, -23, Ascii.US, Ascii.RS, -122, 116, -106, 125, 116, -117, 104, -121, -124, -118, Ascii.SUB, -32, Ascii.RS, Ascii.GS, -113, 110, -127, 36, 55, -53, 39, 99, -100, 39, 44, -48, 39, 43, -45, 47, -34, 37, -121, -51, 120, -10, -63, 58, -47, 49, -60, 63, -119, -117, 123, -103, 121, -126, -117, 116, -125, 95, -74, 72, -74, 89, 94, -89, 90, -85, 90, 80, 90, -91, -120, -14, 9, Ascii.VT, -11, -6, 8, -120, 124, 67, -71, 79, 73, 76, -113, -93, -122, 98, -123, 103, -99, -108, -108, 121, 104, -121, 52, Ascii.SO, -23, Ascii.VT, -15, -8, -8, Ascii.NAK, 4, -124, -112, 97, -100, -109, 98, 111, -100, 107, -112, 96, -128, -81, 94, -93, -84, 94, -92, 85, -75, 93, 80, -93, 84, -81, 95, -98, 82, -83, ByteSourceJsonBootstrapper.UTF8_BOM_3, 65, -83, -24, 101, 86, -85, 94, -24, 96, 88, 81, -82, -19, -124, -79, -77, -121, 118, PSSSigner.TRAILER_IMPLICIT, 69, -75, 78, -78, -16, -123, 60, 62, -45, 112, -5, 49, -56, 56, -61, 63, 125, -124, 106, 104, 92, -46, 108, 100, -103, 102, -128, 40, -118, 101, 103, -113, 36, -124, -8, Ascii.SI, -14, 4, -13, -11, Ascii.FF, 0, -27, Ascii.ESC, -120, -101, 103, -103, 98, -101, 97, -123, 46, -26, 19, Ascii.EM, -18, -48, 35, 0, -2, 16, -40, -127, -70, 126, 124, 72, -72, 112, -123, -113, 120, 70, -75, -106, 104, -122, 78, -127, -32, 36, 38, -53, 104, -22, -48, 101, -29, 41, -48, 32, -37, 39, 101};
    }

    static void init$0() {
        $$a = new byte[]{Ascii.SUB, -87, -71, -124};
        $$b = 180;
    }

    static void init$1() {
        $$c = new byte[]{Ascii.SUB, -87, -71, -124};
        $$d = 169;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void k(short r7, int r8, byte r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 * 2
            int r9 = 4 - r9
            byte[] r0 = com.facetec.sdk.py.$$a
            int r8 = r8 * 4
            int r8 = 1 - r8
            int r7 = 101 - r7
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r9
            r5 = r2
            goto L29
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r7
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r8) goto L24
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L24:
            r3 = r0[r9]
            r6 = r3
            r3 = r9
            r9 = r6
        L29:
            int r7 = r7 + r9
            int r9 = r3 + 1
            r3 = r5
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.py.k(short, int, byte, java.lang.Object[]):void");
    }

    private py() {
    }

    static qc c() {
        synchronized (py.class) {
            qc qcVar = a;
            if (qcVar != null) {
                a = qcVar.j;
                qcVar.j = null;
                c -= PlaybackStateCompat.ACTION_PLAY_FROM_URI;
                return qcVar;
            }
            return new qc();
        }
    }

    static void b(qc qcVar) {
        if (qcVar.j != null || qcVar.i != null) {
            throw new IllegalArgumentException();
        }
        if (qcVar.c) {
            return;
        }
        synchronized (py.class) {
            long j2 = c + PlaybackStateCompat.ACTION_PLAY_FROM_URI;
            if (j2 > PlaybackStateCompat.ACTION_PREPARE_FROM_SEARCH) {
                return;
            }
            c = j2;
            qcVar.j = a;
            qcVar.a = 0;
            qcVar.e = 0;
            a = qcVar;
        }
    }

    private static void l(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3 = $11 + 115;
        int i4 = i3 % 128;
        $10 = i4;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (str != null) {
            $11 = (i4 + 101) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        hu huVar = new hu();
        char[] cArrB = hu.b(b ^ 4732878740741522786L, charArray, i2);
        int i5 = 4;
        huVar.b = 4;
        while (huVar.b < cArrB.length) {
            $10 = ($11 + 101) % 128;
            huVar.e = huVar.b - i5;
            int i6 = huVar.b;
            try {
                Object[] objArr2 = {Long.valueOf(cArrB[huVar.b] ^ cArrB[huVar.b % i5]), Long.valueOf(huVar.e), Long.valueOf(b)};
                Object objD = al.d(-474326228);
                if (objD == null) {
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    objD = al.c((char) (6935 - (ViewConfiguration.getScrollBarSize() >> 8)), (ViewConfiguration.getLongPressTimeout() >> 16) + 2389, (ViewConfiguration.getTouchSlop() >> 8) + 23, 1146429908, false, $$e(b2, b3, (byte) (b3 | 41)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrB[i6] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {huVar, huVar};
                Object objD2 = al.d(-57140341);
                if (objD2 == null) {
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    objD2 = al.c((char) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), (ViewConfiguration.getScrollBarSize() >> 8) + 885, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 31, 1534550387, false, $$e(b4, b5, (byte) (b5 | 42)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
                i5 = 4;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArrB, 4, cArrB.length - 4);
    }

    private static void m(int i2, short s, int i3, int i4, byte b2, Object[] objArr) throws Throwable {
        int i5;
        boolean z;
        hm hmVar = new hm();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i4), Integer.valueOf(d)};
            Object objD = al.d(-852176267);
            if (objD == null) {
                byte b3 = (byte) (-1);
                byte b4 = (byte) (b3 + 1);
                objD = al.c((char) (ViewConfiguration.getLongPressTimeout() >> 16), 2222 - (ViewConfiguration.getKeyRepeatDelay() >> 16), ((Process.getThreadPriority(0) + 20) >> 6) + 24, 1792780429, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
            if (iIntValue == -1) {
                i5 = 1;
            } else {
                $10 = ($11 + 53) % 128;
                i5 = 0;
            }
            if (i5 != 0) {
                $11 = ($10 + 65) % 128;
                byte[] bArr = i;
                char c2 = '0';
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    int i6 = 0;
                    while (i6 < length) {
                        $10 = ($11 + 73) % 128;
                        Object[] objArr3 = {Integer.valueOf(bArr[i6])};
                        Object objD2 = al.d(-1856077218);
                        if (objD2 == null) {
                            objD2 = al.c((char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1), 93 - TextUtils.indexOf("", c2), 23 - (ViewConfiguration.getTapTimeout() >> 16), 917633190, false, "E", new Class[]{Integer.TYPE});
                        }
                        bArr2[i6] = ((Byte) ((Method) objD2).invoke(null, objArr3)).byteValue();
                        i6++;
                        c2 = '0';
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    $11 = ($10 + 103) % 128;
                    byte[] bArr3 = i;
                    Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(e)};
                    Object objD3 = al.d(-852176267);
                    if (objD3 == null) {
                        byte b5 = (byte) (-1);
                        byte b6 = (byte) (b5 + 1);
                        objD3 = al.c((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 2221 - TextUtils.indexOf((CharSequence) "", '0', 0), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + 24, 1792780429, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objD3).invoke(null, objArr4)).intValue()]) ^ 1009991189275744878L)) + ((int) (((long) d) ^ 1009991189275744878L)));
                } else {
                    iIntValue = (short) (((short) (((long) j[i3 + ((int) (((long) e) ^ 1009991189275744878L))]) ^ 1009991189275744878L)) + ((int) (((long) d) ^ 1009991189275744878L)));
                }
            }
            if (iIntValue > 0) {
                $10 = ($11 + 89) % 128;
                hmVar.b = ((i3 + iIntValue) - 2) + ((int) (((long) e) ^ 1009991189275744878L)) + i5;
                Object[] objArr5 = {hmVar, Integer.valueOf(i2), Integer.valueOf(h), sb};
                Object objD4 = al.d(-1371371196);
                if (objD4 == null) {
                    byte b7 = (byte) (-1);
                    byte b8 = (byte) (b7 + 1);
                    objD4 = al.c((char) TextUtils.indexOf("", "", 0), 885 - View.combineMeasuredStates(0, 0), 33 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 162395068, false, $$e(b7, b8, (byte) (b8 + 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objD4).invoke(null, objArr5)).append(hmVar.c);
                hmVar.d = hmVar.c;
                byte[] bArr4 = i;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i7 = 0; i7 < length2; i7++) {
                        bArr5[i7] = (byte) (((long) bArr4[i7]) ^ 1009991189275744878L);
                    }
                    bArr4 = bArr5;
                }
                if (bArr4 != null) {
                    $10 = ($11 + 93) % 128;
                    z = true;
                } else {
                    z = false;
                }
                hmVar.e = 1;
                while (hmVar.e < iIntValue) {
                    int i8 = $10 + 33;
                    $11 = i8 % 128;
                    if (i8 % 2 == 0) {
                        throw null;
                    }
                    if (z) {
                        byte[] bArr6 = i;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((byte) (((byte) (((long) bArr6[r8]) ^ 1009991189275744878L)) + s)) ^ b2));
                    } else {
                        short[] sArr = j;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((short) (((short) (((long) sArr[r8]) ^ 1009991189275744878L)) + s)) ^ b2));
                    }
                    sb.append(hmVar.c);
                    hmVar.d = hmVar.c;
                    hmVar.e++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0b84  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0c2f  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0c3e  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x159a A[Catch: all -> 0x436f, TryCatch #5 {all -> 0x436f, blocks: (B:3:0x0003, B:5:0x0011, B:6:0x0043, B:12:0x0186, B:14:0x0193, B:15:0x01cf, B:29:0x0276, B:31:0x0280, B:32:0x02ba, B:34:0x0351, B:36:0x035e, B:37:0x0396, B:41:0x03ae, B:43:0x03c5, B:44:0x040f, B:97:0x0a79, B:99:0x0a86, B:100:0x0ac2, B:119:0x148f, B:121:0x149c, B:122:0x14d7, B:135:0x158d, B:137:0x159a, B:138:0x15c9, B:140:0x161b, B:142:0x1628, B:143:0x1668, B:146:0x167a, B:148:0x1691, B:149:0x16cd, B:166:0x18a8, B:168:0x18b5, B:169:0x18ec, B:156:0x1798, B:158:0x17af, B:159:0x17ea, B:181:0x1a6a, B:183:0x1a77, B:184:0x1ab0, B:186:0x1b9d, B:188:0x1baa, B:189:0x1bdd, B:199:0x1d4d, B:201:0x1d5a, B:202:0x1d91, B:204:0x1e62, B:206:0x1e6f, B:207:0x1ea8, B:222:0x21af, B:224:0x21bd, B:225:0x21ff, B:306:0x287d, B:308:0x288a, B:309:0x28bb, B:312:0x2923, B:314:0x2933, B:315:0x2970, B:322:0x2c6b, B:324:0x2c78, B:325:0x2cb0, B:443:0x3169, B:445:0x316f, B:446:0x31a5, B:491:0x3924, B:493:0x3937, B:494:0x396d, B:500:0x3ad7, B:502:0x3add, B:503:0x3b0e, B:509:0x3c4c, B:511:0x3c70, B:512:0x3cbb, B:522:0x3dfd, B:524:0x3e0a, B:525:0x3e42, B:531:0x3f6c, B:533:0x3f72, B:534:0x3fa8, B:540:0x40ec, B:542:0x40f2, B:543:0x412a, B:549:0x4255, B:551:0x427d, B:552:0x42cd, B:451:0x32c2, B:453:0x32c8, B:454:0x32fc, B:462:0x3420, B:464:0x3426, B:465:0x3456, B:470:0x3580, B:472:0x3586, B:473:0x35bb, B:478:0x3733, B:480:0x3739, B:481:0x3768, B:231:0x22cb, B:233:0x22d9, B:234:0x2315, B:105:0x0b95, B:107:0x0ba2, B:108:0x0bd6, B:59:0x05dd, B:61:0x05f4, B:62:0x062b, B:69:0x06e7, B:71:0x06fe, B:73:0x0740, B:81:0x0816, B:83:0x082d, B:84:0x086b, B:88:0x092e, B:90:0x0945, B:91:0x0983, B:49:0x04de, B:51:0x04f5, B:52:0x0531), top: B:588:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x1628 A[Catch: all -> 0x436f, TryCatch #5 {all -> 0x436f, blocks: (B:3:0x0003, B:5:0x0011, B:6:0x0043, B:12:0x0186, B:14:0x0193, B:15:0x01cf, B:29:0x0276, B:31:0x0280, B:32:0x02ba, B:34:0x0351, B:36:0x035e, B:37:0x0396, B:41:0x03ae, B:43:0x03c5, B:44:0x040f, B:97:0x0a79, B:99:0x0a86, B:100:0x0ac2, B:119:0x148f, B:121:0x149c, B:122:0x14d7, B:135:0x158d, B:137:0x159a, B:138:0x15c9, B:140:0x161b, B:142:0x1628, B:143:0x1668, B:146:0x167a, B:148:0x1691, B:149:0x16cd, B:166:0x18a8, B:168:0x18b5, B:169:0x18ec, B:156:0x1798, B:158:0x17af, B:159:0x17ea, B:181:0x1a6a, B:183:0x1a77, B:184:0x1ab0, B:186:0x1b9d, B:188:0x1baa, B:189:0x1bdd, B:199:0x1d4d, B:201:0x1d5a, B:202:0x1d91, B:204:0x1e62, B:206:0x1e6f, B:207:0x1ea8, B:222:0x21af, B:224:0x21bd, B:225:0x21ff, B:306:0x287d, B:308:0x288a, B:309:0x28bb, B:312:0x2923, B:314:0x2933, B:315:0x2970, B:322:0x2c6b, B:324:0x2c78, B:325:0x2cb0, B:443:0x3169, B:445:0x316f, B:446:0x31a5, B:491:0x3924, B:493:0x3937, B:494:0x396d, B:500:0x3ad7, B:502:0x3add, B:503:0x3b0e, B:509:0x3c4c, B:511:0x3c70, B:512:0x3cbb, B:522:0x3dfd, B:524:0x3e0a, B:525:0x3e42, B:531:0x3f6c, B:533:0x3f72, B:534:0x3fa8, B:540:0x40ec, B:542:0x40f2, B:543:0x412a, B:549:0x4255, B:551:0x427d, B:552:0x42cd, B:451:0x32c2, B:453:0x32c8, B:454:0x32fc, B:462:0x3420, B:464:0x3426, B:465:0x3456, B:470:0x3580, B:472:0x3586, B:473:0x35bb, B:478:0x3733, B:480:0x3739, B:481:0x3768, B:231:0x22cb, B:233:0x22d9, B:234:0x2315, B:105:0x0b95, B:107:0x0ba2, B:108:0x0bd6, B:59:0x05dd, B:61:0x05f4, B:62:0x062b, B:69:0x06e7, B:71:0x06fe, B:73:0x0740, B:81:0x0816, B:83:0x082d, B:84:0x086b, B:88:0x092e, B:90:0x0945, B:91:0x0983, B:49:0x04de, B:51:0x04f5, B:52:0x0531), top: B:588:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x1671  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x1788  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x178c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x1887 A[PHI: r24
      0x1887: PHI (r24v40 java.lang.String[]) = (r24v39 java.lang.String[]), (r24v41 java.lang.String[]) binds: [B:161:0x1885, B:151:0x1785] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:267:0x26a6 A[Catch: Exception -> 0x27de, TRY_LEAVE, TryCatch #7 {Exception -> 0x27de, blocks: (B:245:0x24ac, B:252:0x250e, B:259:0x2611, B:263:0x269d, B:265:0x26a4, B:266:0x26a5, B:267:0x26a6, B:274:0x2702, B:277:0x2756, B:283:0x27b7, B:285:0x27bd, B:287:0x27c1, B:289:0x27c8, B:290:0x27c9, B:292:0x27cb, B:294:0x27d2, B:295:0x27d3, B:297:0x27d5, B:299:0x27dc, B:300:0x27dd, B:278:0x2769, B:280:0x2776, B:281:0x27ac, B:268:0x26b9, B:270:0x26c6, B:271:0x26f8, B:246:0x24bb, B:248:0x24c8, B:249:0x24fc, B:254:0x25ae, B:256:0x25be, B:257:0x2600), top: B:592:0x24ac, inners: #11, #13, #18, #27 }] */
    /* JADX WARN: Removed duplicated region for block: B:330:0x2d8a  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x2f79  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x2f83  */
    /* JADX WARN: Removed duplicated region for block: B:582:0x2e6c A[EXC_TOP_SPLITTER, PHI: r5
      0x2e6c: PHI (r5v192 java.io.BufferedInputStream) = (r5v191 java.io.BufferedInputStream), (r5v459 java.io.BufferedInputStream) binds: [B:359:0x2e6a, B:339:0x2e2d] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:595:0x3163 A[EXC_TOP_SPLITTER, PHI: r2
      0x3163: PHI (r2v257 java.io.BufferedInputStream) = (r2v256 java.io.BufferedInputStream), (r2v611 java.io.BufferedInputStream) binds: [B:440:0x3161, B:419:0x30bb] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x06e0 A[PHI: r35
      0x06e0: PHI (r35v10 java.lang.String) = (r35v9 java.lang.String), (r35v11 java.lang.String), (r35v12 java.lang.String) binds: [B:64:0x06dd, B:54:0x05d3, B:46:0x04d6] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0a2c A[PHI: r3
      0x0a2c: PHI (r3v245 java.lang.String) = (r3v240 java.lang.String), (r3v240 java.lang.String), (r3v242 java.lang.String), (r3v246 java.lang.String) binds: [B:93:0x0a2a, B:86:0x092a, B:75:0x07ff, B:66:0x06e0] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0a32  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] d$896c745(java.lang.Object r62) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 17273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.py.d$896c745(java.lang.Object):java.lang.Object[]");
    }
}
