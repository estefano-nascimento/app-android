package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import com.samsung.android.sdk.samsungpay.v2.SpaySdk;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.io.encoding.Base64;
import org.bouncycastle.crypto.signers.PSSSigner;
import org.bouncycastle.math.Primes;
import org.json.JSONArray;

/* JADX INFO: loaded from: classes4.dex */
public final class by {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final int $$f = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static final List<String> b;
    private static int c;
    private static int d;
    public static boolean e;
    private static char f;
    private static boolean g;
    private static boolean h;
    private static char i;
    private static final String[] j;
    private static char k;
    private static int l;
    private static char m;
    private static long n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static char[] f149o;
    private static int p;
    private static int r;
    private static int s;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$g(int r6, int r7, byte r8) {
        /*
            int r8 = 112 - r8
            int r7 = r7 * 3
            byte[] r0 = com.facetec.sdk.by.$$c
            int r6 = r6 + 4
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L15
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2c
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r6 = r6 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L23:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2c:
            int r6 = -r6
            int r6 = r6 + r3
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.$$g(int, int, byte):java.lang.String");
    }

    static void b() {
        f = (char) 1220;
        i = (char) 16548;
        m = (char) 19384;
        k = (char) 21878;
        f149o = new char[]{27762, 37967, 27775, 53325, 5133, 22747, 40069, 49496, 1308, 18901, 36263, 62056, 13880, 31463, 48823, 57992, 10053, 986, 49133, 31650, 14118, 62259, 44799, 27320, 9793, 57877, 40399, 22932, 5406, 53518, 36130, 18664, 1250, 49231, 31795, 16380, 64445, 46961, 29451, 11976, 60087, 42576, 25108, 7716, 55781, 38305, 20820, 3366, 51432, 33965, 16461, 64513, 49131, 31616, 14157, 62223, 44843, 27372, 9891, 57965, 40497, 23017, 5519, 53580, 36098, 719, 48888, 31415, 13875, 61990, 45034, 27565, 10068, 58112, 40154, 22657, 5131, 53275, 35895, 18941, 27766, 53320, 5134, 22744, 40094, 49500, 1308, 18920, 36277, 62049, 13883, 31484, 48821, 58059, 10067, 27392};
        n = 170032445295546401L;
    }

    static void init$0() {
        $$a = new byte[]{Ascii.SUB, -87, -71, -124};
        $$b = 41;
    }

    static void init$1() {
        $$d = new byte[]{SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, ByteSourceJsonBootstrapper.UTF8_BOM_1, -83, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 57, Ascii.SO, -63, 69, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 57, Ascii.FS, -77, 67, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 69, 16, -77, 69, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, 3, -58, Ascii.NAK, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, Base64.padSymbol, Ascii.CAN, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 60, 6, -58, Ascii.SYN, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 70, 6, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 79, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 58, 17, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, 6, -61, Ascii.ETB, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 70, -1, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 58, Ascii.NAK, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 70, 2, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, 9, -64, 19, 5, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 58, Ascii.GS, -79, 69, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 71, -1, -62, 70, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, 9, -64, Ascii.EM, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, Ascii.SI, -70, Ascii.ETB, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, 9, -64, 19, 7, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 72, 4, PSSSigner.TRAILER_IMPLICIT, Ascii.NAK, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 69, -2, -59, 69, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 57, 16, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 63, 9, -64, 19, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 69, Ascii.SI, -76, 70, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, 69, 6, -67, 68, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, Base64.padSymbol, 16, ByteSourceJsonBootstrapper.UTF8_BOM_2, Ascii.DC4, Ascii.DC2, 4, -57, 62, 1, 8, 8, Ascii.NAK, -9, 4, -47, 75, -9, Ascii.CR, -55, Base64.padSymbol, 2, -55, 71};
        $$e = 199;
    }

    static void init$2() {
        $$c = new byte[]{114, 116, -115, Ascii.CAN};
        $$f = 124;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void u(short r6, short r7, byte r8, java.lang.Object[] r9) {
        /*
            int r8 = r8 * 3
            int r6 = 106 - r6
            int r7 = r7 * 3
            int r7 = 3 - r7
            byte[] r0 = com.facetec.sdk.by.$$a
            int r1 = r8 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L2c
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r7 = r7 + 1
            if (r3 != r8) goto L24
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L24:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r3
            r3 = r7
            r7 = r4
            r4 = r5
        L2c:
            int r7 = -r7
            int r6 = r6 + r7
            r7 = r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.u(short, short, byte, java.lang.Object[]):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void v(short r6, int r7, short r8, java.lang.Object[] r9) {
        /*
            int r6 = r6 + 4
            byte[] r0 = com.facetec.sdk.by.$$d
            int r8 = r8 + 97
            int r1 = 21 - r7
            byte[] r1 = new byte[r1]
            int r7 = 20 - r7
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r8
            r4 = r2
            r8 = r6
            goto L2a
        L13:
            r3 = r2
        L14:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            r9[r2] = r6
            return
        L21:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L2a:
            int r3 = r3 + r6
            int r6 = r3 + (-6)
            int r8 = r8 + 1
            r3 = r4
            r5 = r8
            r8 = r6
            r6 = r5
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.v(short, int, short, java.lang.Object[]):void");
    }

    by() {
    }

    static {
        init$2();
        $10 = 0;
        $11 = 1;
        init$1();
        init$0();
        r = 0;
        s = 1;
        l = 0;
        p = 1;
        b();
        ViewConfiguration.getEdgeSlop();
        c = 0;
        d = 0;
        b = new ArrayList();
        a = 0;
        g = false;
        e = false;
        h = false;
        Object[] objArr = new Object[1];
        t(16 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (char) (ViewConfiguration.getWindowTouchSlop() >> 8), 80 - ExpandableListView.getPackedPositionType(0L), objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        q("＝䵭ꁆ鯽ꑶ惇붓穔啅턁\u1943坘", KeyEvent.getDeadChar(0, 0) + 11, objArr2);
        String strIntern2 = ((String) objArr2[0]).intern();
        Object[] objArr3 = new Object[1];
        q("＝䵭㟽崡\ud991檐刍遤⓺뚅㯰曓啅턁\u1943坘", 15 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr3);
        j = new String[]{strIntern, strIntern2, ((String) objArr3[0]).intern()};
        r = (s + 81) % 128;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class a {
        private static int i = 0;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static int f150o = 1;
        final int f;
        public static final a a = new a("InvalidCamera2OutputSizesDetected", 0, 1);
        public static final a c = new a("InvalidCamera1PreviewSizesDetected", 1, 2);
        public static final a b = new a("AllocationCopyToDuplicateBufferDetected", 2, 4);
        public static final a e = new a("Camera1SuspiciousFrameCallerDetected", 3, 8);
        public static final a d = new a("UnConfiguredCamera2CaptureRequestSurfaceDetected", 4, 16);
        public static final a h = new a("UnexpectedLikelyHookingExceptionDetected", 5, 32);
        public static final a j = new a("VirtualCamFilesDetected", 6, 64);
        private static final /* synthetic */ a[] g = e();
        private static int n = 1;
        private static int l = (n + 11) % 128;

        private static /* synthetic */ a[] e() {
            int i2 = (i + 107) % 128;
            f150o = i2;
            a[] aVarArr = {a, c, b, e, d, h, j};
            int i3 = (i2 ^ 7) + ((i2 & 7) << 1);
            i = i3 % 128;
            if (i3 % 2 != 0) {
                int i4 = 81 / 0;
            }
            return aVarArr;
        }

        public static a valueOf(String str) {
            f150o = (i + 29) % 128;
            a aVar = (a) Enum.valueOf(a.class, str);
            int i2 = f150o;
            int i3 = ((i2 | 71) << 1) - (i2 ^ 71);
            i = i3 % 128;
            if (i3 % 2 == 0) {
                return aVar;
            }
            throw null;
        }

        public static a[] values() {
            f150o = (i + 73) % 128;
            a[] aVarArr = (a[]) g.clone();
            int i2 = f150o + 67;
            i = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 61 / 0;
            }
            return aVarArr;
        }

