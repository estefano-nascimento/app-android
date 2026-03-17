package com.facetec.sdk;

import android.app.Activity;
import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.by;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes4.dex */
abstract class ai {
    static boolean a = false;
    protected static ao b = null;
    static String c = "";
    static boolean d = false;
    static ao e = null;
    static float f = -1.0f;
    static float g = -1.0f;
    static int j = 0;
    static ao l = null;
    private static ao m = null;
    private static WeakReference<ai> n = null;
    private static /* synthetic */ boolean r = true;
    private static b t = b.NONE;
    private static boolean p = false;
    static boolean k = true;
    private static int q = 0;
    protected boolean i = false;
    protected boolean h = true;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected boolean f126o = false;

    enum b {
        NONE,
        CONTEXT_SWITCH_BEFORE_CAMERA_INIT,
        CONTEXT_SWITCH_AFTER_CAMERA_INIT
    }

    static void i() {
        p = true;
    }

    abstract void a();

    abstract void a(boolean z);

    abstract View b();

    abstract void c();

    abstract void c(Camera.PictureCallback pictureCallback);

    abstract void c(boolean z);

    void d() {
    }

    abstract void d(ViewGroup viewGroup);

    abstract void d(boolean z);

    abstract void d(boolean z, ViewGroup viewGroup);

    abstract void e();

    ai() {
    }

