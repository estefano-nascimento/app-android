package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.aw;
import com.facetec.sdk.g;
import com.facetec.sdk.gh;
import com.facetec.sdk.mp;
import java.io.File;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.concurrent.Semaphore;

/* JADX INFO: loaded from: classes4.dex */
class ap {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static /* synthetic */ boolean a;
    private static volatile boolean b;
    private static int c;
    private static char[] d;
    private static final Semaphore e;
    private static int f;
    private static char[] g;
    private static long h;
    private static boolean i;
    private static boolean j;
    private static int l;
    private static int m;
    private static int n;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, short r6, short r7) {
        /*
            int r5 = r5 * 2
            int r6 = r6 + 65
            int r7 = r7 * 3
            int r7 = 3 - r7
            byte[] r0 = com.facetec.sdk.ap.$$a
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r4 = r6
            r3 = r2
            r6 = r5
            goto L27
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r5) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L21:
            int r7 = r7 + 1
            r4 = r0[r7]
            int r3 = r3 + 1
        L27:
            int r4 = -r4
            int r6 = r6 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.$$c(int, short, short):java.lang.String");
    }

    static void b() {
        d = new char[]{5876, 5832, 5836, 5835, 5890, 5903, 5885, 5877, 5902, 5826, 5839, 5873, 5833, 5883, 5830, 5901, 5881, 5838, 5878, 5872, 5915, 5880, 5948, 5834, 5837, 5887, 5882, 5900, 5910, 5905, 5870, 5914, 5892, 5895, 5875, 5913, 5829, 5828};
        c = -1919674532;
        j = true;
        i = true;
        g = new char[]{27892, 27767, 27764, 54189, 3851, 27753, 5549, 27769, 39906, 46759, 3287, 49763, 39419, 24332, 4841, 59496, 44564, 26062, 15219, 65182, 46149, 2981, 49628, 34632, 23286, 4206, 55190, 44323, 24739, 9873, 64624, 46056, 2326, 52416, 33314, 22599, 8130, 54576, 43141, 28246, 9716, 64309, 45388, 29944, 51814, 33232, 18208, 6818, 53448, 38492, 28138, 8984, 59013, 48240, 27775, 50280, 32265, 45237, 60207, 11730, 24703, 39671, 56460, 5893, 18851, 35943, 50893, 31087, 45827, 62861, 10295, 25250, 42345, 57328, 48834, 1187, 51743, 37253, 22392, 6869, 57437, 42534, 28079, 13065, 63191, 48230};
        h = 3461156838066083446L;
    }

    public static /* synthetic */ Object e(int i2, Object[] objArr, int i3, int i4, int i5, int i6, int i7) {
        int i8 = ~((~i7) | i4);
        int i9 = ~((~i4) | i2);
        int i10 = i9 | i8;
        int i11 = i9 | (~((~i2) | i4));
        int i12 = i4 + i2 + i3 + (762724209 * i5) + (1201824936 * i6);
        int i13 = i12 * i12;
        int i14 = ((162561953 * i4) - 555857873) + (162559997 * i2) + (i8 * 1956) + (i10 * (-1956)) + (i11 * 978) + (162560975 * i3) + (701011807 * i5) + (237771736 * i6) + ((-223608832) * i13);
        int i15 = (i4 * (-126223985)) + 43253760 + (i2 * 1339426419) + (i8 * (-1465650404)) + (i10 * 1465650404) + (i11 * 1414658446) + (i3 * (-1540882432)) + (i5 * 1302855680) + (i6 * 1514143744) + (i13 * 1905524736) + (i14 * i14 * 703332352);
        if (i15 == 1) {
            return b(objArr);
        }
        if (i15 != 2) {
            return c(objArr);
        }
        Context context = (Context) objArr[0];
        n = (f + 93) % 128;
        final Context applicationContext = context.getApplicationContext();
        dk.b(new Runnable() { // from class: com.facetec.sdk.ap$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                ap.a(applicationContext);
            }
        });
        f = (n + 97) % 128;
        return null;
    }

    static void init$0() {
        $$a = new byte[]{117, 43, 38, 84};
        $$b = 2;
    }

    ap() {
    }

    static /* synthetic */ void b(Context context, String str, long j2, String str2, String str3) {
        int i2 = f + 69;
        n = i2 % 128;
        e(context, str, j2, str2, str3);
        if (i2 % 2 != 0) {
            n = (f + 117) % 128;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    static /* synthetic */ boolean d() {
        int i2 = f + 11;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            return b;
        }
        throw null;
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        l = 0;
        m = 1;
        f = 0;
        n = 1;
        b();
        l = (m + 59) % 128;
        a = true;
        e = new Semaphore(1);
        b = false;
        int i2 = l + 15;
        m = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 5 / 0;
        }
    }

    static void e(Context context, ar arVar) {
        f = (n + 57) % 128;
        a(context, arVar, true, null);
        f = (n + 115) % 128;
    }

    private static /* synthetic */ Object b(Object[] objArr) throws Throwable {
        String str;
        Object obj;
        final Context context = (Context) objArr[0];
        final String str2 = (String) objArr[1];
        final String str3 = (String) objArr[2];
        final String str4 = (String) objArr[3];
        final boolean zBooleanValue = ((Boolean) objArr[4]).booleanValue();
        final long jLongValue = ((Number) objArr[5]).longValue();
        final Runnable runnable = (Runnable) objArr[6];
        ms msVar = (ms) aw.b(new Object[]{context}, aw.a.b(), aw.a.b(), -1657118186, 1657118187, aw.a.b(), aw.a.b());
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        o(45 - (Process.myPid() >> 22), (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 56021), TextUtils.lastIndexOf("", '0', 0, 0) + 10, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(bj.a);
        String string = sb.toString();
        mp.a aVar = new mp.a();
        Object[] objArr3 = new Object[1];
        o(KeyEvent.getDeadChar(0, 0) + 1, (char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 54 - (ViewConfiguration.getTouchSlop() >> 8), objArr3);
        mp.a aVarA = aVar.a(((String) objArr3[0]).intern(), str2);
        Object[] objArr4 = new Object[1];
        o(19 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (AndroidCharacter.getMirror('0') + 42982), Color.green(0) + 55, objArr4);
        aVarA.a(((String) objArr4[0]).intern(), str3);
        if (str4 != null) {
            int i2 = f + 31;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                Object[] objArr5 = new Object[1];
                o((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 84, (char) (53948 % KeyEvent.keyCodeFromString("")), 25 >>> (ViewConfiguration.getJumpTapTimeout() * 58), objArr5);
                obj = objArr5[0];
            } else {
                Object[] objArr6 = new Object[1];
                o((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 11, (char) (KeyEvent.keyCodeFromString("") + 53948), 74 - (ViewConfiguration.getJumpTapTimeout() >> 16), objArr6);
                obj = objArr6[0];
            }
            aVarA.a(((String) obj).intern(), str4);
        }
        try {
            str = str4;
            try {
                msVar.d(g.e(context, string).a(aVarA.c()).c()).a(new mg() { // from class: com.facetec.sdk.ap.4
                    @Override // com.facetec.sdk.mg
                    public final void c(IOException iOException) {
                        if (zBooleanValue) {
                            ap.b(context, str2, jLongValue, str3, str4);
                        }
                        Runnable runnable2 = runnable;
                        if (runnable2 != null) {
                            runnable2.run();
                        }
                    }

                    @Override // com.facetec.sdk.mg
                    public final void d(mw mwVar) throws IOException {
                        if (ap.d()) {
                            ap.c(context);
                        }
                    }
                });
                f = (n + 63) % 128;
                return null;
            } catch (g.a unused) {
                e(context, str2, jLongValue, str3, str);
                return null;
            }
        } catch (g.a unused2) {
            str = str4;
        }
    }

    private static void o(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        $10 = ($11 + 21) % 128;
        while (hhVar.e < i2) {
            $10 = ($11 + 45) % 128;
            int i4 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(g[i3 + i4])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    char cMyTid = (char) ((Process.myTid() >> 22) + 45150);
                    int iMyPid = Process.myPid();
                    int iMyPid2 = Process.myPid();
                    byte b2 = (byte) ($$b - 2);
                    objD = al.c(cMyTid, 2150 - (iMyPid >> 22), (iMyPid2 >> 22) + 24, 1926116241, false, $$c(b2, (byte) (b2 | 40), b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(h), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                    int minimumFlingVelocity = ViewConfiguration.getMinimumFlingVelocity();
                    byte b3 = (byte) ($$b - 2);
                    objD2 = al.c(scrollBarSize, bitsPerPixel + 1835, 24 - (minimumFlingVelocity >> 16), -1880730373, false, $$c(b3, (byte) (b3 | 41), b3), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    char c3 = (char) (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1));
                    int deadChar = KeyEvent.getDeadChar(0, 0);
                    int iArgb = Color.argb(0, 0, 0, 0);
                    byte b4 = (byte) ($$b - 2);
                    objD3 = al.c(c3, deadChar + 2341, iArgb + 24, -1839099840, false, $$c(b4, (byte) (b4 | 37), b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0', 0, 0));
                int iMyTid = Process.myTid();
                int offsetBefore = TextUtils.getOffsetBefore("", 0);
                byte b5 = (byte) ($$b - 2);
                objD4 = al.c(cLastIndexOf, 2341 - (iMyTid >> 22), 24 - offsetBefore, -1839099840, false, $$c(b5, (byte) (b5 | 37), b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    static void a(final Context context, ar arVar, boolean z, final Runnable runnable) {
        int i2 = f + 87;
        n = i2 % 128;
        String str = null;
        if (i2 % 2 != 0) {
            if (bj.c()) {
                final String strE = cd.e(a(arVar));
                final long time = new Date().getTime();
                if (arVar.b()) {
                    f = (n + 57) % 128;
                    str = cn.b;
                }
                final String str2 = cn.e;
                if (bj.a == null) {
                    e(context, strE, time, str2, str);
                }
                final boolean z2 = true;
                final String str3 = str;
                dk.b(new Runnable() { // from class: com.facetec.sdk.ap$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ap.d(context, strE, str2, str3, z2, time, runnable);
                    }
                });
                return;
            }
            return;
        }
        bj.c();
        str.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Context context) throws Throwable {
        List<d> listC;
        try {
            try {
                Semaphore semaphore = e;
                semaphore.acquire();
                listC = c(context, Boolean.TRUE);
                semaphore.release();
                n = (f + 91) % 128;
            } catch (Exception e2) {
                e2.printStackTrace();
                e.release();
                listC = null;
            }
            if (listC != null) {
                n = (f + 85) % 128;
                if (listC.isEmpty()) {
                    return;
                }
                int i2 = f + 43;
                n = i2 % 128;
                if (i2 % 2 != 0) {
                    e(context, listC);
                } else {
                    e(context, listC);
                    throw null;
                }
            }
        } catch (Throwable th) {
            e.release();
            throw th;
        }
    }

    private static void e(Context context, List<d> list) throws Throwable {
        Object[] objArr = new Object[1];
        k(null, null, 128 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), "\u0091\u0092\u0088\u0094\u0093\u0093\u008b\u0086\u0092\u008b\u0088\u0084\u0084\u0091\u0084\u0086\u008c\u008b\u008b\u008a\u0086\u0090\u008f\u0086\u0088\u0083\u0087\u0086\u008c\u008b\u008e\u0089\u0081\u0082\u008d\u0087\u008c\u008b\u008b\u008a\u0089\u0088\u0083\u0087\u0086\u0086\u0085\u0084\u0083\u0082\u0082\u0081", objArr);
        try {
            ((ms) aw.b(new Object[]{context}, aw.a.b(), aw.a.b(), -1657118186, 1657118187, aw.a.b(), aw.a.b())).d(g.e(context, ((String) objArr[0]).intern(), list)).a(new mg() { // from class: com.facetec.sdk.ap.2
                @Override // com.facetec.sdk.mg
                public final void c(IOException iOException) {
                }

                @Override // com.facetec.sdk.mg
                public final void d(mw mwVar) throws IOException {
                }
            });
            f = (n + 53) % 128;
        } catch (g.a e2) {
            ViewConfiguration.getWindowTouchSlop();
            e2.getMessage();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void k(java.lang.String r23, int[] r24, int r25, java.lang.String r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 685
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.k(java.lang.String, int[], int, java.lang.String, java.lang.Object[]):void");
    }

    private static void e(Context context, String str, long j2, String str2, String str3) {
        a(context, Collections.singletonList(new d(str, j2, str2, str3)));
        f = (n + 119) % 128;
    }

    private static void a(Context context, List<d> list) {
        Semaphore semaphore;
        List<d> listC;
        int i2 = n + 15;
        f = i2 % 128;
        try {
            try {
                if (i2 % 2 != 0) {
                    semaphore = e;
                    semaphore.acquire();
                    listC = c(context, Boolean.FALSE);
                    listC.addAll(list);
                } else {
                    semaphore = e;
                    semaphore.acquire();
                    listC = c(context, Boolean.FALSE);
                    listC.addAll(list);
                }
                c(context, listC);
                b = true;
                semaphore.release();
            } catch (Exception e2) {
                e2.printStackTrace();
                e.release();
            }
        } catch (Throwable th) {
            e.release();
            throw th;
        }
    }

    private static void c(Context context, List<d> list) throws Exception {
        String strC = new eo().c(list);
        bm.b(new File(context.getCacheDir(), e()), b(context), strC.getBytes(StandardCharsets.UTF_8));
        n = (f + 13) % 128;
    }

    private static List<d> c(Context context, Boolean bool) throws Exception {
        File file = new File(context.getCacheDir(), e());
        if (!file.exists()) {
            ArrayList arrayList = new ArrayList();
            f = (n + 115) % 128;
            return arrayList;
        }
        d[] dVarArr = (d[]) new eo().e(new String((byte[]) bm.c(new Object[]{file, b(context)}, gh.b.d(), -1300678471, gh.b.d(), 1300678472, gh.b.d(), gh.b.d()), StandardCharsets.UTF_8), d[].class);
        if (bool.booleanValue()) {
            file.delete();
            b = false;
        }
        ArrayList arrayList2 = new ArrayList(Arrays.asList(dVarArr));
        int i2 = n + 17;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 50 / 0;
        }
        return arrayList2;
    }

    private static String e() throws Throwable {
        f = (n + 19) % 128;
        Object[] objArr = new Object[1];
        k(null, null, 127 - (ViewConfiguration.getWindowTouchSlop() >> 8), "\u009b£\u008d\u009f¢¡ \u009f\u008e\u008a\u009e\u009d\u009c\u0093\u0090\u009b\u009a\u0082\u0093", objArr);
        String strIntern = ((String) objArr[0]).intern();
        int i2 = f + 3;
        n = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 3 / 0;
        }
        return strIntern;
    }

    private static byte[] b(Context context) throws Exception {
        n = (f + 75) % 128;
        byte[] bArrC = com.facetec.sdk.d.c(context);
        Object[] objArr = new Object[1];
        k(null, null, 127 - (ViewConfiguration.getScrollBarSize() >> 8), "\u0082\u0091\u0098\u008e\u0091\u0084\u0097\u0091\u0081\u008e\u0087\u008e\u0097\u0082\u0092\u0091\u008f¤", objArr);
        byte[] bArrD = bn.d(bArrC, ((String) objArr[0]).intern());
        f = (n + 27) % 128;
        return bArrD;
    }

    static class d {

        @fg(e = "event")
        private String a;

        @fg(e = "time")
        private long c;

        @fg(e = "diagnosticSessionId")
        private String d;

        @fg(e = "diagnosticId")
        private String e;

        d(String str, long j, String str2, String str3) {
            this.a = str;
            this.c = j;
            this.d = str2;
            this.e = str3;
        }
    }

    private static String a(ar arVar) throws Throwable {
        switch (AnonymousClass3.a[arVar.ordinal()]) {
            case 1:
                Object[] objArr = new Object[1];
                o(1 - TextUtils.getCapsMode("", 0, 0), (char) (132 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), View.MeasureSpec.getMode(0), objArr);
                return ((String) objArr[0]).intern();
            case 2:
                Object[] objArr2 = new Object[1];
                o(View.MeasureSpec.makeMeasureSpec(0, 0) + 1, (char) (ViewConfiguration.getKeyRepeatDelay() >> 16), -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr2);
                return ((String) objArr2[0]).intern();
            case 3:
                Object[] objArr3 = new Object[1];
                o(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (char) (TextUtils.lastIndexOf("", '0') + 1), 3 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), objArr3);
                return ((String) objArr3[0]).intern();
            case 4:
                Object[] objArr4 = new Object[1];
                o((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (char) (TextUtils.indexOf((CharSequence) "", '0') + 49113), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 2, objArr4);
                return ((String) objArr4[0]).intern();
            case 5:
                Object[] objArr5 = new Object[1];
                o(-TextUtils.indexOf((CharSequence) "", '0', 0, 0), (char) (25441 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), 3 - MotionEvent.axisFromString(""), objArr5);
                return ((String) objArr5[0]).intern();
            case 6:
                Object[] objArr6 = new Object[1];
                o(1 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), (char) Color.argb(0, 0, 0, 0), 5 - TextUtils.getOffsetBefore("", 0), objArr6);
                return ((String) objArr6[0]).intern();
            case 7:
                Object[] objArr7 = new Object[1];
                k(null, null, (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 126, "\u0082", objArr7);
                return ((String) objArr7[0]).intern();
            case 8:
                Object[] objArr8 = new Object[1];
                k(null, null, Drawable.resolveOpacity(0, 0) + 127, "\u008d", objArr8);
                String strIntern = ((String) objArr8[0]).intern();
                int i2 = f + 79;
                n = i2 % 128;
                if (i2 % 2 == 0) {
                    int i3 = 70 / 0;
                }
                return strIntern;
            case 9:
                Object[] objArr9 = new Object[1];
                k(null, null, 127 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\u008f", objArr9);
                return ((String) objArr9[0]).intern();
            case 10:
                Object[] objArr10 = new Object[1];
                o(1 - (ViewConfiguration.getLongPressTimeout() >> 16), (char) (View.getDefaultSize(0, 0) + 31190), (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 6, objArr10);
                return ((String) objArr10[0]).intern();
            case 11:
                Object[] objArr11 = new Object[1];
                k(null, null, Color.red(0) + 127, "\u009b", objArr11);
                return ((String) objArr11[0]).intern();
            case 12:
                Object[] objArr12 = new Object[1];
                o(-TextUtils.indexOf((CharSequence) "", '0', 0), (char) (ImageFormat.getBitsPerPixel(0) + 1), Color.green(0) + 7, objArr12);
                return ((String) objArr12[0]).intern();
            case 13:
                Object[] objArr13 = new Object[1];
                o((ViewConfiguration.getLongPressTimeout() >> 16) + 1, (char) ((ViewConfiguration.getEdgeSlop() >> 16) + 63388), 8 - Drawable.resolveOpacity(0, 0), objArr13);
                String strIntern2 = ((String) objArr13[0]).intern();
                int i4 = f + 25;
                n = i4 % 128;
                if (i4 % 2 == 0) {
                    int i5 = 98 / 0;
                }
                return strIntern2;
            case 14:
                Object[] objArr14 = new Object[1];
                k(null, null, TextUtils.indexOf("", "", 0) + 127, "¥", objArr14);
                return ((String) objArr14[0]).intern();
            case 15:
                Object[] objArr15 = new Object[1];
                k(null, null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "¦", objArr15);
                return ((String) objArr15[0]).intern();
            case 16:
                Object[] objArr16 = new Object[1];
                k(null, null, 128 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), "\u0098", objArr16);
                return ((String) objArr16[0]).intern();
            case 17:
                Object[] objArr17 = new Object[1];
                k(null, null, 127 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\u008a", objArr17);
                return ((String) objArr17[0]).intern();
            default:
                if (!a) {
                    throw new AssertionError();
                }
                Object[] objArr18 = new Object[1];
                k(null, null, (ViewConfiguration.getTouchSlop() >> 8) + 127, "\u0087\u0092", objArr18);
                return ((String) objArr18[0]).intern();
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ap$3, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] a;
        static final /* synthetic */ int[] d;

        static {
            int[] iArr = new int[FaceTecSessionStatus.values().length];
            d = iArr;
            try {
                iArr[FaceTecSessionStatus.SESSION_COMPLETED_SUCCESSFULLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[FaceTecSessionStatus.TIMEOUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[FaceTecSessionStatus.CONTEXT_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[FaceTecSessionStatus.REVERSE_PORTRAIT_NOT_ALLOWED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[FaceTecSessionStatus.LANDSCAPE_MODE_NOT_ALLOWED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[FaceTecSessionStatus.NON_PRODUCTION_MODE_KEY_INVALID.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                d[FaceTecSessionStatus.USER_CANCELLED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                d[FaceTecSessionStatus.CAMERA_PERMISSION_DENIED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                d[FaceTecSessionStatus.SESSION_UNSUCCESSFUL.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            int[] iArr2 = new int[ar.values().length];
            a = iArr2;
            try {
                iArr2[ar.FT_EVENT_ENROLL_SESSION_START.ordinal()] = 1;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[ar.FT_EVENT_MID_ENROLL_SESSION_GLASSES_SUCCESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[ar.FT_EVENT_ENROLL_SESSION_SUCCESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[ar.FT_EVENT_ENROLL_SESSION_FAIL.ordinal()] = 4;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[ar.FT_EVENT_ENROLL_SESSION_CANCEL.ordinal()] = 5;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[ar.FT_EVENT_VERIFY_SESSION_START.ordinal()] = 6;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[ar.FT_EVENT_VERIFY_SESSION_SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[ar.FT_EVENT_VERIFY_SESSION_FAIL.ordinal()] = 8;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[ar.FT_EVENT_VERIFY_SESSION_CANCEL.ordinal()] = 9;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[ar.FT_EVENT_AUTH_SESSION_START.ordinal()] = 10;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                a[ar.FT_EVENT_AUTH_SESSION_SUCCESS.ordinal()] = 11;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                a[ar.FT_EVENT_AUTH_SESSION_FAIL.ordinal()] = 12;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                a[ar.FT_EVENT_AUTH_SESSION_CANCEL.ordinal()] = 13;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                a[ar.FT_EVENT_DIAGNOSTIC_UPLOAD_FAIL.ordinal()] = 14;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                a[ar.FT_EVENT_FACESCAN_SESSION_SUCCESS.ordinal()] = 15;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                a[ar.FT_EVENT_PHOENIX_SESSION_FAIL.ordinal()] = 16;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                a[ar.FT_EVENT_FACESCAN_SESSION_FAIL.ordinal()] = 17;
            } catch (NoSuchFieldError unused26) {
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:11:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static /* synthetic */ java.lang.Object c(java.lang.Object[] r4) {
        /*
            r0 = 0
            r1 = r4[r0]
            android.content.Context r1 = (android.content.Context) r1
            r2 = 1
            r4 = r4[r2]
            com.facetec.sdk.FaceTecSessionStatus r4 = (com.facetec.sdk.FaceTecSessionStatus) r4
            int r2 = com.facetec.sdk.ap.f
            int r2 = r2 + 63
            int r3 = r2 % 128
            com.facetec.sdk.ap.n = r3
            int r2 = r2 % 2
            r3 = 0
            if (r2 != 0) goto L29
            com.facetec.sdk.ax.e(r4, r1)
            int[] r2 = com.facetec.sdk.ap.AnonymousClass3.d
            int r4 = r4.ordinal()
            r4 = r2[r4]
            r2 = 13
            int r2 = r2 / r0
            switch(r4) {
                case 1: goto L4d;
                case 2: goto L47;
                case 3: goto L47;
                case 4: goto L47;
                case 5: goto L47;
                case 6: goto L3e;
                case 7: goto L38;
                case 8: goto L38;
                case 9: goto L38;
                default: goto L28;
            }
        L28:
            goto L52
        L29:
            com.facetec.sdk.ax.e(r4, r1)
            int[] r0 = com.facetec.sdk.ap.AnonymousClass3.d
            int r4 = r4.ordinal()
            r4 = r0[r4]
            switch(r4) {
                case 1: goto L4d;
                case 2: goto L47;
                case 3: goto L47;
                case 4: goto L47;
                case 5: goto L47;
                case 6: goto L3e;
                case 7: goto L38;
                case 8: goto L38;
                case 9: goto L38;
                default: goto L37;
            }
        L37:
            goto L52
        L38:
            com.facetec.sdk.ar r4 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_CANCEL
            e(r1, r4)
            goto L52
        L3e:
            int r4 = com.facetec.sdk.ap.n
            int r4 = r4 + 97
            int r4 = r4 % 128
            com.facetec.sdk.ap.f = r4
            return r3
        L47:
            com.facetec.sdk.ar r4 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_FAIL
            e(r1, r4)
            return r3
        L4d:
            com.facetec.sdk.ar r4 = com.facetec.sdk.ar.FT_EVENT_VERIFY_SESSION_SUCCESS
            e(r1, r4)
        L52:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ap.c(java.lang.Object[]):java.lang.Object");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(Context context, String str, String str2, String str3, boolean z, long j2, Runnable runnable) {
        e(1217377022, new Object[]{context, str, str2, str3, Boolean.valueOf(z), Long.valueOf(j2), runnable}, nv.b(), -1217377021, nv.b(), nv.b(), nv.b());
    }

    static void b(Context context, FaceTecSessionStatus faceTecSessionStatus) {
        e(1713950705, new Object[]{context, faceTecSessionStatus}, nv.b(), -1713950705, nv.b(), nv.b(), nv.b());
    }

    static void c(Context context) {
        e(-1087530494, new Object[]{context}, nv.b(), 1087530496, nv.b(), nv.b(), nv.b());
    }
}
