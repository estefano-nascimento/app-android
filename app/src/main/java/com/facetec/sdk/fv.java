package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.Writer;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.Objects;
import java.util.Random;

/* JADX INFO: loaded from: classes4.dex */
public final class fv {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static byte[] a;
    private static int b;
    private static int c;
    private static short[] d;
    private static int e;
    private static int f;
    private static int g;
    private static long h;
    private static char[] j;

    /* JADX WARN: Removed duplicated region for block: B:20:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0028  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0028 -> B:23:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r6, byte r7, short r8) {
        /*
            int r7 = r7 * 2
            int r7 = 3 - r7
            byte[] r0 = com.facetec.sdk.fv.$$a
            int r8 = r8 * 3
            int r8 = 1 - r8
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L13
            r6 = r7
            r4 = r8
            r3 = r2
            goto L2a
        L13:
            int r6 = r6 + 68
            r3 = r2
            r5 = r7
            r7 = r6
            r6 = r5
        L19:
            byte r4 = (byte) r7
            int r6 = r6 + 1
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L28
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L28:
            r4 = r0[r6]
        L2a:
            int r4 = -r4
            int r7 = r7 + r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fv.$$c(byte, byte, short):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        f = 1;
        e = 336450569;
        c = -1358030222;
        b = -591782760;
        a = new byte[]{100, -120, 114, -124, -123, 118, -122, 116, -95, -93, -125, 120, 94, -87, 125, -125, 120, 62, -55, 69, 119, 124, -105, -80, 54, -122, -120, 116, 126, -111, 125, 113, -58, 53, -108, 104, -106, 116, 109, 107, -115, 111, -126, 93, 110, 111, 104, -101, 99, -72, -111, 123, -74, 80, 103, -122, 104, -76, -79, 41, 110, 111, 104, -101, 99, -72, -111, 122, -98, 109, -9, Ascii.SYN, -8, 36, 33, -71, -2, -1, -8, Ascii.VT, -13, 40, 1, -22, Ascii.SO, Ascii.DC2, -51, -2, -1, -8, Ascii.VT, -13, 40, 1, -21, 38, -36, -5, Ascii.GS, -1, -107, -24, 7, -27, Ascii.DC2, -21, 56, 1, -82, Ascii.DC2, Ascii.GS, -27, Ascii.DC2, -21, Ascii.CAN, 33, -34, ByteSourceJsonBootstrapper.UTF8_BOM_1, -18, -23, Ascii.SUB, -30, Ascii.EM, -100, -58, 50, 45, -41, -64, 56, -56, 54, 60, 47, -30, 49, -64, 108, 108, -99, SignedBytes.MAX_POWER_OF_TWO, -127, -101, 99, -109, 109, 103, 116, 71, -92, -104, 39, -33, 99, 108, -108, 99, -102, 105, 80, -81, -98, -97, -104, 107, -109, 104, -128, Ascii.US, -30, -20, 16, 2, -30, Ascii.SYN, ByteSourceJsonBootstrapper.UTF8_BOM_1, -25, 103, 59, 63, -57, 45, 62, 39, -35, -51, 47, -62, -58, 63, -63, -55, 62, 49, Ascii.RS, 41, -122, 62, 49, 62, 9, -119, 57, 55, -53, -63, 46, -62, -50, 121, -15, -41, 41, -53, -127, -114, 121, -127, 97, -115, -119, -87, 89, -125, 114, -127, Ascii.ESC, -20, 3, 50, -33, -14, -8, 52, -48, -8, 104, -35, 63, -46, -42, 47, -47, -39, 46, 33, Ascii.SO, 38, 37, -41, -15, 6, -106, 46, 33, 46, Ascii.EM, -103, 41, 39, -37, -47, 62, -46, -34, 105, -31, -57, 57, -37, -107, -44, 46, -40, -39, 42, -38, 40, -3, -1, -33, 36, 2, 59, -50, 33, 36, -41, 50, -3, 0, -48, 33};
        j = new char[]{27773, 58098, 29044, 51181, 22095, 42168, 15167, 35232, 6165, 28298, 64981, 19572, 49896, 20818, 42955, 13884, 33976, 27771, 58105, 29028, 51151, 22081, 42162, 15152, 35311, 6161, 28288, 65014, 19553, 49891, 20829, 42968, 13943, 33978, 6954, 27102, 63549, 20351, 56808, 11375, 41680, 12613, 34746, 5637, 25764, 64280, 18818, 55547, 12140, 48584, 27773, 58098, 29044, 51181, 22095, 42168, 15167, 35232, 6165, 28298, 64977, 19579, 49888, 20828, 33980, 2631, 39371, 12147, 48873, 27771, 58105, 29028, 51151, 22081, 42162, 15152, 35311, 6161, 28288, 65014, 19553, 49891, 20829, 42968, 13943, 33978, 6954, 27102, 63550, 20343, 56812, 11370, 41680, 12630, 34730, 5690, 25760, 46125, 15010, 43326, 8072, 36364, 31978, 58224, 20980, 49249, 46810, 9658, 37937, 6847, 35077, 32661, 61034, 23803, 50019, 45509};
        h = 5838010663670375063L;
    }

    static void init$0() {
        $$a = new byte[]{102, 77, -36, 111};
        $$b = 109;
    }

    public static es b(gt gtVar) throws Throwable {
        boolean z;
        try {
            try {
                gtVar.f();
            } catch (gv e2) {
                throw new ev(e2);
            } catch (IOException e3) {
                throw new et(e3);
            } catch (NumberFormatException e4) {
                throw new ev(e4);
            }
        } catch (EOFException e5) {
            e = e5;
            z = true;
        }
        try {
            es esVarB = gj.z.b(gtVar);
            int i = g + 25;
            f = i % 128;
            if (i % 2 != 0) {
                return esVarB;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        } catch (EOFException e6) {
            e = e6;
            z = false;
            if (z) {
                eq eqVar = eq.b;
                f = (g + 111) % 128;
                return eqVar;
            }
            throw new ev(e);
        }
    }

    public static void c(es esVar, gu guVar) throws IOException {
        int i = f + 15;
        g = i % 128;
        if (i % 2 == 0) {
            gj.z.a(guVar, esVar);
            int i2 = g + 109;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 21 / 0;
                return;
            }
            return;
        }
        gj.z.a(guVar, esVar);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void k(char c2, int i, int i2, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            int i3 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(j[i + i3])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    objD = al.c((char) (45150 - TextUtils.getTrimmedLength("")), 2149 - TextUtils.lastIndexOf("", '0', 0), 23 - TextUtils.lastIndexOf("", '0', 0, 0), 1926116241, false, $$c((byte) ($$b & 183), b2, b2), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(h), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    objD2 = al.c((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), 1833 - TextUtils.lastIndexOf("", '0'), ImageFormat.getBitsPerPixel(0) + 25, -1880730373, false, $$c((byte) 38, b3, b3), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 2340, TextUtils.indexOf("", "", 0) + 24, -1839099840, false, $$c((byte) 34, b4, b4), new Class[]{Object.class, Object.class});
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
            int i4 = $11 + 35;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                cArr[hhVar.e] = (char) jArr[hhVar.e];
                Object[] objArr5 = {hhVar, hhVar};
                Object objD4 = al.d(898558648);
                if (objD4 == null) {
                    byte b5 = (byte) 0;
                    objD4 = al.c((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), 2341 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), -1839099840, false, $$c((byte) 34, b5, b5), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                int i5 = 34 / 0;
            } else {
                cArr[hhVar.e] = (char) jArr[hhVar.e];
                Object[] objArr6 = {hhVar, hhVar};
                Object objD5 = al.d(898558648);
                if (objD5 == null) {
                    byte b6 = (byte) 0;
                    objD5 = al.c((char) Gravity.getAbsoluteGravity(0, 0), 2341 - (ViewConfiguration.getScrollBarSize() >> 8), TextUtils.getTrimmedLength("") + 24, -1839099840, false, $$c((byte) 34, b6, b6), new Class[]{Object.class, Object.class});
                }
                ((Method) objD5).invoke(null, objArr6);
            }
        }
        String str = new String(cArr);
        int i6 = $10 + 81;
        $11 = i6 % 128;
        if (i6 % 2 != 0) {
            objArr[0] = str;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static Writer c(Appendable appendable) {
        int i = (f + 85) % 128;
        g = i;
        if (!(appendable instanceof Writer)) {
            return new a(appendable);
        }
        f = (i + 89) % 128;
        return (Writer) appendable;
    }

    static final class a extends Writer {
        private final b a = new b((byte) 0);
        private final Appendable b;

        @Override // java.io.Writer, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
        }

        @Override // java.io.Writer, java.io.Flushable
        public final void flush() {
        }

        @Override // java.io.Writer, java.lang.Appendable
        public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence) throws IOException {
            return append(charSequence);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public final /* bridge */ /* synthetic */ Appendable append(CharSequence charSequence, int i, int i2) throws IOException {
            return append(charSequence, i, i2);
        }

