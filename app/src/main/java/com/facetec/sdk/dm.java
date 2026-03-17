package com.facetec.sdk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.dynatrace.android.agent.Global;
import com.facetec.sdk.FaceTecCancelButtonCustomization;
import com.facetec.sdk.FaceTecSDK;
import com.facetec.sdk.dp;
import com.facetec.sdk.f;
import com.facetec.sdk.gj;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import org.bouncycastle.math.Primes;

/* JADX INFO: loaded from: classes4.dex */
final class dm {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static final f<Float> a;
    private static char b;
    private static char c;
    private static final f<Float> d;
    private static final f<Float> e;
    private static int f;
    private static int g;
    private static int h;
    private static char i;
    private static char j;
    private static int k;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            byte[] r0 = com.facetec.sdk.dm.$$a
            int r8 = r8 * 3
            int r8 = 112 - r8
            int r6 = r6 * 2
            int r6 = 4 - r6
            int r7 = r7 * 3
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L19
            r4 = r8
            r3 = r2
            r8 = r6
            goto L2c
        L19:
            r3 = r2
        L1a:
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r7) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r6]
            int r3 = r3 + 1
            r5 = r8
            r8 = r6
            r6 = r5
        L2c:
            int r6 = r6 + r4
            int r8 = r8 + 1
            r5 = r8
            r8 = r6
            r6 = r5
            goto L1a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.$$c(short, short, byte):java.lang.String");
    }

    static void bs() {
        b = (char) 5788;
        c = (char) 3785;
        j = (char) 15529;
        i = (char) 63718;
    }

    static void init$0() {
        $$a = new byte[]{104, 50, -78, -77};
        $$b = 11;
    }

    dm() {
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        k = 1;
        h = 0;
        f = 1;
        bs();
        d = new f<>();
        e = new f<>();
        a = new f<>();
        g = (k + 65) % 128;
    }

    private static FaceTecCustomization bq() {
        h = (f + 121) % 128;
        if (FaceTecSDK.e()) {
            FaceTecCustomization faceTecCustomization = FaceTecSDK.d;
            int i2 = h + 57;
            f = i2 % 128;
            if (i2 % 2 != 0) {
                return faceTecCustomization;
            }
            throw null;
        }
        if (FaceTecSDK.a()) {
            return FaceTecSDK.c;
        }
        return FaceTecSDK.a;
    }

    static void e() {
        h = (f + 73) % 128;
        FaceTecCustomization faceTecCustomization = FaceTecSDK.a;
        if (faceTecCustomization.k.progressRadialOffset == -1) {
            f = (h + 91) % 128;
            faceTecCustomization.k.progressRadialOffset = bv();
        }
        FaceTecSDK.a = faceTecCustomization;
    }

    static float c() {
        float fFloatValue;
        synchronized (dm.class) {
            h = (f + 51) % 128;
            fFloatValue = e.d(new f.d() { // from class: com.facetec.sdk.dm$$ExternalSyntheticLambda1
                @Override // com.facetec.sdk.f.d
                public final Object create() {
                    return Float.valueOf(dm.br());
                }
            }).floatValue();
            h = (f + 83) % 128;
        }
        return fFloatValue;
    }

    public static float br() {
        int i2 = h + 75;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            if (ai.h() != null) {
                return r0.b / r0.c;
            }
            h = (f + 57) % 128;
            return 1.7777778f;
        }
        ai.h();
        throw null;
    }

    static float a() {
        float fFloatValue;
        synchronized (dm.class) {
            int i2 = h + 97;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                a.d(new f.d() { // from class: com.facetec.sdk.dm$$ExternalSyntheticLambda0
                    @Override // com.facetec.sdk.f.d
                    public final Object create() {
                        return Float.valueOf(dm.bu());
                    }
                }).floatValue();
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            fFloatValue = a.d(new f.d() { // from class: com.facetec.sdk.dm$$ExternalSyntheticLambda0
                @Override // com.facetec.sdk.f.d
                public final Object create() {
                    return Float.valueOf(dm.bu());
                }
            }).floatValue();
        }
        return fFloatValue;
    }

    public static float bu() {
        h = (f + 97) % 128;
        float fC = c() / 1.7777778f;
        float fD = dp.b().width / ay.d(340);
        h = (f + 89) % 128;
        return fD * fC;
    }

    static float b() {
        float fFloatValue;
        synchronized (dm.class) {
            h = (f + 77) % 128;
            fFloatValue = d.d(new f.d() { // from class: com.facetec.sdk.dm$$ExternalSyntheticLambda2
                @Override // com.facetec.sdk.f.d
                public final Object create() {
                    return Float.valueOf(dm.bx());
                }
            }).floatValue();
            int i2 = f + 105;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        return fFloatValue;
    }

    public static float bx() throws Throwable {
        float f2;
        int dimensionPixelSize;
        DisplayMetrics displayMetricsD = dp.d();
        float f3 = dp.b().width;
        float f4 = dp.b().height;
        int dimensionPixelSize2 = 0;
        if (c() < 1.4d) {
            int i2 = f + 31;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                int i3 = 78 / 0;
            }
            f2 = 0.94f;
        } else {
            f2 = 0.88f;
        }
        float f5 = f3 * f2;
        float f6 = displayMetricsD.density * 340.0f;
        if (f5 > f6) {
            f = (h + 115) % 128;
            f2 = f6 / f3;
            f5 = f6;
        }
        Resources resourcesE = dp.e();
        Object[] objArr = new Object[1];
        ce("ᾖ鸶繛뷶榡ꇠꢦ㽡", 8 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr);
        int identifier = resourcesE.getIdentifier("status_bar_height", "dimen", ((String) objArr[0]).intern());
        if (identifier > 0) {
            h = (f + 101) % 128;
            dimensionPixelSize = Resources.getSystem().getDimensionPixelSize(identifier);
            f = (h + 59) % 128;
        } else {
            dimensionPixelSize = 0;
        }
        Resources resourcesE2 = dp.e();
        Object[] objArr2 = new Object[1];
        ce("ᾖ鸶繛뷶榡ꇠꢦ㽡", View.MeasureSpec.getSize(0) + 7, objArr2);
        int identifier2 = resourcesE2.getIdentifier("navigation_bar_height", "dimen", ((String) objArr2[0]).intern());
        if (identifier2 > 0) {
            h = (f + 123) % 128;
            dimensionPixelSize2 = dp.e().getDimensionPixelSize(identifier2);
        }
        float fC = c();
        float f7 = (((f4 - ((displayMetricsD.density * 10.0f) * 3.0f)) - 10.0f) - dimensionPixelSize2) - dimensionPixelSize;
        return fC * f5 > f7 ? f7 / (c() * f3) : f2;
    }

    private static void ce(String str, int i2, Object[] objArr) throws Throwable {
        char[] charArray;
        int i3;
        int i4;
        int i5 = $11 + 81;
        int i6 = i5 % 128;
        $10 = i6;
        int i7 = 2;
        if (i5 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (str != null) {
            $11 = (i6 + 101) % 128;
            charArray = str.toCharArray();
            $10 = ($11 + 21) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        ho hoVar = new ho();
        char[] cArr2 = new char[cArr.length];
        hoVar.b = 0;
        char[] cArr3 = new char[2];
        while (hoVar.b < cArr.length) {
            int i8 = $10 + 113;
            $11 = i8 % 128;
            int i9 = 58224;
            if (i8 % i7 == 0) {
                cArr3[1] = cArr[hoVar.b];
                cArr3[1] = cArr[hoVar.b];
                i3 = 1;
            } else {
                cArr3[0] = cArr[hoVar.b];
                cArr3[1] = cArr[hoVar.b + 1];
                i3 = 0;
            }
            while (i3 < 16) {
                $11 = ($10 + 15) % 128;
                char c2 = cArr3[1];
                char c3 = cArr3[0];
                char c4 = (char) (((long) j) ^ 2174069992062419062L);
                try {
                    Object[] objArr2 = new Object[4];
                    objArr2[3] = Integer.valueOf(i);
                    objArr2[i7] = Integer.valueOf(c3 >>> 5);
                    objArr2[1] = Integer.valueOf(((c3 << 4) + c4) ^ (c3 + i9));
                    objArr2[0] = Integer.valueOf(c2);
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int packedPositionGroup = ExpandableListView.getPackedPositionGroup(0L);
                        Class[] clsArr = new Class[4];
                        clsArr[0] = Integer.TYPE;
                        clsArr[1] = Integer.TYPE;
                        clsArr[i7] = Integer.TYPE;
                        clsArr[3] = Integer.TYPE;
                        objD = al.c(cRgb, (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) + 210, packedPositionGroup + 23, -22515351, false, "s", clsArr);
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) b) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(c)};
                    int i10 = cCharValue + i9;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) ((-1) - Process.getGidForName("")), (ViewConfiguration.getScrollBarFadeDuration() >> 16) + Primes.SMALL_FACTOR_LIMIT, 24 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i9 -= 40503;
                    i3++;
                    i7 = 2;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr2[hoVar.b] = cArr3[0];
            cArr2[hoVar.b + 1] = cArr3[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                char cRed = (char) (Color.red(0) + 31541);
                int iResolveSize = View.resolveSize(0, 0);
                int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0, 0);
                byte b2 = (byte) 0;
                byte b3 = b2;
                String str$$c = $$c(b2, b3, b3);
                i4 = 2;
                objD3 = al.c(cRed, iResolveSize + 1913, 22 - iIndexOf, 635836640, false, str$$c, new Class[]{Object.class, Object.class});
            } else {
                i4 = 2;
            }
            ((Method) objD3).invoke(null, objArr4);
            i7 = i4;
        }
        objArr[0] = new String(cArr2, 0, i2);
    }

    static int d() {
        float fA;
        int i2;
        int i3 = f + 107;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            fA = a() + b();
            i2 = 31;
        } else {
            fA = a() * b();
            i2 = 15;
        }
        return Math.round(ay.d(i2) * fA);
    }

    static int j() {
        int i2 = f;
        h = (i2 + 45) % 128;
        h = (i2 + 51) % 128;
        return 10;
    }

    private static int bv() {
        int iC;
        int i2 = h + 5;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            iC = C() + A();
        } else {
            iC = C() % A();
        }
        int i3 = h + 37;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return iC;
        }
        throw null;
    }

    private static /* synthetic */ Object m(Object[] objArr) {
        int i2 = f;
        h = (i2 + 101) % 128;
        int i3 = i2 + 13;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 20 / 0;
        }
        return -1;
    }

    static FaceTecSize g() {
        FaceTecSize faceTecSize = new FaceTecSize(Math.round(ay.b(dp.b().width) - (a() * 20.0f)), Math.round(a() * 60.0f));
        int i2 = f + 119;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return faceTecSize;
        }
        throw null;
    }

    static int m() {
        h = (f + 35) % 128;
        return (int) (Math.min(Math.max(FaceTecSDK.a.i.additionalReviewScreenAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d);
    }

    static int n() {
        f = (h + 65) % 128;
        int iMin = (int) (Math.min(Math.max(FaceTecSDK.a.i.idFeedbackScreenAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d);
        f = (h + 35) % 128;
        return iMin;
    }

    static int o() {
        h = (f + 119) % 128;
        int iC = c(FaceTecSDK.a.n.borderWidth, 2);
        int i2 = f + 55;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return iC;
        }
        throw null;
    }

    static int k() {
        f = (h + 111) % 128;
        int iC = c(FaceTecSDK.a.g.retryScreenImageBorderWidth, 1);
        f = (h + 29) % 128;
        return iC;
    }

    static int s() {
        int i2;
        int i3;
        int i4 = h + 85;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.f.inputFieldBorderWidth;
            i3 = 0;
        } else {
            i2 = FaceTecSDK.a.f.inputFieldBorderWidth;
            i3 = 1;
        }
        int iC = c(i2, i3);
        h = (f + 81) % 128;
        return iC;
    }

    static int w() {
        h = (f + 11) % 128;
        int iC = c(FaceTecSDK.a.i.captureScreenTextBackgroundBorderWidth, 0);
        int i2 = h + 101;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return iC;
        }
        throw null;
    }

    static int u() {
        int i2;
        int i3;
        int i4 = f + 97;
        h = i4 % 128;
        if (i4 % 2 != 0) {
            i2 = FaceTecSDK.a.i.reviewScreenTextBackgroundBorderWidth;
            i3 = 1;
        } else {
            i2 = FaceTecSDK.a.i.reviewScreenTextBackgroundBorderWidth;
            i3 = 0;
        }
        return c(i2, i3);
    }

    static int x() {
        h = (f + 91) % 128;
        int iC = c(FaceTecSDK.a.i.captureFrameStrokeWidth, 2);
        f = (h + 23) % 128;
        return iC;
    }

    static int y() {
        h = (f + 113) % 128;
        int iC = c(FaceTecSDK.a.f.scrollIndicatorBorderWidth, 0);
        int i2 = h + 47;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 68 / 0;
        }
        return iC;
    }

    static int v() {
        int i2 = h + 123;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = FaceTecSDK.a.f.scrollIndicatorCornerRadius == -1 ? -1 : FaceTecSDK.a.f.scrollIndicatorCornerRadius;
            if (i3 == -1) {
                return i3;
            }
            int iRound = Math.round(i3 * a());
            h = (f + 99) % 128;
            return iRound;
        }
        int i4 = FaceTecSDK.a.f.scrollIndicatorCornerRadius;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int C() {
        int i2;
        int i3;
        int i4 = h + 41;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.k.strokeWidth;
            i3 = 7;
        } else {
            i2 = FaceTecSDK.a.k.strokeWidth;
            i3 = 6;
        }
        int iC = c(i2, i3);
        int i5 = f + 1;
        h = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 9 / 0;
        }
        return iC;
    }

    static int A() {
        int i2;
        int i3;
        int i4 = h + 47;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.k.progressStrokeWidth;
            i3 = 11;
        } else {
            i2 = FaceTecSDK.a.k.progressStrokeWidth;
            i3 = 6;
        }
        return c(i2, i3);
    }

    static int B() {
        int i2;
        int i3;
        int i4 = h + 15;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.n.cornerRadius;
            i3 = 93;
        } else {
            i2 = FaceTecSDK.a.n.cornerRadius;
            i3 = 20;
        }
        return c(i2, i3);
    }

    private static int bz() {
        int i2;
        int i3 = f + 71;
        h = i3 % 128;
        int i4 = 2;
        if (i3 % 2 != 0) {
            i2 = FaceTecSDK.a.l.cornerRadius;
        } else {
            i2 = FaceTecSDK.a.l.cornerRadius;
            i4 = 3;
        }
        return c(i2, i4);
    }

    static int D() {
        int i2;
        int i3;
        int i4 = h + 89;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.g.readyScreenTextBackgroundCornerRadius;
            i3 = 16;
        } else {
            i2 = FaceTecSDK.a.g.readyScreenTextBackgroundCornerRadius;
            i3 = 6;
        }
        int iC = c(i2, i3);
        h = (f + 29) % 128;
        return iC;
    }

    static int z() {
        int i2;
        int i3;
        int i4 = h + 1;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.g.retryScreenImageCornerRadius;
            i3 = 36;
        } else {
            i2 = FaceTecSDK.a.g.retryScreenImageCornerRadius;
            i3 = 10;
        }
        return c(i2, i3);
    }

    static int H() {
        int i2;
        int i3;
        int i4 = h + 117;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.i.captureScreenTextBackgroundCornerRadius;
            i3 = 92;
        } else {
            i2 = FaceTecSDK.a.i.captureScreenTextBackgroundCornerRadius;
            i3 = 6;
        }
        int iC = c(i2, i3);
        int i5 = h + 3;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return iC;
        }
        throw null;
    }

    static int F() {
        int i2;
        int i3;
        int i4 = f + 95;
        h = i4 % 128;
        if (i4 % 2 != 0) {
            i2 = FaceTecSDK.a.i.reviewScreenTextBackgroundCornerRadius;
            i3 = 70;
        } else {
            i2 = FaceTecSDK.a.i.reviewScreenTextBackgroundCornerRadius;
            i3 = 6;
        }
        int iC = c(i2, i3);
        f = (h + 13) % 128;
        return iC;
    }

    static int G() {
        h = (f + 69) % 128;
        int iC = c(FaceTecSDK.a.g.buttonCornerRadius, 8);
        f = (h + 29) % 128;
        return iC;
    }

    static int E() {
        int i2;
        int i3;
        int i4 = h + 37;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.i.buttonCornerRadius;
            i3 = 51;
        } else {
            i2 = FaceTecSDK.a.i.buttonCornerRadius;
            i3 = 8;
        }
        return c(i2, i3);
    }

    static int I() {
        h = (f + 121) % 128;
        int iC = c(FaceTecSDK.a.f.buttonCornerRadius, 8);
        int i2 = f + 105;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return iC;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int L() {
        f = (h + 99) % 128;
        int iC = c(FaceTecSDK.a.f.inputFieldCornerRadius, 3);
        f = (h + 101) % 128;
        return iC;
    }

    static int M() {
        int i2;
        int i3;
        int i4 = h + 69;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            i2 = FaceTecSDK.a.i.captureFrameCornerRadius;
            i3 = 66;
        } else {
            i2 = FaceTecSDK.a.i.captureFrameCornerRadius;
            i3 = 12;
        }
        return c(i2, i3);
    }

    static Typeface N() {
        h = (f + 97) % 128;
        Typeface typeface = (Typeface) b(gj.AnonymousClass19.a(), 613290749, gj.AnonymousClass19.a(), new Object[]{FaceTecSDK.a.g.readyScreenHeaderFont, FaceTecSDK.a.g.headerFont}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -613290732);
        h = (f + 29) % 128;
        return typeface;
    }

    static Typeface K() {
        int i2 = f + 71;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return (Typeface) b(gj.AnonymousClass19.a(), 613290749, gj.AnonymousClass19.a(), new Object[]{FaceTecSDK.a.g.readyScreenSubtextFont, FaceTecSDK.a.g.subtextFont}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -613290732);
        }
        throw null;
    }

    static Typeface J() {
        f = (h + 89) % 128;
        Typeface typeface = (Typeface) b(gj.AnonymousClass19.a(), 613290749, gj.AnonymousClass19.a(), new Object[]{FaceTecSDK.a.g.retryScreenHeaderFont, FaceTecSDK.a.g.headerFont}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -613290732);
        int i2 = f + 89;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return typeface;
        }
        throw null;
    }

    static Typeface P() {
        int i2 = h + 85;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return (Typeface) b(gj.AnonymousClass19.a(), 613290749, gj.AnonymousClass19.a(), new Object[]{FaceTecSDK.a.g.retryScreenSubtextFont, FaceTecSDK.a.g.subtextFont}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -613290732);
        }
        int i3 = 43 / 0;
        return (Typeface) b(gj.AnonymousClass19.a(), 613290749, gj.AnonymousClass19.a(), new Object[]{FaceTecSDK.a.g.retryScreenSubtextFont, FaceTecSDK.a.g.subtextFont}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -613290732);
    }

    static FaceTecCustomization a(FaceTecCustomization faceTecCustomization) {
        Typeface typeface = Typeface.DEFAULT_BOLD;
        Typeface typeface2 = Typeface.DEFAULT;
        Object obj = null;
        if (faceTecCustomization.l.textFont == null) {
            int i2 = f + 41;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                faceTecCustomization.l.textFont = typeface2;
                obj.hashCode();
                throw null;
            }
            faceTecCustomization.l.textFont = typeface2;
        }
        if (faceTecCustomization.g.headerFont == null) {
            f = (h + 85) % 128;
            faceTecCustomization.g.headerFont = typeface;
        }
        if (faceTecCustomization.g.subtextFont == null) {
            faceTecCustomization.g.subtextFont = typeface2;
        }
        if (faceTecCustomization.g.buttonFont == null) {
            int i3 = f + 107;
            h = i3 % 128;
            if (i3 % 2 != 0) {
                faceTecCustomization.g.buttonFont = typeface2;
                obj.hashCode();
                throw null;
            }
            faceTecCustomization.g.buttonFont = typeface2;
        }
        if (faceTecCustomization.h.messageFont == null) {
            f = (h + 53) % 128;
            faceTecCustomization.h.messageFont = typeface2;
        }
        if (faceTecCustomization.i.headerFont == null) {
            faceTecCustomization.i.headerFont = typeface;
            f = (h + 23) % 128;
        }
        if (faceTecCustomization.i.subtextFont == null) {
            int i4 = h + 83;
            f = i4 % 128;
            if (i4 % 2 == 0) {
                faceTecCustomization.i.subtextFont = typeface2;
                int i5 = 88 / 0;
            } else {
                faceTecCustomization.i.subtextFont = typeface2;
            }
        }
        if (faceTecCustomization.i.buttonFont == null) {
            faceTecCustomization.i.buttonFont = typeface2;
        }
        if (faceTecCustomization.i.captureScreenFocusMessageFont == null) {
            faceTecCustomization.i.captureScreenFocusMessageFont = typeface2;
        }
        if (faceTecCustomization.f.buttonFont == null) {
            int i6 = f + 71;
            h = i6 % 128;
            if (i6 % 2 != 0) {
                faceTecCustomization.f.buttonFont = typeface2;
                obj.hashCode();
                throw null;
            }
            faceTecCustomization.f.buttonFont = typeface2;
        }
        if (faceTecCustomization.f.mainHeaderFont == null) {
            f = (h + 69) % 128;
            faceTecCustomization.f.mainHeaderFont = typeface;
        }
        if (faceTecCustomization.f.sectionHeaderFont == null) {
            int i7 = f + 55;
            h = i7 % 128;
            if (i7 % 2 != 0) {
                faceTecCustomization.f.sectionHeaderFont = typeface;
                int i8 = 51 / 0;
            } else {
                faceTecCustomization.f.sectionHeaderFont = typeface;
            }
        }
        if (faceTecCustomization.f.fieldLabelFont == null) {
            faceTecCustomization.f.fieldLabelFont = typeface2;
        }
        if (faceTecCustomization.f.fieldValueFont == null) {
            faceTecCustomization.f.fieldValueFont = typeface2;
            h = (f + 65) % 128;
        }
        if (faceTecCustomization.f.inputFieldFont == null) {
            faceTecCustomization.f.inputFieldFont = faceTecCustomization.f.fieldValueFont;
        }
        if (faceTecCustomization.f.inputFieldPlaceholderFont == null) {
            faceTecCustomization.f.inputFieldPlaceholderFont = faceTecCustomization.f.inputFieldFont;
        }
        if (faceTecCustomization.f.scrollIndicatorFont == null) {
            faceTecCustomization.f.scrollIndicatorFont = typeface2;
        }
        return faceTecCustomization;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        int iIntValue = ((Number) objArr[0]).intValue();
        if (!FaceTecSDK.b()) {
            if (FaceTecSDK.e == FaceTecSDK.b.BRIGHT_LIGHT) {
                int i2 = h + 33;
                f = i2 % 128;
                if (i2 % 2 != 0) {
                    return -16777216;
                }
                int i3 = 84 / 0;
                return -16777216;
            }
            return Integer.valueOf(iIntValue);
        }
        int i4 = h + 47;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            return -1;
        }
        throw null;
    }

    static int Q() {
        if (ci()) {
            f = (h + 95) % 128;
            return ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.h.backgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        }
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.i.idFeedbackScreenBackgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        int i2 = h + 39;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 98 / 0;
        }
        return iIntValue;
    }

    private static int bw() {
        h = (f + 73) % 128;
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.i.additionalReviewScreenBackgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        f = (h + 11) % 128;
        return iIntValue;
    }

    static int O() {
        h = (f + 67) % 128;
        int i2 = bq().i.additionalReviewScreenForegroundColor;
        int i3 = f + 13;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 40 / 0;
        }
        return i2;
    }

    private static int by() {
        h = (f + 57) % 128;
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.h.backgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        h = (f + 121) % 128;
        return iIntValue;
    }

    static int S() {
        int i2 = f + 77;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().h.foregroundColor;
        }
        int i3 = bq().h.foregroundColor;
        throw null;
    }

    static int X() {
        h = (f + 83) % 128;
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.g.backgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        h = (f + 89) % 128;
        return iIntValue;
    }

    private static int bE() {
        h = (f + 77) % 128;
        int i2 = bq().g.foregroundColor;
        f = (h + 107) % 128;
        return i2;
    }

    private static int bD() {
        int i2 = f + 119;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().g.readyScreenHeaderTextColor;
        }
        int i3 = bq().g.readyScreenHeaderTextColor;
        throw null;
    }

    private static int bB() {
        int i2 = f + 117;
        h = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            int i3 = bq().g.readyScreenSubtextTextColor;
            obj.hashCode();
            throw null;
        }
        int i4 = bq().g.readyScreenSubtextTextColor;
        int i5 = f + 91;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    private static int bA() {
        h = (f + 55) % 128;
        int i2 = bq().g.retryScreenHeaderTextColor;
        f = (h + 11) % 128;
        return i2;
    }

    private static int bC() {
        int i2 = f + 81;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().g.retryScreenSubtextTextColor;
        }
        int i3 = 10 / 0;
        return bq().g.retryScreenSubtextTextColor;
    }

    private static int bI() {
        int i2 = h + 111;
        f = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.n.backgroundColor)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
            obj.hashCode();
            throw null;
        }
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.n.backgroundColor)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        int i3 = h + 97;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return iIntValue;
        }
        obj.hashCode();
        throw null;
    }

    private static int bH() {
        int i2 = f + 113;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().n.borderColor;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = bq().n.borderColor;
        int i5 = h + 59;
        f = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return i4;
    }

    private static int bF() {
        int i2 = h + 15;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().k.strokeColor;
            h = (f + 47) % 128;
            return i3;
        }
        int i4 = bq().k.strokeColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        int i2;
        int i3 = h + 21;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().g.readyScreenOvalFillColor;
            int i4 = 21 / 0;
        } else {
            i2 = bq().g.readyScreenOvalFillColor;
        }
        int i5 = f + 115;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return Integer.valueOf(i2);
        }
        throw null;
    }

    static int V() {
        h = (f + 57) % 128;
        int i2 = bq().g.readyScreenTextBackgroundColor;
        f = (h + 117) % 128;
        return i2;
    }

    static int U() {
        int i2 = h + 9;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.j.backgroundColor)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
            throw null;
        }
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.j.backgroundColor)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        f = (h + 17) % 128;
        return iIntValue;
    }

    private static int bJ() {
        int i2 = f + 73;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().m.defaultAnimationBackgroundColor;
            throw null;
        }
        int i4 = bq().m.defaultAnimationBackgroundColor;
        int i5 = h + 87;
        f = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 87 / 0;
        }
        return i4;
    }

    private static /* synthetic */ Object q(Object[] objArr) {
        f = (h + 45) % 128;
        int i2 = bq().m.defaultAnimationForegroundColor;
        int i3 = h + 117;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return Integer.valueOf(i2);
        }
        int i4 = 6 / 0;
        return Integer.valueOf(i2);
    }

    private static int bK() {
        h = (f + 41) % 128;
        int i2 = bq().h.resultAnimationBackgroundColor;
        f = (h + 5) % 128;
        return i2;
    }

    private static int bM() {
        int i2 = f + 27;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().h.resultAnimationForegroundColor;
        }
        int i3 = bq().h.resultAnimationForegroundColor;
        throw null;
    }

    private static int bL() {
        int i2 = h + 45;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().h.uploadProgressTrackColor;
        }
        int i3 = bq().h.uploadProgressTrackColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int bO() {
        h = (f + 99) % 128;
        int i2 = bq().h.uploadProgressFillColor;
        int i3 = f + 73;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return i2;
        }
        throw null;
    }

    private static int bP() {
        f = (h + 81) % 128;
        int i2 = bq().l.textColor;
        h = (f + 79) % 128;
        return i2;
    }

    private static int bQ() {
        int i2 = h + 83;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().l.backgroundColors;
        }
        int i3 = bq().l.backgroundColors;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int bR() {
        f = (h + 93) % 128;
        int i2 = bq().g.retryScreenImageBorderColor;
        int i3 = h + 33;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    private static int bT() {
        f = (h + 63) % 128;
        int i2 = bq().g.retryScreenOvalStrokeColor;
        int i3 = h + 109;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object x(Object[] objArr) {
        f = (h + 17) % 128;
        int i2 = bq().g.buttonTextNormalColor;
        int i3 = h + 61;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return Integer.valueOf(i2);
        }
        throw null;
    }

    static int Z() {
        f = (h + 17) % 128;
        int i2 = bq().g.buttonTextHighlightColor;
        f = (h + 53) % 128;
        return i2;
    }

    static int ab() {
        h = (f + 5) % 128;
        int i2 = bq().g.buttonTextDisabledColor;
        h = (f + 89) % 128;
        return i2;
    }

    static int Y() {
        int i2 = h + 57;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = bq().g.buttonBackgroundNormalColor;
            throw null;
        }
        int i4 = bq().g.buttonBackgroundNormalColor;
        f = (h + 105) % 128;
        return i4;
    }

    static int ac() {
        int i2 = h + 9;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().g.buttonBackgroundDisabledColor;
        }
        int i3 = bq().g.buttonBackgroundDisabledColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int af() {
        f = (h + 55) % 128;
        int i2 = bq().g.buttonBorderColor;
        f = (h + 113) % 128;
        return i2;
    }

    private static /* synthetic */ Object w(Object[] objArr) {
        int i2 = f + 7;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().i.buttonTextNormalColor;
            throw null;
        }
        int i4 = bq().i.buttonTextNormalColor;
        h = (f + 67) % 128;
        return Integer.valueOf(i4);
    }

    private static /* synthetic */ Object l(Object[] objArr) {
        int i2;
        int i3 = h + 89;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().i.buttonTextHighlightColor;
            int i4 = 66 / 0;
        } else {
            i2 = bq().i.buttonTextHighlightColor;
        }
        return Integer.valueOf(i2);
    }

    static int ag() {
        h = (f + 125) % 128;
        int i2 = bq().i.buttonTextDisabledColor;
        f = (h + 53) % 128;
        return i2;
    }

    static int ad() {
        int i2;
        int i3 = h + 71;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().i.buttonBackgroundNormalColor;
            int i4 = 4 / 0;
        } else {
            i2 = bq().i.buttonBackgroundNormalColor;
        }
        int i5 = h + 55;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    static int am() {
        int i2 = f + 79;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().i.buttonBackgroundHighlightColor;
            throw null;
        }
        int i4 = bq().i.buttonBackgroundHighlightColor;
        int i5 = f + 105;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return i4;
        }
        throw null;
    }

    static int ai() {
        int i2 = f + 55;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().i.buttonBackgroundDisabledColor;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = bq().i.buttonBackgroundDisabledColor;
        int i5 = h + 41;
        f = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 42 / 0;
        }
        return i4;
    }

    static int aj() {
        f = (h + 79) % 128;
        int i2 = bq().i.buttonBorderColor;
        int i3 = h + 123;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int al() {
        int i2;
        int i3 = h + 77;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().f.buttonTextNormalColor;
            int i4 = 42 / 0;
        } else {
            i2 = bq().f.buttonTextNormalColor;
        }
        h = (f + 45) % 128;
        return i2;
    }

    static int ak() {
        int i2 = h + 25;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = bq().f.buttonTextHighlightColor;
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        int i4 = bq().f.buttonTextHighlightColor;
        int i5 = f + 97;
        h = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 50 / 0;
        }
        return i4;
    }

    static int aq() {
        int i2 = h + 57;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().f.buttonTextDisabledColor;
        }
        int i3 = bq().f.buttonTextDisabledColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static /* synthetic */ Object u(Object[] objArr) {
        int i2;
        int i3 = f + 103;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            i2 = bq().f.buttonBackgroundNormalColor;
            int i4 = 44 / 0;
        } else {
            i2 = bq().f.buttonBackgroundNormalColor;
        }
        return Integer.valueOf(i2);
    }

    static int ap() {
        f = (h + 121) % 128;
        int i2 = bq().f.buttonBackgroundHighlightColor;
        int i3 = f + 125;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            int i4 = 12 / 0;
        }
        return i2;
    }

    static int ao() {
        int i2 = f + 35;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().f.buttonBackgroundDisabledColor;
        }
        int i3 = bq().f.buttonBackgroundDisabledColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int ar() {
        int i2 = h + 61;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = bq().f.buttonBorderColor;
            h = (f + 7) % 128;
            return i3;
        }
        int i4 = bq().f.buttonBorderColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int bS() {
        h = (f + 81) % 128;
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.f.backgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        int i2 = h + 89;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return iIntValue;
        }
        throw null;
    }

    static int au() {
        h = (f + 57) % 128;
        int i2 = bq().f.mainHeaderDividerLineColor;
        h = (f + 47) % 128;
        return i2;
    }

    private static /* synthetic */ Object i(Object[] objArr) {
        f = (h + 43) % 128;
        int i2 = bq().f.mainHeaderTextColor;
        int i3 = f + 3;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return Integer.valueOf(i2);
        }
        int i4 = 31 / 0;
        return Integer.valueOf(i2);
    }

    static int av() {
        f = (h + 113) % 128;
        int i2 = bq().f.sectionHeaderTextColor;
        f = (h + 97) % 128;
        return i2;
    }

    static int at() {
        int i2;
        int i3 = h + 13;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().f.fieldLabelTextColor;
            int i4 = 7 / 0;
        } else {
            i2 = bq().f.fieldLabelTextColor;
        }
        int i5 = f + 27;
        h = i5 % 128;
        if (i5 % 2 != 0) {
            int i6 = 21 / 0;
        }
        return i2;
    }

    private static int bW() {
        h = (f + 65) % 128;
        int i2 = bq().f.fieldValueTextColor;
        f = (h + 11) % 128;
        return i2;
    }

    private static /* synthetic */ Object j(Object[] objArr) {
        int iB;
        int i2 = f + 123;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            iB = b(bq().f.inputFieldTextColor, bW());
            int i3 = 28 / 0;
        } else {
            iB = b(bq().f.inputFieldTextColor, bW());
        }
        int i4 = h + 79;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            return Integer.valueOf(iB);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int c(Context context) {
        h = (f + 83) % 128;
        int iB = b(bq().f.inputFieldPlaceholderTextColor, dp.d(dp.e(context, ((Integer) b(gj.AnonymousClass19.a(), -1969056405, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1969056421)).intValue()), 102));
        f = (h + 63) % 128;
        return iB;
    }

    static int aB() {
        f = (h + 5) % 128;
        int i2 = bq().f.inputFieldBackgroundColor;
        h = (f + 51) % 128;
        return i2;
    }

    static int aA() {
        f = (h + 75) % 128;
        int i2 = bq().f.inputFieldBorderColor;
        int i3 = f + 89;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return i2;
        }
        throw null;
    }

    static int ax() {
        int i2 = h + 105;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().f.scrollIndicatorBorderColor;
        }
        int i3 = bq().f.scrollIndicatorBorderColor;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int ay() {
        f = (h + 125) % 128;
        int i2 = bq().f.scrollIndicatorBackgroundNormalColor;
        int i3 = h + 79;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    static int az() {
        h = (f + 43) % 128;
        int i2 = bq().f.scrollIndicatorBackgroundHighlightColor;
        h = (f + 73) % 128;
        return i2;
    }

    static int aC() {
        int i2 = h + 31;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().f.scrollIndicatorForegroundNormalColor;
        }
        int i3 = 89 / 0;
        return bq().f.scrollIndicatorForegroundNormalColor;
    }

    private static int bY() {
        h = (f + 57) % 128;
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.i.selectionScreenBackgroundColors)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        h = (f + 61) % 128;
        return iIntValue;
    }

    private static int bX() {
        f = (h + 119) % 128;
        int i2 = bq().i.selectionScreenForegroundColor;
        f = (h + 23) % 128;
        return i2;
    }

    private static /* synthetic */ Object c(Object[] objArr) {
        int i2;
        int i3 = h + 75;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().i.reviewScreenForegroundColor;
            int i4 = 72 / 0;
        } else {
            i2 = bq().i.reviewScreenForegroundColor;
        }
        h = (f + 95) % 128;
        return Integer.valueOf(i2);
    }

    private static int bV() {
        int i2 = f + 117;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().i.captureScreenForegroundColor;
        }
        int i3 = bq().i.captureScreenForegroundColor;
        throw null;
    }

    private static int cc() {
        f = (h + 45) % 128;
        int i2 = bq().i.captureScreenFocusMessageTextColor;
        int i3 = f + 11;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return i2;
        }
        throw null;
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        h = (f + 9) % 128;
        int i2 = bq().i.reviewScreenTextBackgroundColor;
        int i3 = h + 51;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return Integer.valueOf(i2);
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int aG() {
        int i2 = h + 21;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().i.reviewScreenTextBackgroundBorderColor;
        }
        int i3 = 48 / 0;
        return bq().i.reviewScreenTextBackgroundBorderColor;
    }

    static int aE() {
        int i2 = f + 103;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return bq().i.captureScreenTextBackgroundColor;
        }
        int i3 = 33 / 0;
        return bq().i.captureScreenTextBackgroundColor;
    }

    static int aJ() {
        int i2 = h + 43;
        f = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int i3 = bq().i.captureScreenTextBackgroundBorderColor;
            throw null;
        }
        int i4 = bq().i.captureScreenTextBackgroundBorderColor;
        int i5 = h + 77;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        obj.hashCode();
        throw null;
    }

    private static int bZ() {
        f = (h + 107) % 128;
        int iIntValue = ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(FaceTecSDK.a.i.captureScreenBackgroundColor)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
        int i2 = h + 23;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return iIntValue;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static int cd() {
        int i2 = h + 95;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().i.captureFrameStrokeColor;
        }
        int i3 = 56 / 0;
        return bq().i.captureFrameStrokeColor;
    }

    private static int e(int i2, int i3) {
        if (i2 != 0) {
            h = (f + 69) % 128;
            return i2;
        }
        h = (f + 63) % 128;
        return i3;
    }

    static int aI() {
        int i2 = h + 29;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return b(bq().j.brandingImage, FaceTecSDK.a.j.brandingImage);
        }
        int i3 = 39 / 0;
        return b(bq().j.brandingImage, FaceTecSDK.a.j.brandingImage);
    }

    static int aL() {
        f = (h + 31) % 128;
        int iB = b(bq().i.inactiveTorchButtonImage, FaceTecSDK.a.i.inactiveTorchButtonImage);
        h = (f + 71) % 128;
        return iB;
    }

    static int aH() {
        h = (f + 63) % 128;
        int iB = b(bq().i.activeTorchButtonImage, FaceTecSDK.a.i.activeTorchButtonImage);
        f = (h + 121) % 128;
        return iB;
    }

    static int a(Context context) {
        h = (f + 47) % 128;
        int iB = b(bq().i.faceMatchToIDBrandingImage, FaceTecSDK.a.i.faceMatchToIDBrandingImage);
        if (iB == 0) {
            int i2 = f + 65;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                iB = dp.a(context).getIdentifier("facetec_face_match_to_id_branding_logo", "drawable", context.getPackageName());
            } else {
                dp.a(context).getIdentifier("facetec_face_match_to_id_branding_logo", "drawable", context.getPackageName());
                throw null;
            }
        }
        return iB == 0 ? R.drawable.facetec_internal_id_scan_watermark : iB;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static int b(android.content.Context r3) {
        /*
            int r0 = com.facetec.sdk.dm.f
            int r0 = r0 + 35
            int r1 = r0 % 128
            com.facetec.sdk.dm.h = r1
            int r0 = r0 % 2
            if (r0 == 0) goto L15
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            boolean r0 = r0.b
            if (r0 == 0) goto L13
            goto L1b
        L13:
            r3 = 1
            goto L4b
        L15:
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            boolean r0 = r0.b
            if (r0 == 0) goto L4a
        L1b:
            com.facetec.sdk.FaceTecCustomization r0 = bq()
            com.facetec.sdk.FaceTecIDScanCustomization r0 = r0.i
            int r0 = r0.standaloneIDScanWatermark
            com.facetec.sdk.FaceTecCustomization r1 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecIDScanCustomization r1 = r1.i
            int r1 = r1.standaloneIDScanWatermark
            int r0 = b(r0, r1)
            if (r0 != 0) goto L48
            int r0 = com.facetec.sdk.dm.f
            int r0 = r0 + 37
            int r0 = r0 % 128
            com.facetec.sdk.dm.h = r0
            android.content.res.Resources r0 = com.facetec.sdk.dp.a(r3)
            java.lang.String r1 = "drawable"
            java.lang.String r3 = r3.getPackageName()
            java.lang.String r2 = "facetec_standalone_id_scan_watermark"
            int r3 = r0.getIdentifier(r2, r1, r3)
            goto L4b
        L48:
            r3 = r0
            goto L4b
        L4a:
            r3 = 0
        L4b:
            if (r3 != 0) goto L57
            int r3 = com.facetec.sdk.dm.h
            int r3 = r3 + 107
            int r3 = r3 % 128
            com.facetec.sdk.dm.f = r3
            int r3 = com.facetec.sdk.R.drawable.facetec_internal_id_scan_watermark
        L57:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.b(android.content.Context):int");
    }

    static int aK() {
        int i2 = f + 65;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return b(bq().i.selectionScreenDocumentImage, FaceTecSDK.a.i.selectionScreenDocumentImage);
        }
        b(bq().i.selectionScreenDocumentImage, FaceTecSDK.a.i.selectionScreenDocumentImage);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int aQ() {
        h = (f + 17) % 128;
        int iE = e(bq().m.customAnimation, FaceTecSDK.a.m.customAnimation);
        int i2 = f + 37;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return iE;
        }
        throw null;
    }

    static int aM() {
        h = (f + 125) % 128;
        int iE = e(bq().m.customAnimationImage, FaceTecSDK.a.m.customAnimationImage);
        h = (f + 93) % 128;
        return iE;
    }

    static int aO() {
        int i2 = h + 69;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return b(bq().f.customScrollIndicatorAnimation, FaceTecSDK.a.f.customScrollIndicatorAnimation);
        }
        b(bq().f.customScrollIndicatorAnimation, FaceTecSDK.a.f.customScrollIndicatorAnimation);
        throw null;
    }

    private static /* synthetic */ Object s(Object[] objArr) {
        int i2 = h + 113;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return Integer.valueOf(b(bq().h.customActivityIndicatorImage, FaceTecSDK.a.h.customActivityIndicatorImage));
        }
        b(bq().h.customActivityIndicatorImage, FaceTecSDK.a.h.customActivityIndicatorImage);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int aV() {
        int i2 = h + 9;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return b(bq().h.resultAnimationSuccessBackgroundImage, FaceTecSDK.a.h.resultAnimationSuccessBackgroundImage);
        }
        int i3 = 97 / 0;
        return b(bq().h.resultAnimationSuccessBackgroundImage, FaceTecSDK.a.h.resultAnimationSuccessBackgroundImage);
    }

    static int aT() {
        int iB;
        int i2 = h + 111;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            iB = b(bq().h.resultAnimationUnsuccessBackgroundImage, FaceTecSDK.a.h.resultAnimationUnsuccessBackgroundImage);
            int i3 = 57 / 0;
        } else {
            iB = b(bq().h.resultAnimationUnsuccessBackgroundImage, FaceTecSDK.a.h.resultAnimationUnsuccessBackgroundImage);
        }
        f = (h + 11) % 128;
        return iB;
    }

    private static /* synthetic */ Object e(Object[] objArr) {
        h = (f + 39) % 128;
        int iB = b(bq().g.retryScreenIdealImage, FaceTecSDK.a.g.retryScreenIdealImage);
        if (iB == 0) {
            int i2 = f + 91;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                iB = R.drawable.facetec_ideal_pose_image;
            } else {
                int i3 = R.drawable.facetec_ideal_pose_image;
                throw null;
            }
        }
        return Integer.valueOf(iB);
    }

    static int aS() {
        h = (f + 59) % 128;
        int iB = b(FaceTecSDK.a.g.cameraPermissionsScreenImage, R.drawable.facetec_camera);
        f = (h + 113) % 128;
        return iB;
    }

    private static /* synthetic */ Object k(Object[] objArr) {
        h = (f + 11) % 128;
        int iB = b(bq().i.additionalReviewScreenImage, R.drawable.facetec_review);
        int i2 = h + 59;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return Integer.valueOf(iB);
        }
        throw null;
    }

    static int aX() {
        int i2 = f + 25;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return b(bq().i.idFeedbackScreenFlipIDFrontImage, R.drawable.facetec_internal_id_card_front);
        }
        b(bq().i.idFeedbackScreenFlipIDFrontImage, R.drawable.facetec_internal_id_card_front);
        throw null;
    }

    private static /* synthetic */ Object f(Object[] objArr) {
        int i2 = f + 3;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return Integer.valueOf(b(bq().i.idFeedbackScreenFlipIDBackImage, R.drawable.facetec_internal_id_card_back));
        }
        b(bq().i.idFeedbackScreenFlipIDBackImage, R.drawable.facetec_internal_id_card_back);
        throw null;
    }

    static int d(Context context) {
        int i2 = h + 81;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return dp.e(context, bZ());
        }
        dp.e(context, bZ());
        throw null;
    }

    private static /* synthetic */ Object v(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i2 = h + 123;
        f = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            dp.e(context, bH());
            throw null;
        }
        int iE = dp.e(context, bH());
        int i3 = f + 39;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return Integer.valueOf(iE);
        }
        obj.hashCode();
        throw null;
    }

    static void e(View view) {
        int i2 = h + 63;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int iBI = bI();
            int i3 = AnonymousClass5.b[dp.c(view.getContext(), iBI).ordinal()];
            if (i3 == 1) {
                view.setBackgroundResource(iBI);
                h = (f + 49) % 128;
                return;
            } else {
                if (i3 != 2) {
                    return;
                }
                view.setBackgroundColor(iBI);
                return;
            }
        }
        int i4 = AnonymousClass5.b[dp.c(view.getContext(), bI()).ordinal()];
        throw null;
    }

    static void c(TextView textView) {
        f = (h + 97) % 128;
        textView.getContext();
        dp.e(textView, bE());
        f = (h + 29) % 128;
    }

    static int h(Context context) {
        f = (h + 69) % 128;
        int iB = b(dp.e(context, bD()), ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue());
        h = (f + 21) % 128;
        return iB;
    }

    static int f(Context context) {
        int i2 = f + 31;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return b(dp.e(context, bB()), ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue());
        }
        b(dp.e(context, bB()), ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue());
        throw null;
    }

    static int j(Context context) {
        int iB;
        int i2 = f + 65;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            iB = b(dp.e(context, bA()), ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue());
            int i3 = 53 / 0;
        } else {
            iB = b(dp.e(context, bA()), ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue());
        }
        int i4 = f + 97;
        h = i4 % 128;
        if (i4 % 2 == 0) {
            return iB;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int i(Context context) {
        h = (f + 29) % 128;
        int iB = b(dp.e(context, bC()), ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue());
        int i2 = h + 101;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return iB;
        }
        throw null;
    }

    private static /* synthetic */ Object n(Object[] objArr) {
        View view = (View) objArr[0];
        h = (f + 81) % 128;
        int iU = U();
        int i2 = AnonymousClass5.b[dp.c(view.getContext(), iU).ordinal()];
        Object obj = null;
        if (i2 == 1) {
            view.setBackgroundColor(ContextCompat.getColor(view.getContext(), iU));
            return null;
        }
        if (i2 == 2) {
            view.setBackgroundColor(iU);
            return null;
        }
        view.setBackgroundColor(0);
        int i3 = f + 17;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return null;
        }
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0027, code lost:
    
        if (r4 != 2) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0040, code lost:
    
        if (r4 != 2) goto L31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x0042, code lost:
    
        r6.setBackgroundColor(0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0045, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0046, code lost:
    
        r6.setBackgroundColor(r0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0049, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0058 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0059  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void d(android.view.View r6) {
        /*
            int r0 = com.facetec.sdk.dm.h
            int r0 = r0 + 77
            int r1 = r0 % 128
            com.facetec.sdk.dm.f = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 0
            r3 = 1
            if (r0 != 0) goto L2a
            int r0 = X()
            int[] r4 = com.facetec.sdk.dm.AnonymousClass5.b
            android.content.Context r5 = r6.getContext()
            com.facetec.sdk.dp$d r5 = com.facetec.sdk.dp.c(r5, r0)
            int r5 = r5.ordinal()
            r4 = r4[r5]
            r5 = 34
            int r5 = r5 / r2
            if (r4 == r3) goto L4a
            if (r4 == r1) goto L46
            goto L42
        L2a:
            int r0 = X()
            int[] r4 = com.facetec.sdk.dm.AnonymousClass5.b
            android.content.Context r5 = r6.getContext()
            com.facetec.sdk.dp$d r5 = com.facetec.sdk.dp.c(r5, r0)
            int r5 = r5.ordinal()
            r4 = r4[r5]
            if (r4 == r3) goto L4a
            if (r4 == r1) goto L46
        L42:
            r6.setBackgroundColor(r2)
            return
        L46:
            r6.setBackgroundColor(r0)
            return
        L4a:
            r6.setBackgroundResource(r0)
            int r6 = com.facetec.sdk.dm.f
            int r6 = r6 + 45
            int r0 = r6 % 128
            com.facetec.sdk.dm.h = r0
            int r6 = r6 % r1
            if (r6 != 0) goto L59
            return
        L59:
            r6 = 0
            r6.hashCode()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.d(android.view.View):void");
    }

    static void c(View view) {
        int i2 = h + 121;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            int iBS = bS();
            int i3 = AnonymousClass5.b[dp.c(view.getContext(), iBS).ordinal()];
            if (i3 == 1) {
                view.setBackgroundResource(iBS);
                return;
            } else if (i3 == 2) {
                view.setBackgroundColor(iBS);
                f = (h + 31) % 128;
                return;
            } else {
                view.setBackgroundColor(0);
                return;
            }
        }
        int i4 = AnonymousClass5.b[dp.c(view.getContext(), bS()).ordinal()];
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void a(View view) {
        int i2 = f + 33;
        h = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            int iBw = bw();
            int i3 = AnonymousClass5.b[dp.c(view.getContext(), iBw).ordinal()];
            if (i3 != 1) {
                if (i3 == 2) {
                    view.setBackgroundColor(iBw);
                    return;
                } else {
                    view.setBackgroundColor(0);
                    return;
                }
            }
            view.setBackgroundResource(iBw);
            int i4 = h + 37;
            f = i4 % 128;
            if (i4 % 2 == 0) {
                throw null;
            }
            return;
        }
        int i5 = AnonymousClass5.b[dp.c(view.getContext(), bw()).ordinal()];
        obj.hashCode();
        throw null;
    }

    static int n(Context context) {
        int iE;
        int i2;
        int i3 = f + 125;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            iE = dp.e(context, bF());
            i2 = 25158;
        } else {
            iE = dp.e(context, bF());
            i2 = 255;
        }
        int iD = dp.d(iE, i2);
        h = (f + 5) % 128;
        return iD;
    }

    static int k(Context context) {
        int i2 = f + 43;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return dp.e(context, ((Integer) b(gj.AnonymousClass19.a(), 476507855, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -476507847)).intValue());
        }
        dp.e(context, ((Integer) b(gj.AnonymousClass19.a(), 476507855, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -476507847)).intValue());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int m(Context context) {
        f = (h + 45) % 128;
        int iD = dp.d(dp.e(context, bI()), 255);
        f = (h + 105) % 128;
        return iD;
    }

    private static /* synthetic */ Object y(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i2 = h + 77;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return Integer.valueOf(dp.e(context, bK()));
        }
        dp.e(context, bK());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int o(Context context) {
        int i2 = f + 43;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int iE = dp.e(context, bM());
            h = (f + 59) % 128;
            return iE;
        }
        dp.e(context, bM());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int r(Context context) {
        int i2 = f + 103;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            dp.e(context, bR());
            throw null;
        }
        int iE = dp.e(context, bR());
        f = (h + 15) % 128;
        return iE;
    }

    static int t(Context context) {
        int i2 = f + 71;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return dp.e(context, bT());
        }
        dp.e(context, bT());
        throw null;
    }

    static int q(Context context) {
        int i2 = h + 29;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return dp.e(context, bJ());
        }
        dp.e(context, bJ());
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int p(Context context) {
        int i2 = h + 63;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return dp.e(context, ((Integer) b(gj.AnonymousClass19.a(), -1649048056, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1649048093)).intValue());
        }
        int i3 = 31 / 0;
        return dp.e(context, ((Integer) b(gj.AnonymousClass19.a(), -1649048056, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1649048093)).intValue());
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x0037, code lost:
    
        if ((!(r1 instanceof android.graphics.drawable.ShapeDrawable)) != true) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0044, code lost:
    
        if ((r1 instanceof android.graphics.drawable.ShapeDrawable) != false) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0046, code lost:
    
        ((android.graphics.drawable.ShapeDrawable) r1).getPaint().setAlpha(255);
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0050, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0053, code lost:
    
        if ((r1 instanceof android.graphics.drawable.GradientDrawable) == false) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x005b, code lost:
    
        return d(r6, (android.graphics.drawable.GradientDrawable) r1);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x005e, code lost:
    
        if ((r1 instanceof android.graphics.drawable.ColorDrawable) == false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0060, code lost:
    
        r1.setAlpha(255);
        r6 = com.facetec.sdk.dm.f + 9;
        com.facetec.sdk.dm.h = r6 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x006d, code lost:
    
        if ((r6 % 2) != 0) goto L56;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x006f, code lost:
    
        return r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0071, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static android.graphics.drawable.Drawable s(android.content.Context r6) {
        /*
            int r0 = X()
            int[] r1 = com.facetec.sdk.dm.AnonymousClass5.b
            com.facetec.sdk.dp$d r2 = com.facetec.sdk.dp.c(r6, r0)
            int r2 = r2.ordinal()
            r1 = r1[r2]
            r2 = 255(0xff, float:3.57E-43)
            r3 = 1
            if (r1 == r3) goto L16
            goto L72
        L16:
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r6, r0)
            if (r1 == 0) goto L87
            int r1 = com.facetec.sdk.dm.f
            int r1 = r1 + 71
            int r4 = r1 % 128
            com.facetec.sdk.dm.h = r4
            int r1 = r1 % 2
            if (r1 == 0) goto L3a
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r6, r0)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r4 = r1 instanceof android.graphics.drawable.ShapeDrawable
            r5 = 80
            int r5 = r5 / 0
            r4 = r4 ^ r3
            if (r4 == r3) goto L51
            goto L46
        L3a:
            android.graphics.drawable.Drawable r1 = androidx.core.content.ContextCompat.getDrawable(r6, r0)
            android.graphics.drawable.Drawable r1 = r1.mutate()
            boolean r3 = r1 instanceof android.graphics.drawable.ShapeDrawable
            if (r3 == 0) goto L51
        L46:
            r6 = r1
            android.graphics.drawable.ShapeDrawable r6 = (android.graphics.drawable.ShapeDrawable) r6
            android.graphics.Paint r6 = r6.getPaint()
            r6.setAlpha(r2)
            return r1
        L51:
            boolean r3 = r1 instanceof android.graphics.drawable.GradientDrawable
            if (r3 == 0) goto L5c
            android.graphics.drawable.GradientDrawable r1 = (android.graphics.drawable.GradientDrawable) r1
            android.graphics.drawable.GradientDrawable r6 = d(r6, r1)
            return r6
        L5c:
            boolean r6 = r1 instanceof android.graphics.drawable.ColorDrawable
            if (r6 == 0) goto L72
            r1.setAlpha(r2)
            int r6 = com.facetec.sdk.dm.f
            int r6 = r6 + 9
            int r0 = r6 % 128
            com.facetec.sdk.dm.h = r0
            int r6 = r6 % 2
            if (r6 != 0) goto L70
            return r1
        L70:
            r6 = 0
            throw r6
        L72:
            android.graphics.drawable.GradientDrawable r6 = new android.graphics.drawable.GradientDrawable
            r6.<init>()
            int r0 = com.facetec.sdk.dp.d(r0, r2)
            r6.setColor(r0)
            int r0 = com.facetec.sdk.dm.h
            int r0 = r0 + 45
            int r0 = r0 % 128
            com.facetec.sdk.dm.f = r0
            return r6
        L87:
            android.graphics.drawable.GradientDrawable r1 = new android.graphics.drawable.GradientDrawable
            r1.<init>()
            int r6 = androidx.core.content.ContextCompat.getColor(r6, r0)
            int r6 = com.facetec.sdk.dp.d(r6, r2)
            r1.setColor(r6)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.s(android.content.Context):android.graphics.drawable.Drawable");
    }

    static int aW() {
        int i2 = h + 37;
        f = i2 % 128;
        return i2 % 2 == 0 ? 602 : 255;
    }

    static void i(View view) {
        int i2 = h + 113;
        f = i2 % 128;
        Object obj = null;
        if (i2 % 2 != 0) {
            b(gj.AnonymousClass19.a(), -1818774409, gj.AnonymousClass19.a(), new Object[]{view, Integer.valueOf(by())}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1818774431);
            int i3 = h + 69;
            f = i3 % 128;
            if (i3 % 2 != 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        b(gj.AnonymousClass19.a(), -1818774409, gj.AnonymousClass19.a(), new Object[]{view, Integer.valueOf(by())}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1818774431);
        throw null;
    }

    static void d(TextView textView) {
        int i2 = h + 119;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            dp.e(textView, S());
            h = (f + 27) % 128;
        } else {
            dp.e(textView, S());
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void b(android.widget.ProgressBar r5, android.graphics.drawable.Drawable r6) {
        /*
            int r0 = com.facetec.sdk.dm.h
            int r0 = r0 + 99
            int r1 = r0 % 128
            com.facetec.sdk.dm.f = r1
            r1 = 2
            int r0 = r0 % r1
            r2 = 1
            if (r0 != 0) goto L2a
            int r0 = bL()
            int[] r3 = com.facetec.sdk.dm.AnonymousClass5.b
            android.content.Context r4 = r5.getContext()
            com.facetec.sdk.dp$d r4 = com.facetec.sdk.dp.c(r4, r0)
            int r4 = r4.ordinal()
            r3 = r3[r4]
            r4 = 79
            int r4 = r4 / 0
            if (r3 == r2) goto L49
            if (r3 == r1) goto L43
            goto L48
        L2a:
            int r0 = bL()
            int[] r3 = com.facetec.sdk.dm.AnonymousClass5.b
            android.content.Context r4 = r5.getContext()
            com.facetec.sdk.dp$d r4 = com.facetec.sdk.dp.c(r4, r0)
            int r4 = r4.ordinal()
            r3 = r3[r4]
            if (r3 == r2) goto L49
            if (r3 == r1) goto L43
            goto L48
        L43:
            android.graphics.drawable.GradientDrawable r6 = (android.graphics.drawable.GradientDrawable) r6
            r6.setColor(r0)
        L48:
            return
        L49:
            android.graphics.drawable.GradientDrawable r6 = (android.graphics.drawable.GradientDrawable) r6
            android.content.Context r5 = r5.getContext()
            int r5 = androidx.core.content.ContextCompat.getColor(r5, r0)
            r6.setColor(r5)
            int r5 = com.facetec.sdk.dm.f
            int r5 = r5 + 59
            int r6 = r5 % 128
            com.facetec.sdk.dm.h = r6
            int r5 = r5 % r1
            if (r5 != 0) goto L62
            return
        L62:
            r5 = 0
            r5.hashCode()
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.b(android.widget.ProgressBar, android.graphics.drawable.Drawable):void");
    }

    static void b(ProgressBar progressBar, Drawable drawable, Drawable drawable2) {
        f = (h + 93) % 128;
        int iBO = bO();
        int i2 = AnonymousClass5.b[dp.c(progressBar.getContext(), iBO).ordinal()];
        if (i2 == 1) {
            ((GradientDrawable) drawable).setColor(ContextCompat.getColor(progressBar.getContext(), iBO));
            ((GradientDrawable) drawable2).setColor(dp.a(ContextCompat.getColor(progressBar.getContext(), iBO)));
            f = (h + 49) % 128;
            return;
        }
        if (i2 != 2) {
            return;
        }
        ((GradientDrawable) drawable).setColor(iBO);
        ((GradientDrawable) drawable2).setColor(dp.a(iBO));
    }

    static void a(TextView textView) {
        int i2 = h + 125;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            dp.e(textView, bP());
        } else {
            dp.e(textView, bP());
            throw null;
        }
    }

    static void h(View view) {
        f = (h + 117) % 128;
        b(gj.AnonymousClass19.a(), -1818774409, gj.AnonymousClass19.a(), new Object[]{view, Integer.valueOf(bY())}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1818774431);
        int i2 = h + 95;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 99 / 0;
        }
    }

    static void e(TextView textView) {
        h = (f + 53) % 128;
        dp.e(textView, bX());
        int i2 = h + 71;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void g(TextView textView) {
        f = (h + 37) % 128;
        dp.e(textView, bV());
        f = (h + 121) % 128;
    }

    static void i(TextView textView) {
        h = (f + 83) % 128;
        dp.e(textView, cc());
        int i2 = h + 85;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 34 / 0;
        }
    }

    static GradientDrawable x(Context context) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        int iBQ = bQ();
        int i2 = AnonymousClass5.b[dp.c(context, iBQ).ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                gradientDrawable.setColor(iBQ);
            }
        } else if (!(ContextCompat.getDrawable(context, iBQ) instanceof GradientDrawable)) {
            gradientDrawable.setColor(ContextCompat.getColor(context, iBQ));
        } else {
            h = (f + 55) % 128;
            gradientDrawable = (GradientDrawable) ContextCompat.getDrawable(context, iBQ);
        }
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(ay.d((int) (bz() * b())));
        }
        int i3 = f + 125;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return gradientDrawable;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0065 A[PHI: r0
      0x0065: PHI (r0v8 java.lang.String) = (r0v7 java.lang.String), (r0v10 java.lang.String) binds: [B:54:0x0063, B:51:0x0056] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String c(boolean r5, boolean r6) {
        /*
            com.facetec.sdk.FaceTecCustomization r0 = com.facetec.sdk.FaceTecSDK.a
            com.facetec.sdk.FaceTecGuidanceCustomization r0 = r0.g
            java.lang.String r0 = r0.readyScreenHeaderAttributedString
            boolean r1 = r0.isEmpty()
            r2 = 0
            java.lang.String r3 = "\n"
            if (r1 != 0) goto L33
            int r1 = com.facetec.sdk.dm.f
            int r1 = r1 + 75
            int r4 = r1 % 128
            com.facetec.sdk.dm.h = r4
            int r1 = r1 % 2
            if (r1 == 0) goto L25
            boolean r1 = r0.contains(r3)
            r4 = 19
            int r4 = r4 / r2
            if (r1 == 0) goto L33
            goto L2b
        L25:
            boolean r1 = r0.contains(r3)
            if (r1 == 0) goto L33
        L2b:
            int r1 = r0.indexOf(r3)
            java.lang.String r0 = r0.substring(r2, r1)
        L33:
            if (r6 != 0) goto L6d
            boolean r6 = r0.isEmpty()
            if (r6 == 0) goto L6d
            int r6 = com.facetec.sdk.dm.h
            int r6 = r6 + 51
            int r0 = r6 % 128
            com.facetec.sdk.dm.f = r0
            int r6 = r6 % 2
            if (r6 != 0) goto L59
            int r6 = com.facetec.sdk.R.string.FaceTec_instructions_header_ready_1
            java.lang.String r0 = com.facetec.sdk.dl.d(r6)
            boolean r6 = r0.contains(r3)
            r1 = 10
            int r1 = r1 / r2
            r6 = r6 ^ 1
            if (r6 == 0) goto L65
            goto L6d
        L59:
            int r6 = com.facetec.sdk.R.string.FaceTec_instructions_header_ready_1
            java.lang.String r0 = com.facetec.sdk.dl.d(r6)
            boolean r6 = r0.contains(r3)
            if (r6 == 0) goto L6d
        L65:
            int r6 = r0.indexOf(r3)
            java.lang.String r0 = r0.substring(r2, r6)
        L6d:
            if (r5 == 0) goto L89
            com.facetec.sdk.FaceTecCustomization r5 = com.facetec.sdk.FaceTecSDK.a
            boolean r5 = r5.e
            if (r5 != 0) goto L89
            int r5 = r0.length()
            r6 = 30
            if (r5 <= r6) goto L89
            int r5 = com.facetec.sdk.dm.h
            int r5 = r5 + 35
            int r5 = r5 % 128
            com.facetec.sdk.dm.f = r5
            java.lang.String r0 = r0.substring(r2, r6)
        L89:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.c(boolean, boolean):java.lang.String");
    }

    static String b(boolean z, boolean z2) {
        h = (f + 65) % 128;
        String strD = FaceTecSDK.a.g.readyScreenHeaderAttributedString;
        if (!strD.isEmpty()) {
            f = (h + 109) % 128;
            if (strD.contains(Global.NEWLINE)) {
                strD = strD.substring(strD.indexOf(Global.NEWLINE) + 1);
            }
        }
        if (!z2) {
            f = (h + 111) % 128;
            if (strD.isEmpty()) {
                f = (h + 53) % 128;
                strD = dl.d(R.string.FaceTec_instructions_header_ready_2);
                if (strD.contains(Global.NEWLINE)) {
                    h = (f + 103) % 128;
                    strD = strD.substring(strD.indexOf(Global.NEWLINE) + 1);
                }
            }
        }
        if ((!z) || FaceTecSDK.a.e) {
            return strD;
        }
        f = (h + 77) % 128;
        if (strD.length() <= 30) {
            return strD;
        }
        f = (h + 71) % 128;
        return strD.substring(0, 30);
    }

    static String a(boolean z, boolean z2) {
        String strSubstring = FaceTecSDK.a.g.readyScreenSubtextAttributedString;
        if (!strSubstring.isEmpty()) {
            f = (h + 83) % 128;
            if (strSubstring.contains(Global.NEWLINE)) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(Global.NEWLINE));
            }
        }
        if (!z2 && strSubstring.isEmpty()) {
            int i2 = h + 121;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                dl.d(R.string.FaceTec_instructions_message_ready_1).contains(Global.NEWLINE);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            strSubstring = dl.d(R.string.FaceTec_instructions_message_ready_1);
            if (strSubstring.contains(Global.NEWLINE)) {
                strSubstring = strSubstring.substring(0, strSubstring.indexOf(Global.NEWLINE));
            }
        }
        if (z) {
            h = (f + 67) % 128;
            if (!FaceTecSDK.a.e) {
                f = (h + 81) % 128;
                if (strSubstring.length() > 50) {
                    strSubstring = strSubstring.substring(0, 50);
                }
            }
        }
        f = (h + 107) % 128;
        return strSubstring;
    }

    static String e(boolean z, boolean z2) {
        String strD = FaceTecSDK.a.g.readyScreenSubtextAttributedString;
        if (!strD.isEmpty() && strD.contains(Global.NEWLINE)) {
            strD = strD.substring(strD.indexOf(Global.NEWLINE) + 1);
        }
        if (!z2 && !(!strD.isEmpty())) {
            strD = dl.d(R.string.FaceTec_instructions_message_ready_2);
            if (strD.contains(Global.NEWLINE)) {
                strD = strD.substring(strD.indexOf(Global.NEWLINE) + 1);
            }
        }
        if (!z || FaceTecSDK.a.e) {
            return strD;
        }
        int i2 = f + 11;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            if (strD.length() <= 101) {
                return strD;
            }
        } else if (strD.length() <= 50) {
            return strD;
        }
        int i3 = h + 59;
        f = i3 % 128;
        String strSubstring = i3 % 2 == 0 ? strD.substring(1, 8) : strD.substring(0, 50);
        f = (h + 73) % 128;
        return strSubstring;
    }

    static String h(boolean z, boolean z2) {
        String strD = FaceTecSDK.a.g.retryScreenSubtextAttributedString;
        if (!z2 && strD.isEmpty()) {
            int i2 = f + 31;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                dl.d(R.string.FaceTec_retry_subheader_message);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            strD = dl.d(R.string.FaceTec_retry_subheader_message);
        }
        if (!z) {
            return strD;
        }
        h = (f + 11) % 128;
        if (FaceTecSDK.a.e) {
            return strD;
        }
        f = (h + 53) % 128;
        if (strD.length() <= 40) {
            return strD;
        }
        int i3 = h;
        f = (i3 + 23) % 128;
        int i4 = i3 + 109;
        f = i4 % 128;
        return i4 % 2 == 0 ? strD.substring(1, 29) : strD.substring(0, 40);
    }

    static String c(boolean z) {
        String strD = dl.d(R.string.FaceTec_retry_instruction_message_1);
        if (z && !FaceTecSDK.a.e && strD.length() > 40) {
            int i2 = f;
            h = (i2 + 57) % 128;
            h = (i2 + 97) % 128;
            int i3 = i2 + 21;
            h = i3 % 128;
            strD = i3 % 2 != 0 ? strD.substring(0, 79) : strD.substring(0, 40);
        }
        h = (f + 69) % 128;
        return strD;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String a(boolean r3) {
        /*
            int r0 = com.facetec.sdk.R.string.FaceTec_retry_instruction_message_2
            java.lang.String r0 = com.facetec.sdk.dl.d(r0)
            if (r3 == 0) goto L44
            com.facetec.sdk.FaceTecCustomization r3 = com.facetec.sdk.FaceTecSDK.a
            boolean r3 = r3.e
            if (r3 != 0) goto L44
            int r3 = com.facetec.sdk.dm.h
            int r3 = r3 + 85
            int r1 = r3 % 128
            com.facetec.sdk.dm.f = r1
            int r3 = r3 % 2
            r1 = 40
            if (r3 != 0) goto L25
            int r3 = r0.length()
            r2 = 66
            if (r3 <= r2) goto L44
            goto L2b
        L25:
            int r3 = r0.length()
            if (r3 <= r1) goto L44
        L2b:
            int r3 = com.facetec.sdk.dm.f
            int r3 = r3 + 27
            int r2 = r3 % 128
            com.facetec.sdk.dm.h = r2
            int r3 = r3 % 2
            r2 = 0
            if (r3 == 0) goto L3f
            r3 = 81
            java.lang.String r0 = r0.substring(r2, r3)
            goto L4c
        L3f:
            java.lang.String r0 = r0.substring(r2, r1)
            goto L4c
        L44:
            int r3 = com.facetec.sdk.dm.f
            int r3 = r3 + 63
            int r3 = r3 % 128
            com.facetec.sdk.dm.h = r3
        L4c:
            int r3 = com.facetec.sdk.dm.h
            int r3 = r3 + 5
            int r1 = r3 % 128
            com.facetec.sdk.dm.f = r1
            int r3 = r3 % 2
            if (r3 == 0) goto L59
            return r0
        L59:
            r3 = 0
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.a(boolean):java.lang.String");
    }

    static String d(boolean z) {
        String strD = dl.d(R.string.FaceTec_retry_ideal_image_label);
        if (!z) {
            return strD;
        }
        int i2 = f + 45;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            if (FaceTecSDK.a.e || strD.length() <= 21) {
                return strD;
            }
            f = (h + 17) % 128;
            return strD.substring(0, 21);
        }
        boolean z2 = FaceTecSDK.a.e;
        throw null;
    }

    static String aZ() {
        String strD = dl.d(R.string.FaceTec_retry_official_id_photo_subheader_message);
        if (FaceTecSDK.a.e) {
            return strD;
        }
        h = (f + 119) % 128;
        if (strD.length() <= 40) {
            return strD;
        }
        int i2 = f;
        h = (i2 + 1) % 128;
        h = (i2 + 27) % 128;
        return strD.substring(0, 40);
    }

    static String bb() {
        String strD;
        int i2 = h + 23;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            strD = dl.d(R.string.FaceTec_retry_official_id_photo_instruction_message);
            int i3 = 25 / 0;
        } else {
            strD = dl.d(R.string.FaceTec_retry_official_id_photo_instruction_message);
        }
        int i4 = h + 7;
        f = i4 % 128;
        if (i4 % 2 != 0) {
            return strD;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static String bc() {
        int i2 = f + 97;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            String strD = dl.d(R.string.FaceTec_retry_official_id_photo_ideal_image_label);
            if (FaceTecSDK.a.e) {
                return strD;
            }
            int i3 = f + 123;
            h = i3 % 128;
            if (i3 % 2 != 0) {
                if (strD.length() <= 16) {
                    return strD;
                }
            } else if (strD.length() <= 21) {
                return strD;
            }
            int i4 = h + 101;
            f = i4 % 128;
            return i4 % 2 == 0 ? strD.substring(0, 35) : strD.substring(0, 21);
        }
        dl.d(R.string.FaceTec_retry_official_id_photo_ideal_image_label);
        boolean z = FaceTecSDK.a.e;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static String bf() {
        h = (f + 37) % 128;
        String strD = dl.d(R.string.FaceTec_retry_official_id_photo_your_image_label);
        if (FaceTecSDK.a.e) {
            return strD;
        }
        int i2 = h + 49;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            if (strD.length() <= 66) {
                return strD;
            }
        } else if (strD.length() <= 21) {
            return strD;
        }
        int i3 = h + 1;
        f = i3 % 128;
        return i3 % 2 == 0 ? strD.substring(1, 26) : strD.substring(0, 21);
    }

    static int be() {
        f = (h + 87) % 128;
        int i2 = bq().i.idFeedbackScreenFlipIDToBackAnimation;
        int i3 = h + 39;
        f = i3 % 128;
        if (i3 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    static int bd() {
        int i2;
        int i3 = h + 31;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().i.additionalReviewScreenAnimation;
            int i4 = 44 / 0;
        } else {
            i2 = bq().i.additionalReviewScreenAnimation;
        }
        f = (h + 125) % 128;
        return i2;
    }

    static int bh() {
        int i2 = h + 3;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().i.customNFCStartingAnimation;
        }
        int i3 = bq().i.customNFCStartingAnimation;
        throw null;
    }

    private static /* synthetic */ Object g(Object[] objArr) {
        int i2 = h + 85;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return Integer.valueOf(bq().i.customNFCScanningAnimation);
        }
        int i3 = bq().i.customNFCScanningAnimation;
        throw null;
    }

    static int bi() {
        int i2 = h + 33;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = bq().i.customNFCCardStartingAnimation;
            throw null;
        }
        int i4 = bq().i.customNFCCardStartingAnimation;
        int i5 = h + 107;
        f = i5 % 128;
        if (i5 % 2 != 0) {
            return i4;
        }
        throw null;
    }

    static int bk() {
        int i2;
        int i3 = h + 13;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            i2 = bq().i.customNFCCardScanningAnimation;
            int i4 = 68 / 0;
        } else {
            i2 = bq().i.customNFCCardScanningAnimation;
        }
        int i5 = f + 43;
        h = i5 % 128;
        if (i5 % 2 == 0) {
            return i2;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int bg() {
        int i2 = h + 45;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return bq().i.customNFCSkipOrErrorAnimation;
        }
        int i3 = bq().i.customNFCSkipOrErrorAnimation;
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static int bl() {
        h = (f + 25) % 128;
        int i2 = bq().h.customActivityIndicatorAnimation;
        int i3 = f + 53;
        h = i3 % 128;
        if (i3 % 2 == 0) {
            return i2;
        }
        throw null;
    }

    static int bo() {
        h = (f + 79) % 128;
        int i2 = bq().h.customResultAnimationSuccess;
        int i3 = h + 113;
        f = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 73 / 0;
        }
        return i2;
    }

    private static /* synthetic */ Object t(Object[] objArr) {
        int i2 = f + 15;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return Integer.valueOf(bq().h.customResultAnimationUnsuccess);
        }
        int i3 = bq().h.customResultAnimationUnsuccess;
        throw null;
    }

    static float bp() {
        h = (f + 97) % 128;
        return Math.min(Math.max(FaceTecSDK.a.h.animationRelativeScale, 0.5f), 2.0f);
    }

    static String a(cz czVar) {
        String str;
        HashMap<cz, String> map = FaceTecCustomization.t;
        Object obj = null;
        if (map != null) {
            f = (h + 33) % 128;
            str = map.get(czVar);
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        int i2 = h + 59;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = AnonymousClass5.e[czVar.ordinal()];
            obj.hashCode();
            throw null;
        }
        switch (AnonymousClass5.e[czVar.ordinal()]) {
            case 1:
                return dl.d(R.string.FaceTec_result_idscan_unsuccess_message);
            case 2:
                return dl.d(R.string.FaceTec_result_idscan_retry_face_did_not_match_message);
            case 3:
                return dl.d(R.string.FaceTec_result_idscan_retry_id_not_fully_visible_message);
            case 4:
                return dl.d(R.string.FaceTec_result_idscan_retry_ocr_results_not_good_enough_message);
            case 5:
                return dl.d(R.string.FaceTec_result_idscan_retry_id_type_not_supported_message);
            case 6:
                return dl.d(R.string.FaceTec_result_idscan_retry_barcode_not_read_message);
            case 7:
            default:
                return str;
            case 8:
                return dl.d(R.string.FaceTec_result_idscan_skip_or_error_nfc_message);
            case 9:
                return dl.d(R.string.FaceTec_result_idscan_success_front_side_message);
            case 10:
                return dl.d(R.string.FaceTec_result_idscan_success_front_side_back_next_message);
            case 11:
                return dl.d(R.string.FaceTec_result_idscan_success_front_side_nfc_next_message);
            case 12:
                return dl.d(R.string.FaceTec_result_idscan_success_back_side_message);
            case 13:
                return dl.d(R.string.FaceTec_result_idscan_success_back_side_nfc_next_message);
            case 14:
                return dl.d(R.string.FaceTec_result_idscan_success_passport_message);
            case 15:
                return dl.d(R.string.FaceTec_result_idscan_success_passport_nfc_next_message);
            case 16:
                return dl.d(R.string.FaceTec_result_idscan_success_user_confirmation_message);
            case 17:
                return dl.d(R.string.FaceTec_result_idscan_success_nfc_message);
            case 18:
                return dl.d(R.string.FaceTec_result_idscan_success_additional_review_message);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static java.lang.String d(com.facetec.sdk.dt r3) {
        /*
            int r0 = com.facetec.sdk.dm.h
            int r0 = r0 + 7
            int r1 = r0 % 128
            com.facetec.sdk.dm.f = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L16
            java.util.HashMap<com.facetec.sdk.dt, java.lang.String> r0 = com.facetec.sdk.FaceTecCustomization.q
            r2 = 46
            int r2 = r2 / 0
            if (r0 == 0) goto L23
            goto L1a
        L16:
            java.util.HashMap<com.facetec.sdk.dt, java.lang.String> r0 = com.facetec.sdk.FaceTecCustomization.q
            if (r0 == 0) goto L23
        L1a:
            java.util.HashMap<com.facetec.sdk.dt, java.lang.String> r0 = com.facetec.sdk.FaceTecCustomization.q
            java.lang.Object r3 = r0.get(r3)
            java.lang.String r3 = (java.lang.String) r3
            goto L24
        L23:
            r3 = r1
        L24:
            int r0 = com.facetec.sdk.dm.h
            int r0 = r0 + 51
            int r2 = r0 % 128
            com.facetec.sdk.dm.f = r2
            int r0 = r0 % 2
            if (r0 == 0) goto L31
            return r3
        L31:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.dm.d(com.facetec.sdk.dt):java.lang.String");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.dm$5 */
    static final /* synthetic */ class AnonymousClass5 {
        static final /* synthetic */ int[] b;
        static final /* synthetic */ int[] d;
        static final /* synthetic */ int[] e;

        static {
            int[] iArr = new int[cc.values().length];
            d = iArr;
            try {
                iArr[cc.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                d[cc.STARTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                d[cc.SCANNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                d[cc.WEAK_CONNECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                d[cc.FINISHED_WITH_SUCCESS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                d[cc.FINISHED_WITH_ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                d[cc.SKIPPED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                d[cc.DISABLED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            int[] iArr2 = new int[cz.values().length];
            e = iArr2;
            try {
                iArr2[cz.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                e[cz.IDSCAN_RETRY_FACE_DID_NOT_MATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                e[cz.IDSCAN_RETRY_ID_NOT_FULLY_VISIBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                e[cz.IDSCAN_RETRY_OCR_RESULTS_NOT_GOOD_ENOUGH.ordinal()] = 4;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                e[cz.IDSCAN_RETRY_ID_TYPE_NOT_SUPPORTED.ordinal()] = 5;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                e[cz.IDSCAN_RETRY_BARCODE_NOT_READ.ordinal()] = 6;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                e[cz.IDSCAN_RETRY_USER_CONFIRMATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                e[cz.IDSCAN_SKIP_OR_ERROR_NFC.ordinal()] = 8;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_FRONT_SIDE.ordinal()] = 9;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_FRONT_SIDE_BACK_NEXT.ordinal()] = 10;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_FRONT_SIDE_NFC_NEXT.ordinal()] = 11;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_BACK_SIDE.ordinal()] = 12;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_BACK_SIDE_NFC_NEXT.ordinal()] = 13;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_PASSPORT.ordinal()] = 14;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_PASSPORT_NFC_NEXT.ordinal()] = 15;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_USER_CONFIRMATION.ordinal()] = 16;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_NFC.ordinal()] = 17;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                e[cz.IDSCAN_SUCCESS_ADDITIONAL_REVIEW.ordinal()] = 18;
            } catch (NoSuchFieldError unused26) {
            }
            int[] iArr3 = new int[dp.d.values().length];
            b = iArr3;
            try {
                iArr3[dp.d.RESOURCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                b[dp.d.COLOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused28) {
            }
        }
    }

    static boolean bm() {
        if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.DISABLED) {
            int i2 = h + 79;
            f = i2 % 128;
            if (i2 % 2 == 0) {
                FaceTecCancelButtonCustomization.ButtonLocation buttonLocation = FaceTecSDK.a.f123o.d;
                FaceTecCancelButtonCustomization.ButtonLocation buttonLocation2 = FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM;
                Object obj = null;
                obj.hashCode();
                throw null;
            }
            if (FaceTecSDK.a.f123o.d != FaceTecCancelButtonCustomization.ButtonLocation.CUSTOM) {
                return true;
            }
        }
        h = (f + 111) % 128;
        return false;
    }

    static void bt() {
        f = (h + 101) % 128;
        b(gj.AnonymousClass19.a(), -1814743289, gj.AnonymousClass19.a(), new Object[]{false}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1814743322);
        h(false);
        i(false);
        j(false);
        if (!FaceTecSDK.a.enableOfficialIDPhoto) {
            h = (f + 121) % 128;
            ca();
        }
        b(gj.AnonymousClass19.a(), -2139918444, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 2139918480);
        int i2 = h + 45;
        f = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 96 / 0;
        }
    }

    private static /* synthetic */ Object r(Object[] objArr) {
        boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
        f = (h + 5) % 128;
        String strC = c(false, zBooleanValue);
        String strB = b(false, zBooleanValue);
        if (strC.length() > 30) {
            d("Ready Screen Header Line 1");
        }
        if (strB.length() > 30) {
            d("Ready Screen Header Line 2");
        }
        int i2 = f + 77;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return null;
        }
        throw null;
    }

    static void h(boolean z) {
        String strA = a(false, z);
        String strE = e(false, z);
        if (strA.length() > 50) {
            d("Ready Screen Subtext Line 1");
            h = (f + 59) % 128;
        }
        if (strE.length() > 50) {
            int i2 = f + 103;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                d("Ready Screen Subtext Line 2");
            } else {
                d("Ready Screen Subtext Line 2");
                throw null;
            }
        }
    }

    static void i(boolean z) {
        String str = (String) b(gj.AnonymousClass19.a(), 372156401, gj.AnonymousClass19.a(), new Object[]{false, Boolean.valueOf(z)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -372156376);
        if (str.length() <= 30) {
            if (str.length() > 20) {
                a("Retry Screen Header");
                return;
            }
            return;
        }
        f = (h + 97) % 128;
        d("Retry Screen Header");
        int i2 = f + 69;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static void j(boolean z) {
        f = (h + 29) % 128;
        if (h(false, z).length() > 40) {
            d("Retry Screen Sub-Header Message");
        }
        int i2 = f + 89;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void ca() {
        h = (f + 45) % 128;
        String strC = c(false);
        String strA = a(false);
        String str = (String) b(gj.AnonymousClass19.a(), 1345253994, gj.AnonymousClass19.a(), new Object[]{false}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1345253982);
        if (strC != null && strC.length() > 40) {
            int i2 = f + 67;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                d("Retry Screen Instruction Message 1");
                int i3 = 51 / 0;
            } else {
                d("Retry Screen Instruction Message 1");
            }
        }
        if (strA != null && strA.length() > 40) {
            d("Retry Screen Instruction Message 2");
        }
        if (str == null || str.length() <= 40) {
            return;
        }
        d("Retry Screen Instruction Message 3");
        f = (h + 109) % 128;
    }

    private static /* synthetic */ Object p(Object[] objArr) {
        f = (h + 31) % 128;
        String str = (String) b(gj.AnonymousClass19.a(), -1728136911, gj.AnonymousClass19.a(), new Object[]{false}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1728136916);
        String strD = d(false);
        Object obj = null;
        if (str != null && str.length() > 21) {
            int i2 = f + 115;
            h = i2 % 128;
            if (i2 % 2 == 0) {
                d("Retry Screen Your Image Label");
            } else {
                d("Retry Screen Your Image Label");
                obj.hashCode();
                throw null;
            }
        }
        if (strD != null) {
            int i3 = h + 15;
            f = i3 % 128;
            if (i3 % 2 != 0 ? strD.length() > 21 : strD.length() > 92) {
                d("Retry Screen Ideal Image Label");
            }
        }
        int i4 = h + 77;
        f = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 27 / 0;
        }
        return null;
    }

    private static void a(String str) {
        f = (h + 43) % 128;
        at.a(String.format(Locale.getDefault(), "Your %s text has been configured to use more than %d characters.  %d or less characters is recommended for this text in order to render well on all devices and OS versions.", str, 20, 20));
        h = (f + 91) % 128;
    }

    private static void d(String str) {
        String str2;
        int i2 = f + 95;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            Locale locale = Locale.getDefault();
            Object[] objArr = new Object[0];
            objArr[1] = str;
            str2 = String.format(locale, "FaceTec SDK Text Customization Alert: Your text is too long for the %s text element to render correctly on a significant portion of supported devices. Please update this text string to short, concise text, based on our default text element for optimal User Experience and Success Rates. If you continue with too many characters, the FaceTec SDK will not show the excess characters, and this will likely impact User Experience and Success Rates. These character limitations must be in place to ensure compatibility with the 1,000,000+ Device/Model/Platform/Version/Screen Size/Camera Res combinations that FaceTec supports.", objArr);
        } else {
            str2 = String.format(Locale.getDefault(), "FaceTec SDK Text Customization Alert: Your text is too long for the %s text element to render correctly on a significant portion of supported devices. Please update this text string to short, concise text, based on our default text element for optimal User Experience and Success Rates. If you continue with too many characters, the FaceTec SDK will not show the excess characters, and this will likely impact User Experience and Success Rates. These character limitations must be in place to ensure compatibility with the 1,000,000+ Device/Model/Platform/Version/Screen Size/Camera Res combinations that FaceTec supports.", str);
        }
        at.a(str2);
        h = (f + 95) % 128;
    }

    private static boolean ci() {
        if (new FaceTecIDScanCustomization().idFeedbackScreenForegroundColor != FaceTecSDK.a.i.idFeedbackScreenForegroundColor) {
            return false;
        }
        int i2 = h;
        f = (i2 + 75) % 128;
        f = (i2 + 95) % 128;
        return true;
    }

    private static GradientDrawable d(Context context, GradientDrawable gradientDrawable) {
        int i2 = h + 47;
        f = i2 % 128;
        if (i2 % 2 != 0) {
            return dp.c(context, gradientDrawable, m(context));
        }
        dp.c(context, gradientDrawable, m(context));
        throw null;
    }

    private static /* synthetic */ Object o(Object[] objArr) {
        View view = (View) objArr[0];
        int iIntValue = ((Number) objArr[1]).intValue();
        int i2 = f + 23;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            dp.a(view, iIntValue, m(view.getContext()));
            f = (h + 81) % 128;
            return null;
        }
        dp.a(view, iIntValue, m(view.getContext()));
        throw null;
    }

    static int d(Context context, int i2) {
        f = (h + 43) % 128;
        int iB = dp.b(context, i2, m(context));
        h = (f + 75) % 128;
        return iB;
    }

    private static int c(int i2, int i3) {
        int i4 = 0;
        if (i2 == -1) {
            int i5 = h + 49;
            f = i5 % 128;
            if (i5 % 2 == 0) {
                int i6 = 2 / 0;
            }
            i2 = i3;
        }
        int i7 = h;
        if (i2 == 0) {
            int i8 = i7 + 89;
            f = i8 % 128;
            if (i8 % 2 == 0) {
            }
            int iMax = Math.max(i4, Math.round(i2 * a()));
            f = (h + 19) % 128;
            return iMax;
        }
        f = (i7 + 81) % 128;
        i4 = 1;
        int iMax2 = Math.max(i4, Math.round(i2 * a()));
        f = (h + 19) % 128;
        return iMax2;
    }

    private static int b(int i2, int i3) {
        int i4 = f + 113;
        int i5 = i4 % 128;
        h = i5;
        if (i4 % 2 != 0) {
            throw null;
        }
        if (i2 == 0) {
            return i3;
        }
        int i6 = i5 + 83;
        f = i6 % 128;
        if (i6 % 2 != 0) {
            return i2;
        }
        throw null;
    }

    private static /* synthetic */ Object h(Object[] objArr) {
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        int i2 = h + 59;
        int i3 = i2 % 128;
        f = i3;
        if (i2 % 2 == 0) {
            Object obj3 = null;
            obj3.hashCode();
            throw null;
        }
        if (obj != null) {
            return obj;
        }
        h = (i3 + 71) % 128;
        return obj2;
    }

    static boolean d(Context context, List<Integer> list) {
        if (list.size() >= 2) {
            for (int i2 = 1; i2 < list.size(); i2++) {
                f = (h + 121) % 128;
                int iE = dp.e(context, list.get(i2 - 1).intValue());
                int iE2 = dp.e(context, list.get(i2).intValue());
                if (Math.abs(Color.red(iE) - Color.red(iE2)) + Math.abs(Color.green(iE) - Color.green(iE2)) + Math.abs(Color.blue(iE) - Color.blue(iE2)) > 30) {
                    return false;
                }
            }
            return true;
        }
        h = (f + 113) % 128;
        return false;
    }

    public static /* synthetic */ Object b(int i2, int i3, int i4, Object[] objArr, int i5, int i6, int i7) {
        String strD;
        int i8 = ~i2;
        int i9 = ~(i8 | i7);
        int i10 = (~(i3 | i2)) | i9;
        int i11 = (~(i2 | (~i7))) | (~((~i3) | i8)) | i9;
        int i12 = i8 | i3 | i7;
        int i13 = i3 + i7 + i4 + (1050315579 * i6) + (2086215248 * i5);
        int i14 = i13 * i13;
        int i15 = ((i3 * (-961373039)) - 1316831794) + ((-961373039) * i7) + (i10 * (-990)) + (i11 * 990) + (i12 * 990) + ((-961372049) * i4) + (755842709 * i6) + ((-1858722640) * i5) + ((-2040987648) * i14);
        int i16 = 0;
        switch ((i3 * (-1156115713)) + 1671168000 + (i7 * (-1156115713)) + (i10 * (-1856302338)) + (i11 * 1856302338) + (i12 * 1856302338) + (700186624 * i4) + ((-1303117824) * i6) + (314572800 * i5) + (i14 * 431423488) + (i15 * i15 * 1361641472)) {
            case 1:
                f = (h + 125) % 128;
                int i17 = bq().f.scrollIndicatorForegroundHighlightColor;
                f = (h + 67) % 128;
                return Integer.valueOf(i17);
            case 2:
                return a(objArr);
            case 3:
                return d(objArr);
            case 4:
                TextView textView = (TextView) objArr[0];
                f = (h + 15) % 128;
                dp.e(textView, ((Integer) b(gj.AnonymousClass19.a(), -571270936, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 571270947)).intValue());
                f = (h + 17) % 128;
                return null;
            case 5:
                boolean zBooleanValue = ((Boolean) objArr[0]).booleanValue();
                strD = dl.d(R.string.FaceTec_retry_your_image_label);
                if (zBooleanValue) {
                    f = (h + 15) % 128;
                    if (!FaceTecSDK.a.e && strD.length() > 21) {
                        f = (h + 115) % 128;
                        String strSubstring = strD.substring(0, 21);
                        h = (f + 99) % 128;
                        return strSubstring;
                    }
                }
                return strD;
            case 6:
                h = (f + 73) % 128;
                int i18 = bq().g.buttonBackgroundHighlightColor;
                h = (f + 67) % 128;
                return Integer.valueOf(i18);
            case 7:
                cc ccVar = (cc) objArr[0];
                boolean zBooleanValue2 = ((Boolean) objArr[1]).booleanValue();
                f = (h + 101) % 128;
                switch (AnonymousClass5.d[ccVar.ordinal()]) {
                    case 1:
                        f = (h + 87) % 128;
                        return "";
                    case 2:
                        if (zBooleanValue2) {
                            return dl.d(R.string.FaceTec_idscan_nfc_card_status_starting_message);
                        }
                        String strD2 = dl.d(R.string.FaceTec_idscan_nfc_status_starting_message);
                        h = (f + 69) % 128;
                        return strD2;
                    case 3:
                        return dl.d(R.string.FaceTec_idscan_nfc_status_scanning_message);
                    case 4:
                        return dl.d(R.string.FaceTec_idscan_nfc_status_weak_connection_message);
                    case 5:
                        return dl.d(R.string.FaceTec_idscan_nfc_status_finished_with_success_message);
                    case 6:
                        if (!zBooleanValue2) {
                            return dl.d(R.string.FaceTec_idscan_nfc_status_finished_with_error_message);
                        }
                        f = (h + 101) % 128;
                        return dl.d(R.string.FaceTec_idscan_nfc_card_status_finished_with_error_message);
                    case 7:
                        return dl.d(R.string.FaceTec_idscan_nfc_status_skipped_message);
                    case 8:
                        return dl.d(R.string.FaceTec_idscan_nfc_status_disabled_message);
                    default:
                        return null;
                }
            case 8:
                return b(objArr);
            case 9:
                return e(objArr);
            case 10:
                h = (f + 39) % 128;
                int[] iArr = bq().g.retryScreenSlideshowImages;
                if (iArr.length != 0) {
                    return iArr;
                }
                h = (f + 109) % 128;
                int[] iArr2 = FaceTecSDK.a.g.retryScreenSlideshowImages;
                h = (f + 93) % 128;
                return iArr2;
            case 11:
                return c(objArr);
            case 12:
                boolean zBooleanValue3 = ((Boolean) objArr[0]).booleanValue();
                h = (f + 61) % 128;
                String strD3 = dl.d(R.string.FaceTec_retry_instruction_message_3);
                if (!(zBooleanValue3 && !FaceTecSDK.a.e && strD3.length() > 40)) {
                    return strD3;
                }
                String strSubstring2 = strD3.substring(0, 40);
                h = (f + 61) % 128;
                return strSubstring2;
            case 13:
                h = (f + 83) % 128;
                int iB = b(bq().f123o.customImage, FaceTecSDK.a.f123o.customImage);
                f = (h + 41) % 128;
                return Integer.valueOf(iB);
            case 14:
                h = (f + 15) % 128;
                if (ci()) {
                    return Integer.valueOf(bq().h.foregroundColor);
                }
                int i19 = bq().i.idFeedbackScreenForegroundColor;
                f = (h + 13) % 128;
                return Integer.valueOf(i19);
            case 15:
                Context context = (Context) objArr[0];
                h = (f + 77) % 128;
                int iE = dp.e(context, bE());
                h = (f + 61) % 128;
                return Integer.valueOf(iE);
            case 16:
                return j(objArr);
            case 17:
                return h(objArr);
            case 18:
                h = (f + 17) % 128;
                float fA = a();
                float fB = b();
                if (dl.d(R.string.FaceTec_idscan_type_selection_header).length() > 36) {
                    int i20 = h + 123;
                    f = i20 % 128;
                    i16 = i20 % 2 == 0 ? 102 : -4;
                }
                return Integer.valueOf(Math.round((i16 + 28) * fA * fB));
            case 19:
                return g(objArr);
            case 20:
                return f(objArr);
            case 21:
                return i(objArr);
            case 22:
                return o(objArr);
            case 23:
                f = (h + 29) % 128;
                int iC = c(FaceTecSDK.a.f.mainHeaderDividerLineWidth, 2);
                f = (h + 21) % 128;
                return Integer.valueOf(iC);
            case 24:
                return l(objArr);
            case 25:
                boolean zBooleanValue4 = ((Boolean) objArr[0]).booleanValue();
                boolean zBooleanValue5 = ((Boolean) objArr[1]).booleanValue();
                h = (f + 7) % 128;
                strD = FaceTecSDK.a.g.retryScreenHeaderAttributedString;
                if (!zBooleanValue5) {
                    h = (f + 113) % 128;
                    if (strD.isEmpty()) {
                        strD = dl.d(R.string.FaceTec_retry_header);
                    }
                }
                if (zBooleanValue4 && !FaceTecSDK.a.e && strD.length() > 30) {
                    h = (f + 33) % 128;
                    return strD.substring(0, 30);
                }
                return strD;
            case 26:
                int i21 = f + 17;
                h = i21 % 128;
                return Integer.valueOf((int) (i21 % 2 != 0 ? Math.min(Math.max(FaceTecSDK.a.h.resultAnimationDisplayTime, 1.5d), 3.0d) - 1000.0d : Math.min(Math.max(FaceTecSDK.a.h.resultAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d));
            case 27:
                f = (h + 73) % 128;
                int iC2 = c(FaceTecSDK.a.i.buttonBorderWidth, 0);
                h = (f + 97) % 128;
                return Integer.valueOf(iC2);
            case 28:
                return m(objArr);
            case 29:
                Context context2 = (Context) objArr[0];
                f = (h + 39) % 128;
                int iE2 = dp.e(context2, cd());
                f = (h + 115) % 128;
                return Integer.valueOf(iE2);
            case 30:
                return n(objArr);
            case 31:
                return k(objArr);
            case 32:
                int i22 = h + 29;
                f = i22 % 128;
                return Integer.valueOf((int) (i22 % 2 == 0 ? Math.min(Math.max(FaceTecSDK.a.i.nfcScreenAnimationDisplayTime, 1.5d), 3.0d) / 1000.0d : Math.min(Math.max(FaceTecSDK.a.i.nfcScreenAnimationDisplayTime, 1.5d), 3.0d) * 1000.0d));
            case 33:
                return r(objArr);
            case 34:
                return s(objArr);
            case 35:
                h = (f + 29) % 128;
                int iC3 = c(FaceTecSDK.a.f.buttonBorderWidth, 0);
                f = (h + 7) % 128;
                return Integer.valueOf(iC3);
            case 36:
                return p(objArr);
            case 37:
                return q(objArr);
            case 38:
                return t(objArr);
            case 39:
                h = (f + 117) % 128;
                int i23 = bq().h.activityIndicatorColor;
                h = (f + 121) % 128;
                return Integer.valueOf(i23);
            case 40:
                return v(objArr);
            case 41:
                return w(objArr);
            case 42:
                return u(objArr);
            case 43:
                return y(objArr);
            case 44:
                return x(objArr);
            default:
                int i24 = h + 85;
                f = i24 % 128;
                return Integer.valueOf(i24 % 2 == 0 ? c(FaceTecSDK.a.g.buttonBorderWidth, 1) : c(FaceTecSDK.a.g.buttonBorderWidth, 0));
        }
    }

    private static <T> T e(T t, T t2) {
        return (T) b(gj.AnonymousClass19.a(), 613290749, gj.AnonymousClass19.a(), new Object[]{t, t2}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -613290732);
    }

    static void d(View view, int i2) {
        b(gj.AnonymousClass19.a(), -1818774409, gj.AnonymousClass19.a(), new Object[]{view, Integer.valueOf(i2)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1818774431);
    }

    private static void cb() {
        b(gj.AnonymousClass19.a(), -2139918444, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 2139918480);
    }

    static void f(boolean z) {
        b(gj.AnonymousClass19.a(), -1814743289, gj.AnonymousClass19.a(), new Object[]{Boolean.valueOf(z)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1814743322);
    }

    static String c(cc ccVar, boolean z) {
        return (String) b(gj.AnonymousClass19.a(), 1451195755, gj.AnonymousClass19.a(), new Object[]{ccVar, Boolean.valueOf(z)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1451195748);
    }

    static int bn() {
        return ((Integer) b(gj.AnonymousClass19.a(), 2112962249, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2112962211)).intValue();
    }

    static int bj() {
        return ((Integer) b(gj.AnonymousClass19.a(), 397802709, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -397802690)).intValue();
    }

    static String b(boolean z) {
        return (String) b(gj.AnonymousClass19.a(), -1728136911, gj.AnonymousClass19.a(), new Object[]{Boolean.valueOf(z)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1728136916);
    }

    static String e(boolean z) {
        return (String) b(gj.AnonymousClass19.a(), 1345253994, gj.AnonymousClass19.a(), new Object[]{Boolean.valueOf(z)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1345253982);
    }

    static String d(boolean z, boolean z2) {
        return (String) b(gj.AnonymousClass19.a(), 372156401, gj.AnonymousClass19.a(), new Object[]{Boolean.valueOf(z), Boolean.valueOf(z2)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -372156376);
    }

    static void b(TextView textView) {
        b(gj.AnonymousClass19.a(), 1682670321, gj.AnonymousClass19.a(), new Object[]{textView}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1682670317);
    }

    static int l(Context context) {
        return ((Integer) b(gj.AnonymousClass19.a(), -672508872, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 672508915)).intValue();
    }

    static void b(View view) {
        b(gj.AnonymousClass19.a(), -1264052119, gj.AnonymousClass19.a(), new Object[]{view}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1264052149);
    }

    private static int v(Context context) {
        return ((Integer) b(gj.AnonymousClass19.a(), 1190349338, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1190349323)).intValue();
    }

    static int g(Context context) {
        return ((Integer) b(gj.AnonymousClass19.a(), 817839405, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -817839365)).intValue();
    }

    static int e(Context context) {
        return ((Integer) b(gj.AnonymousClass19.a(), -454362248, gj.AnonymousClass19.a(), new Object[]{context}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 454362277)).intValue();
    }

    static int ba() {
        return ((Integer) b(gj.AnonymousClass19.a(), 210173370, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -210173350)).intValue();
    }

    static int aY() {
        return ((Integer) b(gj.AnonymousClass19.a(), -122880092, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 122880123)).intValue();
    }

    static int aU() {
        return ((Integer) b(gj.AnonymousClass19.a(), 1872583944, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1872583935)).intValue();
    }

    static int[] aR() {
        return (int[]) b(gj.AnonymousClass19.a(), -230834020, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 230834030);
    }

    static int aN() {
        return ((Integer) b(gj.AnonymousClass19.a(), 1593082181, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1593082147)).intValue();
    }

    static int aP() {
        return ((Integer) b(gj.AnonymousClass19.a(), 958631300, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -958631287)).intValue();
    }

    static int aD() {
        return ((Integer) b(gj.AnonymousClass19.a(), -1950723692, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1950723694)).intValue();
    }

    private static int bU() {
        return ((Integer) b(gj.AnonymousClass19.a(), -571270936, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 571270947)).intValue();
    }

    static int aF() {
        return ((Integer) b(gj.AnonymousClass19.a(), -1553326369, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1553326370)).intValue();
    }

    static int aw() {
        return ((Integer) b(gj.AnonymousClass19.a(), -1969056405, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1969056421)).intValue();
    }

    static int as() {
        return ((Integer) b(gj.AnonymousClass19.a(), -1308371391, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1308371412)).intValue();
    }

    static int an() {
        return ((Integer) b(gj.AnonymousClass19.a(), 676273973, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -676273931)).intValue();
    }

    static int ah() {
        return ((Integer) b(gj.AnonymousClass19.a(), 1648131984, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1648131960)).intValue();
    }

    static int ae() {
        return ((Integer) b(gj.AnonymousClass19.a(), -721444267, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 721444308)).intValue();
    }

    static int aa() {
        return ((Integer) b(gj.AnonymousClass19.a(), 258885347, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -258885341)).intValue();
    }

    static int T() {
        return ((Integer) b(gj.AnonymousClass19.a(), 267803742, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -267803698)).intValue();
    }

    static int W() {
        return ((Integer) b(gj.AnonymousClass19.a(), 1666036405, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1666036366)).intValue();
    }

    private static int bN() {
        return ((Integer) b(gj.AnonymousClass19.a(), -1649048056, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1649048093)).intValue();
    }

    private static int bG() {
        return ((Integer) b(gj.AnonymousClass19.a(), 476507855, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -476507847)).intValue();
    }

    static int R() {
        return ((Integer) b(gj.AnonymousClass19.a(), -2099501144, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 2099501158)).intValue();
    }

    private static int e(int i2) {
        return ((Integer) b(gj.AnonymousClass19.a(), -224477218, gj.AnonymousClass19.a(), new Object[]{Integer.valueOf(i2)}, gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 224477221)).intValue();
    }

    static int p() {
        return ((Integer) b(gj.AnonymousClass19.a(), 731013102, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -731013079)).intValue();
    }

    static int r() {
        return ((Integer) b(gj.AnonymousClass19.a(), 2053843160, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2053843125)).intValue();
    }

    static int t() {
        return ((Integer) b(gj.AnonymousClass19.a(), -1664573873, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 1664573900)).intValue();
    }

    static int q() {
        return ((Integer) b(gj.AnonymousClass19.a(), 1135720948, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1135720948)).intValue();
    }

    static int l() {
        return ((Integer) b(gj.AnonymousClass19.a(), 1907064309, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -1907064277)).intValue();
    }

    static int f() {
        return ((Integer) b(gj.AnonymousClass19.a(), -519311050, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), 519311076)).intValue();
    }

    static int i() {
        return ((Integer) b(gj.AnonymousClass19.a(), 212228493, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -212228465)).intValue();
    }

    static int h() {
        return ((Integer) b(gj.AnonymousClass19.a(), 2144492993, gj.AnonymousClass19.a(), new Object[0], gj.AnonymousClass19.a(), gj.AnonymousClass19.a(), -2144492975)).intValue();
    }
}
