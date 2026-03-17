package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
public class ak extends Exception {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static int d;
    private static long e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r7, short r8, int r9) {
        /*
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r9 = r9 * 4
            int r9 = 1 - r9
            int r8 = r8 + 119
            byte[] r0 = com.facetec.sdk.ak.$$c
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r7
            goto L29
        L15:
            r3 = r2
        L16:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L29:
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ak.$$e(byte, short, int):java.lang.String");
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        d = 0;
        a = 1;
        e = 8010912178228807533L;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:11:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f(short r6, byte r7, byte r8, java.lang.Object[] r9) {
        /*
            byte[] r0 = com.facetec.sdk.ak.$$a
            int r7 = r7 * 4
            int r7 = r7 + 99
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r8 = r8 * 4
            int r1 = 1 - r8
            byte[] r1 = new byte[r1]
            r2 = 0
            int r8 = 0 - r8
            if (r0 != 0) goto L19
            r3 = r7
            r4 = r2
            r7 = r6
            goto L30
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r7
            r1[r3] = r4
            if (r3 != r8) goto L27
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L27:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L30:
            int r6 = -r6
            int r6 = r6 + r3
            int r7 = r7 + 1
            r3 = r4
            r5 = r7
            r7 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ak.f(short, byte, byte, java.lang.Object[]):void");
    }

    static void init$0() {
        $$a = new byte[]{19, -36, 95, 34};
        $$b = 95;
    }

    static void init$1() {
        $$c = new byte[]{89, 125, 6, 47};
        $$d = 58;
    }

    ak(e eVar) {
        this(eVar, "");
    }

    ak(e eVar, String str) {
        super(e(eVar, str));
    }

    ak(Throwable th) {
        super(e(e.UNKNOWN, ""), th);
    }

    ak(e eVar, Throwable th) {
        super(e(eVar, ""), th);
    }

    private static String e(e eVar, String str) {
        d = (a + 109) % 128;
        String string = String.format(Locale.US, "Camera error (%d)", Integer.valueOf(eVar.j));
        if (!str.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(": ");
            sb.append(str);
            string = sb.toString();
        }
        int i = a + 123;
        d = i % 128;
        if (i % 2 == 0) {
            return string;
        }
        throw null;
    }

    enum e {
        UNKNOWN(0),
        PERMISSION_DENIED(1),
        OPEN_TIMEOUT(2),
        LOCK_OPEN_TIMEOUT(3),
        CLOSE_ERROR(4),
        FRONT_FACING_NOT_FOUND(5),
        NO_OUTPUT_SIZES(6),
        ACCESS_ERROR(7);

        final int j;

        e(int i2) {
            this.j = i2;
        }
    }

    private static void c(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        Object obj = null;
        if (str != null) {
            int i2 = $10 + 29;
            $11 = i2 % 128;
            if (i2 % 2 == 0) {
                str.toCharArray();
                obj.hashCode();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        hv hvVar = new hv();
        hvVar.d = i;
        int length = cArr.length;
        long[] jArr = new long[length];
        hvVar.c = 0;
        while (hvVar.c < cArr.length) {
            int i3 = hvVar.c;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[hvVar.c]), hvVar, hvVar};
                Object objD = al.d(-1009843105);
                if (objD == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b + 1);
                    objD = al.c((char) (Color.blue(0) + 33463), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 478, 'H' - AndroidCharacter.getMirror('0'), 1679851175, false, $$e(b, b2, (byte) (b2 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                }
                jArr[i3] = ((Long) ((Method) objD).invoke(null, objArr2)).longValue() ^ (e ^ 2966223176042272838L);
                Object[] objArr3 = {hvVar, hvVar};
                Object objD2 = al.d(95517984);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    objD2 = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 590 - TextUtils.indexOf((CharSequence) "", '0', 0), TextUtils.indexOf("", "", 0) + 24, -1570895912, false, $$e(b3, b3, b3), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr2 = new char[length];
        hvVar.c = 0;
        while (hvVar.c < cArr.length) {
            int i4 = $11 + 105;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                cArr2[hvVar.c] = (char) jArr[hvVar.c];
                Object[] objArr4 = {hvVar, hvVar};
                Object objD3 = al.d(95517984);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 592 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 24 - KeyEvent.getDeadChar(0, 0), -1570895912, false, $$e(b4, b4, b4), new Class[]{Object.class, Object.class});
                }
                Object obj2 = null;
                ((Method) objD3).invoke(null, objArr4);
                obj2.hashCode();
                throw null;
            }
            cArr2[hvVar.c] = (char) jArr[hvVar.c];
            Object[] objArr5 = {hvVar, hvVar};
            Object objD4 = al.d(95517984);
            if (objD4 == null) {
                byte b5 = (byte) 0;
                objD4 = al.c((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 592 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), 24 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), -1570895912, false, $$e(b5, b5, b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2);
    }

    /* JADX WARN: Can't wrap try/catch for region: R(9:89|34|(1:36)(5:37|92|38|39|(1:41)(6:42|83|47|(1:49)(5:50|84|51|52|(2:54|(2:56|(1:(2:64|65)))(5:59|90|60|61|(0))))|72|73))|46|83|47|(0)(0)|72|73) */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0626  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0628 A[Catch: Exception -> 0x07bd, TRY_LEAVE, TryCatch #1 {Exception -> 0x07bd, blocks: (B:47:0x05c6, B:50:0x0628, B:52:0x0650, B:54:0x0658, B:59:0x0688, B:61:0x06f6, B:67:0x07ae, B:68:0x07b4, B:70:0x07b6, B:71:0x07bc, B:51:0x0632, B:60:0x0692), top: B:83:0x05c6, inners: #2, #5 }] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x06fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.Object[] b(int r25, int r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 2122
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ak.b(int, int):java.lang.Object[]");
    }
}
