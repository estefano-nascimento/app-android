package com.facetec.sdk;

import android.content.Context;
import android.hardware.Camera;
import android.os.Build;
import android.util.Size;
import com.facetec.sdk.FaceTecSDK;
import java.util.Arrays;
import java.util.List;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class k {
    private static final List<String> j = Arrays.asList("ro_kernel", "ro_product", "ro_boot", "ro_hardware", "ro_build", "ro_lineage_releasetype");
    static int a = 1;
    private static String g = "";
    private static String m = "";
    private static String k = "";

    /* JADX INFO: renamed from: o */
    private static String f193o = "";
    static String c = "";
    private static StringBuilder l = new StringBuilder();
    static JSONObject b = new JSONObject();
    static JSONObject d = new JSONObject();
    static int e = 0;
    static int i = 0;
    static boolean h = false;
    static String f = "";

    k() {
    }

    static void d() {
        cq.H(as.Y, e);
        cq.H(as.ad, i);
    }

    static void c() throws Throwable {
        cq.d(as.U, d.toString());
        cq.d(as.X, b.toString());
        cq.H(as.W, h ? 1 : 0);
    }

    static void e() {
        cq.J(as.W, h ? 1 : 0);
    }

    static void b() {
        cq.F(as.E, String.valueOf(bc.b("BT")));
        cq.F(as.J, String.valueOf(bc.b("RWT")));
        cq.F(as.L, String.valueOf(bc.b("CTOT")));
        cq.F(as.M, String.valueOf(bc.b("CLOT")));
        cq.F(as.R, String.valueOf(bc.b("CTCPT")));
        cq.F(as.Q, String.valueOf(bc.b("CLCPT")));
        cq.F(as.S, String.valueOf(bc.b("CTCCST")));
        cq.F(as.P, String.valueOf(bc.b("CTPRT")));
        cq.F(as.O, String.valueOf(bc.b("CTFFT")));
        cq.F(as.V, String.valueOf(bc.b("CLFFT")));
    }

    static void a() {
        cq.H(as.f131x, a);
        cq.F(as.C, g);
        cq.F(as.B, m);
        cq.F(as.D, k);
        cq.F(as.A, f193o);
    }

    static void e(Context context) {
        cq.F("duas", aw.e(context));
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x00ad A[PHI: r2
      0x00ad: PHI (r2v3 java.lang.Process) = (r2v1 java.lang.Process), (r2v4 java.lang.Process) binds: [B:78:0x00ab, B:72:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void a(android.content.Context r9) {
        /*
            Method dump skipped, instruction units count: 206
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.k.a(android.content.Context):void");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.k$1 */
    static final /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[FaceTecSDK.b.values().length];
            c = iArr;
            try {
                iArr[FaceTecSDK.b.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[FaceTecSDK.b.BRIGHT_LIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[FaceTecSDK.b.LOW_LIGHT_FROM_PHX_FACE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[FaceTecSDK.b.LOW_LIGHT_FROM_PHX_ENV.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[FaceTecSDK.b.LOW_LIGHT_FROM_SENSOR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    static void j() {
        int i2 = AnonymousClass1.c[FaceTecSDK.e.ordinal()];
        if (i2 == 3 || i2 == 4 || i2 == 5) {
            boolean z = new df().e;
            cq.H(as.af, z ? 1 : 0);
            cq.J(as.af, z ? 1 : 0);
        }
    }

    static void a(List<Camera.Size> list) {
        if (g.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Camera.Size size : list) {
                sb.append(size.width);
                sb.append("x");
                sb.append(size.height);
                sb.append(",");
            }
            g = sb.toString();
        }
    }

    static void e(Size[] sizeArr) {
        if (k.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            for (Size size : sizeArr) {
                sb.append(size.getWidth());
                sb.append("x");
                sb.append(size.getHeight());
                sb.append(",");
            }
            k = sb.toString();
        }
    }

    static void i() {
        int i2 = AnonymousClass1.c[FaceTecSDK.e.ordinal()];
        if (i2 == 1) {
            e(0);
            return;
        }
        if (i2 == 2) {
            e(4);
            return;
        }
        if (i2 == 3) {
            e(1);
        } else if (i2 == 4) {
            e(2);
        } else {
            if (i2 != 5) {
                return;
            }
            e(3);
        }
    }

    private static void e(int i2) {
        cq.H("dlm", i2);
        cq.J("dlm", i2);
    }

    static void g() {
        cq.F(as.u, f);
        cq.N(as.u, f);
    }

    static void f() {
        cq.N(as.at, Build.FINGERPRINT);
        cq.N(as.aA, Build.MANUFACTURER);
        cq.N(as.az, Build.BRAND);
        cq.N(as.aB, Build.BOOTLOADER);
        cq.J(as.ax, Build.VERSION.SDK_INT);
        cq.N(as.ay, Arrays.toString(Build.SUPPORTED_ABIS));
        cq.N(as.C, g);
        cq.N(as.B, m);
        cq.N(as.D, k);
        cq.N(as.A, f193o);
    }
}