        a(Appendable appendable) {
            this.b = appendable;
        }

        @Override // java.io.Writer
        public final void write(int i) throws IOException {
            this.b.append((char) i);
        }

        @Override // java.io.Writer
        public final void write(String str, int i, int i2) throws IOException {
            Objects.requireNonNull(str);
            this.b.append(str, i, i2 + i);
        }

        @Override // java.io.Writer, java.lang.Appendable
        public final Writer append(CharSequence charSequence) throws IOException {
            this.b.append(charSequence);
            return this;
        }

        @Override // java.io.Writer, java.lang.Appendable
        public final Writer append(CharSequence charSequence, int i, int i2) throws IOException {
            this.b.append(charSequence, i, i2);
            return this;
        }

        public static class b implements CharSequence {
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static final byte[] $$c = null;
            private static final int $$d = 0;
            private static int $10;
            private static int $11;
            private static char[] a;
            private static int c;
            private static boolean d;
            private static int h;
            private static boolean i;
            private static int j;
            String b;
            char[] e;

            /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0022  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0022 -> B:23:0x002a). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$e(int r6, int r7, int r8) {
                /*
                    byte[] r0 = com.facetec.sdk.fv.a.b.$$c
                    int r6 = 122 - r6
                    int r8 = r8 * 3
                    int r8 = 4 - r8
                    int r7 = r7 * 4
                    int r1 = 1 - r7
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    if (r0 != 0) goto L14
                    r3 = r8
                    r4 = r2
                    goto L2a
                L14:
                    r3 = r2
                L15:
                    byte r4 = (byte) r6
                    r1[r3] = r4
                    int r4 = 0 - r7
                    if (r3 != r4) goto L22
                    java.lang.String r6 = new java.lang.String
                    r6.<init>(r1, r2)
                    return r6
                L22:
                    r4 = r0[r8]
                    int r3 = r3 + 1
                    r5 = r3
                    r3 = r6
                    r6 = r4
                    r4 = r5
                L2a:
                    int r6 = -r6
                    int r8 = r8 + 1
                    int r6 = r6 + r3
                    r3 = r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fv.a.b.$$e(int, int, int):java.lang.String");
            }

            static {
                init$1();
                $10 = 0;
                $11 = 1;
                init$0();
                j = 0;
                h = 1;
                a = new char[]{5757, 5747, 5760, 5729, 5730, 5745, 5759, 5746, 5763, 5751, 5750, 5731, 5744, 5728, 5711, 5733, 5790, 5814, 5815, 5709, 5755, 5752, 5735, 5748, 5758, 5813};
                c = -1919674684;
                d = true;
                i = true;
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x001d  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002d). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static void g(int r6, short r7, byte r8, java.lang.Object[] r9) {
                /*
                    int r8 = r8 * 3
                    int r8 = 4 - r8
                    int r6 = r6 * 4
                    int r6 = r6 + 99
                    byte[] r0 = com.facetec.sdk.fv.a.b.$$a
                    int r7 = r7 * 3
                    int r1 = r7 + 1
                    byte[] r1 = new byte[r1]
                    r2 = 0
                    if (r0 != 0) goto L17
                    r6 = r7
                    r3 = r8
                    r4 = r2
                    goto L2d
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
                    r4 = r0[r8]
                    int r3 = r3 + 1
                    r5 = r3
                    r3 = r8
                    r8 = r4
                    r4 = r5
                L2d:
                    int r8 = -r8
                    int r3 = r3 + 1
                    int r6 = r6 + r8
                    r8 = r3
                    r3 = r4
                    goto L18
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fv.a.b.g(int, short, byte, java.lang.Object[]):void");
            }

            static void init$0() {
                $$a = new byte[]{121, 74, -2, Ascii.EM};
                $$b = 99;
            }

            static void init$1() {
                $$c = new byte[]{95, -40, 39, -26};
                $$d = 111;
            }

            private b() {
            }

            /* synthetic */ b(byte b) {
                this();
            }

            @Override // java.lang.CharSequence
            public int length() {
                int i2 = j;
                int i3 = i2 + 119;
                h = i3 % 128;
                Object obj = null;
                if (i3 % 2 == 0) {
                    int length = this.e.length;
                    obj.hashCode();
                    throw null;
                }
                int length2 = this.e.length;
                int i4 = i2 + 87;
                h = i4 % 128;
                if (i4 % 2 != 0) {
                    return length2;
                }
                throw null;
            }

            @Override // java.lang.CharSequence
            public char charAt(int i2) {
                int i3 = h;
                int i4 = i3 + 45;
                j = i4 % 128;
                if (i4 % 2 != 0) {
                    char c2 = this.e[i2];
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                char c3 = this.e[i2];
                int i5 = i3 + 107;
                j = i5 % 128;
                if (i5 % 2 != 0) {
                    int i6 = 65 / 0;
                }
                return c3;
            }

            @Override // java.lang.CharSequence
            public CharSequence subSequence(int i2, int i3) {
                String str = new String(this.e, i2, i3 - i2);
                int i4 = h + 33;
                j = i4 % 128;
                if (i4 % 2 == 0) {
                    return str;
                }
                throw null;
            }

            @Override // java.lang.CharSequence
            public String toString() {
                int i2 = h + 33;
                j = i2 % 128;
                if (i2 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (this.b == null) {
                    this.b = new String(this.e);
                    h = (j + 65) % 128;
                }
                return this.b;
            }

            private static void f(int[] iArr, String str, int i2, String str2, Object[] objArr) throws Throwable {
                long j2;
                String str3 = str2;
                int i3 = $11;
                int i4 = i3 + 75;
                $10 = i4 % 128;
                Object bytes = str3;
                if (i4 % 2 != 0) {
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (str3 != null) {
                    $10 = (i3 + 121) % 128;
                    bytes = str3.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                char[] charArray = str != null ? str.toCharArray() : str;
                hn hnVar = new hn();
                char[] cArr = a;
                int i5 = 0;
                if (cArr != null) {
                    int length = cArr.length;
                    char[] cArr2 = new char[length];
                    int i6 = 0;
                    while (i6 < length) {
                        try {
                            Object[] objArr2 = new Object[1];
                            objArr2[i5] = Integer.valueOf(cArr[i6]);
                            Object objD = al.d(484843984);
                            if (objD == null) {
                                byte b = (byte) i5;
                                objD = al.c((char) TextUtils.getCapsMode("", i5, i5), Gravity.getAbsoluteGravity(i5, i5) + 1811, Color.alpha(i5) + 23, -1157014744, false, $$e((byte) 57, b, b), new Class[]{Integer.TYPE});
                            }
                            cArr2[i6] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                            i6++;
                            $10 = ($11 + 51) % 128;
                            i5 = 0;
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
                long j3 = 0;
                if (objD2 == null) {
                    byte b2 = (byte) 0;
                    objD2 = al.c((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), Color.rgb(0, 0, 0) + 16777878, (Process.myTid() >> 22) + 23, 855894693, false, $$e((byte) 56, b2, b2), new Class[]{Integer.TYPE});
                }
                int iIntValue = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                int i7 = 870267758;
                if (i) {
                    hnVar.c = bArr.length;
                    char[] cArr3 = new char[hnVar.c];
                    hnVar.a = 0;
                    while (hnVar.a < hnVar.c) {
                        cArr3[hnVar.a] = (char) (cArr[bArr[(hnVar.c - 1) - hnVar.a] + i2] - iIntValue);
                        Object[] objArr4 = {hnVar, hnVar};
                        Object objD3 = al.d(i7);
                        if (objD3 == null) {
                            byte b3 = (byte) 0;
                            byte b4 = b3;
                            j2 = 0;
                            objD3 = al.c((char) (1 - (SystemClock.elapsedRealtimeNanos() > j3 ? 1 : (SystemClock.elapsedRealtimeNanos() == j3 ? 0 : -1))), 1236 - View.resolveSize(0, 0), 24 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1808776810, false, $$e(b3, b4, b4), new Class[]{Object.class, Object.class});
                        } else {
                            j2 = j3;
                        }
                        ((Method) objD3).invoke(null, objArr4);
                        j3 = j2;
                        i7 = 870267758;
                    }
                    objArr[0] = new String(cArr3);
                    return;
                }
                if (d) {
                    $11 = ($10 + 23) % 128;
                    hnVar.c = charArray.length;
                    char[] cArr4 = new char[hnVar.c];
                    hnVar.a = 0;
                    while (hnVar.a < hnVar.c) {
                        cArr4[hnVar.a] = (char) (cArr[charArray[(hnVar.c - 1) - hnVar.a] - i2] - iIntValue);
                        Object[] objArr5 = {hnVar, hnVar};
                        Object objD4 = al.d(870267758);
                        if (objD4 == null) {
                            byte b5 = (byte) 0;
                            byte b6 = b5;
                            objD4 = al.c((char) View.combineMeasuredStates(0, 0), (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 1236, (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, -1808776810, false, $$e(b5, b6, b6), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD4).invoke(null, objArr5);
                    }
                    objArr[0] = new String(cArr4);
                    return;
                }
                int i8 = 0;
                hnVar.c = iArr.length;
                char[] cArr5 = new char[hnVar.c];
                while (true) {
                    hnVar.a = i8;
                    if (hnVar.a >= hnVar.c) {
                        objArr[0] = new String(cArr5);
                        return;
                    } else {
                        cArr5[hnVar.a] = (char) (cArr[iArr[(hnVar.c - 1) - hnVar.a] - i2] - iIntValue);
                        i8 = hnVar.a + 1;
                    }
                }
            }

            /* JADX WARN: Can't wrap try/catch for region: R(9:(2:209|151)|(5:153|218|154|155|(7:157|210|171|(1:173)(7:174|205|175|176|(2:178|(5:180|213|181|182|(2:184|(2:186|187)))(1:191))|196|197)|195|196|197)(1:158))(2:162|(3:165|211|166))|170|210|171|(0)(0)|195|196|197) */
            /* JADX WARN: Removed duplicated region for block: B:173:0x06e0  */
            /* JADX WARN: Removed duplicated region for block: B:174:0x06ef A[Catch: Exception -> 0x08cb, TRY_ENTER, TRY_LEAVE, TryCatch #3 {Exception -> 0x08cb, blocks: (B:171:0x06bd, B:174:0x06ef, B:176:0x074f, B:178:0x0757, B:180:0x07b0, B:182:0x07d6, B:189:0x08ba, B:190:0x08c0, B:193:0x08c4, B:194:0x08ca, B:175:0x06f9, B:181:0x07ba), top: B:210:0x06bd, inners: #0, #5 }] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public static java.lang.Object[] c(int r35, int r36) throws java.lang.Throwable {
                /*
                    Method dump skipped, instruction units count: 2412
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fv.a.b.c(int, int):java.lang.Object[]");
            }
        }

        @Override // java.io.Writer
        public final void write(char[] cArr, int i, int i2) throws IOException {
            b bVar = this.a;
            bVar.e = cArr;
            bVar.b = null;
            this.b.append(this.a, i, i2 + i);
        }
    }

    private static void i(int i, short s, int i2, int i3, byte b2, Object[] objArr) throws Throwable {
        long j2;
        int i4;
        hm hmVar = new hm();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(c)};
            Object objD = al.d(-852176267);
            if (objD == null) {
                byte b3 = (byte) 0;
                objD = al.c((char) View.resolveSizeAndState(0, 0, 0), Color.argb(0, 0, 0, 0) + 2222, ImageFormat.getBitsPerPixel(0) + 25, 1792780429, false, $$c(b3, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
            boolean z = iIntValue == -1;
            if (z) {
                byte[] bArr = a;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i5])};
                        Object objD2 = al.d(-1856077218);
                        if (objD2 == null) {
                            objD2 = al.c((char) (ImageFormat.getBitsPerPixel(0) + 1), 94 - (ViewConfiguration.getJumpTapTimeout() >> 16), (ViewConfiguration.getEdgeSlop() >> 16) + 23, 917633190, false, "E", new Class[]{Integer.TYPE});
                        }
                        bArr2[i5] = ((Byte) ((Method) objD2).invoke(null, objArr3)).byteValue();
                    }
                    bArr = bArr2;
                }
                if (bArr == null) {
                    j2 = 1009991189275744878L;
                    iIntValue = (short) (((short) (((long) d[i2 + ((int) (((long) e) ^ 1009991189275744878L))]) ^ 1009991189275744878L)) + ((int) (((long) c) ^ 1009991189275744878L)));
                } else {
                    int i6 = $11 + 9;
                    $10 = i6 % 128;
                    if (i6 % 2 != 0) {
                        byte[] bArr3 = a;
                        Object[] objArr4 = {Integer.valueOf(i2), Integer.valueOf(e)};
                        Object objD3 = al.d(-852176267);
                        if (objD3 == null) {
                            byte b4 = (byte) 0;
                            objD3 = al.c((char) (ViewConfiguration.getScrollBarFadeDuration() >> 16), 2222 - View.resolveSizeAndState(0, 0, 0), TextUtils.getTrimmedLength("") + 24, 1792780429, false, $$c(b4, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        i4 = ((byte) (((long) bArr3[((Integer) ((Method) objD3).invoke(null, objArr4)).intValue()]) ^ 1009991189275744878L)) << ((int) (((long) c) ^ 1009991189275744878L));
                    } else {
                        byte[] bArr4 = a;
                        Object[] objArr5 = {Integer.valueOf(i2), Integer.valueOf(e)};
                        Object objD4 = al.d(-852176267);
                        if (objD4 == null) {
                            byte b5 = (byte) 0;
                            objD4 = al.c((char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 2221, Color.alpha(0) + 24, 1792780429, false, $$c(b5, b5, b5), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        i4 = ((byte) (((long) bArr4[((Integer) ((Method) objD4).invoke(null, objArr5)).intValue()]) ^ 1009991189275744878L)) + ((int) (((long) c) ^ 1009991189275744878L));
                    }
                    iIntValue = (byte) i4;
                    j2 = 1009991189275744878L;
                }
            } else {
                j2 = 1009991189275744878L;
            }
            if (iIntValue > 0) {
                hmVar.b = ((i2 + iIntValue) - 2) + ((int) (((long) e) ^ j2)) + (!(z ^ true) ? 1 : 0);
                Object[] objArr6 = {hmVar, Integer.valueOf(i), Integer.valueOf(b), sb};
                Object objD5 = al.d(-1371371196);
                if (objD5 == null) {
                    byte b6 = (byte) 3;
                    byte b7 = (byte) (b6 - 3);
                    objD5 = al.c((char) ((Process.getThreadPriority(0) + 20) >> 6), View.combineMeasuredStates(0, 0) + 885, TextUtils.getCapsMode("", 0, 0) + 32, 162395068, false, $$c(b6, b7, b7), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objD5).invoke(null, objArr6)).append(hmVar.c);
                hmVar.d = hmVar.c;
                byte[] bArr5 = a;
                if (bArr5 != null) {
                    int length2 = bArr5.length;
                    byte[] bArr6 = new byte[length2];
                    for (int i7 = 0; i7 < length2; i7++) {
                        $10 = ($11 + 43) % 128;
                        bArr6[i7] = (byte) (((long) bArr5[i7]) ^ 1009991189275744878L);
                    }
                    $11 = ($10 + 45) % 128;
                    bArr5 = bArr6;
                }
                boolean z2 = bArr5 != null;
                hmVar.e = 1;
                while (hmVar.e < iIntValue) {
                    if (!(!z2)) {
                        byte[] bArr7 = a;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((byte) (((byte) (((long) bArr7[r7]) ^ 1009991189275744878L)) + s)) ^ b2));
                        $10 = ($11 + 83) % 128;
                    } else {
                        short[] sArr = d;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((short) (((short) (((long) sArr[r7]) ^ 1009991189275744878L)) + s)) ^ b2));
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r10v76, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v101, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r6v123 */
    /* JADX WARN: Type inference failed for: r6v135, types: [java.lang.Class[]] */
    /* JADX WARN: Type inference failed for: r6v151 */
    /* JADX WARN: Type inference failed for: r6v174, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v176 */
    /* JADX WARN: Type inference failed for: r6v195, types: [int] */
    /* JADX WARN: Type inference failed for: r6v199 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v200 */
    /* JADX WARN: Type inference failed for: r6v201 */
    /* JADX WARN: Type inference failed for: r6v3, types: [int] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v41, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v78 */
    /* JADX WARN: Type inference failed for: r6v87, types: [java.lang.reflect.Method] */
    /* JADX WARN: Type inference failed for: r6v88 */
    /* JADX WARN: Type inference failed for: r7v116, types: [java.lang.Class] */
    /* JADX WARN: Type inference failed for: r9v26, types: [java.lang.Object[]] */
    public static Object[] a(Context context, int i, int i2) {
        Object[] objArr;
        Object[] objArr2;
        int i3;
        int i4;
        int i5;
        short tapTimeout;
        float maxVolume;
        int i6;
        byte b2;
        Object[] objArr3;
        String str;
        Object[] objArr4;
        int length;
        int i7;
        ?? method = 2;
        if (context == null) {
            Object[] objArr5 = {null, new int[]{i}, new int[]{i}, new int[1]};
            int iNextInt = new Random().nextInt();
            int i8 = ~((~iNextInt) | (-16812325));
            int i9 = (((~(88509796 | iNextInt)) | 841510920 | i8) * (-470)) + 1197839763 + (((~(iNextInt | 930020716)) | i8) * 470);
            int i10 = (i9 << 1) - i9;
            int i11 = ((i2 | i10) << 1) - (i10 ^ i2);
            int i12 = i11 << 13;
            int i13 = ((~i12) & i11) | ((~i11) & i12);
            int i14 = i13 >>> 17;
            int i15 = (i13 & (~i14)) | ((~i13) & i14);
            int i16 = i15 << 5;
            ((int[]) objArr5[3])[0] = (i15 & (~i16)) | ((~i15) & i16);
            return objArr5;
        }
        try {
            try {
                int i17 = -(ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1));
                int iD = ly.d();
                int i18 = (i17 * PaymentManager.ERROR_SESSION_LOCKED) - 722392756;
                int i19 = ~i17;
                int i20 = -(-(((~(iD | (-1941177996))) | i19) * PaymentManager.CUSTOM_MESSAGE));
                int i21 = ~((i17 ^ (-1941177996)) | (i17 & (-1941177996)));
                int i22 = ~((iD & (-1941177996)) | (iD ^ (-1941177996)));
                int i23 = ((((i18 | i20) << 1) - (i20 ^ i18)) - (~(((i21 & i22) | (i21 ^ i22)) * 220))) - 1;
                int i24 = ((~(i19 | (-1941177996))) | (~((1941177995 & i17) | (i17 ^ 1941177995)))) * 110;
                short modifierMetaStateMask = (short) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                int i25 = -(ViewConfiguration.getWindowTouchSlop() >> 8);
                int i26 = -(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)));
                Object[] objArr6 = new Object[1];
                i(((i23 | i24) << 1) - (i23 ^ i24), modifierMetaStateMask, (1157378457 ^ i25) + ((i25 & 1157378457) << 1), (i26 & (-28)) + (i26 | (-28)), (byte) ((-21) - (~(-(-(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))))), objArr6);
                objArr = (Object[]) Array.newInstance(Class.forName((String) objArr6[0]), 2);
                int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                short packedPositionType = (short) ExpandableListView.getPackedPositionType(0L);
                int i27 = -View.getDefaultSize(0, 0);
                int i28 = -((Process.getThreadPriority(0) + 20) >> 6);
                int windowTouchSlop = ViewConfiguration.getWindowTouchSlop() >> 8;
                int iD2 = ly.d();
                int i29 = ~windowTouchSlop;
                int i30 = ~iD2;
                int i31 = ~((windowTouchSlop ^ 4) | (windowTouchSlop & 4));
                int i32 = ~((i29 ^ i30) | (i30 & i29));
                int i33 = i31 | i32;
                int i34 = ~(windowTouchSlop | iD2);
                int i35 = (windowTouchSlop & (-5)) | (windowTouchSlop ^ (-5));
                int i36 = ~((iD2 & i35) | (i35 ^ iD2));
                byte b3 = (byte) (((windowTouchSlop * (-337)) - 1695) + (((i33 ^ i34) | (i34 & i33)) * (-338)) + ((~((i29 ^ (-5)) | (i29 & (-5)))) * 338) + (((i36 ^ i32) | (i32 & i36)) * 338));
                Object[] objArr7 = new Object[1];
                i((keyRepeatTimeout >> 16) - 1941178035, packedPositionType, (1157378495 ^ i27) + ((1157378495 & i27) << 1), ((i28 | (-29)) << 1) - (i28 ^ (-29)), b3, objArr7);
                try {
                    objArr2 = new Object[]{(String) objArr7[0]};
                    int iRgb = Color.rgb(0, 0, 0);
                    int i37 = iRgb * 495;
                    int i38 = ((-458187876) & i37) + (i37 | (-458187876));
                    int i39 = -(-(((1924400779 & iRgb) | (1924400779 ^ iRgb)) * (-988)));
                    int i40 = (i38 ^ i39) + ((i39 & i38) << 1);
                    i3 = ~i;
                    int i41 = ~iRgb;
                    int i42 = ((-1924400780) | i41 | i3) * 494;
                    i4 = ((i40 | i42) << 1) - (i40 ^ i42);
                    int i43 = ~((i41 & 1924400779) | (1924400779 ^ i41));
                    int i44 = ~((-1924400780) | i3);
                    int i45 = (i43 & i44) | (i43 ^ i44);
                    int i46 = ~((iRgb ^ (-1924400780)) | ((-1924400780) & iRgb));
                    i5 = -(-(((i46 ^ i45) | (i46 & i45)) * 494));
                    tapTimeout = (short) (ViewConfiguration.getTapTimeout() >> 16);
                    maxVolume = AudioTrack.getMaxVolume();
                    i6 = -(ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1));
                    int iBlue = Color.blue(0);
                    int iD3 = ly.d();
                    int i47 = -(-(iBlue * (-963)));
                    int i48 = (((i47 | (-964)) << 1) - (i47 ^ (-964))) - 18335;
                    int i49 = ~iBlue;
                    int i50 = ~((iD3 ^ 18) | (iD3 & 18));
                    int i51 = -(-(((i49 ^ i50) | (i50 & i49)) * (-964)));
                    int i52 = (i48 & i51) + (i48 | i51);
                    int i53 = -(-(((~((iBlue & 18) | (iBlue ^ 18))) | (~((~iD3) | 18))) * (-964)));
                    b2 = (byte) ((i52 & i53) + (i53 | i52));
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            method = i2;
        }
        try {
            Object[] objArr8 = new Object[1];
            i(((i4 | i5) << 1) - (i5 ^ i4), tapTimeout, (maxVolume > 0.0f ? 1 : (maxVolume == 0.0f ? 0 : -1)) + 1157378456, (-29) - (~i6), b2, objArr8);
            try {
                objArr[0] = Class.forName((String) objArr8[0]).getDeclaredConstructor(String.class).newInstance(objArr2);
                int i54 = -((byte) KeyEvent.getModifierMetaStateMask());
                short sIndexOf = (short) TextUtils.indexOf("", "", 0, 0);
                int i55 = -TextUtils.indexOf((CharSequence) "", '0', 0);
                int capsMode = TextUtils.getCapsMode("", 0, 0);
                int i56 = -Drawable.resolveOpacity(0, 0);
                Object[] objArr9 = new Object[1];
                i((-1941178037) - (~i54), sIndexOf, (1157378525 & i55) + (i55 | 1157378525), (-30) - (~capsMode), (byte) (((i56 | 107) << 1) - (i56 ^ 107)), objArr9);
                method = (String) objArr9[0];
                try {
                    ?? r9 = {method};
                    int i57 = -(-View.getDefaultSize(0, 0));
                    short jumpTapTimeout = (short) (ViewConfiguration.getJumpTapTimeout() >> 16);
                    int i58 = -(-(PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                    int i59 = -(Process.myPid() >> 22);
                    int i60 = i59 * 50;
                    int i61 = ~((i3 ^ 28) | (i3 & 28));
                    int i62 = ~((i59 ^ 28) | (i59 & 28));
                    int i63 = ~i59;
                    int i64 = ~((i63 ^ i3) | (i63 & i3));
                    int i65 = (i64 ^ 28) | (i64 & 28);
                    int i66 = ~(i59 | i);
                    int i67 = (((((i60 | 2813) << 1) - (i60 ^ 2813)) - (~(((i61 ^ i62) | (i61 & i62)) * 98))) - 1) + (((i65 ^ i66) | (i65 & i66)) * (-49));
                    int i68 = ~((i ^ 28) | (i & 28));
                    int i69 = ~((i59 ^ (-29)) | (i59 & (-29)));
                    int i70 = -(-(((i69 ^ i68) | (i68 & i69)) * 49));
                    int i71 = -Color.argb(0, 0, 0, 0);
                    Object[] objArr10 = new Object[1];
                    i((-1941177997) - (~i57), jumpTapTimeout, ((1157378457 | i58) << 1) - (i58 ^ 1157378457), (i67 & i70) + (i70 | i67), (byte) ((i71 ^ (-19)) + ((i71 & (-19)) << 1)), objArr10);
                    method = 0;
                    method = 0;
                    objArr[1] = Class.forName((String) objArr10[0]).getDeclaredConstructor(String.class).newInstance(r9);
                    try {
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                        int iD4 = ly.d();
                        int i72 = iMakeMeasureSpec * 829;
                        int i73 = (1376169855 ^ i72) + ((i72 & 1376169855) << 1);
                        int i74 = ~iMakeMeasureSpec;
                        int i75 = ~((i74 ^ 1941178004) | (1941178004 & i74));
                        int i76 = ~iD4;
                        int i77 = ~((i76 & iMakeMeasureSpec) | (i76 ^ iMakeMeasureSpec) | (-1941178005));
                        int i78 = -(-(((i75 & i77) | (i75 ^ i77)) * (-828)));
                        int i79 = (i73 & i78) + (i78 | i73);
                        int i80 = (iMakeMeasureSpec ^ (-1941178005)) | ((-1941178005) & iMakeMeasureSpec);
                        int i81 = -(-(((i76 ^ i80) | (i76 & i80)) * (-828)));
                        short offsetAfter = (short) TextUtils.getOffsetAfter("", 0);
                        int i82 = -Color.argb(0, 0, 0, 0);
                        Object[] objArr11 = new Object[1];
                        i((((i79 | i81) << 1) - (i81 ^ i79)) + ((~i80) * 828), offsetAfter, (1157378557 & i82) + (1157378557 | i82), (-29) - (~(-(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))), (byte) (120 - (~(-(-(SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)))))), objArr11);
                        Class<?> cls = Class.forName((String) objArr11[0]);
                        int i83 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        int i84 = i83 * 141;
                        int i85 = (i84 ^ 279) + ((i84 & 279) << 1);
                        int i86 = (i85 & (-140)) + (i85 | (-140));
                        int i87 = ~i83;
                        int i88 = -(-((~((~i3) | i3)) * (-280)));
                        int i89 = (i86 ^ i88) + ((i86 & i88) << 1);
                        int i90 = ~((i83 ^ i3) | (i83 & i3));
                        int i91 = (i90 ^ i87) | (i90 & i87);
                        int i92 = (~i87) | i87;
                        int i93 = ~((i92 ^ i) | (i92 & i));
                        int i94 = -(-(((i91 ^ i93) | (i91 & i93)) * 140));
                        char c2 = (char) ((i89 & i94) + (i94 | i89));
                        int iIndexOf = TextUtils.indexOf("", "", 0, 0);
                        int maxKeyCode = KeyEvent.getMaxKeyCode() >> 16;
                        Object[] objArr12 = new Object[1];
                        k(c2, iIndexOf, (maxKeyCode & 17) + (maxKeyCode | 17), objArr12);
                        method = 0;
                        method = 0;
                        Object objInvoke = cls.getMethod((String) objArr12[0], null).invoke(context, null);
                        try {
                            long elapsedCpuTime = Process.getElapsedCpuTime();
                            short sArgb = (short) Color.argb(0, 0, 0, 0);
                            int i95 = -ImageFormat.getBitsPerPixel(0);
                            int i96 = -TextUtils.lastIndexOf("", '0');
                            int i97 = -Color.argb(0, 0, 0, 0);
                            byte b4 = (byte) ((i97 ^ 122) + ((i97 & 122) << 1));
                            Object[] objArr13 = new Object[1];
                            i((elapsedCpuTime > 0L ? 1 : (elapsedCpuTime == 0L ? 0 : -1)) - 1941178006, sArgb, 1157378555 - (~i95), (i96 ^ (-30)) + ((i96 & (-30)) << 1), b4, objArr13);
                            Class<?> cls2 = Class.forName((String) objArr13[0]);
                            int i98 = -View.MeasureSpec.getMode(0);
                            int i99 = -(-(SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)));
                            short s = (short) ((~i99) + (i99 << 1));
                            int offsetBefore = TextUtils.getOffsetBefore("", 0);
                            int i100 = -(ViewConfiguration.getDoubleTapTimeout() >> 16);
                            int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                            Object[] objArr14 = new Object[1];
                            i((((-1941177999) | i98) << 1) - (i98 ^ (-1941177999)), s, ((1157378580 | offsetBefore) << 1) - (offsetBefore ^ 1157378580), ((i100 | (-29)) << 1) - (i100 ^ (-29)), (byte) ((bitsPerPixel ^ 81) + ((bitsPerPixel & 81) << 1)), objArr14);
                            method = cls2.getMethod((String) objArr14[0], null);
                            Object objInvoke2 = method.invoke(context, null);
                            method = 2;
                            try {
                                Object[] objArr15 = {objInvoke2, 64};
                                char cResolveOpacity = (char) Drawable.resolveOpacity(0, 0);
                                int scrollBarSize = ViewConfiguration.getScrollBarSize();
                                int i101 = -(-TextUtils.indexOf("", "", 0, 0));
                                Object[] objArr16 = new Object[1];
                                k(cResolveOpacity, (scrollBarSize >> 8) + 17, (i101 & 33) + (i101 | 33), objArr16);
                                ?? cls3 = Class.forName((String) objArr16[0]);
                                char cIndexOf = (char) TextUtils.indexOf("", "", 0);
                                int i102 = -KeyEvent.normalizeMetaState(0);
                                int i103 = -(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1));
                                Object[] objArr17 = new Object[1];
                                k(cIndexOf, 49 - (~i102), (i103 & 15) + (i103 | 15), objArr17);
                                String str2 = (String) objArr17[0];
                                method = Integer.TYPE;
                                Object objInvoke3 = cls3.getMethod(str2, new Class[]{String.class, method}).invoke(objInvoke, objArr15);
                                int i104 = -(KeyEvent.getMaxKeyCode() >> 16);
                                short sKeyCodeFromString = (short) KeyEvent.keyCodeFromString("");
                                long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
                                int iLastIndexOf = TextUtils.lastIndexOf("", '0');
                                int i105 = iLastIndexOf * 530;
                                int i106 = ((i105 | 1058) << 1) - (i105 ^ 1058);
                                int i107 = ((i106 | (-14840)) << 1) - (i106 ^ (-14840));
                                int i108 = ~((i3 ^ iLastIndexOf) | (i3 & iLastIndexOf));
                                int i109 = ~(iLastIndexOf | (-28));
                                int i110 = -(-(((i108 ^ i109) | (i108 & i109)) * 529));
                                int i111 = (i107 ^ i110) + ((i107 & i110) << 1);
                                int i112 = ~((iLastIndexOf & i) | (iLastIndexOf ^ i));
                                int i113 = ((i112 ^ 27) | (i112 & 27)) * 529;
                                int iMyPid = Process.myPid() >> 22;
                                Object[] objArr18 = new Object[1];
                                i((-1941178006) - (~i104), sKeyCodeFromString, (jElapsedRealtimeNanos > 0L ? 1 : (jElapsedRealtimeNanos == 0L ? 0 : -1)) + 1157378593, (i111 ^ i113) + ((i113 & i111) << 1), (byte) ((iMyPid ^ 11) + ((iMyPid & 11) << 1)), objArr18);
                                Class<?> cls4 = Class.forName((String) objArr18[0]);
                                int i114 = -((byte) KeyEvent.getModifierMetaStateMask());
                                int iLastIndexOf2 = TextUtils.lastIndexOf("", '0');
                                short s2 = (short) ((iLastIndexOf2 ^ 1) + ((iLastIndexOf2 & 1) << 1));
                                int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                                int i115 = packedPositionGroup * (-1939);
                                int i116 = ~((1157378624 ^ i3) | (1157378624 & i3));
                                int i117 = ((((-1466787648) | i115) << 1) - (i115 ^ (-1466787648))) + (((~(((-1157378625) ^ packedPositionGroup) | ((-1157378625) & packedPositionGroup))) | i116) * (-970));
                                int i118 = ~packedPositionGroup;
                                int i119 = (~((1157378624 ^ i118) | (1157378624 & i118))) * 1940;
                                int i120 = (i117 ^ i119) + ((i119 & i117) << 1);
                                int i121 = ~((i118 ^ (-1157378625)) | ((-1157378625) & i118));
                                int i122 = -(-(((i121 ^ i116) | (i116 & i121)) * 970));
                                int iLastIndexOf3 = TextUtils.lastIndexOf("", '0', 0, 0);
                                int i123 = (iLastIndexOf3 * 236) - 13188;
                                int i124 = ~iLastIndexOf3;
                                int i125 = ((~(i124 | i3)) | (-28)) * (-235);
                                int i126 = ((i123 | i125) << 1) - (i123 ^ i125);
                                int i127 = -(-(((~(i124 | i)) | (-28)) * (-470)));
                                int i128 = ((i126 | i127) << 1) - (i127 ^ i126);
                                int i129 = ~(iLastIndexOf3 | 27);
                                int i130 = (i124 & (-28)) | (i124 ^ (-28));
                                int i131 = ~((i130 ^ i) | (i130 & i));
                                int i132 = ((i129 ^ i131) | (i129 & i131)) * 235;
                                int i133 = (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                                int iD5 = ly.d();
                                int i134 = i133 * 960;
                                int i135 = ((-243459) ^ i134) + ((i134 & (-243459)) << 1);
                                int i136 = ~iD5;
                                objArr3 = objArr;
                                int i137 = ~((i136 ^ (-128)) | (i136 & (-128)));
                                str = "";
                                int i138 = ~((i133 ^ iD5) | (i133 & iD5));
                                int i139 = ((i137 ^ i138) | (i138 & i137)) * 959;
                                int i140 = (i135 & i139) + (i139 | i135);
                                int i141 = (122752 ^ i140) + ((i140 & 122752) << 1);
                                int i142 = ~((iD5 & (-128)) | (iD5 ^ (-128)));
                                int i143 = ~((i133 ^ i136) | (i133 & i136));
                                int i144 = -(-(((i142 ^ i143) | (i143 & i142)) * 959));
                                Object[] objArr19 = new Object[1];
                                i((i114 | (-1941177988)) + ((-1941177988) & i114), s2, (i120 & i122) + (i122 | i120), ((i128 | i132) << 1) - (i132 ^ i128), (byte) ((i141 ^ i144) + ((i141 & i144) << 1)), objArr19);
                                objArr4 = (Object[]) cls4.getField((String) objArr19[0]).get(objInvoke3);
                                length = objArr4.length;
                                i7 = 0;
                            } catch (Throwable th2) {
                                Throwable cause = th2.getCause();
                                if (cause != null) {
                                    throw cause;
                                }
                                throw th2;
                            }
                        } catch (Throwable th3) {
                            Throwable cause2 = th3.getCause();
                            if (cause2 != null) {
                                throw cause2;
                            }
                            throw th3;
                        }
                    } catch (Throwable th4) {
                        Throwable cause3 = th4.getCause();
                        if (cause3 != null) {
                            throw cause3;
                        }
                        throw th4;
                    }
                } catch (Throwable th5) {
                    Throwable cause4 = th5.getCause();
                    if (cause4 != null) {
                        throw cause4;
                    }
                    throw th5;
                }
            } catch (Throwable unused3) {
            }
            while (i7 < length) {
                Object obj = objArr4[i7];
                int i145 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                int i146 = i145 * AppToAppConstants.ERROR_MAX_PAN_PROVISION_NUM_REACHED;
                int i147 = ~(((-59647) & i) | ((-59647) ^ i));
                int i148 = ~((i3 ^ i145) | (i3 & i145));
                int i149 = (i147 & i148) | (i147 ^ i148);
                int i150 = ~((i3 ^ 59646) | (i3 & 59646));
                int i151 = ~i145;
                int i152 = (-59647) | i151;
                int i153 = ~((i152 & i) | (i152 ^ i));
                int i154 = ~((i151 ^ i3) | (i151 & i3) | 59646);
                char c3 = (char) ((((((30836982 & i146) + (i146 | 30836982)) + (((i149 ^ i150) | (i149 & i150)) * AppToAppConstants.ERROR_WALLET_ID_MISMATCH)) - (~(-(-(((i153 & i154) | (i153 ^ i154)) * 516))))) - 1) + (((~((i151 ^ 59646) | (i151 & 59646))) | i150) * 516));
                int trimmedLength = TextUtils.getTrimmedLength(str);
                int i155 = -(ViewConfiguration.getPressedStateDuration() >> 16);
                Object[] objArr20 = new Object[1];
                k(c3, (trimmedLength ^ 64) + ((trimmedLength & 64) << 1), (i155 ^ 5) + ((i155 & 5) << 1), objArr20);
                method = 0;
                try {
                    Object[] objArr21 = {(String) objArr20[0]};
                    int mode = View.MeasureSpec.getMode(0);
                    short sResolveOpacity = (short) Drawable.resolveOpacity(0, 0);
                    int i156 = -(-(SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)));
                    int i157 = (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1));
                    Object[] objArr22 = new Object[1];
                    i(mode - 1941177996, sResolveOpacity, ((1157378633 | i156) << 1) - (1157378633 ^ i156), (i157 & (-29)) + (i157 | (-29)), (byte) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 82), objArr22);
                    ?? cls5 = Class.forName((String) objArr22[0]);
                    String str3 = str;
                    int i158 = -TextUtils.getCapsMode(str3, 0, 0);
                    int i159 = i158 * (-344);
                    int i160 = (2045300776 & i159) + (i159 | 2045300776);
                    int i161 = ~i158;
                    int i162 = (1941177998 ^ i161) | (1941177998 & i161);
                    int i163 = ~i162;
                    int i164 = ~((i161 ^ i) | (i161 & i));
                    int i165 = ((i163 ^ i164) | (i163 & i164)) * 345;
                    int i166 = ~((i161 & i3) | (i161 ^ i3));
                    int i167 = ~((i158 & 1941177998) | (1941177998 ^ i158));
                    short sIndexOf2 = (short) TextUtils.indexOf(str3, str3, 0, 0);
                    int iRed = Color.red(0);
                    int i168 = -(-Process.getGidForName(str3));
                    Object[] objArr23 = objArr4;
                    int i169 = length;
                    int i170 = -Color.argb(0, 0, 0, 0);
                    int i171 = i7;
                    Object[] objArr24 = new Object[1];
                    i((i160 & i165) + (i160 | i165) + (((i167 & i166) | (i166 ^ i167)) * 345) + ((~((i162 & i) | (i162 ^ i))) * 345), sIndexOf2, (iRed & 1157378671) + (iRed | 1157378671), (i168 & (-28)) + (i168 | (-28)), (byte) ((i170 ^ (-30)) + ((i170 & (-30)) << 1)), objArr24);
                    method = new Class[]{String.class};
                    Object objInvoke4 = cls5.getMethod((String) objArr24[0], method).invoke(null, objArr21);
                    try {
                        Object[] objArr25 = new Object[1];
                        k((char) Color.blue(0), 69 - TextUtils.indexOf(str3, str3), MotionEvent.axisFromString(str3) + 29, objArr25);
                        Class<?> cls6 = Class.forName((String) objArr25[0]);
                        int i172 = -((byte) KeyEvent.getModifierMetaStateMask());
                        int i173 = (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1));
                        short s3 = (short) ((~i173) + (i173 << 1));
                        int i174 = -ExpandableListView.getPackedPositionType(0L);
                        int i175 = -(ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int i176 = -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                        Object[] objArr26 = new Object[1];
                        i((((-1941177987) | i172) << 1) - (i172 ^ (-1941177987)), s3, ((1157378682 | i174) << 1) - (i174 ^ 1157378682), (i175 ^ (-29)) + ((i175 & (-29)) << 1), (byte) ((i176 & 108) + (i176 | 108)), objArr26);
                        method = 0;
                        method = 0;
                        try {
                            Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                            int fadingEdgeLength = ViewConfiguration.getFadingEdgeLength() >> 16;
                            short longPressTimeout = (short) (ViewConfiguration.getLongPressTimeout() >> 16);
                            int i177 = -(-(Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)));
                            int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration() >> 16;
                            int i178 = -(ViewConfiguration.getKeyRepeatTimeout() >> 16);
                            int iD6 = ly.d();
                            int i179 = (i178 * AppToAppConstants.ERROR_AUTH_CODE_EXPIRED) - 42476;
                            int i180 = ~i178;
                            int i181 = ~iD6;
                            int i182 = ~(i181 | i180);
                            int i183 = ((i182 & 82) | (i182 ^ 82)) * 519;
                            int i184 = (i180 ^ i181) | (i181 & i180);
                            int i185 = ~((i184 ^ 82) | (i184 & 82));
                            int i186 = ~((i178 ^ 82) | (i178 & 82) | iD6);
                            byte b5 = (byte) ((((i179 | i183) << 1) - (i179 ^ i183)) + (((i185 & i186) | (i185 ^ i186)) * AppToAppConstants.ERROR_AUTH_CODE_MAX_TRY_REACHED) + ((i178 | (~((iD6 ^ 82) | (iD6 & 82)))) * 519));
                            Object[] objArr28 = new Object[1];
                            i((fadingEdgeLength & (-1941177996)) + (fadingEdgeLength | (-1941177996)), longPressTimeout, 1157378632 - (~i177), (scrollBarFadeDuration & (-29)) + (scrollBarFadeDuration | (-29)), b5, objArr28);
                            Class<?> cls7 = Class.forName((String) objArr28[0]);
                            int i187 = -(-TextUtils.indexOf(str3, str3));
                            int i188 = -(-(ViewConfiguration.getScrollBarFadeDuration() >> 16));
                            int i189 = (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                            int iD7 = ly.d();
                            int i190 = ~i189;
                            int i191 = ~((iD7 ^ 19) | (iD7 & 19));
                            int i192 = ~((i190 & 19) | (i190 ^ 19));
                            int i193 = ~iD7;
                            int i194 = ~((i193 ^ 19) | (i193 & 19));
                            Object[] objArr29 = new Object[1];
                            k((char) (((55376 | i187) << 1) - (i187 ^ 55376)), ((i188 | 97) << 1) - (i188 ^ 97), (i189 * (-381)) + 3648 + (i190 * (-191)) + (((i189 & i191) | (i189 ^ i191)) * 191) + (((i192 & i194) | (i194 ^ i192)) * 191), objArr29);
                            method = (String) objArr29[0];
                            Object objInvoke5 = cls7.getMethod(method, InputStream.class).invoke(objInvoke4, objArr27);
                            Object[] objArr30 = objArr3;
                            int length2 = objArr30.length;
                            int i195 = 0;
                            while (i195 < 2) {
                                Object obj2 = objArr30[i195];
                                method = 48;
                                try {
                                    int iIndexOf2 = TextUtils.indexOf((CharSequence) str3, '0', 0);
                                    int iD8 = ly.d();
                                    int i196 = iIndexOf2 * (-947);
                                    int i197 = ~iIndexOf2;
                                    int i198 = ~(1941177994 | iD8);
                                    int i199 = (363052729 ^ i196) + ((i196 & 363052729) << 1) + (((i197 & i198) | (i198 ^ i197)) * (-948));
                                    int i200 = (1941177994 & i197) | (i197 ^ 1941177994);
                                    int i201 = ~iD8;
                                    int i202 = -(-((~((i201 ^ i200) | (i201 & i200))) * (-948)));
                                    short pressedStateDuration = (short) (ViewConfiguration.getPressedStateDuration() >> 16);
                                    int iIndexOf3 = TextUtils.indexOf((CharSequence) str3, '0', 0, 0);
                                    int windowTouchSlop2 = ViewConfiguration.getWindowTouchSlop() >> 8;
                                    int iD9 = ly.d();
                                    int i203 = windowTouchSlop2 * (-183);
                                    int i204 = ~windowTouchSlop2;
                                    int i205 = ~iD9;
                                    Object[] objArr31 = objArr30;
                                    int i206 = (i204 ^ i205) | (i204 & i205);
                                    int i207 = i195;
                                    int i208 = ~(i206 | (-29));
                                    int i209 = (i205 ^ 28) | (i205 & 28);
                                    int i210 = ~((i209 ^ windowTouchSlop2) | (i209 & windowTouchSlop2));
                                    Object obj3 = objInvoke5;
                                    int i211 = (i203 ^ 5307) + ((i203 & 5307) << 1) + (((i208 & i210) | (i208 ^ i210)) * (-184));
                                    int i212 = ~((i204 ^ 28) | (i204 & 28));
                                    int i213 = ~i206;
                                    int i214 = (i212 & i213) | (i212 ^ i213);
                                    int i215 = ~(i205 | 28);
                                    int i216 = -(-(((i214 ^ i215) | (i214 & i215)) * 184));
                                    int i217 = -TextUtils.getTrimmedLength(str3);
                                    int i218 = ~i217;
                                    int i219 = (i218 ^ (-67)) | (i218 & (-67));
                                    int i220 = ~((i219 ^ i3) | (i219 & i3));
                                    int i221 = ~(i217 | 66);
                                    int i222 = (i220 ^ i221) | (i221 & i220);
                                    int i223 = ~(i | 66);
                                    int i224 = (i218 ^ i3) | (i218 & i3);
                                    byte b6 = (byte) ((((((((i217 * 69) - 4422) - (~(((i222 & i223) | (i222 ^ i223)) * (-68)))) - 1) - (~(-(-((~((i224 & 66) | (i224 ^ 66))) * (-68)))))) - 1) - (~((i218 | (~((i3 & (-67)) | (i3 ^ (-67))))) * 68))) - 1);
                                    Object[] objArr32 = new Object[1];
                                    i((i199 ^ i202) + ((i202 & i199) << 1) + (((1941177994 & iIndexOf2) | (1941177994 ^ iIndexOf2)) * 948), pressedStateDuration, (1157378694 ^ iIndexOf3) + ((1157378694 & iIndexOf3) << 1), (((i211 | i216) << 1) - (i211 ^ i216)) + (((windowTouchSlop2 ^ (-29)) | (windowTouchSlop2 & (-29))) * 184), b6, objArr32);
                                    Class<?> cls8 = Class.forName((String) objArr32[0]);
                                    int i225 = -(ViewConfiguration.getTapTimeout() >> 16);
                                    short scrollDefaultDelay = (short) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                                    int i226 = -TextUtils.getTrimmedLength(str3);
                                    method = -(ViewConfiguration.getJumpTapTimeout() >> 16);
                                    int i227 = -(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1));
                                    Object[] objArr33 = new Object[1];
                                    i(((-1941177999) & i225) + (i225 | (-1941177999)), scrollDefaultDelay, ((1157378727 | i226) << 1) - (i226 ^ 1157378727), (method ^ (-29)) + ((method & (-29)) << 1), (byte) (((i227 | (-80)) << 1) - (i227 ^ (-80))), objArr33);
                                    if (obj2.equals(cls8.getMethod((String) objArr33[0], null).invoke(obj3, null))) {
                                        Object[] objArr34 = {null, new int[]{i}, new int[]{(i & (-2)) | (i3 & 1)}, new int[1]};
                                        int i228 = (((~(803726323 | i3)) * 52) - 111136081) + (((~(256156658 | i3)) | (~((-568541938) | i3)) | 547569665) * (-52)) + (((~((-256156659) | i3)) | 235184386) * 52);
                                        int i229 = (i228 & 16) + (i228 | 16);
                                        int iD10 = ly.d();
                                        int i230 = i229 * (-495);
                                        int i231 = -(-(i2 * (-495)));
                                        int i232 = (i230 & i231) + (i230 | i231);
                                        int i233 = ~i229;
                                        int i234 = ~((i233 & iD10) | (i233 ^ iD10));
                                        int i235 = ~i2;
                                        int i236 = ((~(i235 | i233)) | i234) * 992;
                                        int i237 = ((i232 | i236) << 1) - (i232 ^ i236);
                                        int i238 = ~((i233 ^ i235) | (i235 & i233));
                                        int i239 = (i238 ^ i234) | (i234 & i238);
                                        int i240 = i229 | (~iD10);
                                        int i241 = ~((i240 ^ i2) | (i240 & i2));
                                        int i242 = -(-(((i241 ^ i239) | (i241 & i239)) * (-496)));
                                        int i243 = (((i237 & i242) + (i242 | i237)) - (~(((iD10 & i2) | (i2 ^ iD10)) * 496))) - 1;
                                        int i244 = i243 << 13;
                                        int i245 = (~(i244 & i243)) & (i244 | i243);
                                        int i246 = i245 ^ (i245 >>> 17);
                                        int i247 = i246 << 5;
                                        ((int[]) objArr34[3])[0] = (~(i246 & i247)) & (i246 | i247);
                                        return objArr34;
                                    }
                                    i195 = (i207 ^ 1) + ((i207 & 1) << 1);
                                    objInvoke5 = obj3;
                                    objArr30 = objArr31;
                                } catch (Throwable th6) {
                                    Throwable cause5 = th6.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th6;
                                }
                                method = i2;
                                Object[] objArr35 = {null, new int[]{i}, new int[]{i}, new int[]{(i & (~i)) | i}};
                                int i248 = (method - (~((((((-310380261) | (~i)) * (-490)) + 1681070257) + (((~(i | (-310675197))) | 294936) * 490)) + 1531604464))) - 1;
                                int i249 = i248 << 13;
                                int i250 = (~(i248 & i249)) & (i248 | i249);
                                int i251 = i250 >>> 17;
                                int i252 = (~(i250 & i251)) & (i250 | i251);
                                int i253 = i252 << 5;
                                int i254 = (~i252) & i253;
                                return objArr35;
                            }
                            i7 = i171 + 1;
                            objArr4 = objArr23;
                            str = str3;
                            length = i169;
                            objArr3 = objArr30;
                        } catch (Throwable th7) {
                            Throwable cause6 = th7.getCause();
                            if (cause6 != null) {
                                throw cause6;
                            }
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        Throwable cause7 = th8.getCause();
                        if (cause7 != null) {
                            throw cause7;
                        }
                        throw th8;
                    }
                } catch (Throwable th9) {
                    Throwable cause8 = th9.getCause();
                    if (cause8 != null) {
                        throw cause8;
                    }
                    throw th9;
                }
            }
            method = i2;
            Object[] objArr352 = {null, new int[]{i}, new int[]{i}, new int[]{(i252 & (~i253)) | i254}};
            int i2482 = (method - (~((((((-310380261) | (~i)) * (-490)) + 1681070257) + (((~(i | (-310675197))) | 294936) * 490)) + 1531604464))) - 1;
            int i2492 = i2482 << 13;
            int i2502 = (~(i2482 & i2492)) & (i2482 | i2492);
            int i2512 = i2502 >>> 17;
            int i2522 = (~(i2502 & i2512)) & (i2502 | i2512);
            int i2532 = i2522 << 5;
            int i2542 = (~i2522) & i2532;
            return objArr352;
        } catch (Throwable th10) {
            th = th10;
            Throwable cause9 = th.getCause();
            if (cause9 != null) {
                throw cause9;
            }
            throw th;
        }
    }
}