        private a(String str, int i2, int i3) {
            this.f = i3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x001a A[Catch: all -> 0x003d, TryCatch #2 {, blocks: (B:4:0x0003, B:15:0x0021, B:23:0x003c, B:14:0x001a, B:12:0x0017, B:8:0x0011, B:21:0x003a), top: B:31:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0037 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void a(com.facetec.sdk.by.a r3, boolean r4) {
        /*
            java.lang.Class<com.facetec.sdk.by> r0 = com.facetec.sdk.by.class
            monitor-enter(r0)
            int r1 = com.facetec.sdk.by.p     // Catch: java.lang.Throwable -> L3d
            int r1 = r1 + 101
            int r2 = r1 % 128
            com.facetec.sdk.by.l = r2     // Catch: java.lang.Throwable -> L3d
            int r1 = r1 % 2
            if (r1 == 0) goto L18
            r1 = 29
            int r1 = r1 / 0
            if (r4 == 0) goto L21
            goto L1a
        L16:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L3d
        L18:
            if (r4 == 0) goto L21
        L1a:
            int r4 = com.facetec.sdk.by.c     // Catch: java.lang.Throwable -> L3d
            int r1 = r3.f     // Catch: java.lang.Throwable -> L3d
            r4 = r4 | r1
            com.facetec.sdk.by.c = r4     // Catch: java.lang.Throwable -> L3d
        L21:
            int r4 = com.facetec.sdk.by.d     // Catch: java.lang.Throwable -> L3d
            int r3 = r3.f     // Catch: java.lang.Throwable -> L3d
            r3 = r3 | r4
            com.facetec.sdk.by.d = r3     // Catch: java.lang.Throwable -> L3d
            e()     // Catch: java.lang.Throwable -> L3d
            int r3 = com.facetec.sdk.by.p     // Catch: java.lang.Throwable -> L3d
            int r3 = r3 + 105
            int r4 = r3 % 128
            com.facetec.sdk.by.l = r4     // Catch: java.lang.Throwable -> L3d
            int r3 = r3 % 2
            if (r3 != 0) goto L39
            monitor-exit(r0)
            return
        L39:
            r3 = 0
            throw r3     // Catch: java.lang.Throwable -> L3b
        L3b:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L3d
        L3d:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.a(com.facetec.sdk.by$a, boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        if ((r4.f & com.facetec.sdk.by.c) > 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0022, code lost:
    
        if ((r4.f & com.facetec.sdk.by.c) > 0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0025, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0027, code lost:
    
        com.facetec.sdk.by.l = (com.facetec.sdk.by.p + 57) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0030, code lost:
    
        return false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean e(com.facetec.sdk.by.a r4) {
        /*
            java.lang.Class<com.facetec.sdk.by> r0 = com.facetec.sdk.by.class
            monitor-enter(r0)
            int r1 = com.facetec.sdk.by.p     // Catch: java.lang.Throwable -> L31
            int r1 = r1 + 99
            int r2 = r1 % 128
            com.facetec.sdk.by.l = r2     // Catch: java.lang.Throwable -> L31
            int r1 = r1 % 2
            r2 = 0
            if (r1 == 0) goto L1d
            int r1 = com.facetec.sdk.by.c     // Catch: java.lang.Throwable -> L31
            int r4 = r4.f     // Catch: java.lang.Throwable -> L31
            r3 = 37
            int r3 = r3 / r2
            r4 = r4 & r1
            if (r4 <= 0) goto L27
            goto L24
        L1b:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> L31
        L1d:
            int r1 = com.facetec.sdk.by.c     // Catch: java.lang.Throwable -> L31
            int r4 = r4.f     // Catch: java.lang.Throwable -> L31
            r4 = r4 & r1
            if (r4 <= 0) goto L27
        L24:
            monitor-exit(r0)
            r4 = 1
            return r4
        L27:
            int r4 = com.facetec.sdk.by.p     // Catch: java.lang.Throwable -> L31
            int r4 = r4 + 57
            int r4 = r4 % 128
            com.facetec.sdk.by.l = r4     // Catch: java.lang.Throwable -> L31
            monitor-exit(r0)
            return r2
        L31:
            r4 = move-exception
            monitor-exit(r0)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.e(com.facetec.sdk.by$a):boolean");
    }

    private static void t(int i2, char c2, int i3, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        $10 = ($11 + 117) % 128;
        while (hhVar.e < i2) {
            int i4 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(f149o[i3 + i4])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b2 = (byte) (-1);
                    byte b3 = (byte) (b2 + 1);
                    objD = al.c((char) (45149 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), 2150 - KeyEvent.getDeadChar(0, 0), Color.rgb(0, 0, 0) + 16777240, 1926116241, false, $$g(b2, b3, (byte) (b3 | 7)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(n), Integer.valueOf(c2)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b4 = (byte) (-1);
                    byte b5 = (byte) (b4 + 1);
                    objD2 = al.c((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), 1835 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0') + 25, -1880730373, false, $$g(b4, b5, (byte) (b5 | 6)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b6 = (byte) (-1);
                    byte b7 = (byte) (b6 + 1);
                    objD3 = al.c((char) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), View.MeasureSpec.getMode(0) + 2341, 24 - (ViewConfiguration.getWindowTouchSlop() >> 8), -1839099840, false, $$g(b6, b7, (byte) (b7 | 10)), new Class[]{Object.class, Object.class});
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
        $11 = ($10 + 115) % 128;
        while (hhVar.e < i2) {
            $10 = ($11 + 61) % 128;
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                byte b8 = (byte) (-1);
                byte b9 = (byte) (b8 + 1);
                objD4 = al.c((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 1), (ViewConfiguration.getPressedStateDuration() >> 16) + 2341, 24 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), -1839099840, false, $$g(b8, b9, (byte) (b9 | 10)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static final byte[] $$c = null;
        private static final int $$d = 0;
        private static int $10;
        private static int $11;
        private static Boolean a;
        private static int b;
        private static int c;
        private static int d;
        private static byte[] e;
        private static short[] f;
        private static char g;
        private static char h;
        private static char i;
        private static char j;
        private static final int k = 0;
        private static int l;
        private static final byte[] m = null;
        private static int n;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$e(int r5, short r6, short r7) {
            /*
                int r7 = r7 + 68
                byte[] r0 = com.facetec.sdk.by.c.$$c
                int r6 = r6 * 4
                int r6 = r6 + 4
                int r5 = r5 * 3
                int r1 = r5 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r7
                r3 = r2
                r7 = r5
                goto L25
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r5) goto L21
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L21:
                int r3 = r3 + 1
                r4 = r0[r6]
            L25:
                int r7 = r7 + r4
                int r6 = r6 + 1
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.c.$$e(int, short, short):java.lang.String");
        }

        static void a() {
            m = new byte[]{5, 99, 10, 46, -2, 7, 1, -3, 8, 1, -4, 9, 1, -5, 10, 1, -6, Ascii.VT, 1, -3, 8, 1, -7, Ascii.FF, 1, -8, Ascii.CR, 1, -9, Ascii.SO, -9, Ascii.CR, 1, -10, Ascii.SI, 1, -7, Ascii.FF, 1, -2, 3, 6, -10, Ascii.SO, -11, Ascii.SI, -3, 3, 6, 1, -2, 2, 7, -3, 2, 7, 1, -8, Ascii.CR, 1, -2, 1, 8, -3, 1, 8, -3, 0, 9, -11, Ascii.SI, 1, -2, 0, 9, -3, -3, Ascii.FF, 1, -2, -1, 10, 1, -2, -2, Ascii.VT, 1, -2, -3, Ascii.FF, 1, -2, -4, Ascii.CR, -3, 2, 7, -3, -5, Ascii.SO, -3, -6, Ascii.SI, -3, 3, 6, 1, -8, Ascii.CR, 1, -2, 1, 8, -4, 4, 6, -4, 3, 7, -4, 2, 8, -11, Ascii.SI, 1, -2, 0, 9, -4, 1, 9, -11, Ascii.SI, 1, -2, -5, Ascii.SO, 1, -2, -6, Ascii.SI, 1, -3, 4, 6, 1, -2, -4, Ascii.CR, 1, -3, 8, -4, 0, 10, 1, -3, 3, 7, -3, 3, 6, 1, -3, 2, 8, 1, -3, 1, 9, 1, -3, 0, 10, 1, -3, -1, Ascii.VT, -4, -2, Ascii.FF, 1, -3, -2, Ascii.FF, -4, -3, Ascii.CR, 1, -3, -2, Ascii.FF, 1, -3, -3, Ascii.CR, -4, -2, Ascii.FF, 1, -3, -4, Ascii.SO, -4, -3, Ascii.CR, 1, -3, -4, Ascii.SO, 1, -3, -5, Ascii.SI, -4, -2, Ascii.FF, 1, -4, 5, 6, -4, -3, Ascii.CR, 1, -4, 5, Ascii.VT, -19, Ascii.ETB, 53, -60, Ascii.CR, -11, 9, 59, -35, -31, 4, Ascii.VT, -3, 9, 5, 6, 5, -9, Ascii.VT, -19, Ascii.ETB, 53, -60, Ascii.CR, -11, 9, 59, -25, -35, -4, 17, 0, 4, -11, Ascii.ETB, -9, -7, Ascii.DC2, Ascii.CAN, -21, -3, -4, 32, -9, -9, -7, Ascii.DC2, Ascii.VT, -19, Ascii.ETB, 53, -60, Ascii.CR, -11, 9, 59, -18, -43, 2, 5, 9, 6, -11, -11, 2, 5, 9, 6, -11, Ascii.SUB, -9, -9, -7, Ascii.DC2, 4, -1, Ascii.DC2};
            k = 65;
        }

        static void init$0() {
            $$a = new byte[]{2, 98, -91, -34, 9, -5, -66, 53, -8, -1, -1, Ascii.FF, -18, -5, -56, 66, -18, 4, -64, 49, Ascii.DC4};
            $$b = 207;
        }

        static void init$1() {
            $$c = new byte[]{Ascii.EM, 51, 52, Ascii.DC2};
            $$d = 193;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x002b  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002b -> B:11:0x0030). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void p(byte r6, byte r7, short r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 17
                int r7 = 20 - r7
                byte[] r0 = com.facetec.sdk.by.c.$$a
                int r6 = r6 * 17
                int r8 = r8 * 2
                int r8 = 101 - r8
                int r1 = 18 - r6
                byte[] r1 = new byte[r1]
                int r6 = 17 - r6
                r2 = 0
                if (r0 != 0) goto L19
                r3 = r6
                r8 = r7
                r4 = r2
                goto L30
            L19:
                r3 = r2
            L1a:
                int r7 = r7 + 1
                byte r4 = (byte) r8
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r6) goto L2b
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L2b:
                r3 = r0[r7]
                r5 = r8
                r8 = r7
                r7 = r5
            L30:
                int r7 = r7 + r3
                int r7 = r7 + 3
                r3 = r4
                r5 = r8
                r8 = r7
                r7 = r5
                goto L1a
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.c.p(byte, byte, short, java.lang.Object[]):void");
        }

        private static void r(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            ho hoVar = new ho();
            char[] cArr = new char[charArray.length];
            hoVar.b = 0;
            char[] cArr2 = new char[2];
            while (hoVar.b < charArray.length) {
                $10 = ($11 + 31) % 128;
                cArr2[0] = charArray[hoVar.b];
                cArr2[1] = charArray[hoVar.b + 1];
                int i3 = 58224;
                int i4 = 0;
                while (i4 < 16) {
                    $10 = ($11 + 13) % 128;
                    char c2 = cArr2[1];
                    char c3 = cArr2[0];
                    try {
                        Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(((c3 << 4) + ((char) (((long) i) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c3 >>> 5), Integer.valueOf(g)};
                        int i5 = c3 + i3;
                        Object objD = al.d(1497828241);
                        if (objD == null) {
                            objD = al.c((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 211 - Drawable.resolveOpacity(0, 0), 22 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                        cArr2[1] = cCharValue;
                        Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) j) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(h)};
                        int i6 = cCharValue + i3;
                        Object objD2 = al.d(1497828241);
                        if (objD2 == null) {
                            objD2 = al.c((char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf("", "") + Primes.SMALL_FACTOR_LIMIT, View.MeasureSpec.getMode(0) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                        i3 -= 40503;
                        i4++;
                        $11 = ($10 + 117) % 128;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr[hoVar.b] = cArr2[0];
                cArr[hoVar.b + 1] = cArr2[1];
                Object[] objArr4 = {hoVar, hoVar};
                Object objD3 = al.d(-2113314280);
                if (objD3 == null) {
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objD3 = al.c((char) (31540 - TextUtils.lastIndexOf("", '0')), 1914 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), View.getDefaultSize(0, 0) + 23, 635836640, false, $$e(b2, b3, (byte) (b3 | 44)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            String str2 = new String(cArr, 0, i2);
            int i7 = $10 + 19;
            $11 = i7 % 128;
            if (i7 % 2 != 0) {
                objArr[0] = str2;
            } else {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }

        private static void q(byte b2, int i2, short s, int i3, int i4, Object[] objArr) throws Throwable {
            int i5;
            int i6;
            int i7;
            hm hmVar = new hm();
            StringBuilder sb = new StringBuilder();
            try {
                Object[] objArr2 = {Integer.valueOf(i2), Integer.valueOf(b)};
                Object objD = al.d(-852176267);
                if (objD == null) {
                    byte b3 = (byte) 0;
                    byte b4 = b3;
                    objD = al.c((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getTouchSlop() >> 8) + 2222, 25 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 1792780429, false, $$e(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                if (iIntValue == -1) {
                    i5 = 1;
                } else {
                    $11 = ($10 + 119) % 128;
                    i5 = 0;
                }
                if ((i5 ^ 1) == 0) {
                    int i8 = $10 + 123;
                    int i9 = i8 % 128;
                    $11 = i9;
                    if (i8 % 2 == 0) {
                        throw null;
                    }
                    byte[] bArr = e;
                    if (bArr != null) {
                        $10 = (i9 + 51) % 128;
                        int length = bArr.length;
                        byte[] bArr2 = new byte[length];
                        for (int i10 = 0; i10 < length; i10++) {
                            Object[] objArr3 = {Integer.valueOf(bArr[i10])};
                            Object objD2 = al.d(-1856077218);
                            if (objD2 == null) {
                                objD2 = al.c((char) View.combineMeasuredStates(0, 0), Color.red(0) + 94, TextUtils.getTrimmedLength("") + 23, 917633190, false, "E", new Class[]{Integer.TYPE});
                            }
                            bArr2[i10] = ((Byte) ((Method) objD2).invoke(null, objArr3)).byteValue();
                        }
                        bArr = bArr2;
                    }
                    if (bArr != null) {
                        int i11 = $10 + 81;
                        $11 = i11 % 128;
                        if (i11 % 2 == 0) {
                            byte[] bArr3 = e;
                            Object[] objArr4 = {Integer.valueOf(i3), Integer.valueOf(d)};
                            Object objD3 = al.d(-852176267);
                            if (objD3 == null) {
                                byte b5 = (byte) 0;
                                byte b6 = b5;
                                objD3 = al.c((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 2222 - (ViewConfiguration.getWindowTouchSlop() >> 8), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 23, 1792780429, false, $$e(b5, b6, b6), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            i7 = ((byte) (((long) bArr3[((Integer) ((Method) objD3).invoke(null, objArr4)).intValue()]) % 1009991189275744878L)) >>> ((int) (((long) b) % 1009991189275744878L));
                        } else {
                            byte[] bArr4 = e;
                            Object[] objArr5 = {Integer.valueOf(i3), Integer.valueOf(d)};
                            Object objD4 = al.d(-852176267);
                            if (objD4 == null) {
                                byte b7 = (byte) 0;
                                byte b8 = b7;
                                objD4 = al.c((char) (1 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), View.MeasureSpec.makeMeasureSpec(0, 0) + 2222, (-16777192) - Color.rgb(0, 0, 0), 1792780429, false, $$e(b7, b8, b8), new Class[]{Integer.TYPE, Integer.TYPE});
                            }
                            i7 = ((byte) (((long) bArr4[((Integer) ((Method) objD4).invoke(null, objArr5)).intValue()]) ^ 1009991189275744878L)) + ((int) (((long) b) ^ 1009991189275744878L));
                        }
                        iIntValue = (byte) i7;
                    } else {
                        iIntValue = (short) (((short) (((long) f[i3 + ((int) (((long) d) ^ 1009991189275744878L))]) ^ 1009991189275744878L)) + ((int) (((long) b) ^ 1009991189275744878L)));
                    }
                }
                if (iIntValue > 0) {
                    $11 = ($10 + 51) % 128;
                    hmVar.b = ((i3 + iIntValue) - 2) + ((int) (((long) d) ^ 1009991189275744878L)) + i5;
                    Object[] objArr6 = {hmVar, Integer.valueOf(i4), Integer.valueOf(c), sb};
                    Object objD5 = al.d(-1371371196);
                    if (objD5 == null) {
                        byte b9 = (byte) 0;
                        byte b10 = b9;
                        objD5 = al.c((char) ((-1) - ImageFormat.getBitsPerPixel(0)), (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 884, 32 - (ViewConfiguration.getLongPressTimeout() >> 16), 162395068, false, $$e(b9, b10, (byte) (b10 + 3)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                    }
                    ((StringBuilder) ((Method) objD5).invoke(null, objArr6)).append(hmVar.c);
                    hmVar.d = hmVar.c;
                    byte[] bArr5 = e;
                    if (bArr5 != null) {
                        int length2 = bArr5.length;
                        byte[] bArr6 = new byte[length2];
                        for (int i12 = 0; i12 < length2; i12++) {
                            bArr6[i12] = (byte) (((long) bArr5[i12]) ^ 1009991189275744878L);
                        }
                        bArr5 = bArr6;
                    }
                    boolean z = bArr5 != null;
                    hmVar.e = 1;
                    $10 = ($11 + 57) % 128;
                    while (hmVar.e < iIntValue) {
                        if (z) {
                            int i13 = $10 + 117;
                            $11 = i13 % 128;
                            if (i13 % 2 == 0) {
                                byte[] bArr7 = e;
                                hmVar.b = hmVar.b;
                                i6 = hmVar.d * (((byte) (((byte) (((long) bArr7[r8]) % 1009991189275744878L)) - s)) ^ b2);
                            } else {
                                byte[] bArr8 = e;
                                hmVar.b = hmVar.b - 1;
                                i6 = hmVar.d + (((byte) (((byte) (((long) bArr8[r8]) ^ 1009991189275744878L)) + s)) ^ b2);
                            }
                            hmVar.c = (char) i6;
                        } else {
                            short[] sArr = f;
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

        public static void b(Context context, long j2, long j3) throws Throwable {
            int i2 = l + 27;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
            if (context == null) {
                return;
            }
            try {
                Object[] objArr = {context, e.class.getField("j").get(null)};
                byte[] bArr = $$a;
                byte b2 = bArr[9];
                byte b3 = (byte) (b2 + 1);
                byte b4 = (byte) (-b2);
                Object[] objArr2 = new Object[1];
                p(b3, b4, b4, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                byte b5 = (byte) (-bArr[9]);
                byte b6 = (byte) (b5 - 1);
                Object[] objArr3 = new Object[1];
                p(b5, b6, b6, objArr3);
                Method method = cls.getMethod((String) objArr3[0], Context.class, e.class);
                method.setAccessible(true);
                method.invoke(null, objArr);
                n = (l + 91) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void o(short r5, short r6, int r7, java.lang.Object[] r8) {
            /*
                byte[] r0 = com.facetec.sdk.by.c.m
                int r5 = r5 + 44
                int r6 = 301 - r6
                int r1 = 224 - r7
                byte[] r1 = new byte[r1]
                int r7 = 223 - r7
                r2 = 0
                if (r0 != 0) goto L13
                r3 = r5
                r5 = r7
                r4 = r2
                goto L27
            L13:
                r3 = r2
            L14:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r4 = r3 + 1
                if (r3 != r7) goto L23
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L23:
                int r6 = r6 + 1
                r3 = r0[r6]
            L27:
                int r3 = -r3
                int r5 = r5 + r3
                int r5 = r5 + 2
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.c.o(short, short, int, java.lang.Object[]):void");
        }

        static {
            init$1();
            $10 = 0;
            $11 = 1;
            init$0();
            a();
            l = 0;
            n = 1;
            d = -1458906492;
            b = -1358030328;
            c = 1986077970;
            e = new byte[]{-82, PSSSigner.TRAILER_IMPLICIT, 70, -80, -79, 66, -78, SignedBytes.MAX_POWER_OF_TWO, -107, -105, -73, 76, 106, -99, 73, -73, 76, 10, -3, 113, 67, 72, -93, -124, 2, -78, PSSSigner.TRAILER_IMPLICIT, SignedBytes.MAX_POWER_OF_TWO, 74, -91, 73, 69, -14, 1, -96, 92, -94, SignedBytes.MAX_POWER_OF_TWO, -33, 74, -91, 71, -80, 73, -102, -93, Ascii.FF, -80, ByteSourceJsonBootstrapper.UTF8_BOM_3, 71, -80, 73, -70, -125, 124, 77, 76, 75, -72, SignedBytes.MAX_POWER_OF_TWO, ByteSourceJsonBootstrapper.UTF8_BOM_2, -58, Ascii.SYN, -25, 58, -5, -31, Ascii.EM, -23, Ascii.ETB, Ascii.GS, Ascii.SO, -61, 16, -31, -42, 80, -95, 124, -67, -89, 95, -81, 81, 91, 72, 123, -104, -92, Ascii.ESC, -29, 95, 80, -88, 95, -90, 85, 108, -109, -94, -93, -92, 87, -81, 84, -15, Ascii.CAN, -22, Ascii.SYN, -57, -53, 125, -118, 114, -110, 126, 122, 90, -86, 112, -127, -40, 79, 65, -67, -81, 79, ByteSourceJsonBootstrapper.UTF8_BOM_2, 66, -86, -103, 125, 65, -2, 6, -70, -75, 77, -70, 67, -80, -119, 118, 71, 70, 65, -78, 74, -79, -46, -11, Ascii.ETB, -6, -2, 7, -7, -15, 6, 9, 38, Ascii.SO, Ascii.CR, -1, -39, 46, -66, 6, 9, 6, 49, -79, 1, Ascii.SI, -13, -7, Ascii.SYN, -6, -10, 65, -55, ByteSourceJsonBootstrapper.UTF8_BOM_1, 17, -13, -33, -27, Ascii.US, -23, -24, Ascii.ESC, -21, Ascii.EM, -52, -50, -18, Ascii.NAK, 51, 10, -1, 16, Ascii.NAK, -26, 3, -52, 49, -31, 16};
            j = (char) 36424;
            h = (char) 31729;
            i = (char) 37659;
            g = (char) 43808;
        }

        public static Object[] e(Context context, int i2, int i3) {
            int i4 = 0;
            if (context == null) {
                Object[] objArr = {null, new int[]{i2}, new int[]{i2}, new int[1]};
                int iUptimeMillis = (int) SystemClock.uptimeMillis();
                int i5 = ~iUptimeMillis;
                int i6 = ~(134527630 | i5);
                int i7 = i3 + ((555942993 | i6) * (-712)) + 1305761883 + (((~(iUptimeMillis | 690470623)) | (~(i5 | (-555942994)))) * (-712)) + (((-690170966) | i6) * 712);
                int i8 = i7 ^ (i7 << 13);
                int i9 = i8 ^ (i8 >>> 17);
                ((int[]) objArr[3])[0] = i9 ^ (i9 << 5);
                return objArr;
            }
            try {
                Object[] objArr2 = new Object[1];
                q((byte) ((-39) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))), (-103) - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), (short) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.getMode(0) - 100974826, Color.red(0) + 647020782, objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName(((String) objArr2[0]).intern()), 2);
                Object[] objArr4 = new Object[1];
                r("쪎\udb5c隯퍼\ue379幌챪毚ゅධ訧大본\uf649痘㢁㤥ť隯퍼\ue379幌챪毚ゅධ碣撼ឥ\ufdd0䝱\u2eff", 31 - TextUtils.indexOf("", ""), objArr4);
                try {
                    Object[] objArr5 = {((String) objArr4[0]).intern()};
                    Object[] objArr6 = new Object[1];
                    q((byte) ((Process.myPid() >> 22) - 39), (-103) - (ViewConfiguration.getTapTimeout() >> 16), (short) TextUtils.indexOf("", ""), Color.alpha(0) - 100974826, TextUtils.lastIndexOf("", '0') + 647020783, objArr6);
                    objArr3[0] = Class.forName(((String) objArr6[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    r("큸䴞픺ᙧ㤥ť隯퍼\ue379幌챪毚ゅධ碣撼\ue0a6訍鼔俲䤃翌扫틱톒븈ۀ뾹囇崆椌≣", MotionEvent.axisFromString("") + 32, objArr7);
                    try {
                        Object[] objArr8 = {((String) objArr7[0]).intern()};
                        Object[] objArr9 = new Object[1];
                        q((byte) (Color.argb(0, 0, 0, 0) - 39), View.getDefaultSize(0, 0) + SpaySdk.ERROR_INITIATION_FAIL, (short) (ViewConfiguration.getWindowTouchSlop() >> 8), (-100974827) - MotionEvent.axisFromString(""), (ViewConfiguration.getTapTimeout() >> 16) + 647020782, objArr9);
                        objArr3[1] = Class.forName(((String) objArr9[0]).intern()).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            q((byte) ((-40) - (ViewConfiguration.getKeyRepeatTimeout() >> 16)), (-103) - KeyEvent.normalizeMetaState(0), (short) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), View.MeasureSpec.getSize(0) - 100974788, ExpandableListView.getPackedPositionChild(0L) + 647020774, objArr10);
                            Class<?> cls = Class.forName(((String) objArr10[0]).intern());
                            Object[] objArr11 = new Object[1];
                            r("鼻⚠ኽⶦ볒㸩㊊붓鼻⚠⃩絕䎠\ue29d鼻⚠ᒫ垱", TextUtils.indexOf("", "", 0) + 17, objArr11);
                            Object objInvoke = cls.getMethod(((String) objArr11[0]).intern(), null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                int i10 = 647020773;
                                q((byte) (KeyEvent.normalizeMetaState(0) - 40), KeyEvent.normalizeMetaState(0) + SpaySdk.ERROR_INITIATION_FAIL, (short) (TextUtils.lastIndexOf("", '0', 0, 0) + 1), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) - 100974788, 647020773 - ExpandableListView.getPackedPositionType(0L), objArr12);
                                Class<?> cls2 = Class.forName(((String) objArr12[0]).intern());
                                Object[] objArr13 = new Object[1];
                                r("鼻⚠ኽⶦ볒㸩㊊붓鼻⚠㩧퐭곱༃", ExpandableListView.getPackedPositionType(0L) + 14, objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod(((String) objArr13[0]).intern(), null).invoke(context, null), 64};
                                    Object[] objArr15 = new Object[1];
                                    r("熄ꀊ䤃翌扫틱톁ኔ쐕攚뷳左ᐓ砜˙\uf742\uef2d⓴㲄焺볒㸩㊊붓鼻⚠⃩絕䎠\ue29d鼻⚠ᒫ垱", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 32, objArr15);
                                    Class<?> cls3 = Class.forName(((String) objArr15[0]).intern());
                                    Object[] objArr16 = new Object[1];
                                    q((byte) (TextUtils.getOffsetAfter("", 0) + 113), (-103) - Color.argb(0, 0, 0, 0), (short) (Color.rgb(0, 0, 0) + 16777216), ((Process.getThreadPriority(0) + 20) >> 6) - 100974765, 647020779 - (ViewConfiguration.getDoubleTapTimeout() >> 16), objArr16);
                                    Object objInvoke2 = cls3.getMethod(((String) objArr16[0]).intern(), String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    q((byte) (View.resolveSizeAndState(0, 0, 0) + 55), TextUtils.indexOf((CharSequence) "", '0') - 102, (short) (ViewConfiguration.getFadingEdgeLength() >> 16), (-100974751) - Color.blue(0), 647020773 - (ViewConfiguration.getTouchSlop() >> 8), objArr17);
                                    Class<?> cls4 = Class.forName(((String) objArr17[0]).intern());
                                    Object[] objArr18 = new Object[1];
                                    r("\uf457㦋쭲櫃꿌慄֔뷧\ufafd궪", View.getDefaultSize(0, 0) + 10, objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField(((String) objArr18[0]).intern()).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i11 = 0;
                                    while (i11 < length) {
                                        Object obj = objArr19[i11];
                                        Object[] objArr20 = new Object[1];
                                        q((byte) (128 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), ExpandableListView.getPackedPositionChild(0L) - 102, (short) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), (-100974721) - KeyEvent.getDeadChar(i4, i4), TextUtils.getOffsetBefore("", i4) + 647020764, objArr20);
                                        try {
                                            Object[] objArr21 = new Object[1];
                                            objArr21[i4] = ((String) objArr20[i4]).intern();
                                            Object[] objArr22 = new Object[1];
                                            r("\u202aȐޒ\ud8cb\u0ba5傠氹竑֔뷧㉼㘩诪૦눘襤郞ᾎ㗝㈽؛里ﹲ銎༈清\ud978ڨ야／\uef59Ѕ\ueb23ﯾ槂ɧඤト", (ViewConfiguration.getEdgeSlop() >> 16) + 37, objArr22);
                                            Class<?> cls5 = Class.forName(((String) objArr22[i4]).intern());
                                            Object[] objArr23 = new Object[1];
                                            q((byte) (KeyEvent.getDeadChar(i4, i4) + 17), (-103) - Color.argb(i4, i4, i4, i4), (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), (-100974715) - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 647020778 - (ExpandableListView.getPackedPositionForChild(i4, i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(i4, i4) == 0L ? 0 : -1)), objArr23);
                                            String strIntern = ((String) objArr23[i4]).intern();
                                            Class<?>[] clsArr = new Class[1];
                                            clsArr[i4] = String.class;
                                            Object objInvoke3 = cls5.getMethod(strIntern, clsArr).invoke(null, objArr21);
                                            try {
                                                Object[] objArr24 = new Object[1];
                                                q((byte) ((-46) - (ViewConfiguration.getMaximumFlingVelocity() >> 16)), (-103) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), (short) (TextUtils.indexOf((CharSequence) "", '0', i4) + 1), (-100974704) - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), (ViewConfiguration.getWindowTouchSlop() >> 8) + i10, objArr24);
                                                Class<?> cls6 = Class.forName(((String) objArr24[0]).intern());
                                                Object[] objArr25 = new Object[1];
                                                r("\ud8b3\ue95cஃ㇆야／\ue808ꙹ뇿훼ඤト", (ViewConfiguration.getTouchSlop() >> 8) + 11, objArr25);
                                                try {
                                                    Object[] objArr26 = {new ByteArrayInputStream((byte[]) cls6.getMethod(((String) objArr25[0]).intern(), null).invoke(obj, null))};
                                                    Object[] objArr27 = new Object[1];
                                                    r("\u202aȐޒ\ud8cb\u0ba5傠氹竑֔뷧㉼㘩诪૦눘襤郞ᾎ㗝㈽؛里ﹲ銎༈清\ud978ڨ야／\uef59Ѕ\ueb23ﯾ槂ɧඤト", 37 - ExpandableListView.getPackedPositionType(0L), objArr27);
                                                    Class<?> cls7 = Class.forName(((String) objArr27[0]).intern());
                                                    Object[] objArr28 = new Object[1];
                                                    r("鼻⚠킅밍뇿훼야／ꇢ拵郞ᾎ狷䃧\ud9fb\ua639꿌慄칵외", TextUtils.getTrimmedLength("") + 19, objArr28);
                                                    Object objInvoke4 = cls7.getMethod(((String) objArr28[0]).intern(), InputStream.class).invoke(objInvoke3, objArr26);
                                                    int length2 = objArr3.length;
                                                    int i12 = 0;
                                                    for (int i13 = 2; i12 < i13; i13 = 2) {
                                                        Object obj2 = objArr3[i12];
                                                        try {
                                                            Object[] objArr29 = new Object[1];
                                                            q((byte) ((TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 106), (-103) - (ViewConfiguration.getKeyRepeatDelay() >> 16), (short) ((AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) - 1), TextUtils.indexOf((CharSequence) "", '0', 0) - 100974676, 647020782 - View.MeasureSpec.makeMeasureSpec(0, 0), objArr29);
                                                            Class<?> cls8 = Class.forName(((String) objArr29[0]).intern());
                                                            Object[] objArr30 = new Object[1];
                                                            q((byte) ((ViewConfiguration.getScrollBarSize() >> 8) - 128), (-104) - TextUtils.lastIndexOf("", '0'), (short) TextUtils.indexOf("", ""), (-100974643) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), (ViewConfiguration.getEdgeSlop() >> 16) + 647020779, objArr30);
                                                            if (obj2.equals(cls8.getMethod(((String) objArr30[0]).intern(), null).invoke(objInvoke4, null))) {
                                                                Object[] objArr31 = {null, new int[]{i2}, new int[]{i2 ^ 1}, new int[]{i ^ (i << 5)}};
                                                                int i14 = i3 + ((((~(1073347318 | i2)) | 2215954) * 449) - 268619018) + (((~((~i2) | 1073347318)) | 2215954) * 449) + 16;
                                                                int i15 = i14 ^ (i14 << 13);
                                                                int i16 = i15 ^ (i15 >>> 17);
                                                                return objArr31;
                                                            }
                                                            i12++;
                                                        } catch (Throwable th) {
                                                            Throwable cause = th.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    i11++;
                                                    i4 = 0;
                                                    i10 = 647020773;
                                                } catch (Throwable th2) {
                                                    Throwable cause2 = th2.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                Throwable cause3 = th3.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            Throwable cause4 = th4.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th4;
                                        }
                                    }
                                } catch (Throwable th5) {
                                    Throwable cause5 = th5.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                Throwable cause6 = th6.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th6;
                            }
                        } catch (Throwable th7) {
                            Throwable cause7 = th7.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        Throwable cause8 = th8.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th8;
                    }
                } catch (Throwable th9) {
                    Throwable cause9 = th9.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th9;
                }
            } catch (Throwable unused) {
            }
            Object[] objArr32 = {null, new int[]{i2}, new int[]{i2}, new int[]{i ^ (i << 5)}};
            int i17 = ~i2;
            int i18 = i3 + ((((~((-880138413) | i17)) | 875563044) * (-241)) - 1879582492) + (((~(i17 | (-4575369))) | (-931002861)) * 241);
            int i19 = i18 ^ (i18 << 13);
            int i20 = i19 ^ (i19 >>> 17);
            return objArr32;
        }

        /* JADX WARN: Removed duplicated region for block: B:119:0x0345  */
        /* JADX WARN: Removed duplicated region for block: B:122:0x034b A[ADDED_TO_REGION] */
        /* JADX WARN: Removed duplicated region for block: B:125:0x0351  */
        /* JADX WARN: Removed duplicated region for block: B:201:0x035e A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        static boolean a(android.content.Context r18) {
            /*
                Method dump skipped, instruction units count: 940
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.c.a(android.content.Context):boolean");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void d(android.content.Context r2, java.lang.String r3, java.lang.Exception r4) {
        /*
            int r0 = com.facetec.sdk.by.l
            int r0 = r0 + 11
            int r1 = r0 % 128
            com.facetec.sdk.by.p = r1
            int r0 = r0 % 2
            r1 = 1
            if (r0 != 0) goto L1b
            com.facetec.sdk.by$a r0 = com.facetec.sdk.by.a.h
            a(r0, r1)
            java.util.List<java.lang.String> r0 = com.facetec.sdk.by.b
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L2d
            goto L28
        L1b:
            com.facetec.sdk.by$a r0 = com.facetec.sdk.by.a.h
            a(r0, r1)
            java.util.List<java.lang.String> r0 = com.facetec.sdk.by.b
            boolean r0 = r0.contains(r3)
            if (r0 == r1) goto L2d
        L28:
            java.util.List<java.lang.String> r0 = com.facetec.sdk.by.b
            r0.add(r3)
        L2d:
            com.facetec.sdk.c r0 = com.facetec.sdk.c.UNEXPECTED_HOOK_CHECK_ERROR
            com.facetec.sdk.t.c(r2, r0, r3, r4)
            e()
            int r2 = com.facetec.sdk.by.l
            int r2 = r2 + 45
            int r2 = r2 % 128
            com.facetec.sdk.by.p = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.d(android.content.Context, java.lang.String, java.lang.Exception):void");
    }

    static void e() {
        synchronized (by.class) {
            int i2 = p + 9;
            l = i2 % 128;
            Object obj = null;
            if (i2 % 2 != 0) {
                cq.c();
                obj.hashCode();
                throw null;
            }
            if (!cq.c()) {
                int i3 = p + 85;
                l = i3 % 128;
                if (i3 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            }
            cq.J(as.ak, 2);
            cq.J(as.ai, d);
            cq.J(as.aj, c);
            cq.N(as.am, new JSONArray((Collection) b).toString());
            cq.L(as.al, e);
            int i4 = l + 119;
            p = i4 % 128;
            if (i4 % 2 == 0) {
                int i5 = 64 / 0;
                return;
            }
            return;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class e {
        private static int k = 0;
        private static int l = 1;
        private static int m = 0;
        private static int s = 1;
        final int h;
        public static final e e = new e("EmulatorAbiDetected", 0, 1);
        public static final e a = new e("DexGuardEmulatorDetected", 1, 2);
        public static final e c = new e("DexGuardRootDetected", 2, 4);
        public static final e d = new e("DexGuardHookDetected", 3, 8);
        public static final e b = new e("DexGuardVirtualEnvDetected", 4, 16);
        public static final e f = new e("DexGuardApkTamper", 5, 32);
        public static final e j = new e("DexGuardDebuggerAttached", 6, 64);
        private static e i = new e("CameraFrameHashFailed", 7, 256);
        private static e g = new e("Next", 8, 512);
        private static e n = new e("DexGuardTimeoutOrError", 9, 1073741824);

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static final /* synthetic */ e[] f151o = d();

        private static /* synthetic */ e[] d() {
            int i2 = (l + 119) % 128;
            m = i2;
            e[] eVarArr = {e, a, c, d, b, f, j, i, g, n};
            int i3 = ((i2 | 49) << 1) - (i2 ^ 49);
            l = i3 % 128;
            if (i3 % 2 != 0) {
                return eVarArr;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static e valueOf(String str) {
            int i2 = m;
            l = (((i2 | 79) << 1) - (i2 ^ 79)) % 128;
            e eVar = (e) Enum.valueOf(e.class, str);
            int i3 = l;
            m = (((i3 | 93) << 1) - (i3 ^ 93)) % 128;
            return eVar;
        }

        public static e[] values() {
            int i2 = l;
            m = (((i2 | 61) << 1) - (i2 ^ 61)) % 128;
            e[] eVarArr = (e[]) f151o.clone();
            int i3 = l;
            int i4 = ((i3 | 11) << 1) - (i3 ^ 11);
            m = i4 % 128;
            if (i4 % 2 == 0) {
                return eVarArr;
            }
            throw null;
        }

        static {
            int i2 = k;
            int i3 = (i2 ^ 15) + ((i2 & 15) << 1);
            s = i3 % 128;
            if (i3 % 2 == 0) {
                throw null;
            }
        }

        private e(String str, int i2, int i3) {
            this.h = i3;
        }
    }

    private static void q(String str, int i2, Object[] objArr) throws Throwable {
        $10 = ($11 + 121) % 128;
        char[] charArray = str != null ? str.toCharArray() : str;
        ho hoVar = new ho();
        char[] cArr = new char[charArray.length];
        hoVar.b = 0;
        char[] cArr2 = new char[2];
        while (hoVar.b < charArray.length) {
            cArr2[0] = charArray[hoVar.b];
            cArr2[1] = charArray[hoVar.b + 1];
            int i3 = 58224;
            int i4 = 0;
            while (i4 < 16) {
                char c2 = cArr2[1];
                char c3 = cArr2[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(((c3 << 4) + ((char) (((long) m) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c3 >>> 5), Integer.valueOf(k)};
                    int i5 = c3 + i3;
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        objD = al.c((char) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), Color.blue(0) + Primes.SMALL_FACTOR_LIMIT, (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 22, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr2[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) f) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(i)};
                    int i6 = cCharValue + i3;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), TextUtils.getOffsetBefore("", 0) + Primes.SMALL_FACTOR_LIMIT, ((Process.getThreadPriority(0) + 20) >> 6) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i3 -= 40503;
                    i4++;
                    $11 = ($10 + 55) % 128;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr[hoVar.b] = cArr2[0];
            cArr[hoVar.b + 1] = cArr2[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                byte b2 = (byte) (-1);
                byte b3 = (byte) (b2 + 1);
                objD3 = al.c((char) (31541 - Gravity.getAbsoluteGravity(0, 0)), 1913 - (ViewConfiguration.getEdgeSlop() >> 16), 23 - KeyEvent.keyCodeFromString(""), 635836640, false, $$g(b2, b3, b3), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr, 0, i2);
    }

    private static /* synthetic */ Object a(Object[] objArr) throws Throwable {
        p = (l + 79) % 128;
        f();
        int i2 = p + 15;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        int i3 = 57 / 0;
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void d(java.lang.String r12) {
        /*
            Method dump skipped, instruction units count: 383
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.d(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x006d, code lost:
    
        com.facetec.sdk.by.g = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0076, code lost:
    
        if ((com.facetec.sdk.by.a & com.facetec.sdk.by.e.e.h) <= 0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0078, code lost:
    
        r0 = com.facetec.sdk.by.p + 15;
        com.facetec.sdk.by.l = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0082, code lost:
    
        if ((r0 % 2) != 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008a, code lost:
    
        if (com.facetec.sdk.cq.d(com.facetec.sdk.by.a) == false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x008d, code lost:
    
        com.facetec.sdk.by.g = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0090, code lost:
    
        com.facetec.sdk.cq.d(com.facetec.sdk.by.a);
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0095, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void f() throws java.lang.Throwable {
        /*
            int r0 = com.facetec.sdk.by.l
            int r1 = r0 + 59
            int r1 = r1 % 128
            com.facetec.sdk.by.p = r1
            boolean r1 = com.facetec.sdk.by.g
            if (r1 != 0) goto L96
            int r0 = r0 + 115
            int r0 = r0 % 128
            com.facetec.sdk.by.p = r0
            java.lang.String[] r0 = android.os.Build.SUPPORTED_ABIS
            int r1 = r0.length
            r2 = 0
            r3 = r2
        L17:
            r4 = 0
            r5 = 1
            if (r3 >= r1) goto L6d
            r6 = r0[r3]
            java.lang.String r6 = r6.toLowerCase()
            int r7 = android.view.ViewConfiguration.getScrollDefaultDelay()
            java.lang.Object[] r8 = new java.lang.Object[r5]
            int r7 = r7 >> 16
            int r7 = 3 - r7
            java.lang.String r9 = "䥞曻\uaad9쟗"
            q(r9, r7, r8)
            r7 = r8[r2]
            java.lang.String r7 = (java.lang.String) r7
            java.lang.String r7 = r7.intern()
            boolean r6 = r6.startsWith(r7)
            r6 = r6 ^ r5
            if (r6 == 0) goto L4a
            int r3 = r3 + 1
            int r4 = com.facetec.sdk.by.p
            int r4 = r4 + 107
            int r4 = r4 % 128
            com.facetec.sdk.by.l = r4
            goto L17
        L4a:
            int r0 = com.facetec.sdk.by.p
            int r0 = r0 + 49
            int r1 = r0 % 128
            com.facetec.sdk.by.l = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L60
            int r0 = com.facetec.sdk.by.a
            com.facetec.sdk.by$e r1 = com.facetec.sdk.by.e.e
            int r1 = r1.h
            r0 = r0 | r1
            com.facetec.sdk.by.a = r0
            goto L6d
        L60:
            int r0 = com.facetec.sdk.by.a
            com.facetec.sdk.by$e r1 = com.facetec.sdk.by.e.e
            int r1 = r1.h
            r0 = r0 | r1
            com.facetec.sdk.by.a = r0
            r4.hashCode()
            throw r4
        L6d:
            com.facetec.sdk.by.g = r5
            int r0 = com.facetec.sdk.by.a
            com.facetec.sdk.by$e r1 = com.facetec.sdk.by.e.e
            int r1 = r1.h
            r0 = r0 & r1
            if (r0 <= 0) goto L96
            int r0 = com.facetec.sdk.by.p
            int r0 = r0 + 15
            int r1 = r0 % 128
            com.facetec.sdk.by.l = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L90
            int r0 = com.facetec.sdk.by.a
            boolean r0 = com.facetec.sdk.cq.d(r0)
            if (r0 == 0) goto L8d
            goto L96
        L8d:
            com.facetec.sdk.by.g = r2
            goto L96
        L90:
            int r0 = com.facetec.sdk.by.a
            com.facetec.sdk.cq.d(r0)
            throw r4
        L96:
            i()
            com.facetec.sdk.by$$ExternalSyntheticLambda0 r0 = new com.facetec.sdk.by$$ExternalSyntheticLambda0
            r0.<init>()
            com.facetec.sdk.dk.e(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.f():void");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.by$3, reason: invalid class name */
    public class AnonymousClass3 implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            cq.L(as.al, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0a65  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0abe  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0af4  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0b0b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0bca  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0d6c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0de2  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0ef1  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x0ef8  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0f04  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0f67  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0fa2  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0fb8  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x1061  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x120a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x1273  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x135d  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x13ba  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x13fb  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x1410  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x14d1  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x164e  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x16ab  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x1746  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x17a3  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x17eb  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x189b  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x1a4d  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x1abb  */
    /* JADX WARN: Removed duplicated region for block: B:326:0x1bc9  */
    /* JADX WARN: Removed duplicated region for block: B:329:0x1c23  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x1c5b  */
    /* JADX WARN: Removed duplicated region for block: B:333:0x1c71  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x1d23  */
    /* JADX WARN: Removed duplicated region for block: B:347:0x1d4f  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x1f63  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x1fdd  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x20b6  */
    /* JADX WARN: Removed duplicated region for block: B:382:0x2111  */
    /* JADX WARN: Removed duplicated region for block: B:385:0x2157  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x2203  */
    /* JADX WARN: Removed duplicated region for block: B:409:0x233c  */
    /* JADX WARN: Removed duplicated region for block: B:411:0x23b0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0504  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0663  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x069a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x06b0  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x076b  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x08cf  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0946  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void g() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 9413
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.g():void");
    }

    private static void i() {
        synchronized (by.class) {
            int i2 = a;
            if (i2 == 0) {
                l = (p + 11) % 128;
                if (!h) {
                }
            }
            if (cq.d(i2)) {
                int i3 = l;
                p = (i3 + 77) % 128;
                h = true;
                p = (i3 + 1) % 128;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:193:0x117c  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x11ea  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x1313  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x1372  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x13ad  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x13c4  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x147c  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x15e9  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x1658  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x177d  */
    /* JADX WARN: Removed duplicated region for block: B:264:0x17d5  */
    /* JADX WARN: Removed duplicated region for block: B:267:0x1820  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x18cf  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x18fb  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x1a79  */
    /* JADX WARN: Removed duplicated region for block: B:301:0x1aec  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x1c06  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x1c5a  */
    /* JADX WARN: Removed duplicated region for block: B:324:0x1ca1  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x1d5e  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x1ef1  */
    /* JADX WARN: Removed duplicated region for block: B:357:0x1f71  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x2062  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x20ba  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x2103  */
    /* JADX WARN: Removed duplicated region for block: B:373:0x21c1  */
    /* JADX WARN: Removed duplicated region for block: B:392:0x2320  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x2381  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void h() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 9299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.h():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:208:0x136b  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x14f2  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x156a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x169f  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x16fe  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x1735  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x174b  */
    /* JADX WARN: Removed duplicated region for block: B:261:0x1805  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x1973  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x19df  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x1b12  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x1b68  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x1ba3  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x1bb9  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x1c71  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x1e26  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x1e8b  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x1f9f  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x1ff3  */
    /* JADX WARN: Removed duplicated region for block: B:360:0x202f  */
    /* JADX WARN: Removed duplicated region for block: B:363:0x2045  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x2101  */
    /* JADX WARN: Removed duplicated region for block: B:402:0x234c  */
    /* JADX WARN: Removed duplicated region for block: B:404:0x23be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void j() throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 9417
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.j():void");
    }

    static void d() throws ej {
        int i2 = p + 121;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x001d, code lost:
    
        if (com.facetec.sdk.by.c.a(r3) != false) goto L12;
     */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ void a(com.facetec.sdk.by.e r2, android.content.Context r3) {
        /*
            com.facetec.sdk.by$e r0 = com.facetec.sdk.by.e.j
            if (r2 != r0) goto L30
            int r0 = com.facetec.sdk.by.p
            int r0 = r0 + 39
            int r1 = r0 % 128
            com.facetec.sdk.by.l = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L17
            r0 = 59
            int r0 = r0 / 0
            if (r3 == 0) goto L1f
            goto L19
        L17:
            if (r3 == 0) goto L1f
        L19:
            boolean r3 = com.facetec.sdk.by.c.a(r3)
            if (r3 == 0) goto L30
        L1f:
            int r2 = com.facetec.sdk.by.l
            int r2 = r2 + 43
            int r3 = r2 % 128
            com.facetec.sdk.by.p = r3
            int r2 = r2 % 2
            if (r2 != 0) goto L2f
            r2 = 8
            int r2 = r2 / 0
        L2f:
            return
        L30:
            int r3 = com.facetec.sdk.by.a
            int r2 = r2.h
            r2 = r2 | r3
            com.facetec.sdk.by.a = r2
            i()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.a(com.facetec.sdk.by$e, android.content.Context):void");
    }

    public static void e(final Context context, final e eVar) {
        int i2 = p + 99;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            dk.e(new Runnable() { // from class: com.facetec.sdk.by$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    by.a(eVar, context);
                }
            });
            l = (p + 123) % 128;
        } else {
            dk.e(new Runnable() { // from class: com.facetec.sdk.by$$ExternalSyntheticLambda2
                @Override // java.lang.Runnable
                public final void run() {
                    by.a(eVar, context);
                }
            });
            throw null;
        }
    }

    private static void m() {
        int i2 = p + 7;
        l = i2 % 128;
        if (i2 % 2 == 0) {
            e(null, (e) e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null));
        } else {
            e(null, (e) e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null));
            throw null;
        }
    }

    private static void o() {
        l = (p + 25) % 128;
        e(null, (e) e.class.getField("b").get(null));
        l = (p + 7) % 128;
    }

    private static void n() {
        int i2 = p + 123;
        l = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            e(null, (e) e.class.getField("a").get(null));
            p = (l + 119) % 128;
        } else {
            e(null, (e) e.class.getField("a").get(null));
            obj.hashCode();
            throw null;
        }
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i2 = l;
        p = (i2 + 95) % 128;
        Object obj = null;
        if (context != null) {
            e(context, (e) e.class.getField("j").get(null));
            return null;
        }
        int i3 = i2 + 53;
        p = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        com.facetec.sdk.by.e = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0023, code lost:
    
        r1 = com.facetec.sdk.by.AnonymousClass3.class.getDeclaredConstructor(null);
        r1.setAccessible(true);
        r4 = new java.lang.Object[]{r1.newInstance(null)};
        r1 = com.facetec.sdk.dk.class.getMethod("e", java.lang.Runnable.class);
        r1.setAccessible(true);
        r1.invoke(null, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0049, code lost:
    
        r0 = com.facetec.sdk.by.l + 25;
        com.facetec.sdk.by.p = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0053, code lost:
    
        if ((r0 % 2) != 0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0055, code lost:
    
        r0 = 33 / 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0058, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x005a, code lost:
    
        r1 = r0.getCause();
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x005e, code lost:
    
        if (r1 != null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0060, code lost:
    
        throw r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0061, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (com.facetec.sdk.by.e != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (com.facetec.sdk.by.e != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        com.facetec.sdk.by.l = (r1 + 37) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void l() throws java.lang.Throwable {
        /*
            int r0 = com.facetec.sdk.by.l
            int r0 = r0 + 97
            int r1 = r0 % 128
            com.facetec.sdk.by.p = r1
            int r0 = r0 % 2
            r2 = 0
            if (r0 != 0) goto L15
            boolean r0 = com.facetec.sdk.by.e
            r3 = 38
            int r3 = r3 / r2
            if (r0 == 0) goto L20
            goto L19
        L15:
            boolean r0 = com.facetec.sdk.by.e
            if (r0 == 0) goto L20
        L19:
            int r1 = r1 + 37
            int r1 = r1 % 128
            com.facetec.sdk.by.l = r1
            return
        L20:
            r0 = 1
            com.facetec.sdk.by.e = r0
            java.lang.Class<com.facetec.sdk.by$3> r1 = com.facetec.sdk.by.AnonymousClass3.class
            r3 = 0
            java.lang.reflect.Constructor r1 = r1.getDeclaredConstructor(r3)     // Catch: java.lang.Throwable -> L59
            r1.setAccessible(r0)     // Catch: java.lang.Throwable -> L59
            java.lang.Object r1 = r1.newInstance(r3)     // Catch: java.lang.Throwable -> L59
            java.lang.Object[] r4 = new java.lang.Object[r0]     // Catch: java.lang.Throwable -> L59
            r4[r2] = r1     // Catch: java.lang.Throwable -> L59
            java.lang.Class[] r1 = new java.lang.Class[r0]     // Catch: java.lang.Throwable -> L59
            java.lang.Class<java.lang.Runnable> r5 = java.lang.Runnable.class
            r1[r2] = r5     // Catch: java.lang.Throwable -> L59
            java.lang.Class<com.facetec.sdk.dk> r5 = com.facetec.sdk.dk.class
            java.lang.String r6 = "e"
            java.lang.reflect.Method r1 = r5.getMethod(r6, r1)     // Catch: java.lang.Throwable -> L59
            r1.setAccessible(r0)     // Catch: java.lang.Throwable -> L59
            r1.invoke(r3, r4)     // Catch: java.lang.Throwable -> L59
            int r0 = com.facetec.sdk.by.l
            int r0 = r0 + 25
            int r1 = r0 % 128
            com.facetec.sdk.by.p = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L58
            r0 = 33
            int r0 = r0 / r2
        L58:
            return
        L59:
            r0 = move-exception
            java.lang.Throwable r1 = r0.getCause()
            if (r1 == 0) goto L61
            throw r1
        L61:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.by.l():void");
    }

    static void c() throws Throwable {
        l = (p + 91) % 128;
        if (e(a.j)) {
            return;
        }
        boolean z = false;
        Object[] objArr = new Object[1];
        q("\udc71迟귱\ueff1ヂ\ude85柍呖\ueaef鶧옻謮", View.resolveSize(0, 0) + 12, objArr);
        File file = new File(((String) objArr[0]).intern());
        if (file.exists()) {
            p = (l + 21) % 128;
            if (file.isDirectory()) {
                int length = j.length;
                l = (p + 29) % 128;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        break;
                    }
                    if (!(!new File(file, r3[i2]).exists())) {
                        z = true;
                        break;
                    }
                    i2++;
                }
            }
        }
        a(a.j, z);
    }

    public static /* synthetic */ Object e(int i2, int i3, int i4, int i5, int i6, int i7, Object[] objArr) {
        int i8 = ~(i2 | i3 | i7);
        int i9 = ~i3;
        int i10 = (~(i9 | i7)) | (~((~i7) | i2));
        int i11 = (~(i7 | (~i2))) | i9;
        int i12 = i2 + i3 + i4 + ((-2044576983) * i6) + (1743660113 * i5);
        int i13 = i12 * i12;
        int i14 = ((2048727874 * i2) - 782056376) + (2048728756 * i3) + (i8 * (-441)) + (i10 * (-441)) + (i11 * 441) + (2048728315 * i4) + (2142076211 * i6) + ((-1448904853) * i5) + (1885470720 * i13);
        int i15 = ((i2 * 1047202342) - 713031680) + (i3 * 164951516) + (i8 * 441125413) + (i10 * 441125413) + (i11 * (-441125413)) + (i4 * 606076928) + (i6 * 689963008) + (i5 * (-299892736)) + (i13 * (-1081737216)) + (i14 * i14 * (-1618345984));
        if (i15 == 1) {
            return e(objArr);
        }
        if (i15 == 2) {
            return a(objArr);
        }
        p = (l + 71) % 128;
        dk.e(new Runnable() { // from class: com.facetec.sdk.by$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                by.k();
            }
        });
        p = (l + 55) % 128;
        return null;
    }

    private static void b(Context context) {
        int iB = my.b();
        e(287898811, -287898810, my.b(), my.b(), my.b(), iB, new Object[]{context});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k() {
        int iB = my.b();
        int iB2 = my.b();
        int iB3 = my.b();
        e(-1260898631, 1260898633, iB2, my.b(), iB3, iB, new Object[0]);
    }

    static void a() throws ej {
        int iB = my.b();
        int iB2 = my.b();
        int iB3 = my.b();
        e(352003939, -352003939, iB2, my.b(), iB3, iB, new Object[0]);
    }
}
