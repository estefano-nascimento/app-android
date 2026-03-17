package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.hardware.usb.UsbDevice;
import android.hardware.usb.UsbManager;
import android.media.AudioTrack;
import android.os.PowerManager;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.Toast;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import com.facetec.sdk.fp;
import com.facetec.sdk.gj;
import com.facetec.sdk.t;
import com.google.android.gms.wallet.WalletConstants;
import com.google.android.play.core.integrity.model.IntegrityErrorCode;
import com.google.android.recaptcha.RecaptchaDefinitions;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import com.samsung.android.sdk.samsungpay.v2.payment.PaymentManager;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class cn {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] $$c = null;
    private static final int $$d = 0;
    private static int $10;
    private static int $11;
    private static /* synthetic */ boolean E;
    private static int F;
    private static long I;
    private static int J;
    private static long K;
    private static char L;
    private static int M;
    private static int N;
    private static int O;
    private static int P;
    private static int Q;
    private static char R;
    private static int S;
    private static final byte[] T = null;
    private static final int V = 0;
    static volatile String b;
    static volatile String e;
    private static cn f;
    final z d;
    private final WeakReference<Activity> k;
    private cm l;
    private cl m;
    private co n;
    private cp p;
    private cs q;
    private ct r;
    private cv s;
    private cr t;
    private int v;
    private Object y;
    boolean c = false;
    boolean a = false;

    /* JADX INFO: renamed from: x */
    private b f158x = b.NOT_STARTED;
    private final Object w = new Object();
    private int u = 0;
    private final Timer D = new Timer();
    private TimerTask B = null;
    private Date C = null;
    private final Semaphore z = new Semaphore(1);
    private boolean H = false;
    private final Runnable[] G = {new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda19
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            this.f$0.u();
        }
    }, new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda1
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            this.f$0.v();
        }
    }, new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda2
        @Override // java.lang.Runnable
        public final void run() {
            this.f$0.y();
        }
    }, new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda3
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            this.f$0.C();
        }
    }, new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda4
        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            this.f$0.z();
        }
    }};
    private final ExecutorService h = Executors.newSingleThreadExecutor();

    /* JADX INFO: renamed from: o */
    private final ExecutorService f157o = Executors.newSingleThreadExecutor();
    private final ArrayList<WeakReference<e>> i = new ArrayList<>(2);
    private final ArrayList<WeakReference<d>> j = new ArrayList<>(2);
    private final ArrayList<WeakReference<c>> g = new ArrayList<>(2);
    private final boolean A = bj.c();

    enum b {
        NOT_STARTED,
        PRE_SESSION,
        PROCESSING,
        ID_SCAN,
        WAITING_TO_FINISH,
        FINISHED
    }

    @FunctionalInterface
    interface c {
        void onIDScanProgress(co coVar, cp cpVar);
    }

    interface d {
        void a();

        void b();

        void d();

        void d(cm cmVar, cl clVar);

        void e();
    }

    @FunctionalInterface
    interface e {
        void onPreSessionProgress(cs csVar, cr crVar, ct ctVar, cv cvVar);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$e(byte r6, byte r7, int r8) {
        /*
            int r7 = r7 * 4
            int r7 = r7 + 4
            byte[] r0 = com.facetec.sdk.cn.$$c
            int r6 = r6 * 2
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L13
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2b
        L13:
            int r8 = 116 - r8
            r3 = r2
        L16:
            r5 = r8
            r8 = r7
            r7 = r5
            byte r4 = (byte) r7
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            r3 = r0[r8]
            r5 = r8
            r8 = r7
            r7 = r5
        L2b:
            int r7 = r7 + 1
            int r8 = r8 + r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.$$e(byte, byte, int):java.lang.String");
    }

    private static void ad(byte b2, int i, int i2, Object[] objArr) {
        byte[] bArr = $$a;
        int i3 = i + 4;
        int i4 = i2 * 4;
        int i5 = b2 + 97;
        byte[] bArr2 = new byte[i4 + 1];
        int i6 = -1;
        if (bArr == null) {
            i5 = (-i5) + i4;
            i3 = i3;
            i6 = -1;
        }
        while (true) {
            int i7 = i3 + 1;
            int i8 = i6 + 1;
            bArr2[i8] = (byte) i5;
            if (i8 == i4) {
                objArr[0] = new String(bArr2, 0);
                return;
            }
            i5 = (-bArr[i7]) + i5;
            i3 = i7;
            i6 = i8;
        }
    }

    public static /* synthetic */ Object b(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i;
        int i8 = ~(i7 | i5);
        int i9 = (~(i7 | i2)) | i8;
        int i10 = ~i2;
        int i11 = (~(i5 | i7 | i10)) | (~((~i5) | i7 | i2));
        int i12 = (~(i10 | i)) | i8;
        int i13 = i + i2 + i3 + ((-1696018712) * i4) + (2108813197 * i6);
        int i14 = i13 * i13;
        int i15 = ((362004572 * i) - 1408384217) + (362004174 * i2) + (i9 * (-398)) + (i11 * 199) + (i12 * 199) + (362004373 * i3) + ((-1290304248) * i4) + (155295761 * i6) + ((-60686336) * i14);
        switch (((i * 212195308) - 2121662464) + (i2 * 1221732374) + (i9 * 1009537066) + (i11 * (-504768533)) + (i12 * (-504768533)) + (i3 * 716963840) + (i4 * 39845888) + (i6 * 227278848) + (i14 * (-1705377792)) + (i15 * i15 * (-1680474112))) {
            case 1:
                return a(objArr);
            case 2:
                return e(objArr);
            case 3:
                return c(objArr);
            case 4:
                return b(objArr);
            case 5:
                m mVar = (m) objArr[0];
                int i16 = (P + 7) % 128;
                O = i16;
                if (mVar != null) {
                    P = (i16 + 11) % 128;
                    mVar.d(b, t.b.WAYPOINT_UPLOAD);
                    P = (O + 125) % 128;
                }
                return null;
            case 6:
                cn cnVar = (cn) objArr[0];
                O = (P + 59) % 128;
                cnVar.W();
                P = (O + 71) % 128;
                return null;
            case 7:
                return j(objArr);
            case 8:
                return g(objArr);
            case 9:
                return h(objArr);
            default:
                return d(objArr);
        }
    }

    static void init$0() {
        $$a = new byte[]{5, 107, 51, 106};
        $$b = 53;
    }

    static void init$1() {
        $$c = new byte[]{41, -22, -104, -77};
        $$d = 158;
    }

    static void r() {
        K = 9010024738234916139L;
        N = 603544875;
        R = (char) 54220;
    }

    static /* synthetic */ b a(cn cnVar) {
        int i = P;
        int i2 = i + 111;
        O = i2 % 128;
        b bVar = cnVar.f158x;
        if (i2 % 2 == 0) {
            int i3 = 72 / 0;
        }
        int i4 = i + 109;
        O = i4 % 128;
        if (i4 % 2 != 0) {
            return bVar;
        }
        throw null;
    }

    static /* synthetic */ void a$1702fdc1(cn cnVar, Object obj, int i) {
        P = (O + 99) % 128;
        b(new Object[]{cnVar, obj, Integer.valueOf(i)}, 774973806, -774973799, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
        int i2 = O + 7;
        P = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 88 / 0;
        }
    }

    static /* synthetic */ void b$1702fdc1(cn cnVar, Object obj, int i) throws Throwable {
        int i2 = O + 107;
        P = i2 % 128;
        cnVar.e$6962e6(obj, i);
        if (i2 % 2 != 0) {
            Object obj2 = null;
            obj2.hashCode();
            throw null;
        }
        int i3 = P + 95;
        O = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 39 / 0;
        }
    }

    static /* synthetic */ void d$1702fdc1(cn cnVar, Object obj, int i) throws Throwable {
        P = (O + 5) % 128;
        cnVar.a$6962e6(obj, i);
        int i2 = P + 111;
        O = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj2 = null;
        obj2.hashCode();
        throw null;
    }

    static /* synthetic */ void e(cn cnVar) {
        P = (O + 35) % 128;
        cnVar.H();
        int i = O + 93;
        P = i % 128;
        if (i % 2 != 0) {
            int i2 = 39 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x0026, code lost:
    
        if (r3 != false) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0034 A[Catch: all -> 0x004b, TRY_LEAVE, TryCatch #2 {, blocks: (B:44:0x0003, B:46:0x0007, B:48:0x0016, B:59:0x002e, B:60:0x0033, B:56:0x002a, B:61:0x0034, B:69:0x0048, B:65:0x0043, B:52:0x0024), top: B:79:0x0003, inners: #0, #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0049 A[DONT_GENERATE] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static com.facetec.sdk.cn c(android.app.Activity r3) throws java.lang.Throwable {
        /*
            java.lang.Class<com.facetec.sdk.cn> r0 = com.facetec.sdk.cn.class
            monitor-enter(r0)
            com.facetec.sdk.cn r1 = com.facetec.sdk.cn.f     // Catch: java.lang.Throwable -> L4b
            if (r1 != 0) goto L34
            com.facetec.sdk.cn r1 = new com.facetec.sdk.cn     // Catch: java.lang.Throwable -> L4b
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L4b
            com.facetec.sdk.cn.f = r1     // Catch: java.lang.Throwable -> L4b
            boolean r3 = com.facetec.sdk.cq.d(r3)     // Catch: java.lang.Throwable -> L4b
            boolean r1 = com.facetec.sdk.cn.E     // Catch: java.lang.Throwable -> L4b
            if (r1 != 0) goto L34
            int r1 = com.facetec.sdk.cn.O     // Catch: java.lang.Throwable -> L4b
            int r1 = r1 + 39
            int r2 = r1 % 128
            com.facetec.sdk.cn.P = r2     // Catch: java.lang.Throwable -> L4b
            int r1 = r1 % 2
            if (r1 == 0) goto L2b
            r1 = 16
            int r1 = r1 / 0
            if (r3 == 0) goto L2e
            goto L34
        L29:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L4b
        L2b:
            if (r3 == 0) goto L2e
            goto L34
        L2e:
            java.lang.AssertionError r3 = new java.lang.AssertionError     // Catch: java.lang.Throwable -> L4b
            r3.<init>()     // Catch: java.lang.Throwable -> L4b
            throw r3     // Catch: java.lang.Throwable -> L4b
        L34:
            com.facetec.sdk.cn r3 = com.facetec.sdk.cn.f     // Catch: java.lang.Throwable -> L4b
            int r1 = com.facetec.sdk.cn.O     // Catch: java.lang.Throwable -> L4b
            int r1 = r1 + 33
            int r2 = r1 % 128
            com.facetec.sdk.cn.P = r2     // Catch: java.lang.Throwable -> L4b
            int r1 = r1 % 2
            if (r1 == 0) goto L49
            r1 = 3
            int r1 = r1 / 0
            monitor-exit(r0)
            return r3
        L47:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L4b
        L49:
            monitor-exit(r0)
            return r3
        L4b:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.c(android.app.Activity):com.facetec.sdk.cn");
    }

    static void d() {
        synchronized (cn.class) {
            int i = P + 1;
            O = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            cn cnVar = f;
            if (cnVar != null) {
                cnVar.I();
                f = null;
                P = (O + 107) % 128;
            }
        }
    }

    static void a() {
        synchronized (cn.class) {
            if (f == null) {
                int i = O + 11;
                P = i % 128;
                if (i % 2 != 0) {
                    cq.a();
                    int i2 = 79 / 0;
                } else {
                    cq.a();
                }
            }
            P = (O + 93) % 128;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.cn$4 */
    final class AnonymousClass4 implements Runnable {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static char[] a;
        private static long c;
        private /* synthetic */ Object d;

        /* JADX WARN: Removed duplicated region for block: B:20:0x001b  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0021 -> B:23:0x0028). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r6, short r7, short r8) {
            /*
                int r6 = r6 * 3
                int r8 = 106 - r8
                byte[] r0 = com.facetec.sdk.cn.AnonymousClass4.$$a
                int r7 = r7 * 3
                int r7 = r7 + 4
                int r1 = r6 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L15
                r4 = r8
                r3 = r2
                r8 = r7
                goto L28
            L15:
                r3 = r2
            L16:
                byte r4 = (byte) r8
                r1[r3] = r4
                if (r3 != r6) goto L21
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L21:
                r4 = r0[r7]
                int r3 = r3 + 1
                r5 = r8
                r8 = r7
                r7 = r5
            L28:
                int r4 = -r4
                int r7 = r7 + r4
                int r8 = r8 + 1
                r5 = r8
                r8 = r7
                r7 = r5
                goto L16
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.AnonymousClass4.$$c(int, short, short):java.lang.String");
        }

        static {
            init$0();
            a = new char[]{27760, 30826, 17486, 20552, 15472, 2083, 5149, 57347, 52469, 55469, 42211, 45272, 40101, 26803, 29841, 16520, 27771, 30841, 17482, 20552, 15399, 2092, 5139, 57373, 52459};
            c = -4948157214998104053L;
        }

        static void init$0() {
            $$a = new byte[]{34, -103, 8, 97};
            $$b = 79;
        }

        private static void f(char c2, int i, int i2, Object[] objArr) throws Throwable {
            hh hhVar = new hh();
            long[] jArr = new long[i2];
            hhVar.e = 0;
            while (hhVar.e < i2) {
                int i3 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(a[i + i3])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        byte b = (byte) 0;
                        byte b2 = b;
                        objD = al.c((char) ((ViewConfiguration.getTapTimeout() >> 16) + 45150), 2151 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 24, 1926116241, false, $$c(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(c), Integer.valueOf(c2)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objD2 = al.c((char) (ViewConfiguration.getKeyRepeatTimeout() >> 16), 1833 - ImageFormat.getBitsPerPixel(0), Color.rgb(0, 0, 0) + 16777240, -1880730373, false, $$c(b3, b4, b4), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        byte b5 = (byte) 0;
                        objD3 = al.c((char) TextUtils.indexOf("", ""), (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2340, View.MeasureSpec.getSize(0) + 24, -1839099840, false, $$c(b5, b5, (byte) $$a.length), new Class[]{Object.class, Object.class});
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
                    byte b6 = (byte) 0;
                    objD4 = al.c((char) (ViewConfiguration.getKeyRepeatDelay() >> 16), 2341 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 24 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -1839099840, false, $$c(b6, b6, (byte) $$a.length), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
            }
            objArr[0] = new String(cArr);
        }

        AnonymousClass4(Object obj) {
            obj = obj;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Object obj = obj;
            Object objD = al.d(-1677945636);
            if (objD == null) {
                objD = al.c((char) ((Process.myPid() >> 22) + 5486), TextUtils.getTrimmedLength(""), 24 - ((Process.getThreadPriority(0) + 20) >> 6), 1007939108, false, com.appsamurai.storyly.util.ui.blur.c.c, null);
            }
            byte[] bArr = (byte[]) ((Field) objD).get(obj);
            Object obj2 = obj;
            Object objD2 = al.d(-1679792678);
            int i = 1;
            if (objD2 == null) {
                objD2 = al.c((char) ((ViewConfiguration.getScrollBarFadeDuration() >> 16) + 5486), TextUtils.lastIndexOf("", '0', 0) + 1, 24 - View.MeasureSpec.getSize(0), 1007623970, false, "a", null);
            }
            int i2 = ((Field) objD2).getInt(obj2);
            Object obj3 = obj;
            Object objD3 = al.d(-1676098594);
            if (objD3 == null) {
                objD3 = al.c((char) (ExpandableListView.getPackedPositionChild(0L) + 5487), 1 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (ViewConfiguration.getMaximumFlingVelocity() >> 16) + 24, 1006090534, false, "e", null);
            }
            int i3 = ((Field) objD3).getInt(obj3);
            if (i2 > 25 || i3 > 25) {
                int iFloor = (int) Math.floor(((double) bArr.length) / ((double) (i2 * i3)));
                byte[] bArr2 = new byte[iFloor * 625];
                int iFloor2 = (int) Math.floor(((double) (i2 - 25)) / 2.0d);
                int iFloor3 = (int) Math.floor(((double) i2) * (((double) (i3 - 25)) / 2.0d));
                int i4 = 0;
                for (int i5 = 25; i4 < i5; i5 = 25) {
                    try {
                        Object[] objArr = new Object[5];
                        objArr[4] = Integer.valueOf(iFloor * 25);
                        objArr[3] = Integer.valueOf(i4 * 25 * iFloor);
                        objArr[2] = bArr2;
                        objArr[i] = Integer.valueOf((i2 * i4 * iFloor) + (iFloor3 * iFloor) + (iFloor2 * iFloor));
                        objArr[0] = bArr;
                        Object[] objArr2 = new Object[i];
                        f((char) Color.blue(0), ViewConfiguration.getKeyRepeatDelay() >> 16, Process.getGidForName("") + 17, objArr2);
                        Class<?> cls = Class.forName((String) objArr2[0]);
                        Object[] objArr3 = new Object[i];
                        f((char) View.MeasureSpec.getSize(0), 17 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 9 - View.MeasureSpec.getSize(0), objArr3);
                        cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                        i4++;
                        i = 1;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                bArr = bArr2;
            }
            cn.this.d.a(bArr);
        }
    }

    static {
        init$1();
        $10 = 0;
        $11 = 1;
        init$0();
        t();
        S = 0;
        Q = 1;
        P = 0;
        O = 1;
        r();
        b(new Object[0], 1159640395, -1159640395, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
        b(new Object[0], 1076437108, -1076437104, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
        E = true;
        f = null;
        e = "";
        b = "";
        int i = S + 67;
        Q = i % 128;
        if (i % 2 == 0) {
            int i2 = 46 / 0;
        }
    }

    private static void aj(int i, int i2, int i3, String str, boolean z, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hp hpVar = new hp();
        char[] cArr = new char[i3];
        hpVar.d = 0;
        while (hpVar.d < i3) {
            hpVar.b = charArray[hpVar.d];
            cArr[hpVar.d] = (char) (i2 + hpVar.b);
            int i4 = hpVar.d;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i4]), Integer.valueOf(J)};
                Object objD = al.d(-1738479149);
                if (objD == null) {
                    byte b2 = (byte) 0;
                    objD = al.c((char) (19485 - ExpandableListView.getPackedPositionGroup(0L)), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 729, 25 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 1066373931, false, $$e(b2, b2, (byte) (b2 + 3)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr[i4] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {hpVar, hpVar};
                Object objD2 = al.d(1965925374);
                if (objD2 == null) {
                    objD2 = al.c((char) (24338 - (ViewConfiguration.getScrollDefaultDelay() >> 16)), Color.red(0) + 1621, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 24, -758982394, false, "v", new Class[]{Object.class, Object.class});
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
        if (i > 0) {
            hpVar.a = i;
            char[] cArr2 = new char[i3];
            System.arraycopy(cArr, 0, cArr2, 0, i3);
            System.arraycopy(cArr2, 0, cArr, i3 - hpVar.a, hpVar.a);
            System.arraycopy(cArr2, hpVar.a, cArr, 0, i3 - hpVar.a);
            $10 = ($11 + 67) % 128;
        }
        if (z) {
            char[] cArr3 = new char[i3];
            hpVar.d = 0;
            while (hpVar.d < i3) {
                int i5 = $10 + 31;
                $11 = i5 % 128;
                if (i5 % 2 == 0) {
                    cArr3[hpVar.d] = cArr[(i3 >>> hpVar.d) % 1];
                    Object[] objArr4 = {hpVar, hpVar};
                    Object objD3 = al.d(1965925374);
                    if (objD3 == null) {
                        objD3 = al.c((char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 24337), 1621 - Color.blue(0), 25 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), -758982394, false, "v", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD3).invoke(null, objArr4);
                } else {
                    cArr3[hpVar.d] = cArr[(i3 - hpVar.d) - 1];
                    Object[] objArr5 = {hpVar, hpVar};
                    Object objD4 = al.d(1965925374);
                    if (objD4 == null) {
                        objD4 = al.c((char) (TextUtils.getTrimmedLength("") + 24338), 1621 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), View.MeasureSpec.getSize(0) + 24, -758982394, false, "v", new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD4).invoke(null, objArr5);
                }
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    private cn(Activity activity) {
        this.k = new WeakReference<>(activity);
        this.d = new z(activity);
        x();
    }

    private static void ae(String str, char c2, String str2, String str3, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        int i2 = ($10 + 43) % 128;
        $11 = i2;
        if (str3 != null) {
            int i3 = i2 + 107;
            $10 = i3 % 128;
            if (i3 % 2 != 0) {
                str3.toCharArray();
                throw null;
            }
            charArray = str3.toCharArray();
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray3 = str2 != null ? str2.toCharArray() : str2;
        if (str != null) {
            $10 = ($11 + 69) % 128;
            charArray2 = str.toCharArray();
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        hs hsVar = new hs();
        int length = cArr.length;
        char[] cArr3 = new char[length];
        int length2 = cArr2.length;
        char[] cArr4 = new char[length2];
        int i4 = 0;
        System.arraycopy(cArr, 0, cArr3, 0, length);
        System.arraycopy(cArr2, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = charArray3.length;
        char[] cArr5 = new char[length3];
        hsVar.d = 0;
        while (hsVar.d < length3) {
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i4] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char c3 = (char) (TypedValue.complexToFraction(i4, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(i4, 0.0f, 0.0f) == 0.0f ? 0 : -1));
                    long packedPositionForChild = ExpandableListView.getPackedPositionForChild(i4, i4);
                    int keyRepeatDelay = ViewConfiguration.getKeyRepeatDelay();
                    byte b2 = (byte) i4;
                    String str$$e = $$e(b2, b2, (byte) (b2 + 5));
                    Class[] clsArr = new Class[1];
                    clsArr[i4] = Object.class;
                    objD = al.c(c3, (packedPositionForChild > 0L ? 1 : (packedPositionForChild == 0L ? 0 : -1)) + 989, (keyRepeatDelay >> 16) + 24, 326823045, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i4] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    char packedPositionGroup = (char) ExpandableListView.getPackedPositionGroup(0L);
                    int iIndexOf = TextUtils.indexOf("", "", i4);
                    int iMyPid = Process.myPid();
                    byte b3 = (byte) i4;
                    String str$$e2 = $$e(b3, b3, (byte) (b3 | 8));
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i4] = Object.class;
                    objD2 = al.c(packedPositionGroup, iIndexOf + 1505, 24 - (iMyPid >> 22), -750364609, false, str$$e2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                char c4 = cArr3[hsVar.d % 4];
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr4[iIntValue]);
                objArr4[1] = Integer.valueOf(c4 * 32718);
                objArr4[i4] = hsVar;
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b4 = (byte) i4;
                    objD3 = al.c((char) (26699 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 639 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), 23 - KeyEvent.normalizeMetaState(i4), 510477072, false, $$e(b4, b4, (byte) (b4 + 2)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr3[iIntValue2] * 32718), Integer.valueOf(cArr4[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    byte b5 = (byte) 0;
                    objD4 = al.c((char) (Color.alpha(0) + WalletConstants.ERROR_CODE_BUYER_ACCOUNT_ERROR), 2198 - View.getDefaultSize(0, 0), (ViewConfiguration.getTouchSlop() >> 8) + 24, -340948215, false, $$e(b5, b5, b5), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr4[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = hsVar.b;
                cArr5[hsVar.d] = (char) (((((long) (cArr3[iIntValue2] ^ charArray3[hsVar.d])) ^ (K ^ 9010024738234916139L)) ^ ((long) ((int) (((long) N) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) R) ^ 9010024738234916139L))));
                hsVar.d++;
                i4 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        String str4 = new String(cArr5);
        int i5 = $10 + 35;
        $11 = i5 % 128;
        if (i5 % 2 != 0) {
            objArr[0] = str4;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static void ai(int i, String str, char c2, String str2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char[] charArray2;
        char c3;
        char[] charArray3 = str3 != null ? str3.toCharArray() : str3;
        int i2 = 0;
        if (str2 != null) {
            int i3 = $10 + 97;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                charArray = str2.toCharArray();
                int i4 = 24 / 0;
            } else {
                charArray = str2.toCharArray();
            }
        } else {
            charArray = str2;
        }
        char[] cArr = charArray;
        if (str != null) {
            charArray2 = str.toCharArray();
            $10 = ($11 + 95) % 128;
        } else {
            charArray2 = str;
        }
        char[] cArr2 = charArray2;
        hs hsVar = new hs();
        int length = cArr2.length;
        char[] cArr3 = new char[length];
        int length2 = charArray3.length;
        char[] cArr4 = new char[length2];
        System.arraycopy(cArr2, 0, cArr3, 0, length);
        System.arraycopy(charArray3, 0, cArr4, 0, length2);
        cArr3[0] = (char) (cArr3[0] ^ c2);
        cArr4[2] = (char) (cArr4[2] + ((char) i));
        int length3 = cArr.length;
        char[] cArr5 = new char[length3];
        hsVar.d = 0;
        while (hsVar.d < length3) {
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i2] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char c4 = (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1));
                    float scrollFriction = ViewConfiguration.getScrollFriction();
                    int offsetAfter = TextUtils.getOffsetAfter("", i2);
                    byte b2 = (byte) i2;
                    String str$$e = $$e(b2, b2, (byte) (b2 + 5));
                    Class[] clsArr = new Class[1];
                    clsArr[i2] = Object.class;
                    objD = al.c(c4, (scrollFriction > 0.0f ? 1 : (scrollFriction == 0.0f ? 0 : -1)) + 987, 24 - offsetAfter, 326823045, false, str$$e, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i2] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    byte b3 = (byte) i2;
                    objD2 = al.c((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 1505 - TextUtils.getCapsMode("", i2, i2), 25 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), -750364609, false, $$e(b3, b3, (byte) (b3 | 8)), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {hsVar, Integer.valueOf(cArr3[hsVar.d % 4] * 32718), Integer.valueOf(cArr4[iIntValue])};
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    objD3 = al.c((char) (26699 - KeyEvent.getDeadChar(0, 0)), 639 - Color.argb(0, 0, 0, 0), 22 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 510477072, false, $$e(b4, b4, (byte) (b4 + 2)), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr3[iIntValue2] * 32718), Integer.valueOf(cArr4[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    char windowTouchSlop = (char) (409 - (ViewConfiguration.getWindowTouchSlop() >> 8));
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0');
                    int bitsPerPixel = ImageFormat.getBitsPerPixel(0);
                    byte b5 = (byte) 0;
                    String str$$e2 = $$e(b5, b5, b5);
                    c3 = 2;
                    objD4 = al.c(windowTouchSlop, iLastIndexOf + 2199, bitsPerPixel + 25, -340948215, false, str$$e2, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr4[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr3[iIntValue2] = hsVar.b;
                cArr5[hsVar.d] = (char) (((((long) (cArr3[iIntValue2] ^ cArr[hsVar.d])) ^ (I ^ 9010024738234916139L)) ^ ((long) ((int) (((long) F) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) L) ^ 9010024738234916139L))));
                hsVar.d++;
                i2 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr5);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ah(boolean r22, int r23, java.lang.String r24, int r25, int r26, java.lang.Object[] r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 403
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.ah(boolean, int, java.lang.String, int, int, java.lang.Object[]):void");
    }

    final void e() {
        int i = O + 103;
        P = i % 128;
        if (i % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.d == null || this.f158x == b.ID_SCAN) {
            return;
        }
        this.d.c(false);
        P = (O + 65) % 128;
    }

    public /* synthetic */ void a(boolean z) {
        int i = P + 65;
        O = i % 128;
        if (i % 2 == 0) {
            g();
            this.d.c(z);
            this.a = true;
        } else {
            g();
            this.d.c(z);
            this.a = false;
        }
        int i2 = O + 123;
        P = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 57 / 0;
        }
    }

    private void c(final boolean z) {
        int i = O + 61;
        P = i % 128;
        if (i % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (this.d != null && this.f158x != b.ID_SCAN) {
            c();
            dk.e(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda13
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.a(z);
                }
            });
            O = (P + 27) % 128;
        } else {
            int i2 = O + 111;
            P = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 30 / 0;
            }
        }
    }

    final void c() {
        z zVar = this.d;
        if (zVar != null) {
            O = (P + 57) % 128;
            if (zVar.d()) {
                this.d.a(this.a, new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda18
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        this.f$0.E();
                    }
                });
                P = (O + 19) % 128;
            }
        }
    }

    final void b() {
        int i = O + 49;
        P = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
        z zVar = this.d;
        if (zVar == null) {
            return;
        }
        zVar.c();
        P = (O + 103) % 128;
    }

    final void g() {
        z zVar = this.d;
        if (zVar != null) {
            int i = O + 43;
            P = i % 128;
            if (i % 2 == 0) {
                zVar.h();
                P = (O + 95) % 128;
            } else {
                zVar.h();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    static void h() {
        int i = P + 63;
        O = i % 128;
        if (i % 2 == 0) {
            e = UUID.randomUUID().toString();
            int i2 = 2 / 0;
        } else {
            e = UUID.randomUUID().toString();
        }
        O = (P + 113) % 128;
    }

    final void d(d dVar) {
        synchronized (this) {
            this.j.add(new WeakReference<>(dVar));
            P = (O + 111) % 128;
        }
    }

    final void c(e eVar) {
        synchronized (this) {
            this.i.add(new WeakReference<>(eVar));
            int i = O + 93;
            P = i % 128;
            if (i % 2 != 0) {
                int i2 = 92 / 0;
            }
        }
    }

    final void a(c cVar) {
        synchronized (this) {
            this.g.add(new WeakReference<>(cVar));
            P = (O + 115) % 128;
        }
    }

    final void e(d dVar) {
        synchronized (this) {
            O = (P + 15) % 128;
            d(dVar, this.j);
            P = (O + 103) % 128;
        }
    }

    final void b(e eVar) {
        synchronized (this) {
            int i = O + 73;
            P = i % 128;
            if (i % 2 == 0) {
                d(eVar, this.i);
            } else {
                d(eVar, this.i);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    final void b(c cVar) {
        synchronized (this) {
            int i = P + 83;
            O = i % 128;
            if (i % 2 == 0) {
                d(cVar, this.g);
                int i2 = 87 / 0;
            } else {
                d(cVar, this.g);
            }
        }
    }

    private <T> void d(T t, ArrayList<WeakReference<T>> arrayList) {
        Iterator<WeakReference<T>> it;
        synchronized (this) {
            int i = O + 97;
            P = i % 128;
            if (i % 2 != 0) {
                it = arrayList.iterator();
                int i2 = 59 / 0;
            } else {
                it = arrayList.iterator();
            }
            while (it.hasNext()) {
                int i3 = P + 19;
                O = i3 % 128;
                if (i3 % 2 == 0) {
                    it.next().get();
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                if (it.next().get() == t) {
                    it.remove();
                    O = (P + 101) % 128;
                }
            }
        }
    }

    final Object j$56fe9f7() {
        Object obj;
        int i = O;
        int i2 = i + 33;
        P = i2 % 128;
        if (i2 % 2 != 0) {
            obj = this.y;
            int i3 = 10 / 0;
        } else {
            obj = this.y;
        }
        P = (i + 93) % 128;
        return obj;
    }

    private boolean w() {
        boolean z;
        synchronized (this.w) {
            z = (this.f158x == b.PRE_SESSION || this.f158x == b.PROCESSING || this.f158x == b.ID_SCAN) && !this.H;
        }
        return z;
    }

    private static void x() {
        synchronized (cn.class) {
            int i = P + 101;
            O = i % 128;
            if (i % 2 == 0) {
                b = UUID.randomUUID().toString();
                int i2 = 97 / 0;
            } else {
                b = UUID.randomUUID().toString();
            }
            int i3 = P + 113;
            O = i3 % 128;
            if (i3 % 2 == 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    private static void e(Context context) {
        P = (O + 125) % 128;
        cq.J(as.an, FaceTecSDK.b);
        cq.J(as.ap, FaceTecSDK.h);
        cq.J(as.aq, FaceTecSDK.j);
        cq.Q(b);
        int iD = oz.d();
        int iD2 = oz.d();
        int iD3 = oz.d();
        cq.S((String) ax.b(oz.d(), 1391125088, iD, iD2, iD3, new Object[0], -1391125088));
        cq.P(ax.d(context));
        by.e();
        cq.L(as.ae, ((PowerManager) context.getSystemService("power")).isPowerSaveMode());
        int i = O + 113;
        P = i % 128;
        if (i % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.cn$5 */
    static final /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[b.values().length];
            a = iArr;
            try {
                iArr[b.NOT_STARTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[b.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[b.WAITING_TO_FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[b.PRE_SESSION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[b.PROCESSING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public void u() throws Throwable {
        Object[] objArr;
        O = (P + 65) % 128;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char cIndexOf = (char) (1536 - TextUtils.indexOf((CharSequence) "", '0'));
            int longPressTimeout = ViewConfiguration.getLongPressTimeout();
            int touchSlop = ViewConfiguration.getTouchSlop();
            byte b2 = (byte) ($$b & 3);
            byte b3 = (byte) (-b2);
            Object[] objArr2 = new Object[1];
            ad(b2, b3, (byte) (b3 + 1), objArr2);
            objD = al.c(cIndexOf, 708 - (longPressTimeout >> 16), (touchSlop >> 8) + 22, 936091891, false, (String) objArr2[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr3 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", View.combineMeasuredStates(0, 0), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) (64381 - View.resolveSize(0, 0)), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", Process.getGidForName("") + 1293611999, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char c2 = (char) (1537 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
            int scrollDefaultDelay = ViewConfiguration.getScrollDefaultDelay();
            int scrollBarSize = ViewConfiguration.getScrollBarSize();
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            Object[] objArr5 = new Object[1];
            ad(b4, b5, (byte) (b5 + 1), objArr5);
            objD2 = al.c(c2, (scrollDefaultDelay >> 16) + 708, 22 - (scrollBarSize >> 8), 939112562, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1538);
                int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                int tapTimeout = ViewConfiguration.getTapTimeout();
                byte b6 = (byte) 3;
                byte b7 = (byte) (b6 - 4);
                Object[] objArr6 = new Object[1];
                ad(b6, b7, (byte) (b7 + 1), objArr6);
                objD3 = al.c(cAxisFromString, 708 - (keyRepeatTimeout >> 16), 22 - (tapTimeout >> 16), 934179829, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr7[1])[0]}, (String[]) objArr7[2], new int[]{((int[]) objArr7[3])[0]}};
            int iIdentityHashCode = System.identityHashCode(this);
            int i = (((((~(684080588 | iIdentityHashCode)) | (-1054752733)) | (~(911741532 | iIdentityHashCode))) * (-744)) - 284861464) + (((~iIdentityHashCode) | 541069388) * 744) + ((iIdentityHashCode | 1054752732) * 744) + 1720500769;
            int i2 = (i << 13) ^ i;
            int i3 = i2 ^ (i2 >>> 17);
            ((int[]) objArr[0])[0] = i3 ^ (i3 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (ImageFormat.getBitsPerPixel(0) + 3397), "０ეﺹ䋉ஐ٭쌚憧揬츓話낱掠蓣ᒿꨯ", "穹袸䓁ᰍ", (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 47558), "䏄徼뉙\ued3c\ue39c겗\u2e77ॸ靄钻䝦䏓㾬軶\ud924Ꜧ", "거⭪옙油", (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), objArr9);
            try {
                Object[] objArr10 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue()), 0, 1720500769};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char cResolveOpacity = (char) (Drawable.resolveOpacity(0, 0) + 1537);
                    long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
                    byte b8 = (byte) 3;
                    byte b9 = (byte) (b8 - 4);
                    Object[] objArr11 = new Object[1];
                    ad(b8, b9, (byte) (b9 + 1), objArr11);
                    objD4 = al.c(cResolveOpacity, (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1)) + 707, iIndexOf + 23, -388840623, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                Object[] objArr12 = (Object[]) ((Method) objD4).invoke(null, objArr10);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char mode = (char) (View.MeasureSpec.getMode(0) + 1537);
                    int edgeSlop = ViewConfiguration.getEdgeSlop();
                    char mirror = AndroidCharacter.getMirror('0');
                    byte b10 = (byte) 3;
                    byte b11 = (byte) (b10 - 4);
                    Object[] objArr13 = new Object[1];
                    ad(b10, b11, (byte) (b11 + 1), objArr13);
                    objD5 = al.c(mode, 708 - (edgeSlop >> 16), mirror - 26, 934179829, false, (String) objArr13[0], null);
                }
                ((Field) objD5).set(null, objArr12);
                try {
                    Object[] objArr14 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) View.MeasureSpec.getSize(0), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", View.resolveSize(0, 0), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) (KeyEvent.keyCodeFromString("") + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", ExpandableListView.getPackedPositionGroup(0L) + 1293611998, objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char c3 = (char) (1537 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)));
                        int defaultSize = View.getDefaultSize(0, 0);
                        int iResolveSizeAndState = View.resolveSizeAndState(0, 0, 0);
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 - 1);
                        Object[] objArr16 = new Object[1];
                        ad(b12, b13, (byte) (b13 + 1), objArr16);
                        objD6 = al.c(c3, 708 - defaultSize, iResolveSizeAndState + 22, 939112562, false, (String) objArr16[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 1537);
                        float minVolume = AudioTrack.getMinVolume();
                        int tapTimeout2 = ViewConfiguration.getTapTimeout();
                        byte b14 = (byte) ($$b & 3);
                        byte b15 = (byte) (-b14);
                        Object[] objArr17 = new Object[1];
                        ad(b14, b15, (byte) (b15 + 1), objArr17);
                        objD7 = al.c(cResolveSizeAndState, 708 - (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)), 22 - (tapTimeout2 >> 16), 936091891, false, (String) objArr17[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                    objArr = objArr12;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object obj = objArr[3];
        int i4 = ((int[]) obj)[0];
        Object obj2 = objArr[1];
        int i5 = ((int[]) obj2)[0];
        if (i5 == i4) {
            int i6 = ((int[]) objArr[0])[0];
            Object[] objArr18 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr[2], new int[]{((int[]) obj)[0]}};
            int iIdentityHashCode2 = System.identityHashCode(this);
            int i7 = ~iIdentityHashCode2;
            int i8 = i6 + (((~((-1553991669) | i7)) | (~((-41830453) | iIdentityHashCode2))) * 210) + 1921038848 + (((~(iIdentityHashCode2 | (-1551894465))) | (~(i7 | (-39733249)))) * 210);
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr18[0])[0] = i10 ^ (i10 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = (String[]) objArr[2];
        if (strArr != null) {
            for (String str : strArr) {
                arrayList.add(str);
            }
        }
        int[] iArr = new int[i5];
        int i11 = i5 - 1;
        iArr[i11] = 1;
        Toast.makeText((Context) null, iArr[((i5 * i11) % 2) - 1], 1).show();
        int i12 = ((int[]) objArr[0])[0];
        Object[] objArr19 = {new int[1], new int[]{((int[]) objArr[1])[0]}, (String[]) objArr[2], new int[]{((int[]) objArr[3])[0]}};
        int iFreeMemory = (int) Runtime.getRuntime().freeMemory();
        int i13 = ~iFreeMemory;
        int i14 = i12 + (((80055618 | i13) * (-192)) - 1243976152) + (((~((-976773822) | i13)) | 538992681) * (-384)) + (((~(iFreeMemory | (-538992682))) | (~(i13 | (-437781141))) | (~(1056829439 | iFreeMemory))) * 192);
        int i15 = (i14 << 13) ^ i14;
        int i16 = i15 ^ (i15 >>> 17);
        ((int[]) objArr19[0])[0] = i16 ^ (i16 << 5);
        int i17 = O + 31;
        P = i17 % 128;
        if (i17 % 2 != 0) {
            int i18 = 51 / 0;
        }
    }

    public void v() throws Throwable {
        Object[] objArr;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char cLastIndexOf = (char) (TextUtils.lastIndexOf("", '0', 0) + 1538);
            int iResolveOpacity = Drawable.resolveOpacity(0, 0);
            int iMyTid = Process.myTid();
            byte b2 = (byte) ($$b & 3);
            byte b3 = (byte) (-b2);
            Object[] objArr2 = new Object[1];
            ad(b2, b3, (byte) (b3 + 1), objArr2);
            objD = al.c(cLastIndexOf, iResolveOpacity + 708, (iMyTid >> 22) + 22, 936091891, false, (String) objArr2[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr3 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) View.combineMeasuredStates(0, 0), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", Process.getGidForName("") + 1, objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) (TextUtils.indexOf("", "") + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", (ViewConfiguration.getWindowTouchSlop() >> 8) + 1293611998, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char cAxisFromString = (char) (MotionEvent.axisFromString("") + 1538);
            int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
            double dConvertQuartSecToDecDegrees = CdmaCellLocation.convertQuartSecToDecDegrees(0);
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            Object[] objArr5 = new Object[1];
            ad(b4, b5, (byte) (b5 + 1), objArr5);
            objD2 = al.c(cAxisFromString, packedPositionGroup + 708, (dConvertQuartSecToDecDegrees > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (dConvertQuartSecToDecDegrees == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 22, 939112562, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char packedPositionType = (char) (1537 - ExpandableListView.getPackedPositionType(0L));
                int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                int iArgb = Color.argb(0, 0, 0, 0);
                byte b6 = (byte) 3;
                byte b7 = (byte) (b6 - 4);
                Object[] objArr6 = new Object[1];
                ad(b6, b7, (byte) (b7 + 1), objArr6);
                objD3 = al.c(packedPositionType, iMakeMeasureSpec + 708, iArgb + 22, 934179829, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr7[1])[0]}, (String[]) objArr7[2], new int[]{((int[]) objArr7[3])[0]}};
            int i = ~((~System.identityHashCode(this)) | 580398563);
            int i2 = ((((35130786 | i) * (-970)) + 684179890) + ((i | 545267777) * 970)) - 1175335921;
            int i3 = (i2 << 13) ^ i2;
            int i4 = i3 ^ (i3 >>> 17);
            ((int[]) objArr[0])[0] = i4 ^ (i4 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 3396), "０ეﺹ䋉ஐ٭쌚憧揬츓話낱掠蓣ᒿꨯ", "穹袸䓁ᰍ", ViewConfiguration.getKeyRepeatDelay() >> 16, objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (Color.argb(0, 0, 0, 0) + 47558), "䏄徼뉙\ued3c\ue39c겗\u2e77ॸ靄钻䝦䏓㾬軶\ud924Ꜧ", "거⭪옙油", (Process.getThreadPriority(0) + 20) >> 6, objArr9);
            try {
                Object[] objArr10 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue()), 0, -1175335921};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char c2 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 1537);
                    int iIndexOf = TextUtils.indexOf("", "", 0, 0);
                    int trimmedLength = TextUtils.getTrimmedLength("");
                    byte b8 = (byte) 3;
                    byte b9 = (byte) (b8 - 4);
                    Object[] objArr11 = new Object[1];
                    ad(b8, b9, (byte) (b9 + 1), objArr11);
                    objD4 = al.c(c2, iIndexOf + 708, trimmedLength + 22, -388840623, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                objArr = (Object[]) ((Method) objD4).invoke(null, objArr10);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char touchSlop = (char) (1537 - (ViewConfiguration.getTouchSlop() >> 8));
                    int iRgb = Color.rgb(0, 0, 0);
                    long globalActionKeyTimeout = ViewConfiguration.getGlobalActionKeyTimeout();
                    byte b10 = (byte) 3;
                    byte b11 = (byte) (b10 - 4);
                    Object[] objArr12 = new Object[1];
                    ad(b10, b11, (byte) (b11 + 1), objArr12);
                    objD5 = al.c(touchSlop, iRgb + 16777924, 23 - (globalActionKeyTimeout > 0L ? 1 : (globalActionKeyTimeout == 0L ? 0 : -1)), 934179829, false, (String) objArr12[0], null);
                }
                ((Field) objD5).set(null, objArr);
                try {
                    Object[] objArr13 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) (ViewConfiguration.getScrollBarSize() >> 8), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", View.MeasureSpec.getMode(0), objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) (64381 - ExpandableListView.getPackedPositionGroup(0L)), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", 1293611999 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char maxKeyCode = (char) (1537 - (KeyEvent.getMaxKeyCode() >> 16));
                        int iAlpha = Color.alpha(0);
                        int maximumDrawingCacheSize = ViewConfiguration.getMaximumDrawingCacheSize();
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 - 1);
                        Object[] objArr15 = new Object[1];
                        ad(b12, b13, (byte) (b13 + 1), objArr15);
                        objD6 = al.c(maxKeyCode, iAlpha + 708, 22 - (maximumDrawingCacheSize >> 24), 939112562, false, (String) objArr15[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char cBlue = (char) (1537 - Color.blue(0));
                        int longPressTimeout = ViewConfiguration.getLongPressTimeout();
                        int maximumDrawingCacheSize2 = ViewConfiguration.getMaximumDrawingCacheSize();
                        byte b14 = (byte) ($$b & 3);
                        byte b15 = (byte) (-b14);
                        Object[] objArr16 = new Object[1];
                        ad(b14, b15, (byte) (b15 + 1), objArr16);
                        objD7 = al.c(cBlue, (longPressTimeout >> 16) + 708, 22 - (maximumDrawingCacheSize2 >> 24), 936091891, false, (String) objArr16[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                    O = (P + 61) % 128;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object obj = objArr[3];
        int i5 = ((int[]) obj)[0];
        Object obj2 = objArr[1];
        int i6 = ((int[]) obj2)[0];
        if (i6 == i5) {
            int i7 = ((int[]) objArr[0])[0];
            Object[] objArr17 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr[2], new int[]{((int[]) obj)[0]}};
            int iElapsedRealtime = (int) SystemClock.elapsedRealtime();
            int i8 = (~((-822731302) | iElapsedRealtime)) | 536896001;
            int i9 = i7 + (i8 * 992) + 342033064 + ((i8 | (~((~iElapsedRealtime) | 1058926119))) * (-496)) + ((iElapsedRealtime | 773090819) * 496);
            int i10 = (i9 << 13) ^ i9;
            int i11 = i10 ^ (i10 >>> 17);
            ((int[]) objArr17[0])[0] = i11 ^ (i11 << 5);
            return;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = (String[]) objArr[2];
        if (strArr != null) {
            O = (P + 115) % 128;
            int i12 = 0;
            while (i12 < strArr.length) {
                arrayList.add(strArr[i12]);
                i12++;
                O = (P + 89) % 128;
            }
        }
        int[] iArr = new int[i6];
        int i13 = i6 - 1;
        iArr[i13] = 1;
        Toast.makeText((Context) null, iArr[((i6 * i13) % 2) - 1], 1).show();
        int i14 = ((int[]) objArr[0])[0];
        Object[] objArr18 = {new int[1], new int[]{((int[]) objArr[1])[0]}, (String[]) objArr[2], new int[]{((int[]) objArr[3])[0]}};
        int iIdentityHashCode = System.identityHashCode(this);
        int i15 = ~iIdentityHashCode;
        int i16 = i14 + (((1091088 | i15) * (-192)) - 1243976152) + (((~((-1049319824) | i15)) | 545411209) * (-384)) + (((~(iIdentityHashCode | (-545411210))) | (~(i15 | (-503908615))) | (~(1050410911 | iIdentityHashCode))) * 192);
        int i17 = (i16 << 13) ^ i16;
        int i18 = i17 ^ (i17 >>> 17);
        ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
    }

    /* JADX INFO: renamed from: com.facetec.sdk.cn$2 */
    final class AnonymousClass2 implements Runnable {
        private /* synthetic */ Object b;
        private /* synthetic */ int e;

        AnonymousClass2(Object obj, int i) {
            obj = obj;
            i = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            try {
                if (cn.a(cn.this) == b.PRE_SESSION) {
                    cn.b$1702fdc1(cn.this, obj, i);
                } else if (cn.a(cn.this) == b.ID_SCAN) {
                    cn.a$1702fdc1(cn.this, obj, i);
                } else {
                    cn.d$1702fdc1(cn.this, obj, i);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    private static /* synthetic */ Object g(Object[] objArr) throws Throwable {
        Object[] objArr2;
        cn cnVar = (cn) objArr[0];
        P = (O + 27) % 128;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char longPressTimeout = (char) ((ViewConfiguration.getLongPressTimeout() >> 16) + 1537);
            int mode = View.MeasureSpec.getMode(0);
            int keyRepeatDelay = ViewConfiguration.getKeyRepeatDelay();
            byte b2 = (byte) ($$b & 3);
            byte b3 = (byte) (-b2);
            Object[] objArr3 = new Object[1];
            ad(b2, b3, (byte) (b3 + 1), objArr3);
            objD = al.c(longPressTimeout, 708 - mode, (keyRepeatDelay >> 16) + 22, 936091891, false, (String) objArr3[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr4 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", ViewConfiguration.getPressedStateDuration() >> 16, objArr4);
        Class<?> cls = Class.forName((String) objArr4[0]);
        Object[] objArr5 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) (View.MeasureSpec.getMode(0) + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", ExpandableListView.getPackedPositionChild(0L) + 1293611999, objArr5);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr5[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char scrollBarSize = (char) ((ViewConfiguration.getScrollBarSize() >> 8) + 1537);
            int iMyTid = Process.myTid();
            int absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            Object[] objArr6 = new Object[1];
            ad(b4, b5, (byte) (b5 + 1), objArr6);
            objD2 = al.c(scrollBarSize, (iMyTid >> 22) + 708, 22 - absoluteGravity, 939112562, false, (String) objArr6[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            P = (O + 51) % 128;
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char c2 = (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1536);
                int scrollBarSize2 = ViewConfiguration.getScrollBarSize();
                int defaultSize = View.getDefaultSize(0, 0);
                byte b6 = (byte) 3;
                byte b7 = (byte) (b6 - 4);
                Object[] objArr7 = new Object[1];
                ad(b6, b7, (byte) (b7 + 1), objArr7);
                objD3 = al.c(c2, 708 - (scrollBarSize2 >> 8), 22 - defaultSize, 934179829, false, (String) objArr7[0], null);
            }
            Object[] objArr8 = (Object[]) ((Field) objD3).get(null);
            objArr2 = new Object[]{new int[1], new int[]{((int[]) objArr8[1])[0]}, (String[]) objArr8[2], new int[]{((int[]) objArr8[3])[0]}};
            int iMyPid = Process.myPid();
            int i = ~iMyPid;
            int i2 = (((~((-1016478533) | i)) | 579343588) * 226) + 1656548992 + (((~(i | (-471214849))) | (~((-579343589) | iMyPid)) | 34079904) * PaymentManager.ERROR_ADDRESS_UPDATED_TIME_OUT) + ((~(iMyPid | (-1016478533))) * 113) + 1954464965;
            int i3 = (i2 << 13) ^ i2;
            int i4 = i3 ^ (i3 >>> 17);
            ((int[]) objArr2[0])[0] = i4 ^ (i4 << 5);
        } else {
            Object[] objArr9 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (View.resolveSizeAndState(0, 0, 0) + 3396), "０ეﺹ䋉ஐ٭쌚憧揬츓話낱掠蓣ᒿꨯ", "穹袸䓁ᰍ", KeyEvent.keyCodeFromString(""), objArr9);
            Class<?> cls2 = Class.forName((String) objArr9[0]);
            Object[] objArr10 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (View.MeasureSpec.getMode(0) + 47558), "䏄徼뉙\ued3c\ue39c겗\u2e77ॸ靄钻䝦䏓㾬軶\ud924Ꜧ", "거⭪옙油", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), objArr10);
            try {
                Object[] objArr11 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr10[0], Object.class).invoke(null, cnVar)).intValue()), 0, 1954464965};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char cLastIndexOf = (char) (1536 - TextUtils.lastIndexOf("", '0', 0));
                    int iIndexOf = TextUtils.indexOf("", "", 0, 0);
                    int iIndexOf2 = TextUtils.indexOf("", "", 0);
                    byte b8 = (byte) 3;
                    byte b9 = (byte) (b8 - 4);
                    Object[] objArr12 = new Object[1];
                    ad(b8, b9, (byte) (b9 + 1), objArr12);
                    objD4 = al.c(cLastIndexOf, iIndexOf + 708, iIndexOf2 + 22, -388840623, false, (String) objArr12[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                objArr2 = (Object[]) ((Method) objD4).invoke(null, objArr11);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char c3 = (char) ((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 1538);
                    int iRed = Color.red(0);
                    float maxVolume = AudioTrack.getMaxVolume();
                    byte b10 = (byte) 3;
                    byte b11 = (byte) (b10 - 4);
                    Object[] objArr13 = new Object[1];
                    ad(b10, b11, (byte) (b11 + 1), objArr13);
                    objD5 = al.c(c3, 708 - iRed, (maxVolume > 0.0f ? 1 : (maxVolume == 0.0f ? 0 : -1)) + 21, 934179829, false, (String) objArr13[0], null);
                }
                ((Field) objD5).set(null, objArr2);
                try {
                    Object[] objArr14 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) TextUtils.indexOf("", "", 0, 0), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", Gravity.getAbsoluteGravity(0, 0), objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", 1293611998 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char cResolveSizeAndState = (char) (View.resolveSizeAndState(0, 0, 0) + 1537);
                        int iArgb = Color.argb(0, 0, 0, 0);
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 - 1);
                        Object[] objArr16 = new Object[1];
                        ad(b12, b13, (byte) (b13 + 1), objArr16);
                        objD6 = al.c(cResolveSizeAndState, iArgb + 708, 22 - packedPositionGroup, 939112562, false, (String) objArr16[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char cBlue = (char) (1537 - Color.blue(0));
                        long packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 0);
                        byte modifierMetaStateMask = (byte) KeyEvent.getModifierMetaStateMask();
                        byte b14 = (byte) ($$b & 3);
                        byte b15 = (byte) (-b14);
                        Object[] objArr17 = new Object[1];
                        ad(b14, b15, (byte) (b15 + 1), objArr17);
                        objD7 = al.c(cBlue, (packedPositionForChild > 0L ? 1 : (packedPositionForChild == 0L ? 0 : -1)) + 709, 21 - modifierMetaStateMask, 936091891, false, (String) objArr17[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        Object obj = objArr2[3];
        int i5 = ((int[]) obj)[0];
        Object obj2 = objArr2[1];
        int i6 = ((int[]) obj2)[0];
        if (i6 == i5) {
            int i7 = ((int[]) objArr2[0])[0];
            Object[] objArr18 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr2[2], new int[]{((int[]) obj)[0]}};
            int iNextInt = new Random().nextInt();
            int i8 = i7 + (((~((-555679810) | iNextInt)) | (~((~iNextInt) | 1040142311))) * (-318)) + 1612103140 + (((~(568280291 | iNextInt)) | 471862020) * (-318)) + (((~(iNextInt | (-568280292))) | (-1027541830)) * 318);
            int i9 = (i8 << 13) ^ i8;
            int i10 = i9 ^ (i9 >>> 17);
            ((int[]) objArr18[0])[0] = i10 ^ (i10 << 5);
            O = (P + 109) % 128;
            return null;
        }
        ArrayList arrayList = new ArrayList();
        String[] strArr = (String[]) objArr2[2];
        if (strArr != null) {
            int i11 = P + 91;
            O = i11 % 128;
            for (int i12 = i11 % 2 == 0 ? 1 : 0; i12 < strArr.length; i12++) {
                arrayList.add(strArr[i12]);
            }
        }
        Toast.makeText((Context) null, i6 / (((i6 - 1) * i6) % 2), 0).show();
        int i13 = ((int[]) objArr2[0])[0];
        Object[] objArr19 = {new int[1], new int[]{((int[]) objArr2[1])[0]}, (String[]) objArr2[2], new int[]{((int[]) objArr2[3])[0]}};
        int iNextInt2 = new Random().nextInt();
        int i14 = ~((-563226737) | (~iNextInt2));
        int i15 = i13 + ((470550408 | i14 | (~(563226736 | iNextInt2))) * (-338)) + 1728070072 + (((~(iNextInt2 | 1033777144)) | i14) * 338);
        int i16 = (i15 << 13) ^ i15;
        int i17 = i16 ^ (i16 >>> 17);
        ((int[]) objArr19[0])[0] = i17 ^ (i17 << 5);
        return null;
    }

    public void C() throws Throwable {
        Object[] objArr;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char maxKeyCode = (char) (1537 - (KeyEvent.getMaxKeyCode() >> 16));
            int keyRepeatDelay = ViewConfiguration.getKeyRepeatDelay();
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0, 0);
            byte b2 = (byte) ($$b & 3);
            byte b3 = (byte) (-b2);
            Object[] objArr2 = new Object[1];
            ad(b2, b3, (byte) (b3 + 1), objArr2);
            objD = al.c(maxKeyCode, (keyRepeatDelay >> 16) + 708, iLastIndexOf + 23, 936091891, false, (String) objArr2[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr3 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) View.MeasureSpec.makeMeasureSpec(0, 0), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", ExpandableListView.getPackedPositionGroup(0L), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) ((ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", 1293611997 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char absoluteGravity = (char) (Gravity.getAbsoluteGravity(0, 0) + 1537);
            float minVolume = AudioTrack.getMinVolume();
            long jElapsedRealtimeNanos = SystemClock.elapsedRealtimeNanos();
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            Object[] objArr5 = new Object[1];
            ad(b4, b5, (byte) (b5 + 1), objArr5);
            objD2 = al.c(absoluteGravity, (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)) + 708, 23 - (jElapsedRealtimeNanos > 0L ? 1 : (jElapsedRealtimeNanos == 0L ? 0 : -1)), 939112562, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char cIndexOf = (char) (1537 - TextUtils.indexOf("", "", 0, 0));
                int capsMode = TextUtils.getCapsMode("", 0, 0);
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
                byte b6 = (byte) 3;
                byte b7 = (byte) (b6 - 4);
                Object[] objArr6 = new Object[1];
                ad(b6, b7, (byte) (b7 + 1), objArr6);
                objD3 = al.c(cIndexOf, 708 - capsMode, 21 - iIndexOf, 934179829, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr7[1])[0]}, (String[]) objArr7[2], new int[]{((int[]) objArr7[3])[0]}};
            int iIdentityHashCode = System.identityHashCode(this);
            int i = (((((~(iIdentityHashCode | 965571791)) | 630250329) * 191) + 1217712113) + (((~((~iIdentityHashCode) | 965571791)) | 68193040) * 191)) - 1116109486;
            int i2 = (i << 13) ^ i;
            int i3 = i2 ^ (i2 >>> 17);
            ((int[]) objArr[0])[0] = i3 ^ (i3 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (3395 - TextUtils.indexOf((CharSequence) "", '0', 0)), "０ეﺹ䋉ஐ٭쌚憧揬츓話낱掠蓣ᒿꨯ", "穹袸䓁ᰍ", View.MeasureSpec.getMode(0), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (47557 - TextUtils.lastIndexOf("", '0')), "䏄徼뉙\ued3c\ue39c겗\u2e77ॸ靄钻䝦䏓㾬軶\ud924Ꜧ", "거⭪옙油", AndroidCharacter.getMirror('0') - '0', objArr9);
            try {
                Object[] objArr10 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue()), 0, -1116109486};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char c2 = (char) (1537 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)));
                    int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout();
                    int iRgb = Color.rgb(0, 0, 0);
                    byte b8 = (byte) 3;
                    byte b9 = (byte) (b8 - 4);
                    Object[] objArr11 = new Object[1];
                    ad(b8, b9, (byte) (b9 + 1), objArr11);
                    objD4 = al.c(c2, (jumpTapTimeout >> 16) + 708, iRgb + 16777238, -388840623, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                Object[] objArr12 = (Object[]) ((Method) objD4).invoke(null, objArr10);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char c3 = (char) ((CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 1537);
                    int touchSlop = ViewConfiguration.getTouchSlop();
                    int maximumFlingVelocity = ViewConfiguration.getMaximumFlingVelocity();
                    byte b10 = (byte) 3;
                    byte b11 = (byte) (b10 - 4);
                    Object[] objArr13 = new Object[1];
                    ad(b10, b11, (byte) (b11 + 1), objArr13);
                    objD5 = al.c(c3, (touchSlop >> 8) + 708, (maximumFlingVelocity >> 16) + 22, 934179829, false, (String) objArr13[0], null);
                }
                ((Field) objD5).set(null, objArr12);
                try {
                    Object[] objArr14 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", (Process.getThreadPriority(0) + 20) >> 6, objArr14);
                    Class<?> cls3 = Class.forName((String) objArr14[0]);
                    Object[] objArr15 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) ((ViewConfiguration.getJumpTapTimeout() >> 16) + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", 1293611998 - View.combineMeasuredStates(0, 0), objArr15);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr15[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char offsetBefore = (char) (1537 - TextUtils.getOffsetBefore("", 0));
                        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
                        int iIndexOf2 = TextUtils.indexOf((CharSequence) "", '0', 0);
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 - 1);
                        Object[] objArr16 = new Object[1];
                        ad(b12, b13, (byte) (b13 + 1), objArr16);
                        objD6 = al.c(offsetBefore, (jCurrentThreadTimeMillis > (-1L) ? 1 : (jCurrentThreadTimeMillis == (-1L) ? 0 : -1)) + 707, 21 - iIndexOf2, 939112562, false, (String) objArr16[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char mode = (char) (1537 - View.MeasureSpec.getMode(0));
                        long elapsedCpuTime = Process.getElapsedCpuTime();
                        int iAxisFromString = MotionEvent.axisFromString("");
                        byte b14 = (byte) ($$b & 3);
                        byte b15 = (byte) (-b14);
                        Object[] objArr17 = new Object[1];
                        ad(b14, b15, (byte) (b15 + 1), objArr17);
                        objD7 = al.c(mode, 709 - (elapsedCpuTime > 0L ? 1 : (elapsedCpuTime == 0L ? 0 : -1)), 21 - iAxisFromString, 936091891, false, (String) objArr17[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                    objArr = objArr12;
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object obj = objArr[3];
        int i4 = ((int[]) obj)[0];
        Object obj2 = objArr[1];
        int i5 = ((int[]) obj2)[0];
        if (i5 != i4) {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) objArr[2];
            if (strArr != null) {
                P = (O + 95) % 128;
                for (String str : strArr) {
                    arrayList.add(str);
                }
            }
            throw new RuntimeException(String.valueOf(i5));
        }
        P = (O + 65) % 128;
        int i6 = ((int[]) objArr[0])[0];
        Object[] objArr18 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr[2], new int[]{((int[]) obj)[0]}};
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i7 = i6 + (((~((-869301816) | iIdentityHashCode2)) | (-1004404728)) * AppToAppConstants.ERROR_INVALID_CARD) + 257696108 + ((~((~iIdentityHashCode2) | (-277884423))) * AppToAppConstants.ERROR_INVALID_CARD) + (((~(iIdentityHashCode2 | (-726520306))) | (-869301816)) * 502);
        int i8 = (i7 << 13) ^ i7;
        int i9 = i8 ^ (i8 >>> 17);
        ((int[]) objArr18[0])[0] = i9 ^ (i9 << 5);
    }

    public void z() throws Throwable {
        Object[] objArr;
        Object objD = al.d(-1876633077);
        if (objD == null) {
            char c2 = (char) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1536);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0');
            float fComplexToFloat = TypedValue.complexToFloat(0);
            byte b2 = (byte) ($$b & 3);
            byte b3 = (byte) (-b2);
            Object[] objArr2 = new Object[1];
            ad(b2, b3, (byte) (b3 + 1), objArr2);
            objD = al.c(c2, 707 - iLastIndexOf, 22 - (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)), 936091891, false, (String) objArr2[0], null);
        }
        long j = ((Field) objD).getLong(null);
        Object[] objArr3 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) (Process.myPid() >> 22), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", (-16777216) - Color.rgb(0, 0, 0), objArr3);
        Class<?> cls = Class.forName((String) objArr3[0]);
        Object[] objArr4 = new Object[1];
        ae("\u0000\u0000\u0000\u0000", (char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 64381), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", ExpandableListView.getPackedPositionChild(0L) + 1293611999, objArr4);
        long jLongValue = ((Long) cls.getDeclaredMethod((String) objArr4[0], new Class[0]).invoke(null, new Object[0])).longValue();
        Object objD2 = al.d(-1877556598);
        if (objD2 == null) {
            char offsetBefore = (char) (1537 - TextUtils.getOffsetBefore("", 0));
            int maxKeyCode = KeyEvent.getMaxKeyCode();
            int trimmedLength = TextUtils.getTrimmedLength("");
            byte b4 = (byte) 0;
            byte b5 = (byte) (b4 - 1);
            Object[] objArr5 = new Object[1];
            ad(b4, b5, (byte) (b5 + 1), objArr5);
            objD2 = al.c(offsetBefore, 708 - (maxKeyCode >> 16), 22 - trimmedLength, 939112562, false, (String) objArr5[0], null);
        }
        if (j == ((jLongValue - ((((Field) objD2).getLong(null) << 53) >>> 53)) >> 11)) {
            Object objD3 = al.d(-1874786035);
            if (objD3 == null) {
                char c3 = (char) (1537 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)));
                int packedPositionType = ExpandableListView.getPackedPositionType(0L);
                float fComplexToFloat2 = TypedValue.complexToFloat(0);
                byte b6 = (byte) 3;
                byte b7 = (byte) (b6 - 4);
                Object[] objArr6 = new Object[1];
                ad(b6, b7, (byte) (b7 + 1), objArr6);
                objD3 = al.c(c3, packedPositionType + 708, (fComplexToFloat2 > 0.0f ? 1 : (fComplexToFloat2 == 0.0f ? 0 : -1)) + 22, 934179829, false, (String) objArr6[0], null);
            }
            Object[] objArr7 = (Object[]) ((Field) objD3).get(null);
            objArr = new Object[]{new int[1], new int[]{((int[]) objArr7[1])[0]}, (String[]) objArr7[2], new int[]{((int[]) objArr7[3])[0]}};
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            int i = (((-268436097) | iMaxMemory) * (-381)) + 1203934684 + (((~((~iMaxMemory) | 1327222134)) | (-1595494341)) * 381) + 2082550398;
            int i2 = (i << 13) ^ i;
            int i3 = i2 ^ (i2 >>> 17);
            ((int[]) objArr[0])[0] = i3 ^ (i3 << 5);
        } else {
            Object[] objArr8 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (3396 - View.resolveSizeAndState(0, 0, 0)), "０ეﺹ䋉ஐ٭쌚憧揬츓話낱掠蓣ᒿꨯ", "穹袸䓁ᰍ", TextUtils.indexOf("", "", 0), objArr8);
            Class<?> cls2 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            ae("\u0000\u0000\u0000\u0000", (char) (47559 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), "䏄徼뉙\ued3c\ue39c겗\u2e77ॸ靄钻䝦䏓㾬軶\ud924Ꜧ", "거⭪옙油", Gravity.getAbsoluteGravity(0, 0), objArr9);
            try {
                Object[] objArr10 = {Integer.valueOf(((Integer) cls2.getMethod((String) objArr9[0], Object.class).invoke(null, this)).intValue()), 0, -1407354370};
                Object objD4 = al.d(1329445289);
                if (objD4 == null) {
                    char offsetAfter = (char) (TextUtils.getOffsetAfter("", 0) + 1537);
                    long packedPositionForChild = ExpandableListView.getPackedPositionForChild(0, 0);
                    float fComplexToFraction = TypedValue.complexToFraction(0, 0.0f, 0.0f);
                    byte b8 = (byte) 3;
                    byte b9 = (byte) (b8 - 4);
                    Object[] objArr11 = new Object[1];
                    ad(b8, b9, (byte) (b9 + 1), objArr11);
                    objD4 = al.c(offsetAfter, (packedPositionForChild > 0L ? 1 : (packedPositionForChild == 0L ? 0 : -1)) + 709, (fComplexToFraction > 0.0f ? 1 : (fComplexToFraction == 0.0f ? 0 : -1)) + 22, -388840623, false, (String) objArr11[0], new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE});
                }
                objArr = (Object[]) ((Method) objD4).invoke(null, objArr10);
                Object objD5 = al.d(-1874786035);
                if (objD5 == null) {
                    char packedPositionChild = (char) (1536 - ExpandableListView.getPackedPositionChild(0L));
                    int iRed = Color.red(0);
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
                    byte b10 = (byte) 3;
                    byte b11 = (byte) (b10 - 4);
                    Object[] objArr12 = new Object[1];
                    ad(b10, b11, (byte) (b11 + 1), objArr12);
                    objD5 = al.c(packedPositionChild, iRed + 708, 21 - iIndexOf, 934179829, false, (String) objArr12[0], null);
                }
                ((Field) objD5).set(null, objArr);
                try {
                    Object[] objArr13 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask())), "缓Ꮃ₦욮⨆시妋க\uecad㍥퉿羫蛈촨놵ἤ퇰䃧皑⟔栝룿", "⻖\ufdd5ᛐ摝", ViewConfiguration.getScrollDefaultDelay() >> 16, objArr13);
                    Class<?> cls3 = Class.forName((String) objArr13[0]);
                    Object[] objArr14 = new Object[1];
                    ae("\u0000\u0000\u0000\u0000", (char) (AndroidCharacter.getMirror('0') + 64333), "ᔟፐ훼\uf8ed똃벊\ue8a2㑛\u0012剌絛ⲛ⊗곏霍", "\ude81\u1af3絍ꟻ", 1293611998 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), objArr14);
                    long jLongValue2 = ((Long) cls3.getDeclaredMethod((String) objArr14[0], new Class[0]).invoke(null, new Object[0])).longValue();
                    Object objD6 = al.d(-1877556598);
                    if (objD6 == null) {
                        char cResolveOpacity = (char) (1537 - Drawable.resolveOpacity(0, 0));
                        int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                        long packedPositionForGroup = ExpandableListView.getPackedPositionForGroup(0);
                        byte b12 = (byte) 0;
                        byte b13 = (byte) (b12 - 1);
                        Object[] objArr15 = new Object[1];
                        ad(b12, b13, (byte) (b13 + 1), objArr15);
                        objD6 = al.c(cResolveOpacity, 708 - (doubleTapTimeout >> 16), 22 - (packedPositionForGroup > 0L ? 1 : (packedPositionForGroup == 0L ? 0 : -1)), 939112562, false, (String) objArr15[0], null);
                    }
                    ((Field) objD6).set(null, Long.valueOf(jLongValue2));
                    Object objD7 = al.d(-1876633077);
                    if (objD7 == null) {
                        char minimumFlingVelocity = (char) ((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1537);
                        long packedPositionForChild2 = ExpandableListView.getPackedPositionForChild(0, 0);
                        int iMyPid = Process.myPid();
                        byte b14 = (byte) ($$b & 3);
                        byte b15 = (byte) (-b14);
                        Object[] objArr16 = new Object[1];
                        ad(b14, b15, (byte) (b15 + 1), objArr16);
                        objD7 = al.c(minimumFlingVelocity, 707 - (packedPositionForChild2 > 0L ? 1 : (packedPositionForChild2 == 0L ? 0 : -1)), 22 - (iMyPid >> 22), 936091891, false, (String) objArr16[0], null);
                    }
                    ((Field) objD7).set(null, Long.valueOf(jLongValue2 >> 11));
                } catch (Exception unused) {
                    throw new RuntimeException();
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object obj = objArr[3];
        int i4 = ((int[]) obj)[0];
        Object obj2 = objArr[1];
        int i5 = ((int[]) obj2)[0];
        if (i5 != i4) {
            ArrayList arrayList = new ArrayList();
            String[] strArr = (String[]) objArr[2];
            if (strArr != null) {
                int i6 = O + 9;
                P = i6 % 128;
                for (int i7 = i6 % 2 != 0 ? 1 : 0; i7 < strArr.length; i7++) {
                    O = (P + 77) % 128;
                    arrayList.add(strArr[i7]);
                }
            }
            int[] iArr = new int[i5];
            int i8 = i5 - 1;
            iArr[i8] = 1;
            Toast.makeText((Context) null, iArr[((i5 * i8) % 2) - 1], 1).show();
            int i9 = ((int[]) objArr[0])[0];
            Object[] objArr17 = {new int[1], new int[]{((int[]) objArr[1])[0]}, (String[]) objArr[2], new int[]{((int[]) objArr[3])[0]}};
            int iIdentityHashCode = System.identityHashCode(this);
            int i10 = ~iIdentityHashCode;
            int i11 = (~((-692042960) | i10)) | 136391814 | (~(903779161 | i10));
            int i12 = i9 + (((~(iIdentityHashCode | (-348128017))) | i11) * 590) + 1225514524 + (i11 * (-1180)) + (((~(i10 | 692042959)) | (~((-903779162) | i10))) * 590);
            int i13 = (i12 << 13) ^ i12;
            int i14 = i13 ^ (i13 >>> 17);
            ((int[]) objArr17[0])[0] = i14 ^ (i14 << 5);
            return;
        }
        P = (O + 65) % 128;
        int i15 = ((int[]) objArr[0])[0];
        Object[] objArr18 = {new int[1], new int[]{((int[]) obj2)[0]}, (String[]) objArr[2], new int[]{((int[]) obj)[0]}};
        int iIdentityHashCode2 = System.identityHashCode(this);
        int i16 = i15 + ((((~((-869038632) | r2)) | (~((-726783490) | iIdentityHashCode2))) * 217) - 703016143) + (((~(iIdentityHashCode2 | (-869038632))) | 591417857) * 217) + (((~((-726783490) | (~iIdentityHashCode2))) | 869038631) * 217);
        int i17 = (i16 << 13) ^ i16;
        int i18 = i17 ^ (i17 >>> 17);
        ((int[]) objArr18[0])[0] = i18 ^ (i18 << 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x0195 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x006b A[Catch: all -> 0x024c, TRY_LEAVE, TryCatch #3 {, blocks: (B:68:0x0006, B:70:0x004c, B:95:0x0192, B:96:0x0194, B:101:0x0232, B:110:0x0241, B:111:0x0242, B:77:0x005b, B:79:0x005f, B:80:0x0065, B:81:0x006b, B:85:0x0073, B:87:0x0081, B:88:0x0084, B:90:0x00b9, B:91:0x00c1, B:93:0x017e, B:94:0x0186, B:113:0x0244, B:115:0x024a, B:116:0x024b, B:97:0x0195, B:100:0x0231, B:105:0x0238, B:107:0x023e, B:108:0x023f, B:99:0x01bf, B:69:0x000c), top: B:125:0x0006, inners: #0, #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean e(final android.content.Context r27, java.lang.String r28) {
        /*
            Method dump skipped, instruction units count: 591
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.e(android.content.Context, java.lang.String):boolean");
    }

    public static /* synthetic */ void c(Context context) {
        P = (O + 75) % 128;
        k.e(context);
        P = (O + 93) % 128;
    }

    public /* synthetic */ void b(Context context) {
        if (this.A) {
            int i = P + 25;
            O = i % 128;
            if (i % 2 != 0) {
                k.a(context);
                O = (P + 47) % 128;
            } else {
                k.a(context);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
    }

    final void d(Context context, boolean z, String str) {
        synchronized (this) {
            this.v = 0;
            dk.e(A());
            int[] iArr = AnonymousClass5.a;
            b bVar = this.f158x;
            try {
                byte[] bArr = T;
                Object[] objArr = new Object[1];
                ag(bArr[21], (short) 164, bArr[121], objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                short s = bArr[9];
                Object[] objArr2 = new Object[1];
                ag(s, (short) (s | 145), (byte) 67, objArr2);
                int i = iArr[((Integer) cls.getMethod((String) objArr2[0], null).invoke(bVar, null)).intValue()];
                if (i == 1 || i == 2) {
                    if (!cq.f(z, str)) {
                        return;
                    } else {
                        this.f158x = b.ID_SCAN;
                    }
                } else {
                    if (i == 3 || i == 4) {
                        return;
                    }
                    if (i == 5) {
                        return;
                    }
                }
                synchronized (this.D) {
                    B();
                    dg dgVar = (dg) b(new Object[]{this}, -948509798, 948509807, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
                    this.B = dgVar;
                    Timer timer = this.D;
                    try {
                        Object[] objArr3 = {dgVar, 60L, Long.valueOf(RecaptchaDefinitions.DEFAULT_TIMEOUT_INIT)};
                        Object[] objArr4 = new Object[1];
                        ag(bArr[1173], (short) 116, bArr[121], objArr4);
                        Class<?> cls2 = Class.forName((String) objArr4[0]);
                        Object[] objArr5 = new Object[1];
                        ag(bArr[178], (short) 102, bArr[169], objArr5);
                        String str2 = (String) objArr5[0];
                        Object[] objArr6 = new Object[1];
                        ag(bArr[178], (short) 84, bArr[121], objArr6);
                        cls2.getMethod(str2, Class.forName((String) objArr6[0]), Long.TYPE, Long.TYPE).invoke(timer, objArr3);
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                e(context);
            } catch (Throwable th2) {
                Throwable cause2 = th2.getCause();
                if (cause2 == null) {
                    throw th2;
                }
                throw cause2;
            }
        }
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        final WeakReference weakReference = new WeakReference((cn) objArr[0]);
        dg dgVar = new dg(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda17
            @Override // java.lang.Runnable
            public final void run() {
                cn.c(weakReference);
            }
        });
        int i = P + 91;
        O = i % 128;
        if (i % 2 != 0) {
            return dgVar;
        }
        throw null;
    }

    public static /* synthetic */ void c(WeakReference weakReference) {
        cn cnVar = (cn) weakReference.get();
        if (cnVar != null) {
            P = (O + 71) % 128;
            cnVar.N();
            P = (O + 125) % 128;
        }
    }

    private void B() {
        synchronized (this.D) {
            this.C = null;
            TimerTask timerTask = this.B;
            if (timerTask != null) {
                timerTask.cancel();
                this.B = null;
            }
        }
    }

    private static void G() {
        int i = P + 81;
        O = i % 128;
        if (i % 2 != 0) {
            k.d();
            return;
        }
        k.d();
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void a(android.content.Context r4) {
        /*
            r3 = this;
            int r0 = com.facetec.sdk.cn.P
            r1 = 1
            int r0 = r0 + r1
            int r2 = r0 % 128
            com.facetec.sdk.cn.O = r2
            int r0 = r0 % 2
            if (r0 != 0) goto L17
            boolean r4 = com.facetec.sdk.cd.d(r4)
            r0 = 55
            int r0 = r0 / 0
            if (r4 == 0) goto L28
            goto L1d
        L17:
            boolean r4 = com.facetec.sdk.cd.d(r4)
            if (r4 == 0) goto L28
        L1d:
            int r4 = com.facetec.sdk.cn.P
            int r4 = r4 + 67
            int r4 = r4 % 128
            com.facetec.sdk.cn.O = r4
            com.facetec.sdk.cq.C()
        L28:
            boolean r4 = r3.A
            r4 = r4 ^ r1
            if (r4 == r1) goto L30
            com.facetec.sdk.cq.B()
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.a(android.content.Context):void");
    }

    final void i() {
        boolean z;
        synchronized (this) {
            dk.e(A());
            synchronized (this.w) {
                if (this.f158x == b.PRE_SESSION || this.f158x == b.PROCESSING || this.f158x == b.WAITING_TO_FINISH) {
                    this.f158x = b.FINISHED;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                cq.j(true);
            }
        }
    }

    final void f() {
        boolean z;
        synchronized (this) {
            dk.e(A());
            synchronized (this.w) {
                if (this.f158x == b.ID_SCAN || this.f158x == b.PRE_SESSION || this.f158x == b.PROCESSING || this.f158x == b.WAITING_TO_FINISH) {
                    this.f158x = b.FINISHED;
                    z = true;
                } else {
                    z = false;
                }
            }
            if (z) {
                cq.g(false);
            }
        }
    }

    final void n() {
        synchronized (this) {
            synchronized (this.w) {
                if (this.f158x == b.PROCESSING || this.f158x == b.WAITING_TO_FINISH) {
                    this.f158x = b.FINISHED;
                }
            }
            dk.e(A());
            B();
            c();
            G();
            this.i.clear();
            this.j.clear();
        }
    }

    final void e(boolean z) {
        boolean z2;
        synchronized (this) {
            synchronized (this.w) {
                if (this.f158x == b.PROCESSING || this.f158x == b.WAITING_TO_FINISH) {
                    this.f158x = b.FINISHED;
                    z2 = true;
                } else {
                    z2 = false;
                }
            }
            dk.e(A());
            B();
            c();
            G();
            if (z2) {
                cq.d(z);
            }
        }
    }

    private static /* synthetic */ Object c(Object[] objArr) throws Throwable {
        cn cnVar = (cn) objArr[0];
        synchronized (cnVar.w) {
            if (cnVar.f158x == b.PRE_SESSION || cnVar.f158x == b.PROCESSING || cnVar.f158x == b.ID_SCAN) {
                cnVar.f158x = b.WAITING_TO_FINISH;
            }
        }
        cnVar.B();
        ArrayList<WeakReference<e>> arrayList = cnVar.i;
        try {
            byte[] bArr = T;
            Object[] objArr2 = new Object[1];
            ag(bArr[145], (short) (bArr[1178] + 1), bArr[121], objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            short s = bArr[4];
            short s2 = (short) (s | 35);
            Object[] objArr3 = new Object[1];
            ag(s, s2, (byte) (s2 | 16), objArr3);
            cls.getMethod((String) objArr3[0], null).invoke(arrayList, null);
            ArrayList<WeakReference<d>> arrayList2 = cnVar.j;
            Object[] objArr4 = new Object[1];
            ag(bArr[145], (short) (bArr[1178] + 1), bArr[121], objArr4);
            Class<?> cls2 = Class.forName((String) objArr4[0]);
            short s3 = bArr[4];
            short s4 = (short) (s3 | 35);
            Object[] objArr5 = new Object[1];
            ag(s3, s4, (byte) (s4 | 16), objArr5);
            cls2.getMethod((String) objArr5[0], null).invoke(arrayList2, null);
            ArrayList<WeakReference<c>> arrayList3 = cnVar.g;
            Object[] objArr6 = new Object[1];
            ag(bArr[145], (short) (bArr[1178] + 1), bArr[121], objArr6);
            Class<?> cls3 = Class.forName((String) objArr6[0]);
            short s5 = bArr[4];
            short s6 = (short) (s5 | 35);
            Object[] objArr7 = new Object[1];
            ag(s5, s6, (byte) (s6 | 16), objArr7);
            cls3.getMethod((String) objArr7[0], null).invoke(arrayList3, null);
            ExecutorService executorService = cnVar.h;
            short s7 = bArr[192];
            Object[] objArr8 = new Object[1];
            ag(s7, s7, bArr[121], objArr8);
            Class<?> cls4 = Class.forName((String) objArr8[0]);
            Object[] objArr9 = new Object[1];
            ag(bArr[17], bArr[33], bArr[169], objArr9);
            cls4.getMethod((String) objArr9[0], null).invoke(executorService, null);
            ExecutorService executorService2 = cnVar.f157o;
            short s8 = bArr[192];
            Object[] objArr10 = new Object[1];
            ag(s8, s8, bArr[121], objArr10);
            Class<?> cls5 = Class.forName((String) objArr10[0]);
            Object[] objArr11 = new Object[1];
            ag(bArr[17], bArr[33], bArr[169], objArr11);
            cls5.getMethod((String) objArr11[0], null).invoke(executorService2, null);
            return null;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    static boolean k() {
        int i = P + 93;
        O = i % 128;
        if (i % 2 != 0) {
            return cq.U();
        }
        cq.U();
        throw null;
    }

    final cs o() {
        int i = O + 31;
        P = i % 128;
        if (i % 2 == 0) {
            int iB = gj.AnonymousClass32.b();
            int iB2 = gj.AnonymousClass32.b();
            cs csVar = (cs) cq.c(2081813785, -2081813784, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
            this.q = csVar;
            return csVar;
        }
        int iB3 = gj.AnonymousClass32.b();
        int iB4 = gj.AnonymousClass32.b();
        this.q = (cs) cq.c(2081813785, -2081813784, gj.AnonymousClass32.b(), iB3, gj.AnonymousClass32.b(), new Object[0], iB4);
        throw null;
    }

    final ct m() throws Throwable {
        ct ctVarK;
        int i = P + 21;
        O = i % 128;
        if (i % 2 == 0) {
            ctVarK = cq.k();
            this.r = ctVarK;
            int i2 = 32 / 0;
        } else {
            ctVarK = cq.k();
            this.r = ctVarK;
        }
        int i3 = O + 71;
        P = i3 % 128;
        if (i3 % 2 == 0) {
            return ctVarK;
        }
        throw null;
    }

    final cl s() {
        int i = O + 45;
        P = i % 128;
        if (i % 2 != 0) {
            int iB = gj.AnonymousClass32.b();
            int iB2 = gj.AnonymousClass32.b();
            cl clVar = (cl) cq.c(984600981, -984600979, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
            this.m = clVar;
            int i2 = 40 / 0;
            return clVar;
        }
        int iB3 = gj.AnonymousClass32.b();
        int iB4 = gj.AnonymousClass32.b();
        cl clVar2 = (cl) cq.c(984600981, -984600979, gj.AnonymousClass32.b(), iB3, gj.AnonymousClass32.b(), new Object[0], iB4);
        this.m = clVar2;
        return clVar2;
    }

    private void I() {
        P = (O + 15) % 128;
        b(new Object[]{this}, -773064662, 773064665, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
        e(true);
        try {
            this.h.awaitTermination(2L, TimeUnit.SECONDS);
            this.f157o.awaitTermination(2L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
        }
        B();
        O = (P + 65) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:86:0x008f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final void b$6962e6(java.lang.Object r10, int r11) throws java.lang.Throwable {
        /*
            r9 = this;
            r9.y = r10
            java.util.Timer r0 = r9.D
            monitor-enter(r0)
            java.util.Date r1 = r9.C     // Catch: java.lang.Throwable -> Lbb
            if (r1 != 0) goto L10
            java.util.Date r1 = new java.util.Date     // Catch: java.lang.Throwable -> Lbb
            r1.<init>()     // Catch: java.lang.Throwable -> Lbb
            r9.C = r1     // Catch: java.lang.Throwable -> Lbb
        L10:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> Lbb
            java.util.concurrent.ExecutorService r0 = r9.f157o
            boolean r0 = r0.isShutdown()
            if (r0 != 0) goto L99
            com.facetec.sdk.cn$b r0 = r9.f158x
            com.facetec.sdk.cn$b r1 = com.facetec.sdk.cn.b.ID_SCAN
            if (r0 == r1) goto L99
            com.facetec.sdk.z r0 = r9.d
            boolean r0 = r0.b()
            if (r0 == 0) goto L99
            r0 = -1679792678(0xffffffff9be065da, float:-3.7123511E-22)
            java.lang.Object r0 = com.facetec.sdk.al.d(r0)
            r1 = 25
            if (r0 != 0) goto L55
            java.lang.String r0 = ""
            int r0 = android.text.TextUtils.getTrimmedLength(r0)
            int r0 = r0 + 5486
            char r2 = (char) r0
            int r0 = android.view.ViewConfiguration.getFadingEdgeLength()
            int r3 = r0 >> 16
            float r0 = android.view.ViewConfiguration.getScrollFriction()
            r4 = 0
            int r0 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            int r4 = 25 - r0
            r5 = 1007623970(0x3c0f1f22, float:0.00873545)
            r6 = 0
            java.lang.String r7 = "a"
            r8 = 0
            java.lang.Object r0 = com.facetec.sdk.al.c(r2, r3, r4, r5, r6, r7, r8)
        L55:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            int r0 = r0.getInt(r10)
            if (r0 > r1) goto L8f
            r0 = -1676098594(0xffffffff9c18c3de, float:-5.0545734E-22)
            java.lang.Object r0 = com.facetec.sdk.al.d(r0)
            if (r0 != 0) goto L87
            int r0 = android.view.KeyEvent.getMaxKeyCode()
            int r0 = r0 >> 16
            int r0 = r0 + 5486
            char r2 = (char) r0
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            int r3 = r0 >> 16
            r0 = 0
            int r0 = android.view.Gravity.getAbsoluteGravity(r0, r0)
            int r4 = r0 + 24
            r5 = 1006090534(0x3bf7b926, float:0.007559913)
            r6 = 0
            java.lang.String r7 = "e"
            r8 = 0
            java.lang.Object r0 = com.facetec.sdk.al.c(r2, r3, r4, r5, r6, r7, r8)
        L87:
            java.lang.reflect.Field r0 = (java.lang.reflect.Field) r0
            int r0 = r0.getInt(r10)
            if (r0 <= r1) goto L99
        L8f:
            java.util.concurrent.ExecutorService r0 = r9.f157o     // Catch: java.util.concurrent.RejectedExecutionException -> L99
            com.facetec.sdk.cn$4 r1 = new com.facetec.sdk.cn$4     // Catch: java.util.concurrent.RejectedExecutionException -> L99
            r1.<init>()     // Catch: java.util.concurrent.RejectedExecutionException -> L99
            r0.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> L99
        L99:
            boolean r0 = r9.w()
            if (r0 != 0) goto La0
            return
        La0:
            java.util.concurrent.Semaphore r0 = r9.z
            boolean r0 = r0.tryAcquire()
            if (r0 != 0) goto La9
            return
        La9:
            r0 = 1
            r9.H = r0
            java.util.concurrent.ExecutorService r0 = r9.h     // Catch: java.util.concurrent.RejectedExecutionException -> Lb7
            com.facetec.sdk.cn$2 r1 = new com.facetec.sdk.cn$2     // Catch: java.util.concurrent.RejectedExecutionException -> Lb7
            r1.<init>()     // Catch: java.util.concurrent.RejectedExecutionException -> Lb7
            r0.execute(r1)     // Catch: java.util.concurrent.RejectedExecutionException -> Lb7
            return
        Lb7:
            r9.H()
            return
        Lbb:
            r10 = move-exception
            monitor-exit(r0)
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.b$6962e6(java.lang.Object, int):void");
    }

    private void H() {
        P = (O + 39) % 128;
        this.H = false;
        this.z.release();
        int i = P + 73;
        O = i % 128;
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        cn cnVar = (cn) objArr[0];
        Object obj = objArr[1];
        int iIntValue = ((Number) objArr[2]).intValue();
        synchronized (cnVar.w) {
            if (cnVar.f158x != b.ID_SCAN) {
                return null;
            }
            int i = cnVar.v + 1;
            cnVar.v = i;
            if (i < 4) {
                return null;
            }
            cq.k(obj, iIntValue, false);
            cnVar.n = cq.q();
            cnVar.p = cq.v();
            cnVar.L();
            return null;
        }
    }

    private void F() {
        if (!t.d) {
            O = (P + 59) % 128;
            return;
        }
        final m mVar = ((bl) this.k.get()).f140o;
        if (t.a == 1) {
            cq.H("waypoint", 1);
            dk.e(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda15
                @Override // java.lang.Runnable
                public final void run() {
                    cn.a(mVar);
                }
            });
        } else if (t.a > 10) {
            P = (O + 5) % 128;
            cq.H("waypoint", 2);
            dk.e(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda16
                @Override // java.lang.Runnable
                public final void run() {
                    cn.d(mVar);
                }
            });
            t.d = false;
        }
        t.a++;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        m mVar = (m) objArr[0];
        O = (P + 51) % 128;
        if (mVar != null) {
            mVar.d(b, t.b.WAYPOINT_UPLOAD);
        }
        int i = O + 99;
        P = i % 128;
        Object obj = null;
        if (i % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private void e$6962e6(Object obj, int i) throws Throwable {
        synchronized (this.w) {
            if (this.f158x != b.PRE_SESSION) {
                return;
            }
            int i2 = this.v + 1;
            this.v = i2;
            if (i2 < 4) {
                return;
            }
            F();
            try {
                Object[] objArr = new Object[1];
                ah(false, 16 - TextUtils.getCapsMode("", 0, 0), "\u0011\u0012\u0003\u000b\b\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017", (ViewConfiguration.getFadingEdgeLength() >> 16) + 225, TextUtils.getTrimmedLength("") + 4, objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                ah(true, View.MeasureSpec.getSize(0) + 17, "\u0000￫\u000b\u0005￼\t\t\f\ufffa\n\u0000\u0003\u0003\u0000￤￼\u0004", 232 - (Process.myTid() >> 22), 10 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr2);
                cq.i(obj, ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue(), i, true);
                int iB = gj.AnonymousClass32.b();
                int iB2 = gj.AnonymousClass32.b();
                this.q = (cs) cq.c(2081813785, -2081813784, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
                this.t = cq.i();
                this.r = cq.k();
                this.s = cq.m();
                J();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    private void a$6962e6(Object obj, int i) throws Throwable {
        synchronized (this.w) {
            if (this.f158x == b.FINISHED || this.f158x == b.WAITING_TO_FINISH) {
                return;
            }
            int i2 = this.v + 1;
            this.v = i2;
            if (i2 < 4) {
                return;
            }
            try {
                Object[] objArr = new Object[1];
                ah(false, Gravity.getAbsoluteGravity(0, 0) + 16, "\u0011\u0012\u0003\u000b\b\uffff\u0014\uffffￌ\n\uffff\f\u0005ￌ\ufff1\u0017", 225 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), 3 - TextUtils.indexOf((CharSequence) "", '0'), objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                ah(true, (ViewConfiguration.getKeyRepeatTimeout() >> 16) + 17, "\u0000￫\u000b\u0005￼\t\t\f\ufffa\n\u0000\u0003\u0003\u0000￤￼\u0004", 233 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), 9 - Drawable.resolveOpacity(0, 0), objArr2);
                cq.i(obj, ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue(), i, false);
                this.l = cq.j();
                int iB = gj.AnonymousClass32.b();
                int iB2 = gj.AnonymousClass32.b();
                this.m = (cl) cq.c(984600981, -984600979, gj.AnonymousClass32.b(), iB, gj.AnonymousClass32.b(), new Object[0], iB2);
                if (this.l == cm.ZOOM_CLOSE) {
                    this.a = true;
                }
                cm cmVar = this.l;
                if (cmVar == cm.PROCESSING_COMPLETE_RETRY || cmVar == cm.PROCESSING_COMPLETE_SUCCESS) {
                    this.f158x = b.WAITING_TO_FINISH;
                }
                if (this.l == cm.PROCESSING_COMPLETE_TIMED_OUT || this.l == cm.PROCESSING_COMPLETE_RETRY || this.l == cm.PROCESSING_COMPLETE_SUCCESS) {
                    this.f158x = b.WAITING_TO_FINISH;
                    c();
                    k.d();
                }
                K();
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    public void E() throws Throwable {
        JSONObject jSONObject;
        JSONObject jSONObjectB = this.d.a().b();
        Object[] objArr = new Object[1];
        ai((-1619365898) - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)), "\uf612穯蚟毵", (char) (TextUtils.indexOf("", "", 0) + 62854), "裬㽵俘", "\u0000\u0000\u0000\u0000", objArr);
        String strOptString = jSONObjectB.optString(((String) objArr[0]).intern());
        Object[] objArr2 = new Object[1];
        aj(1 - TextUtils.getOffsetBefore("", 0), TextUtils.indexOf((CharSequence) "", '0') + 133, 3 - TextUtils.indexOf("", "", 0, 0), "\ufff8\n\u0000", false, objArr2);
        String strOptString2 = jSONObjectB.optString(((String) objArr2[0]).intern());
        Object[] objArr3 = new Object[1];
        aj(1 - ExpandableListView.getPackedPositionGroup(0L), (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 128, (Process.myTid() >> 22) + 2, "�\u0004", false, objArr3);
        String strOptString3 = jSONObjectB.optString(((String) objArr3[0]).intern());
        Object[] objArr4 = new Object[1];
        ai((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 959912494, "⽳㜚䬹盻", (char) ((ViewConfiguration.getFadingEdgeLength() >> 16) + 64331), "✒ꗹ桰ﹳ맛", "\u0000\u0000\u0000\u0000", objArr4);
        String strOptString4 = jSONObjectB.optString(((String) objArr4[0]).intern());
        Object[] objArr5 = new Object[1];
        aj((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 1, 127 - (ViewConfiguration.getEdgeSlop() >> 16), MotionEvent.axisFromString("") + 6, "�\uffff\u0000\u0002\u0005", false, objArr5);
        String strOptString5 = jSONObjectB.optString(((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        aj(TextUtils.getOffsetBefore("", 0) + 3, (Process.myPid() >> 22) + 122, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 5, "\n\u0002ￒ\r\u0017", false, objArr6);
        String strOptString6 = jSONObjectB.optString(((String) objArr6[0]).intern());
        Object[] objArr7 = new Object[1];
        ai(Color.rgb(0, 0, 0) - 959201293, "\uf380펿ￅ씾", (char) (Process.getGidForName("") + 16128), "떘웞䟯䚹婺", "\u0000\u0000\u0000\u0000", objArr7);
        String strOptString7 = jSONObjectB.optString(((String) objArr7[0]).intern());
        Object[] objArr8 = new Object[1];
        ai(AndroidCharacter.getMirror('0') + 33620, "蓶\ud883℩趭", (char) (44321 - KeyEvent.keyCodeFromString("")), "\ua3303ᵏδ센", "\u0000\u0000\u0000\u0000", objArr8);
        String strOptString8 = jSONObjectB.optString(((String) objArr8[0]).intern());
        Object[] objArr9 = new Object[1];
        aj((Process.myTid() >> 22) + 5, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + TsExtractor.TS_STREAM_TYPE_AC3, 5 - View.getDefaultSize(0, 0), "\u0005�\uffff�\u0002", true, objArr9);
        String strOptString9 = jSONObjectB.optString(((String) objArr9[0]).intern());
        Object[] objArr10 = new Object[1];
        aj(-TextUtils.lastIndexOf("", '0'), 128 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24), AndroidCharacter.getMirror('0') - '+', "\u0007\ufffe\uffff\u0001\uffff", false, objArr10);
        String strOptString10 = jSONObjectB.optString(((String) objArr10[0]).intern());
        Object[] objArr11 = new Object[1];
        ai((-824359588) - (ViewConfiguration.getTouchSlop() >> 8), "尰\udd45ᯎ㔂", (char) (TextUtils.getTrimmedLength("") + 539), "맜\ue74b\uf885↓뮳", "\u0000\u0000\u0000\u0000", objArr11);
        String strOptString11 = jSONObjectB.optString(((String) objArr11[0]).intern());
        Object[] objArr12 = new Object[1];
        aj(TextUtils.getTrimmedLength("") + 2, ImageFormat.getBitsPerPixel(0) + 124, (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 6, "\fￒ\f\u0016\u0004", false, objArr12);
        String strOptString12 = jSONObjectB.optString(((String) objArr12[0]).intern());
        Object[] objArr13 = new Object[1];
        aj((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 3, 124 - Color.green(0), 5 - View.getDefaultSize(0, 0), "\u000b\u0003\u0015\u000bￒ", true, objArr13);
        String strOptString13 = jSONObjectB.optString(((String) objArr13[0]).intern());
        Object[] objArr14 = new Object[1];
        ai((-1619365898) - Drawable.resolveOpacity(0, 0), "\uf612穯蚟毵", (char) (62854 - Drawable.resolveOpacity(0, 0)), "裬㽵俘", "\u0000\u0000\u0000\u0000", objArr14);
        cq.d(((String) objArr14[0]).intern(), strOptString);
        Object[] objArr15 = new Object[1];
        aj(1 - (ViewConfiguration.getTouchSlop() >> 8), 127 - ExpandableListView.getPackedPositionGroup(0L), (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) + 1, "�\u0004", false, objArr15);
        cq.d(((String) objArr15[0]).intern(), strOptString3);
        Object[] objArr16 = new Object[1];
        aj(-TextUtils.indexOf((CharSequence) "", '0'), 132 - ExpandableListView.getPackedPositionType(0L), 3 - KeyEvent.getDeadChar(0, 0), "\ufff8\n\u0000", false, objArr16);
        cq.d(((String) objArr16[0]).intern(), strOptString2);
        Object[] objArr17 = new Object[1];
        ai(TextUtils.getOffsetAfter("", 0) + 959912495, "⽳㜚䬹盻", (char) (64330 - ExpandableListView.getPackedPositionChild(0L)), "✒ꗹ桰ﹳ맛", "\u0000\u0000\u0000\u0000", objArr17);
        cq.d(((String) objArr17[0]).intern(), strOptString4);
        Object[] objArr18 = new Object[1];
        aj(Color.alpha(0) + 1, KeyEvent.normalizeMetaState(0) + 127, TextUtils.lastIndexOf("", '0', 0) + 6, "�\uffff\u0000\u0002\u0005", false, objArr18);
        cq.d(((String) objArr18[0]).intern(), strOptString5);
        Object[] objArr19 = new Object[1];
        aj(3 - TextUtils.getOffsetAfter("", 0), 122 - TextUtils.getOffsetBefore("", 0), 5 - ExpandableListView.getPackedPositionType(0L), "\n\u0002ￒ\r\u0017", false, objArr19);
        cq.d(((String) objArr19[0]).intern(), strOptString6);
        Object[] objArr20 = new Object[1];
        ai((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 975978510, "\uf380펿ￅ씾", (char) (View.MeasureSpec.makeMeasureSpec(0, 0) + 16127), "떘웞䟯䚹婺", "\u0000\u0000\u0000\u0000", objArr20);
        cq.d(((String) objArr20[0]).intern(), strOptString7);
        Object[] objArr21 = new Object[1];
        ai(TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 702055301, "蓶\ud883℩趭", (char) ((KeyEvent.getMaxKeyCode() >> 16) + 44321), "\ua3303ᵏδ센", "\u0000\u0000\u0000\u0000", objArr21);
        cq.d(((String) objArr21[0]).intern(), strOptString8);
        Object[] objArr22 = new Object[1];
        aj(5 - KeyEvent.keyCodeFromString(""), 130 - KeyEvent.getDeadChar(0, 0), ExpandableListView.getPackedPositionGroup(0L) + 5, "\u0005�\uffff�\u0002", true, objArr22);
        cq.H(((String) objArr22[0]).intern(), Integer.parseInt(strOptString9));
        Object[] objArr23 = new Object[1];
        aj(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), ExpandableListView.getPackedPositionGroup(0L) + 128, 6 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "\u0007\ufffe\uffff\u0001\uffff", false, objArr23);
        cq.H(((String) objArr23[0]).intern(), Integer.parseInt(strOptString10));
        Object[] objArr24 = new Object[1];
        ai((-824359588) - Color.argb(0, 0, 0, 0), "尰\udd45ᯎ㔂", (char) (539 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), "맜\ue74b\uf885↓뮳", "\u0000\u0000\u0000\u0000", objArr24);
        cq.H(((String) objArr24[0]).intern(), Integer.parseInt(strOptString11));
        Object[] objArr25 = new Object[1];
        aj(2 - KeyEvent.getDeadChar(0, 0), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 123, 5 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\fￒ\f\u0016\u0004", false, objArr25);
        cq.H(((String) objArr25[0]).intern(), Integer.parseInt(strOptString12));
        Object[] objArr26 = new Object[1];
        aj(4 - TextUtils.getOffsetBefore("", 0), 124 - TextUtils.indexOf("", "", 0), TextUtils.getOffsetAfter("", 0) + 5, "\u000b\u0003\u0015\u000bￒ", true, objArr26);
        cq.H(((String) objArr26[0]).intern(), Integer.parseInt(strOptString13));
        try {
            Object[] objArr27 = new Object[1];
            ai(ExpandableListView.getPackedPositionType(0L) - 1619365898, "\uf612穯蚟毵", (char) (62854 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1))), "裬㽵俘", "\u0000\u0000\u0000\u0000", objArr27);
            String strIntern = ((String) objArr27[0]).intern();
            jSONObject = jSONObjectB;
            try {
                jSONObject.put(strIntern, new ArrayList().toString());
                Object[] objArr28 = new Object[1];
                aj(3 - ((Process.getThreadPriority(0) + 20) >> 6), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 121, 5 - KeyEvent.keyCodeFromString(""), "\n\u0002ￒ\r\u0017", false, objArr28);
                jSONObject.put(((String) objArr28[0]).intern(), new ArrayList().toString());
                Object[] objArr29 = new Object[1];
                ai((-975978509) - TextUtils.getTrimmedLength(""), "\uf380펿ￅ씾", (char) (TextUtils.indexOf("", "", 0, 0) + 16127), "떘웞䟯䚹婺", "\u0000\u0000\u0000\u0000", objArr29);
                jSONObject.put(((String) objArr29[0]).intern(), new ArrayList().toString());
                Object[] objArr30 = new Object[1];
                ai(702055299 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), "蓶\ud883℩趭", (char) (44321 - ((Process.getThreadPriority(0) + 20) >> 6)), "\ua3303ᵏδ센", "\u0000\u0000\u0000\u0000", objArr30);
                jSONObject.put(((String) objArr30[0]).intern(), new ArrayList().toString());
                P = (O + 7) % 128;
            } catch (JSONException unused) {
            }
        } catch (JSONException unused2) {
            jSONObject = jSONObjectB;
        }
        Object[] objArr31 = new Object[1];
        aj((ViewConfiguration.getScrollBarSize() >> 8) + 3, 132 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), ExpandableListView.getPackedPositionType(0L) + 3, "￼\n￼", false, objArr31);
        cq.N(((String) objArr31[0]).intern(), jSONObject.toString());
    }

    private void N() {
        synchronized (this.w) {
            if (this.f158x == b.FINISHED || this.f158x == b.WAITING_TO_FINISH) {
                return;
            }
            synchronized (this.D) {
                if (this.C == null) {
                    return;
                }
                long time = new Date().getTime();
                long time2 = this.C.getTime();
                if (time - time2 > 615000) {
                    n.b(new Throwable("Phoenix hang was detected"));
                    e(false);
                    this.l = cm.PROCESSING_COMPLETE_TIMED_OUT;
                    K();
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0019, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0026, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0029, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x002a, code lost:
    
        r0.runOnUiThread(new com.facetec.sdk.cn$$ExternalSyntheticLambda10(r2));
        com.facetec.sdk.cn.P = (com.facetec.sdk.cn.O + 77) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void L() {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = com.facetec.sdk.cn.O     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 + 115
            int r1 = r0 % 128
            com.facetec.sdk.cn.P = r1     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 % 2
            if (r0 == 0) goto L1e
            java.lang.ref.WeakReference<android.app.Activity> r0 = r2.k     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3c
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L3c
            r1 = 25
            int r1 = r1 / 0
            if (r0 != 0) goto L2a
            goto L28
        L1c:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L3c
        L1e:
            java.lang.ref.WeakReference<android.app.Activity> r0 = r2.k     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3c
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L2a
        L28:
            monitor-exit(r2)
            return
        L2a:
            com.facetec.sdk.cn$$ExternalSyntheticLambda10 r1 = new com.facetec.sdk.cn$$ExternalSyntheticLambda10     // Catch: java.lang.Throwable -> L3c
            r1.<init>()     // Catch: java.lang.Throwable -> L3c
            r0.runOnUiThread(r1)     // Catch: java.lang.Throwable -> L3c
            int r0 = com.facetec.sdk.cn.O     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 + 77
            int r0 = r0 % 128
            com.facetec.sdk.cn.P = r0     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)
            return
        L3c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.L():void");
    }

    public /* synthetic */ void ac() {
        P = (O + 53) % 128;
        X();
        P = (O + 69) % 128;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0019, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0026, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0029, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x002a, code lost:
    
        r0.runOnUiThread(new com.facetec.sdk.cn$$ExternalSyntheticLambda14(r2));
        com.facetec.sdk.cn.P = (com.facetec.sdk.cn.O + 41) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x003b, code lost:
    
        return;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void J() {
        /*
            r2 = this;
            monitor-enter(r2)
            int r0 = com.facetec.sdk.cn.P     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 + 119
            int r1 = r0 % 128
            com.facetec.sdk.cn.O = r1     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 % 2
            if (r0 != 0) goto L1e
            java.lang.ref.WeakReference<android.app.Activity> r0 = r2.k     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3c
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L3c
            r1 = 92
            int r1 = r1 / 0
            if (r0 != 0) goto L2a
            goto L28
        L1c:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> L3c
        L1e:
            java.lang.ref.WeakReference<android.app.Activity> r0 = r2.k     // Catch: java.lang.Throwable -> L3c
            java.lang.Object r0 = r0.get()     // Catch: java.lang.Throwable -> L3c
            android.app.Activity r0 = (android.app.Activity) r0     // Catch: java.lang.Throwable -> L3c
            if (r0 != 0) goto L2a
        L28:
            monitor-exit(r2)
            return
        L2a:
            com.facetec.sdk.cn$$ExternalSyntheticLambda14 r1 = new com.facetec.sdk.cn$$ExternalSyntheticLambda14     // Catch: java.lang.Throwable -> L3c
            r1.<init>()     // Catch: java.lang.Throwable -> L3c
            r0.runOnUiThread(r1)     // Catch: java.lang.Throwable -> L3c
            int r0 = com.facetec.sdk.cn.O     // Catch: java.lang.Throwable -> L3c
            int r0 = r0 + 41
            int r0 = r0 % 128
            com.facetec.sdk.cn.P = r0     // Catch: java.lang.Throwable -> L3c
            monitor-exit(r2)
            return
        L3c:
            r0 = move-exception
            monitor-exit(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.J():void");
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        cn cnVar = (cn) objArr[0];
        int i = P + 83;
        O = i % 128;
        cnVar.O();
        Object obj = null;
        if (i % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    public /* synthetic */ void Z() {
        O = (P + 53) % 128;
        S();
        P = (O + 29) % 128;
    }

    private void K() {
        synchronized (this) {
            O = (P + 71) % 128;
            Activity activity = this.k.get();
            if (activity == null) {
                return;
            }
            if (this.l == cm.PROCESSING_COMPLETE_STILL_COMPUTING) {
                activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda5
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.aa();
                    }
                });
                return;
            }
            if (this.l == cm.PROCESSING_COMPLETE_TIMED_OUT) {
                activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda6
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.Z();
                    }
                });
                return;
            }
            if (this.l == cm.PROCESSING_COMPLETE_RETRY) {
                int i = P + 63;
                O = i % 128;
                if (i % 2 == 0) {
                    activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.Y();
                        }
                    });
                    int i2 = 14 / 0;
                } else {
                    activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda7
                        @Override // java.lang.Runnable
                        public final void run() {
                            this.f$0.Y();
                        }
                    });
                }
                return;
            }
            if (this.l == cm.PROCESSING_COMPLETE_SUCCESS) {
                activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda8
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.ab();
                    }
                });
                return;
            }
            activity.runOnUiThread(new Runnable() { // from class: com.facetec.sdk.cn$$ExternalSyntheticLambda9
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.V();
                }
            });
            int i3 = P + 45;
            O = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public /* synthetic */ void Y() {
        int i = O + 1;
        P = i % 128;
        Q();
        if (i % 2 != 0) {
            throw null;
        }
        int i2 = P + 123;
        O = i2 % 128;
        if (i2 % 2 == 0) {
            throw null;
        }
    }

    public /* synthetic */ void ab() {
        O = (P + 7) % 128;
        T();
        O = (P + 5) % 128;
    }

    public /* synthetic */ void V() {
        int i = P + 81;
        O = i % 128;
        U();
        if (i % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private List<d> M() {
        List<d> listD;
        synchronized (this) {
            O = (P + 3) % 128;
            listD = d(this.j);
            P = (O + 83) % 128;
        }
        return listD;
    }

    private List<e> P() {
        List<e> listD;
        synchronized (this) {
            O = (P + 125) % 128;
            listD = d(this.i);
            int i = O + 89;
            P = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
        return listD;
    }

    private List<c> R() {
        synchronized (this) {
            O = (P + 45) % 128;
            List<c> listD = d(this.g);
            int i = P + 67;
            O = i % 128;
            if (i % 2 != 0) {
                return listD;
            }
            int i2 = 34 / 0;
            return listD;
        }
    }

    private <T> List<T> d(ArrayList<WeakReference<T>> arrayList) {
        ArrayList arrayList2;
        synchronized (this) {
            arrayList2 = new ArrayList(arrayList.size());
            Iterator<WeakReference<T>> it = arrayList.iterator();
            while (!(!it.hasNext())) {
                int i = P + 83;
                O = i % 128;
                Object obj = null;
                if (i % 2 == 0) {
                    it.next().get();
                    obj.hashCode();
                    throw null;
                }
                T t = it.next().get();
                if (t != null) {
                    int i2 = P + 123;
                    O = i2 % 128;
                    if (i2 % 2 == 0) {
                        arrayList2.add(t);
                        obj.hashCode();
                        throw null;
                    }
                    arrayList2.add(t);
                }
                P = (O + 97) % 128;
            }
        }
        return arrayList2;
    }

    private void S() {
        synchronized (this) {
            Iterator<d> it = M().iterator();
            P = (O + 101) % 128;
            while (it.hasNext()) {
                it.next().b();
            }
            P = (O + 21) % 128;
        }
    }

    private void O() {
        synchronized (this) {
            P = (O + 89) % 128;
            Iterator<d> it = M().iterator();
            while (it.hasNext()) {
                O = (P + 41) % 128;
                it.next().e();
            }
        }
    }

    private void Q() {
        synchronized (this) {
            int i = O + 119;
            P = i % 128;
            if (i % 2 != 0) {
                M().iterator();
                throw null;
            }
            Iterator<d> it = M().iterator();
            O = (P + 101) % 128;
            while (it.hasNext()) {
                it.next().d();
            }
        }
    }

    private void T() {
        Iterator<d> it;
        synchronized (this) {
            int i = O + 23;
            P = i % 128;
            if (i % 2 != 0) {
                it = M().iterator();
                int i2 = 81 / 0;
            } else {
                it = M().iterator();
            }
            while (!(!it.hasNext())) {
                int i3 = P + 63;
                O = i3 % 128;
                if (i3 % 2 == 0) {
                    it.next().a();
                    throw null;
                }
                it.next().a();
                P = (O + 39) % 128;
            }
        }
    }

    private void U() {
        synchronized (this) {
            Iterator<d> it = M().iterator();
            P = (O + 35) % 128;
            while (it.hasNext()) {
                int i = O + 17;
                P = i % 128;
                if (i % 2 == 0) {
                    it.next().d(this.l, this.m);
                } else {
                    it.next().d(this.l, this.m);
                    throw null;
                }
            }
        }
    }

    private void X() {
        synchronized (this) {
            O = (P + 39) % 128;
            Iterator<e> it = P().iterator();
            while (it.hasNext()) {
                int i = P + 43;
                O = i % 128;
                if (i % 2 != 0) {
                    it.next().onPreSessionProgress(this.q, this.t, this.r, this.s);
                } else {
                    it.next().onPreSessionProgress(this.q, this.t, this.r, this.s);
                    throw null;
                }
            }
        }
    }

    private void W() {
        synchronized (this) {
            O = (P + 47) % 128;
            Iterator<c> it = R().iterator();
            O = (P + 99) % 128;
            while (it.hasNext()) {
                it.next().onIDScanProgress(this.n, this.p);
            }
            int i = O + 69;
            P = i % 128;
            if (i % 2 != 0) {
                throw null;
            }
        }
    }

    public static /* synthetic */ void d(Context context) throws Throwable {
        Iterator<UsbDevice> it;
        String strTrim;
        bc.a("UMT");
        UsbManager usbManager = (UsbManager) context.getApplicationContext().getSystemService("usb");
        bc.c("UMT");
        bc.a("UDT");
        HashMap<String, UsbDevice> deviceList = usbManager.getDeviceList();
        bc.c("UDT");
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        StringBuilder sb4 = new StringBuilder();
        Iterator<UsbDevice> it2 = deviceList.values().iterator();
        O = (P + 9) % 128;
        boolean z = false;
        while (!(!it2.hasNext())) {
            UsbDevice next = it2.next();
            if (next != null) {
                O = (P + 111) % 128;
                String deviceName = next.getDeviceName();
                int deviceClass = next.getDeviceClass();
                if (next.getManufacturerName() != null) {
                    strTrim = next.getManufacturerName().trim();
                    O = (P + 23) % 128;
                } else {
                    strTrim = "FT_NULL";
                }
                String strTrim2 = next.getProductName() != null ? next.getProductName().trim() : "FT_NULL";
                sb.append(deviceName);
                byte[] bArr = T;
                byte b2 = bArr[33];
                short s = b2;
                it = it2;
                Object[] objArr = new Object[1];
                ag(s, (short) (s | 1199), b2, objArr);
                sb.append((String) objArr[0]);
                sb2.append(String.valueOf(deviceClass));
                byte b3 = bArr[33];
                short s2 = b3;
                Object[] objArr2 = new Object[1];
                ag(s2, (short) (s2 | 1199), b3, objArr2);
                sb2.append((String) objArr2[0]);
                sb3.append(strTrim);
                byte b4 = bArr[33];
                short s3 = b4;
                Object[] objArr3 = new Object[1];
                ag(s3, (short) (s3 | 1199), b4, objArr3);
                sb3.append((String) objArr3[0]);
                sb4.append(strTrim2);
                byte b5 = bArr[33];
                short s4 = b5;
                Object[] objArr4 = new Object[1];
                ag(s4, (short) (s4 | 1199), b5, objArr4);
                sb4.append((String) objArr4[0]);
                O = (P + 85) % 128;
                z = true;
            } else {
                it = it2;
            }
            it2 = it;
        }
        cq.M(as.z, z);
        cq.F(as.G, sb.toString());
        cq.F(as.H, sb2.toString());
        cq.F(as.F, sb3.toString());
        cq.F(as.I, sb4.toString());
        cq.F(as.N, String.valueOf(bc.b("UMT")));
        cq.F(as.K, String.valueOf(bc.b("UDT")));
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        int i = P;
        int i2 = i + 95;
        O = i2 % 128;
        I = 9010024738234916139L;
        F = 113208162;
        L = (char) 23851;
        J = 780577506;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        int i3 = i + 35;
        O = i3 % 128;
        if (i3 % 2 != 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int i = O;
        P = (i + 105) % 128;
        M = 780577414;
        int i2 = i + 75;
        P = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0021  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0021 -> B:23:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void ag(int r7, int r8, byte r9, java.lang.Object[] r10) {
        /*
            int r9 = r9 + 44
            int r8 = 1316 - r8
            byte[] r0 = com.facetec.sdk.cn.T
            int r7 = r7 + 1
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r3 = r7
            r9 = r8
            r4 = r2
            goto L27
        L11:
            r3 = r2
        L12:
            int r4 = r3 + 1
            byte r5 = (byte) r9
            r1[r3] = r5
            if (r4 != r7) goto L21
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            r10[r2] = r7
            return
        L21:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r3
            r3 = r6
        L27:
            int r8 = r8 + r3
            int r9 = r9 + 1
            r3 = r4
            r6 = r9
            r9 = r8
            r8 = r6
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.ag(int, int, byte, java.lang.Object[]):void");
    }

    static void t() {
        byte[] bArr = new byte[1323];
        System.arraycopy("\u0013¡«J\u0004û\u0001\u0005ú\u0006ú\u0001\u0006ù\t÷\u0001\u0007ø\fô\ró\u0001\u0006ù\u0005ÿü\u0001\b÷\u0005\u0000û\u0005\u0001ú\u0005\u0002ù\u0001\tö\u0005\u0003ø\u0001\nõ\u0001\u000bô\u0005\u0005ö\u0005\u0006õ\u0005\u0007ô\u0001\fó\u0005\u0000û\u0006þü\u0001\u0004ÿü\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0001ú\u0001\u000bô\u0006ÿû\u0005\u0007ô\u0001\fó\u0005\u0001ú\u0001\u0004\u0002ù\u0001\u0004\u0003ø\u0001\u0004\u0004÷\u0001\u0004\u0004÷\u0015ëÍ>õ\rùÇ%!þ÷\u0005ùýüý\u000b÷\u0015ëÍ>õ\rùÇ\u001b%\u0006ñ\u0002þ\rë\u000b\tðê\u0017\u0005\u0006â\u000b\u000b\tð÷\u0015ëÍGÿõ\u0003Â5\fÿõ\u0012ý\u0000ó\t\u0006º&\u0014\nóü\u0003è#ôþ\u000bæ\u000f\rö\u000bþ\u0012ý\u0000ó\t\u0006÷\u0013üÕ%\u0006\u0004û\ró\u0001\u0005ú\u0001\u0006ù\u0001\u0007ø\u0001\b÷\u0001\tö\ró\u0001\nõ\u0001\u000bô\u0001\fó\u0001\u0004ÿü\ró\u0001\nõ\u0001\u0004\u0000û\u0001\u0004\u0001ú\u0001\u0004\u0002ù\u0001\u0004\u0003ø\ró\u0006\u0002ø\u0001\u0004\u0004÷\u0001\u0004\u0005ö\u0001\u0004\u0003ø\u0006\u0003÷\u0001\u0004\u0006õ\u0001\u0004\u0007ô\ró\u0001\u0004\bó\u0001\u0005þü\u0001\u0005ÿû\u0001\u0005\u0000ú\ró\u0001\nõ\u0001\u0004\u0000û\u0001\u0005\u0001ù\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0006\u0003÷\u0001\u0005\u0004ö\u0006\u0004ö\u0001\u0005\u0005õ\u0006\u0005õ\u0006\u0006ô\u0001\u0005\u0006ô\u0001\u0005\u0007ó\u0001\u0006ýü\ró\u0001\u0004\bó\u0001\u0006þû\u0001\u0006ÿú\u0001\u0006\u0000ù\u0006\u0003÷\u0001\u0006\u0001ø\u0006\u0004ö\u0001\u0006\u0001ø\u0006\u0007ó\u0001\u0006\u0002÷\u0001\u0006\u0003ö\u0001\u0006\u0004õ\u0007ýü\u0001\u0006\u0005ô\u0001\u0006\u0006ó\u0001\u0007üü\ró\u0007þû\u0001\u0007ýû\u0001\u0007þú\u0001\u0007ÿù\ró\u0001\u0004\u0004÷\u0001\u0007\u0000ø\u0001\u0007ÿù\u0001\u0007\u0001÷\u0006\u0003÷\u0001\u0007\u0002ö\u0006\u0004ö\u0001\u0007\u0002ö\u0001\u0004\u0005ö\u0001\u0007\u0003õ\ró\u0006\u0002ø\u0001\u0004\bó\u0006\u0003÷\u0007\u0000ù\u0001\u0007\u0004ô\u0007\u0001ø\u0001\u0007\u0005ó\ró\u0001\bûü\u0001\büû\u0001\býú\u0007\u0002÷\u0001\bþù\u0007\u0003ö\u0001\bÿø\u0001\b\u0000÷\u0005\u0002ù\u0001\b\u0001ö\ró\u0001\u0005ú\u0001\b\u0002õ\u0007\u0005ô\u0001\b\u0003ô\u0007\u0006ó\u0001\b\u0004ó\u0001\túü\u0001\tûû\u0001\tüú\büü\u0001\týù\býû\bþú\u0001\tþø\u0006\u0004ö\u0001\tÿ÷\ró\u0001\u0006ù\u0001\t\u0000ö\bÿù\u0001\t\u0001õ\u0001\t\u0002ô\büü\u0001\t\u0003ó\u0001\nùü\büü\u0001\týù\b\u0000ø\u0001\tþø\u0001\nùü\u0006\u0003÷\u0001\núû\u0005\u0000û\u0005\u0000û\u0006þü\u0005\u0002ù\u0001\nûú\u0005\u0000û\u0005\u0001ú\u0005\u0002ù\u0001\u0005\u0004ö\u0005\u0003ø\u0001\nüù\u0005\u0003ø\u0001\nüù\u0005\u0003ø\u0001\nüù\u0001\nýø\b\u0002ö\u0006\u0005õ\b\u0003õ\u0006þü\u0001\nþ÷\u0005\u0000û\u0006þü\u0001\nÿö\u0001\n\u0000õ\u0001\n\u0001ô\u0001\n\u0001ô\u0001\n\u0002ó\b\u0004ô\u0006\u0005õ\u0005\u0007ô\u0001\u000bøü\u0005\u0001ú\u0001\u000bùû\u0001\u000búú\u0001\u000bûù\u0001\u000büø\u0007ýü\b\u0005ó\u0001\u000bý÷\u0001\u0006\u0004õ\u0001\u0007\u0003õ\u0001\n\u0002ó\tûü\u0005\u0006õ\u0005\u0007ô\u0001\u000bøü\u0005\u0000û\u0006þü\u0001\u000bþö\u0001\u000bÿõ\u0001\u000b\u0000ô\u0001\u000büø\ró\u0001\u0004\u0004÷\bþú\u0001\u000b\u0001ó\u0005\u0002ù\u0001\f÷ü\u0001\u0007ÿù\u0001\u0007\u0001÷\u0001\n\u0002ó\tüû\u0007\u0000ù\u0006\u0005õ\b\u0003õ\u0006þü\u0001\u000bøü\u0005\u0000û\u0006þü\u0001\føû\u0001\fùú\u0001\fúù\u0001\u000büø\ró\u0001\nõ\u0001\u0004\u0000û\bþú\u0001\u000b\u0001ó\u0005\u0002ù\u0001\fûø\u0001\u0005\u0002ø\u0001\u0005\u0003÷\u0001\n\u0002ó\týú\tþù\u0006þü\u0001\u000bøü\u0005\u0001ú\u0001\fü÷\u0001\fýö\u0001\fþõ\u0001\u000büø\u0005\u0003ø\bþú\u0001\u000b\u0001ó\u0005\u0002ù\u0001\nüù\u0001\fÿô\tÿø\u0001\f\u0000ó\t\u0000÷\u0001\f\u0000ó\u0001\u0004ÿ\u0000ü\t\u0001ö\u0001\u0004ÿ\u0001û\t\u0002õ\u0001\u0004ÿ\u0001û\u0001\u0004ÿ\u0002ú\t\u0003ô\u0001\u0004ÿ\u0003ù\t\u0004ó\u0001\u0004ÿ\u0003ù\u0001\u0004ÿ\u0004ø\u0006\u0004ö\u0001\u0004ÿ\u0005÷\u0006\u0003÷\u0001\u0004ÿ\u0005÷\u0001\u0004ÿ\u0006ö\núü\u0001\u0004ÿ\u0007õ\nûû\u0001\u0004ÿ\u0007õ\u0001\u0004ÿ\bô\nüú\u0001\u0004ÿ\tó\nýù\u0001\u0004ÿ\tó\u0001\u0004\u0000ÿü\u0006\u0004ö\u0001\u0004\u0000\u0000û\u0006\u0003÷\u0001\u0004\u0000\u0000÷\u0015ëÍ>õ\rùÇ\u0017)\u0007ø\u0003ò\u0005\u0005ó\u000b\rö\u000eýúûÊA\u0004»\u00143ô\u0003øÀ2ï\r\u0001ö\u0006ÿñ\u0007\u0014ê\u0005\u0006÷\u0015ëÍGÿõ\u0003Â&\u0015\u0004ø\rð\u0005ýÿ\u0011÷ùÜ3Ò#\u000fíÿî\u000f\u0013ñ÷\u0015ëÍGÿõ\u0003Â&\u0015\u0004ø\râ\r\u0012ø÷\u0015ëÍGÿõ\u0003Â\u0013!\u0011\u0001þï\u0002\u0011Ï,ý\u0000ùþ\u0011õ\u0006ÿ\tùü\u0011÷\u0015ëÍGÿõ\u0003Â5\fÿõ\u0012ý\u0000ó\t\u0006º\u00173íþ\u0012ÿû\u0003á\u0012\r\u0004óú\u0002õ\rÿð\u000b\b÷".getBytes("ISO-8859-1"), 0, bArr, 0, 1323);
        T = bArr;
        V = 148;
    }

    static void p() {
        b(new Object[0], 1159640395, -1159640395, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    static void q() {
        b(new Object[0], 1076437108, -1076437104, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    public static /* synthetic */ void a(m mVar) {
        b(new Object[]{mVar}, 467238825, -467238824, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    public static /* synthetic */ void d(m mVar) {
        b(new Object[]{mVar}, -824692282, 824692287, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    public /* synthetic */ void af() {
        b(new Object[]{this}, 700962883, -700962877, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    public /* synthetic */ void aa() {
        b(new Object[]{this}, 262378450, -262378448, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    private void c$6962e6(Object obj, int i) {
        b(new Object[]{this, obj, Integer.valueOf(i)}, 774973806, -774973799, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    final void l() {
        b(new Object[]{this}, -773064662, 773064665, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    private dg D() {
        return (dg) b(new Object[]{this}, -948509798, 948509807, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:838:0x06d0  */
    /* JADX WARN: Removed duplicated region for block: B:841:0x06d7  */
    /* JADX WARN: Removed duplicated region for block: B:846:0x06e2  */
    /* JADX WARN: Removed duplicated region for block: B:851:0x06ed  */
    /* JADX WARN: Type inference failed for: r10v29 */
    /* JADX WARN: Type inference failed for: r14v25 */
    /* JADX WARN: Type inference failed for: r14v30 */
    /* JADX WARN: Type inference failed for: r14v31 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v56 */
    /* JADX WARN: Type inference failed for: r14v60 */
    /* JADX WARN: Type inference failed for: r14v61 */
    /* JADX WARN: Type inference failed for: r6v106 */
    /* JADX WARN: Type inference failed for: r6v107 */
    /* JADX WARN: Type inference failed for: r6v108 */
    /* JADX WARN: Type inference failed for: r6v109 */
    /* JADX WARN: Type inference failed for: r6v110 */
    /* JADX WARN: Type inference failed for: r6v111 */
    /* JADX WARN: Type inference failed for: r6v112 */
    /* JADX WARN: Type inference failed for: r6v70, types: [int] */
    /* JADX WARN: Type inference failed for: r6v81, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean b(android.content.Context r18, boolean r19) {
        /*
            Method dump skipped, instruction units count: 2032
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cn.b(android.content.Context, boolean):boolean");
    }

    private Runnable A() throws Throwable {
        int iIntValue;
        dv dvVar = new dv(this);
        byte[] bArr = T;
        Object[] objArr = new Object[1];
        ag((short) 113, (short) 1312, bArr[6], objArr);
        String str = (String) objArr[0];
        byte b2 = bArr[33];
        short s = b2;
        Object[] objArr2 = new Object[1];
        ag(s, (short) (s | 1199), b2, objArr2);
        try {
            Object[] objArr3 = {(String) objArr2[0]};
            char c2 = 197;
            short s2 = bArr[197];
            char c3 = 'y';
            Object[] objArr4 = new Object[1];
            ag(s2, (short) (s2 | 1184), bArr[121], objArr4);
            Class<?> cls = Class.forName((String) objArr4[0]);
            Object[] objArr5 = new Object[1];
            ag(bArr[4], (short) 1184, bArr[169], objArr5);
            String str2 = (String) objArr5[0];
            short s3 = bArr[197];
            Object[] objArr6 = new Object[1];
            ag(s3, (short) (s3 | 1184), bArr[121], objArr6);
            Object[] objArr7 = (Object[]) cls.getMethod(str2, Class.forName((String) objArr6[0])).invoke(str, objArr3);
            int[] iArr = new int[objArr7.length];
            int i = 0;
            while (i < objArr7.length) {
                Object[] objArr8 = {objArr7[i]};
                byte[] bArr2 = T;
                short s4 = (short) (-bArr2[155]);
                byte b3 = bArr2[c3];
                Object[] objArr9 = new Object[1];
                ag(s4, (short) (s4 | 1164), b3, objArr9);
                Class<?> cls2 = Class.forName((String) objArr9[0]);
                Object[] objArr10 = new Object[1];
                ag(bArr2[9], (short) 1164, bArr2[3], objArr10);
                String str3 = (String) objArr10[0];
                short s5 = bArr2[c2];
                Object[] objArr11 = new Object[1];
                ag(s5, (short) (s5 | 1184), bArr2[121], objArr11);
                Object objInvoke = cls2.getMethod(str3, Class.forName((String) objArr11[0])).invoke(null, objArr8);
                short s6 = (short) (-bArr2[155]);
                Object[] objArr12 = new Object[1];
                ag(s6, (short) (s6 | 1164), bArr2[121], objArr12);
                Class<?> cls3 = Class.forName((String) objArr12[0]);
                Object[] objArr13 = new Object[1];
                ag(bArr2[17], (short) 1158, (byte) (bArr2[121] - 1), objArr13);
                iArr[i] = ((Integer) cls3.getMethod((String) objArr13[0], null).invoke(objInvoke, null)).intValue();
                i++;
                c2 = 197;
                c3 = 'y';
            }
            int i2 = 0;
            while (true) {
                int i3 = i2 + 1;
                switch (dvVar.c(iArr[i2])) {
                    case -15:
                        i2 = 1;
                        break;
                    case -14:
                        i3 = 36;
                        i2 = i3;
                        break;
                    case IntegrityErrorCode.NONCE_IS_NOT_BASE64 /* -13 */:
                        dvVar.c(19);
                        if (dvVar.a == 0) {
                            i3 = 35;
                        }
                        i2 = i3;
                        break;
                    case -12:
                        i2 = 15;
                        break;
                    case -11:
                        i3 = 27;
                        i2 = i3;
                        break;
                    case -10:
                        dvVar.c(19);
                        if (dvVar.a == 0) {
                            i3 = 26;
                        }
                        i2 = i3;
                        break;
                    case -9:
                        dvVar.e = 1;
                        dvVar.c(3);
                        dvVar.c(6);
                        O = dvVar.a;
                        i2 = i3;
                        break;
                    case -8:
                        iIntValue = P;
                        dvVar.e = iIntValue;
                        dvVar.c(7);
                        i2 = i3;
                        break;
                    case -7:
                        dvVar.c(15);
                        return (Runnable) dvVar.f;
                    case -6:
                        i2 = 28;
                        break;
                    case -5:
                        i3 = 17;
                        i2 = i3;
                        break;
                    case -4:
                        dvVar.e = 3;
                        dvVar.c(3);
                        dvVar.c(4);
                        Object obj = dvVar.f;
                        dvVar.c(6);
                        int i4 = dvVar.a;
                        dvVar.c(6);
                        Object[] objArr14 = {Integer.valueOf(i4), Integer.valueOf(dvVar.a)};
                        byte[] bArr3 = T;
                        short s7 = bArr3[126];
                        Object[] objArr15 = new Object[1];
                        ag(s7, (short) (s7 | 1114), bArr3[121], objArr15);
                        Class<?> cls4 = Class.forName((String) objArr15[0]);
                        Object[] objArr16 = new Object[1];
                        ag(bArr3[9], (short) 1108, (byte) (bArr3[1178] + 1), objArr16);
                        iIntValue = ((Integer) cls4.getMethod((String) objArr16[0], Integer.TYPE, Integer.TYPE).invoke(obj, objArr14)).intValue();
                        dvVar.e = iIntValue;
                        dvVar.c(7);
                        i2 = i3;
                        break;
                    case -3:
                        dvVar.e = 1;
                        dvVar.c(3);
                        dvVar.c(4);
                        dvVar.i = ((cn) dvVar.f).G;
                        dvVar.c(1);
                        i2 = i3;
                        break;
                    case -2:
                        short s8 = T[126];
                        Object[] objArr17 = new Object[1];
                        ag(s8, (short) (s8 | 1114), r3[121], objArr17);
                        Class<?> cls5 = Class.forName((String) objArr17[0]);
                        Object[] objArr18 = new Object[1];
                        ag(r3[9], (short) 1114, (byte) 55, objArr18);
                        dvVar.i = cls5.getMethod((String) objArr18[0], null).invoke(null, null);
                        dvVar.c(1);
                        i2 = i3;
                        break;
                    case -1:
                        i2 = 11;
                        break;
                    default:
                        i2 = i3;
                        break;
                }
            }
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public void y() {
        b(new Object[]{this}, -636169626, 636169634, fp.c.e(), fp.c.e(), fp.c.e(), fp.c.e());
    }
}