    static ai b(ViewGroup viewGroup, Activity activity, boolean z, boolean z2) throws ak {
        ai aiVarB;
        d = z2;
        a = z;
        c(activity);
        if (!z) {
            ba.c(activity);
        }
        if (!bd.h) {
            c((Context) activity);
            if (!r && b == null) {
                throw new AssertionError();
            }
        } else {
            b(activity);
            if (!r && m == null) {
                throw new AssertionError();
            }
        }
        if (o().booleanValue()) {
            aiVarB = new ah();
        } else if (d) {
            aiVarB = aj.b(activity);
        } else if (a(activity).booleanValue()) {
            af afVar = new af(activity);
            k.a = 2;
            aiVarB = afVar;
        } else {
            aiVarB = aj.b(activity);
            k.a = 1;
        }
        View viewB = aiVarB.b();
        viewGroup.addView(viewB);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13, -1);
        viewB.setLayoutParams(layoutParams);
        if (Build.VERSION.SDK_INT < 24) {
            viewB.setBackgroundColor(0);
        }
        n = new WeakReference<>(aiVarB);
        return aiVarB;
    }

    private static Boolean o() {
        try {
            return Boolean.FALSE;
        } catch (Throwable unused) {
            return Boolean.FALSE;
        }
    }

    public static final class c {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int a;
        private static int b;

        static {
            init$0();
            a = 0;
            b = 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002b). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void c(int r5, int r6, int r7, java.lang.Object[] r8) {
            /*
                int r5 = r5 * 2
                int r5 = 101 - r5
                byte[] r0 = com.facetec.sdk.ai.c.$$a
                int r6 = r6 * 17
                int r6 = r6 + 1
                int r7 = r7 * 17
                int r7 = 20 - r7
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L17
                r4 = r5
                r5 = r6
                r3 = r2
                goto L2b
            L17:
                r3 = r2
            L18:
                int r7 = r7 + 1
                byte r4 = (byte) r5
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L29
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                r8[r2] = r5
                return
            L29:
                r4 = r0[r7]
            L2b:
                int r4 = -r4
                int r5 = r5 + r4
                int r5 = r5 + 3
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ai.c.c(int, int, int, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{105, -114, -20, 124, -9, 5, 66, -53, 8, 1, 1, -12, Ascii.DC2, 5, 56, -66, Ascii.DC2, -4, SignedBytes.MAX_POWER_OF_TWO, -49, -20};
            $$b = 191;
        }

        c() {
        }

        /* JADX INFO: renamed from: com.facetec.sdk.ai$c$c, reason: collision with other inner class name */
        static final class C0223c {
            static final String[] a = {"SM-J", "SM-G570", "SM-G611", "SM-G615", "SM-G532", "SM-G610", "SM-S767VL", "SM-A23", "SM-S236DL", "SM-C710", "SM-A105", "SM-A115", "SM-A205", "SM-A207", "SM-A236", "SM-A260", "SM-A305", "SM-A325", "SM-A730", "LM-G900", "220333QAG", "PRA-LA1", "23026RN54G", "23028RN4DG", "220733SG", "220733SI", "220733SL", "220743FI", "220733SH", "23028RNCAG", "RMX3710", "RT112", "moto g"};
            static final String[] e = {"Infinix X6515", "Nokia C2 Tennen"};
            static final String[] c = {"LM-X210", "LM-X410", "LG-K200", "Moto E (4)", "moto e5 play", "23026RN54G"};
            static final String[] b = {"Surface Duo 2", "2203129G"};
            static final String[] d = {"ZTE B2017G"};
            static final String[] j = {"22111317PG", "LG-M250"};
            static final String[] h = {"RT112"};

            C0223c() {
            }
        }

        public static void a(long j, long j2) throws Throwable {
            int i = b;
            a = ((((i | 88) << 1) - (i ^ 88)) - 1) % 128;
            Object obj = null;
            Object obj2 = by.e.class.getField("a").get(null);
            int i2 = a;
            b = (((i2 | 53) << 1) - (i2 ^ 53)) % 128;
            try {
                Object[] objArr = {null, obj2};
                byte[] bArr = $$a;
                byte b2 = bArr[9];
                byte b3 = b2;
                Object[] objArr2 = new Object[1];
                c(b2, b3, b3, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                byte b4 = (byte) (bArr[9] - 1);
                byte b5 = b4;
                Object[] objArr3 = new Object[1];
                c(b4, b5, b5, objArr3);
                Method method = cls.getMethod((String) objArr3[0], Context.class, by.e.class);
                method.setAccessible(true);
                method.invoke(null, objArr);
                int i3 = b;
                int i4 = (i3 | 15) << 1;
                int i5 = -((i3 & (-16)) | ((~i3) & 15));
                int i6 = ((i4 | i5) << 1) - (i5 ^ i4);
                a = i6 % 128;
                if (i6 % 2 == 0) {
                    return;
                }
                obj.hashCode();
                throw null;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }

    static Boolean a(Context context) throws ak {
        if (ay.d(c.C0223c.a)) {
            return Boolean.FALSE;
        }
        if (!bd.h) {
            return Boolean.valueOf(af.e(context));
        }
        return Boolean.valueOf(af.d(context));
    }

    static float j() throws ak {
        if (b != null) {
            return r0.b / b.c;
        }
        return 1.7777778f;
    }

    static void c(Context context) {
        synchronized (ai.class) {
            if (b == null) {
                t.c(context, com.facetec.sdk.c.CALCULATE_FRONT_CAMERA_SIZE_START, (String) null, (Throwable) null);
                try {
                    if (a(context).booleanValue()) {
                        b = af.h(context);
                    } else if (bj.d(context) == FaceTecSDK.CameraPermissionStatus.GRANTED) {
                        b = aj.e(context);
                    }
                } catch (Exception e2) {
                    t.c(context, com.facetec.sdk.c.CALCULATE_FRONT_CAMERA_SIZE_EXCEPTION, (String) null, e2);
                }
                if (b != null) {
                    com.facetec.sdk.c cVar = com.facetec.sdk.c.SELECTED_FRONT_CAMERA_SIZE;
                    StringBuilder sb = new StringBuilder();
                    sb.append(b.b);
                    sb.append("x");
                    sb.append(b.c);
                    t.c(context, cVar, sb.toString(), (Throwable) null);
                }
            }
        }
    }

    static void b(Context context) {
        synchronized (ai.class) {
            if (m == null) {
                try {
                    m = a(context).booleanValue() ? af.i(context) : aj.m();
                } catch (Exception e2) {
                    t.c(context, com.facetec.sdk.c.CAMERA_ERROR, e2.toString(), e2);
                }
            }
        }
    }

    static ao h() {
        ao aoVar;
        synchronized (ai.class) {
            aoVar = b;
        }
        return aoVar;
    }

    static ao f() {
        ao aoVar;
        synchronized (ai.class) {
            aoVar = m;
        }
        return aoVar;
    }

    final void d(final Runnable runnable) {
        final Timer timer = new Timer();
        final Handler handler = new Handler(Looper.getMainLooper());
        final TimerTask timerTask = new TimerTask() { // from class: com.facetec.sdk.ai.5
            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                if (ai.this.i) {
                    synchronized (timer) {
                        cancel();
                        handler.removeCallbacksAndMessages(null);
                        handler.post(runnable);
                    }
                }
            }
        };
        timer.scheduleAtFixedRate(timerTask, 0L, 100L);
        handler.postDelayed(new Runnable() { // from class: com.facetec.sdk.ai$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ai.a(timer, timerTask, runnable);
            }
        }, 8000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void a(Timer timer, TimerTask timerTask, Runnable runnable) {
        synchronized (timer) {
            timerTask.cancel();
            runnable.run();
        }
    }

    static void e(boolean z) {
        if (k == z) {
            return;
        }
        k = z;
        if (z) {
            WeakReference<ai> weakReference = n;
            if (weakReference == null || weakReference.get() == null) {
                return;
            }
            n.get().a();
            return;
        }
        q++;
        if (p) {
            t = b.CONTEXT_SWITCH_AFTER_CAMERA_INIT;
        } else {
            t = b.CONTEXT_SWITCH_BEFORE_CAMERA_INIT;
        }
    }

    static void c(Activity activity) {
        t = b.NONE;
        p = false;
        k = activity.hasWindowFocus();
        q = 0;
    }

    static String g() {
        StringBuilder sb = new StringBuilder("CR: ");
        sb.append(p);
        sb.append(" | CSB: ");
        sb.append(t);
        sb.append(" | CSF: ");
        sb.append(k);
        sb.append(" | CSC: ");
        sb.append(q);
        return sb.toString();
    }
}
