package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.webkit.WebSettings;
import android.widget.ExpandableListView;
import com.facetec.sdk.by;
import com.facetec.sdk.d;
import com.facetec.sdk.g;
import com.facetec.sdk.me;
import com.facetec.sdk.mp;
import com.facetec.sdk.ms;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.io.IOException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class aw {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    static String a;
    private static String b;
    private static String c;
    private static aw d;
    static int e;
    private static char[] f;
    private static final String[] g;
    private static String j;
    private static boolean k;
    private static boolean l;
    private static int m;
    private static int n;

    /* JADX INFO: renamed from: o */
    private static char[] f132o;
    private static int q;
    private static int r;
    private static int t;
    private final ms h = a();
    private TelephonyManager i;

    @FunctionalInterface
    interface e {
        void onCompletion(a aVar, String str);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x001c  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0022 -> B:23:0x0029). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, byte r8) {
        /*
            int r6 = 122 - r6
            byte[] r0 = com.facetec.sdk.aw.$$a
            int r7 = r7 * 2
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r7
            r4 = r2
            goto L29
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r6
            r1[r3] = r4
            int r3 = r3 + 1
            if (r3 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r4 = r0[r7]
            r5 = r7
            r7 = r6
            r6 = r4
            r4 = r3
            r3 = r5
        L29:
            int r6 = -r6
            int r6 = r6 + r7
            int r7 = r3 + 1
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aw.$$c(short, short, byte):java.lang.String");
    }

    public static /* synthetic */ Object b(Object[] objArr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = ~i4;
        int i8 = ~(i2 | i7);
        int i9 = i3 | i8;
        int i10 = ~i3;
        int i11 = i8 | (~(i7 | i10));
        int i12 = (~(i7 | i3)) | (~(i10 | i4));
        int i13 = i4 + i3 + i5 + (513088896 * i6) + ((-1342203445) * i);
        int i14 = i13 * i13;
        int i15 = (((-363642324) * i4) - 614971735) + ((-363641282) * i3) + (i9 * (-1042)) + (i11 * 1042) + (i12 * 521) + ((-363641803) * i5) + ((-2127225984) * i6) + ((-1080704249) * i) + ((-1523187712) * i14);
        if ((i4 * 665020156) + 661520384 + (i3 * 1303681286) + (i9 * (-638661130)) + (i11 * 638661130) + (i12 * 319330565) + (i5 * 984350720) + (i6 * (-771751936)) + (i * 1382285312) + (i14 * (-350355456)) + (i15 * i15 * (-227409920)) == 1) {
            return a(objArr);
        }
        Context context = (Context) objArr[0];
        e eVar = (e) objArr[1];
        r = (n + 91) % 128;
        c(context).c(context, eVar);
        n = (r + 15) % 128;
        return null;
    }

    static void init$0() {
        $$a = new byte[]{72, 8, -4, 77};
        $$b = 38;
    }

    static /* synthetic */ void d(e eVar, a aVar, String str) {
        n = (r + 97) % 128;
        e(eVar, aVar, str);
        r = (n + 113) % 128;
    }

    static /* synthetic */ void e(Context context, String str, e eVar) throws Exception {
        r = (n + 11) % 128;
        c(context, str, eVar);
        n = (r + 109) % 128;
    }

    static aw c(Context context) {
        aw awVar;
        synchronized (aw.class) {
            if (d == null) {
                d = new aw(context);
                r = (n + 89) % 128;
            }
            awVar = d;
            n = (r + 123) % 128;
        }
        return awVar;
    }

    static void e() {
        synchronized (aw.class) {
            int i = n + 29;
            r = i % 128;
            if (i % 2 == 0) {
                d = null;
                throw null;
            }
            d = null;
        }
    }

    private static /* synthetic */ Object a(Object[] objArr) {
        Context context = (Context) objArr[0];
        int i = n + 61;
        r = i % 128;
        ms msVar = c(context).h;
        if (i % 2 != 0) {
            return msVar;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private aw(Context context) throws Throwable {
        Object[] objArr = new Object[1];
        p(true, null, new int[]{0, 5, 168, 1}, objArr);
        this.i = (TelephonyManager) context.getSystemService(((String) objArr[0]).intern());
        if (j == null) {
            j = bj.d(context, true);
        }
        if (b == null) {
            b = context.getPackageName();
        }
        if (c == null) {
            c = ay.e(context);
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        t = 0;
        q = 1;
        n = 0;
        r = 1;
        c();
        e = 0;
        Object[] objArr = new Object[1];
        p(true, "\u0000\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001", new int[]{453, 44, 112, 21}, objArr);
        String strIntern = ((String) objArr[0]).intern();
        Object[] objArr2 = new Object[1];
        p(false, "\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000", new int[]{497, 44, 0, 6}, objArr2);
        g = new String[]{strIntern, ((String) objArr2[0]).intern()};
        q = (t + 101) % 128;
    }

    private static ms a() {
        ms msVarB;
        synchronized (aw.class) {
            me.a aVar = new me.a();
            for (String str : g) {
                Object[] objArr = new Object[1];
                p(false, "\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000", new int[]{5, 12, 117, 6}, objArr);
                String strIntern = ((String) objArr[0]).intern();
                StringBuilder sb = new StringBuilder();
                Object[] objArr2 = new Object[1];
                p(false, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{17, 7, 0, 0}, objArr2);
                sb.append(((String) objArr2[0]).intern());
                sb.append(str);
                String[] strArr = {sb.toString()};
                if (strIntern == null) {
                    throw new NullPointerException("pattern == null");
                }
                for (int i = 0; i <= 0; i++) {
                    aVar.c.add(new me.c(strIntern, strArr[0]));
                }
            }
            ms.a aVar2 = new ms.a();
            aVar2.t = aVar.a();
            msVarB = aVar2.b();
            mh mhVarM = msVarB.m();
            synchronized (mhVarM) {
                mhVarM.b = 1;
            }
            mhVarM.a();
        }
        return msVarB;
    }

    static String b(String str) throws Throwable {
        Object[] objArr = new Object[1];
        s(null, null, 127 - (ViewConfiguration.getTapTimeout() >> 16), "\u0081", objArr);
        String strIntern = ((String) objArr[0]).intern();
        Locale locale = Locale.getDefault();
        StringBuilder sb = new StringBuilder();
        Object[] objArr2 = new Object[1];
        p(true, "\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{24, 20, 0, 0}, objArr2);
        sb.append(((String) objArr2[0]).intern());
        sb.append(b);
        sb.append(strIntern);
        sb.append(str);
        sb.append(strIntern);
        sb.append(j);
        sb.append(strIntern);
        sb.append(Build.MODEL);
        sb.append(strIntern);
        sb.append(FaceTecSDK.version());
        sb.append(strIntern);
        sb.append(locale.toString());
        sb.append(strIntern);
        sb.append(locale.getLanguage());
        sb.append(strIntern);
        sb.append(cn.b);
        String string = sb.toString();
        n = (r + 3) % 128;
        return string;
    }

    static String e(Context context) {
        r = (n + 17) % 128;
        String defaultUserAgent = WebSettings.getDefaultUserAgent(context);
        n = (r + 21) % 128;
        return defaultUserAgent;
    }

    private void c(Context context, e eVar) {
        synchronized (this) {
            Context applicationContext = context.getApplicationContext();
            try {
                Object[] objArr = new Object[1];
                p(false, "\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000", new int[]{44, 44, 0, 31}, objArr);
                this.h.d(g.a(context, ((String) objArr[0]).intern(), Boolean.FALSE).a(new mp.a().c()).c()).a(new mg() { // from class: com.facetec.sdk.aw.4
                    public static int b;
                    public static int d;
                    private /* synthetic */ Context c;
                    private /* synthetic */ e e;

                    AnonymousClass4(Context applicationContext2, e eVar2) {
                        context = applicationContext2;
                        eVar = eVar2;
                    }

                    @Override // com.facetec.sdk.mg
                    public final void d(mw mwVar) throws Exception {
                        if (mwVar.a()) {
                            nf nfVarB = mwVar.b();
                            aw.e(context, nfVarB != null ? nfVarB.a() : "", eVar);
                        } else if (mwVar.e() == 401) {
                            aw.d(eVar, new a(false, false), "");
                        } else {
                            aw.d(eVar, null, mwVar.e);
                        }
                    }

                    @Override // com.facetec.sdk.mg
                    public final void c(IOException iOException) {
                        aw.d(eVar, null, iOException.toString());
                    }

                    public static int b() {
                        int i = d;
                        d = i + 1;
                        if (i % 5916999 != 0) {
                            return b;
                        }
                        int iUptimeMillis = (int) SystemClock.uptimeMillis();
                        b = iUptimeMillis;
                        return iUptimeMillis;
                    }
                });
                int i = n + 99;
                r = i % 128;
                if (i % 2 == 0) {
                    throw null;
                }
            } catch (g.a e2) {
                e(eVar2, (a) null, e2.toString());
            }
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.aw$4 */
    public final class AnonymousClass4 implements mg {
        public static int b;
        public static int d;
        private /* synthetic */ Context c;
        private /* synthetic */ e e;

        AnonymousClass4(Context applicationContext2, e eVar2) {
            context = applicationContext2;
            eVar = eVar2;
        }

        @Override // com.facetec.sdk.mg
        public final void d(mw mwVar) throws Exception {
            if (mwVar.a()) {
                nf nfVarB = mwVar.b();
                aw.e(context, nfVarB != null ? nfVarB.a() : "", eVar);
            } else if (mwVar.e() == 401) {
                aw.d(eVar, new a(false, false), "");
            } else {
                aw.d(eVar, null, mwVar.e);
            }
        }

        @Override // com.facetec.sdk.mg
        public final void c(IOException iOException) {
            aw.d(eVar, null, iOException.toString());
        }

        public static int b() {
            int i = d;
            d = i + 1;
            if (i % 5916999 != 0) {
                return b;
            }
            int iUptimeMillis = (int) SystemClock.uptimeMillis();
            b = iUptimeMillis;
            return iUptimeMillis;
        }
    }

    private static void s(String str, int[] iArr, int i, String str2, Object[] objArr) throws Throwable {
        char[] charArray;
        String str3 = str2;
        int i2 = $10 + 35;
        $11 = i2 % 128;
        int i3 = 2;
        Object bytes = str3;
        if (i2 % 2 == 0) {
            throw null;
        }
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        int i4 = 0;
        if (str != null) {
            int i5 = $10 + 73;
            $11 = i5 % 128;
            if (i5 % 2 == 0) {
                charArray = str.toCharArray();
                int i6 = 14 / 0;
            } else {
                charArray = str.toCharArray();
            }
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        hn hnVar = new hn();
        char[] cArr2 = f132o;
        char c2 = '0';
        if (cArr2 != null) {
            $10 = ($11 + 1) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i7 = 0;
            while (i7 < length) {
                int i8 = $10 + 9;
                $11 = i8 % 128;
                if (i8 % i3 == 0) {
                    try {
                        Object[] objArr2 = new Object[1];
                        objArr2[i4] = Integer.valueOf(cArr2[i7]);
                        Object objD = al.d(484843984);
                        if (objD == null) {
                            byte b2 = (byte) i4;
                            objD = al.c((char) ('0' - AndroidCharacter.getMirror(c2)), TextUtils.indexOf("", "", i4, i4) + 1811, (ViewConfiguration.getFadingEdgeLength() >> 16) + 23, -1157014744, false, $$c((byte) 57, b2, b2), new Class[]{Integer.TYPE});
                        }
                        cArr3[i7] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                } else {
                    Object[] objArr3 = {Integer.valueOf(cArr2[i7])};
                    Object objD2 = al.d(484843984);
                    if (objD2 == null) {
                        byte b3 = (byte) 0;
                        objD2 = al.c((char) ((-16777216) - Color.rgb(0, 0, 0)), View.combineMeasuredStates(0, 0) + 1811, 24 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -1157014744, false, $$c((byte) 57, b3, b3), new Class[]{Integer.TYPE});
                    }
                    cArr3[i7] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i7++;
                }
                i4 = 0;
                i3 = 2;
                c2 = '0';
            }
            cArr2 = cArr3;
        }
        Object[] objArr4 = {Integer.valueOf(m)};
        Object objD3 = al.d(-1796435875);
        if (objD3 == null) {
            byte b4 = (byte) 0;
            objD3 = al.c((char) ((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1), (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 661, 22 - ((byte) KeyEvent.getModifierMetaStateMask()), 855894693, false, $$c((byte) 56, b4, b4), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
        int i9 = 870267758;
        if (l) {
            hnVar.c = bArr.length;
            char[] cArr4 = new char[hnVar.c];
            hnVar.a = 0;
            $10 = ($11 + 115) % 128;
            while (hnVar.a < hnVar.c) {
                int i10 = $10 + 103;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    int i11 = hnVar.a;
                    int i12 = hnVar.c;
                    cArr4[i11] = (char) (cArr2[bArr[hnVar.a] + i] % iIntValue);
                    Object[] objArr5 = {hnVar, hnVar};
                    Object objD4 = al.d(870267758);
                    if (objD4 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objD4 = al.c((char) TextUtils.indexOf("", ""), ((Process.getThreadPriority(0) + 20) >> 6) + 1236, View.MeasureSpec.makeMeasureSpec(0, 0) + 24, -1808776810, false, $$c(b5, b6, b6), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD4).invoke(null, objArr5);
                } else {
                    cArr4[hnVar.a] = (char) (cArr2[bArr[(hnVar.c - 1) - hnVar.a] + i] - iIntValue);
                    Object[] objArr6 = {hnVar, hnVar};
                    Object objD5 = al.d(870267758);
                    if (objD5 == null) {
                        byte b7 = (byte) 0;
                        byte b8 = b7;
                        objD5 = al.c((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 1236 - (Process.myTid() >> 22), 25 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), -1808776810, false, $$c(b7, b8, b8), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD5).invoke(null, objArr6);
                }
            }
            objArr[0] = new String(cArr4);
            return;
        }
        if (!k) {
            hnVar.c = iArr.length;
            char[] cArr5 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                cArr5[hnVar.a] = (char) (cArr2[iArr[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
                hnVar.a++;
                $10 = ($11 + 93) % 128;
            }
            objArr[0] = new String(cArr5);
            return;
        }
        int i13 = $11 + 117;
        $10 = i13 % 128;
        int i14 = i13 % 2;
        hnVar.c = cArr.length;
        char[] cArr6 = new char[hnVar.c];
        hnVar.a = 0;
        while (hnVar.a < hnVar.c) {
            cArr6[hnVar.a] = (char) (cArr2[cArr[(hnVar.c - 1) - hnVar.a] - i] - iIntValue);
            Object[] objArr7 = {hnVar, hnVar};
            Object objD6 = al.d(i9);
            if (objD6 == null) {
                byte b9 = (byte) 0;
                byte b10 = b9;
                objD6 = al.c((char) (TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 1), KeyEvent.normalizeMetaState(0) + 1236, 23 - TextUtils.lastIndexOf("", '0'), -1808776810, false, $$c(b9, b10, b10), new Class[]{Object.class, Object.class});
            }
            ((Method) objD6).invoke(null, objArr7);
            i9 = 870267758;
        }
        String str4 = new String(cArr6);
        int i15 = $11 + 31;
        $10 = i15 % 128;
        if (i15 % 2 == 0) {
            objArr[0] = str4;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static void c(Context context, String str, e eVar) throws Exception {
        boolean zBooleanValue;
        boolean z;
        a aVar;
        d.b bVarE;
        Object obj = null;
        try {
            JSONObject jSONObject = new JSONObject(str);
            Object[] objArr = new Object[1];
            p(false, "\u0001\u0000\u0001\u0001", new int[]{88, 4, 0, 0}, objArr);
            JSONObject jSONObject2 = jSONObject.getJSONObject(((String) objArr[0]).intern());
            p(true, "\u0001\u0000", new int[]{92, 2, 0, 2}, new Object[1]);
            if (!(!jSONObject2.getBoolean(((String) r11[0]).intern()))) {
                try {
                    if (bj.c()) {
                        r = (n + 1) % 128;
                        Object[] objArr2 = new Object[1];
                        p(false, "\u0001\u0001\u0001\u0000", new int[]{94, 4, 0, 3}, objArr2);
                        String string = jSONObject2.getString(((String) objArr2[0]).intern());
                        s(null, null, (ViewConfiguration.getWindowTouchSlop() >> 8) + 127, "\u0084\u0083\u0082", new Object[1]);
                        if (!(!string.equals(((String) r10[0]).intern()))) {
                            bj.e(new Object[0], -1577827314, 1577827315, ft.c(), ft.c(), ft.c(), ft.c());
                        } else {
                            n = (r + 103) % 128;
                            bj.h();
                        }
                    }
                    Object[] objArr3 = new Object[1];
                    s(null, null, 127 - TextUtils.getTrimmedLength(""), "\u0085\u0086\u0085\u0082", objArr3);
                    bVarE = d.b.e(jSONObject.getJSONObject(((String) objArr3[0]).intern()));
                    d.c(context, bVarE);
                    bj.a = bVarE.d;
                    a = bVarE.e;
                    zBooleanValue = bVarE.b.booleanValue();
                } catch (Throwable th) {
                    th = th;
                    z = true;
                    zBooleanValue = false;
                }
                try {
                    bj.d = bVarE.i.intValue();
                    int iIntValue = bVarE.f.intValue();
                    if (iIntValue > 0) {
                        int i = r + 23;
                        n = i % 128;
                        if (i % 2 == 0) {
                            cg.e(context, iIntValue);
                        } else {
                            cg.e(context, iIntValue);
                            throw null;
                        }
                    }
                    z = true;
                } catch (Throwable th2) {
                    th = th2;
                    z = true;
                    try {
                        ay.c(th.getMessage());
                    } catch (Throwable th3) {
                        try {
                            th3.printStackTrace();
                            aVar = new a(z, zBooleanValue);
                        } catch (Throwable th4) {
                            e(eVar, new a(z, zBooleanValue), "");
                            throw th4;
                        }
                    }
                }
            } else {
                zBooleanValue = false;
                z = false;
            }
        } catch (Throwable th5) {
            th = th5;
            zBooleanValue = false;
            z = false;
        }
        aVar = new a(z, zBooleanValue);
        e(eVar, aVar, "");
        t.e(-700200062, el.e(), el.e(), el.e(), 700200065, new Object[]{context}, el.e());
        ap.c(context);
        int i2 = n + 79;
        r = i2 % 128;
        if (i2 % 2 != 0) {
            return;
        }
        obj.hashCode();
        throw null;
    }

    public static /* synthetic */ void c(e eVar, a aVar, String str) {
        int i = n + 79;
        r = i % 128;
        eVar.onCompletion(aVar, str);
        if (i % 2 == 0) {
            throw null;
        }
        int i2 = r + 25;
        n = i2 % 128;
        if (i2 % 2 != 0) {
            throw null;
        }
    }

    private static void e(final e eVar, final a aVar, final String str) {
        int i = n;
        r = (i + 39) % 128;
        if (eVar != null) {
            r = (i + 37) % 128;
            AsyncTask.execute(new Runnable() { // from class: com.facetec.sdk.aw$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    aw.c(eVar, aVar, str);
                }
            });
            n = (r + 99) % 128;
        }
    }

    final void c(Context context, o oVar, boolean z, c cVar) throws Throwable {
        String strIntern;
        int i;
        String strIntern2;
        Object obj;
        Object obj2;
        eo eoVarC = new el().d().c();
        ep epVar = new ep();
        if (oVar.d == p.FACE_SCAN) {
            Object[] objArr = new Object[1];
            s(null, null, 126 - TextUtils.indexOf((CharSequence) "", '0'), "\u0083\u0088\u0087\u0085\u0087", objArr);
            epVar.d(((String) objArr[0]).intern(), 1);
            Object[] objArr2 = new Object[1];
            p(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{137, 14, 0, 0}, objArr2);
            epVar.a(((String) objArr2[0]).intern(), oVar.a);
            if (bj.c()) {
                int i2 = r + 105;
                n = i2 % 128;
                if (i2 % 2 != 0) {
                    Object[] objArr3 = new Object[1];
                    s(null, null, 1739 >> TextUtils.indexOf((CharSequence) "", '|', 0, 0), "\u0089\u0082", objArr3);
                    obj2 = objArr3[0];
                } else {
                    Object[] objArr4 = new Object[1];
                    s(null, null, TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 128, "\u0089\u0082", objArr4);
                    obj2 = objArr4[0];
                }
                epVar.a(((String) obj2).intern(), k.c);
            }
            es esVarA = eoVarC.a(oVar.e);
            Object[] objArr5 = new Object[1];
            s(null, null, 127 - (ViewConfiguration.getKeyRepeatDelay() >> 16), "\u0086\u008a", objArr5);
            epVar.b(((String) objArr5[0]).intern(), esVarA);
            if (z) {
                en enVar = new en();
                Object[] objArr6 = new Object[1];
                p(false, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001", new int[]{151, 13, 0, 0}, objArr6);
                enVar.c(((String) objArr6[0]).intern());
                Object[] objArr7 = new Object[1];
                s(null, null, 126 - ExpandableListView.getPackedPositionChild(0L), "\u008c\u008b\u0085\u0086", objArr7);
                epVar.b(((String) objArr7[0]).intern(), enVar);
            }
            Object[] objArr8 = new Object[1];
            s(null, null, 126 - ImageFormat.getBitsPerPixel(0), "\u0082\u0093\u008d\u008a\u0092\u008c\u008c\u0083\u0091\u0086\u008d\u0083\u0090\u008f\u008f\u008a\u008e\u008d\u0083", objArr8);
            epVar.a(((String) objArr8[0]).intern(), oVar.c);
            Object[] objArr9 = new Object[1];
            s(null, null, 127 - TextUtils.indexOf("", ""), "\u0082\u0093\u008d\u008a\u0092\u008c\u008c\u0083\u0091\u0087\u0092\u0086\u008c\u008a\u008d\u008b\u0085\u0092\u0082", objArr9);
            epVar.a(((String) objArr9[0]).intern(), oVar.i);
            Object[] objArr10 = new Object[1];
            p(false, "\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", new int[]{164, 12, 0, 6}, objArr10);
            epVar.a(((String) objArr10[0]).intern(), oVar.h);
            Object[] objArr11 = new Object[1];
            s(null, null, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 127, "\u0082\u0093\u0083\u0087\u0092\u0084\u0083\u0082", objArr11);
            epVar.a(((String) objArr11[0]).intern(), j);
            Object[] objArr12 = new Object[1];
            p(false, "\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000", new int[]{176, 10, 0, 0}, objArr12);
            epVar.a(((String) objArr12[0]).intern(), Build.MANUFACTURER);
            Object[] objArr13 = new Object[1];
            s(null, null, 127 - View.resolveSizeAndState(0, 0, 0), "\u008f\u0083\u0082\u008a\u0094\u0083\u0087\u0092\u0084\u0083\u0082", objArr13);
            epVar.a(((String) objArr13[0]).intern(), Build.MODEL);
            Object[] objArr14 = new Object[1];
            p(true, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001", new int[]{186, 15, 199, 0}, objArr14);
            epVar.a(((String) objArr14[0]).intern(), Build.VERSION.RELEASE);
            Object[] objArr15 = new Object[1];
            p(true, "\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{201, 12, 0, 9}, objArr15);
            String strIntern3 = ((String) objArr15[0]).intern();
            Object[] objArr16 = new Object[1];
            s(null, null, 126 - ((byte) KeyEvent.getModifierMetaStateMask()), "\u0082\u0092\u008a\u008e\u0082\u008d\u0095", objArr16);
            epVar.a(strIntern3, ((String) objArr16[0]).intern());
            Object[] objArr17 = new Object[1];
            s(null, null, 127 - TextUtils.getTrimmedLength(""), "\u0082\u008d\u0085\u008e\u0096\u0083\u0087\u0092\u0084\u0083\u0082", objArr17);
            epVar.a(((String) objArr17[0]).intern(), Build.BRAND);
            Object[] objArr18 = new Object[1];
            s(null, null, 126 - ExpandableListView.getPackedPositionChild(0L), "\u008e\u0083\u0082\u0085\u008a\u008f\u0086\u008a\u008a\u0096\u0083\u0087\u0092\u0084\u0083\u0082", objArr18);
            epVar.a(((String) objArr18[0]).intern(), Build.BOOTLOADER);
            Object[] objArr19 = new Object[1];
            s(null, null, 127 - TextUtils.getCapsMode("", 0, 0), "\u0086\u008d\u0092\u008e\u0089\u008e\u0083\u008b\u008d\u0092\u0097\u0083\u0087\u0092\u0084\u0083\u0082", objArr19);
            epVar.a(((String) objArr19[0]).intern(), Build.FINGERPRINT);
            Object[] objArr20 = new Object[1];
            s(null, null, 126 - ExpandableListView.getPackedPositionChild(0L), "\u008d\u008a\u0092\u008c\u008e\u0083\u009a\u0099\u0098\u0091\u0083\u0087\u0092\u0084\u0083\u0082", objArr20);
            epVar.d(((String) objArr20[0]).intern(), Integer.valueOf(Build.VERSION.SDK_INT));
            Object[] objArr21 = new Object[1];
            p(false, "\u0001\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{213, 13, 0, 5}, objArr21);
            epVar.a(((String) objArr21[0]).intern(), b);
            Object[] objArr22 = new Object[1];
            s(null, null, 128 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), "\u008d\u008a\u0092\u008c\u008e\u0083\u009a\u0090\u008a\u008a\u009b", objArr22);
            epVar.a(((String) objArr22[0]).intern(), FaceTecSDK.version());
            Object[] objArr23 = new Object[1];
            s(null, null, TextUtils.indexOf((CharSequence) "", '0', 0) + 128, "\u0082\u0093\u008d\u008a\u0092\u0086\u0085\u0087\u0092\u008f\u0089\u0089\u0085", objArr23);
            epVar.d(((String) objArr23[0]).intern(), Integer.valueOf(bj.d));
            Object[] objArr24 = new Object[1];
            p(false, "\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{226, 32, 0, 29}, objArr24);
            epVar.a(((String) objArr24[0]).intern(), ai.c);
            Object[] objArr25 = new Object[1];
            s(null, null, 127 - TextUtils.indexOf("", "", 0, 0), "\u008c\u0093\u0096\u0095\u0082\u0083\u0086\u008e\u008a\u0089\u0089\u009c\u0091\u0083\u0087\u0092\u0084\u0083\u0082", objArr25);
            epVar.a(((String) objArr25[0]).intern(), Arrays.toString(Build.SUPPORTED_ABIS));
        } else {
            Object[] objArr26 = new Object[1];
            p(false, "\u0001\u0001\u0001\u0000\u0000\u0001", new int[]{258, 6, 0, 0}, objArr26);
            epVar.d(((String) objArr26[0]).intern(), 1);
            if (oVar.d == p.ID_SCAN_ONLY) {
                Object[] objArr27 = new Object[1];
                p(true, "\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001", new int[]{264, 10, 0, 0}, objArr27);
                epVar.d(((String) objArr27[0]).intern(), 1);
                if (oVar.j) {
                    int i3 = r + 25;
                    n = i3 % 128;
                    if (i3 % 2 == 0) {
                        Object[] objArr28 = new Object[1];
                        s(null, null, TextUtils.getTrimmedLength("") + 127, "\u0086\u0092\u008d\u0092\u009d\u008f\u008d\u008a\u008d\u0085\u0087\u008c\u0082\u0092", objArr28);
                        strIntern = ((String) objArr28[0]).intern();
                        i = 1;
                    } else {
                        Object[] objArr29 = new Object[1];
                        s(null, null, 7 / TextUtils.getTrimmedLength(""), "\u0086\u0092\u008d\u0092\u009d\u008f\u008d\u008a\u008d\u0085\u0087\u008c\u0082\u0092", objArr29);
                        strIntern = ((String) objArr29[0]).intern();
                        i = 0;
                    }
                    epVar.d(strIntern, i);
                }
                oVar.e.add(cd.c(as.j));
                es esVarA2 = eoVarC.a(oVar.e);
                Object[] objArr30 = new Object[1];
                s(null, null, 127 - TextUtils.indexOf("", "", 0), "\u0086\u008a", objArr30);
                epVar.b(((String) objArr30[0]).intern(), esVarA2);
            } else {
                en enVar2 = new en();
                enVar2.c(cd.c(as.j));
                Object[] objArr31 = new Object[1];
                s(null, null, 127 - KeyEvent.keyCodeFromString(""), "\u0086\u008a", objArr31);
                epVar.b(((String) objArr31[0]).intern(), enVar2);
                n = (r + 81) % 128;
            }
            Object[] objArr32 = new Object[1];
            s(null, null, 127 - View.combineMeasuredStates(0, 0), "\u008f\u0089\u009b", objArr32);
            epVar.d(((String) objArr32[0]).intern(), 1);
            Object[] objArr33 = new Object[1];
            p(false, "\u0000\u0001\u0001\u0001", new int[]{274, 4, 136, 4}, objArr33);
            epVar.a(((String) objArr33[0]).intern(), oVar.h);
            Object[] objArr34 = new Object[1];
            s(null, null, Color.blue(0) + 127, "\u008c\u0082\u0092\u0092\u0082", objArr34);
            epVar.a(((String) objArr34[0]).intern(), oVar.g);
            Object[] objArr35 = new Object[1];
            p(false, "\u0001\u0001", new int[]{278, 2, 0, 0}, objArr35);
            epVar.a(((String) objArr35[0]).intern(), bj.e);
            Object[] objArr36 = new Object[1];
            p(true, "\u0001\u0000", new int[]{280, 2, 0, 0}, objArr36);
            epVar.a(((String) objArr36[0]).intern(), b);
            Object[] objArr37 = new Object[1];
            s(null, null, (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 126, "\u0090\u0082", objArr37);
            epVar.a(((String) objArr37[0]).intern(), Build.MODEL);
            Object[] objArr38 = new Object[1];
            p(false, "\u0000\u0000", new int[]{282, 2, 0, 0}, objArr38);
            epVar.a(((String) objArr38[0]).intern(), FaceTecSDK.version());
            Object[] objArr39 = new Object[1];
            s(null, null, 127 - ExpandableListView.getPackedPositionGroup(0L), "\u0082\u0092\u0092\u0082", objArr39);
            epVar.a(((String) objArr39[0]).intern(), UUID.randomUUID().toString());
            Object[] objArr40 = new Object[1];
            p(true, "\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000", new int[]{284, 8, 0, 0}, objArr40);
            epVar.a(((String) objArr40[0]).intern(), "");
            Object[] objArr41 = new Object[1];
            s(null, null, (ViewConfiguration.getEdgeSlop() >> 16) + 127, "\u0092\u0082", objArr41);
            epVar.a(((String) objArr41[0]).intern(), j);
        }
        Object[] objArr42 = new Object[1];
        p(true, "\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{292, 17, 34, 0}, objArr42);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr42[0]).intern(), 0);
        Object[] objArr43 = new Object[1];
        p(true, "\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{309, 30, 0, 0}, objArr43);
        String string = sharedPreferences.getString(((String) objArr43[0]).intern(), null);
        if (string != null) {
            int i4 = n + 83;
            r = i4 % 128;
            if (i4 % 2 == 0) {
                Object[] objArr44 = new Object[1];
                s(null, null, 86 >>> TextUtils.lastIndexOf("", (char) 2, 1), "\u008f\u0092\u0085\u0090\u0083", objArr44);
                obj = objArr44[0];
            } else {
                Object[] objArr45 = new Object[1];
                s(null, null, 126 - TextUtils.lastIndexOf("", '0', 0), "\u008f\u0092\u0085\u0090\u0083", objArr45);
                obj = objArr45[0];
            }
            epVar.a(((String) obj).intern(), string);
        } else {
            Object[] objArr46 = new Object[1];
            s(null, null, Process.getGidForName("") + 128, "\u008f\u0092\u0085\u0090\u0083", objArr46);
            epVar.a(((String) objArr46[0]).intern(), "");
        }
        String str = oVar.b;
        if (str != null && (!str.isEmpty())) {
            Object[] objArr47 = new Object[1];
            p(false, "\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0000", new int[]{339, 15, 0, 0}, objArr47);
            epVar.a(((String) objArr47[0]).intern(), str);
            Object[] objArr48 = new Object[1];
            p(true, "\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0000", new int[]{354, 53, 0, 20}, objArr48);
            strIntern2 = ((String) objArr48[0]).intern();
        } else {
            Object[] objArr49 = new Object[1];
            p(false, "\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0000\u0000\u0000", new int[]{407, 46, 0, 42}, objArr49);
            strIntern2 = ((String) objArr49[0]).intern();
        }
        String str2 = strIntern2;
        try {
            try {
                this.h.d(g.e(context, str2, epVar)).a(new mg() { // from class: com.facetec.sdk.aw.1
                    private /* synthetic */ c a;
                    private /* synthetic */ String b;
                    private /* synthetic */ Context c;
                    private /* synthetic */ boolean d;

                    AnonymousClass1(Context context2, String str22, c cVar2, boolean z2) {
                        context = context2;
                        str = str22;
                        cVar = cVar2;
                        z = z2;
                    }

                    @Override // com.facetec.sdk.mg
                    public final void d(mw mwVar) throws IOException {
                        t.c = true;
                        if (mwVar.e() != 200) {
                            String strA = mwVar.b() != null ? mwVar.b().a() : "";
                            Context context2 = context;
                            com.facetec.sdk.c cVar2 = com.facetec.sdk.c.DIAGNOSTIC_UPLOAD_ERROR;
                            StringBuilder sb = new StringBuilder("- URL: ");
                            sb.append(str);
                            sb.append(" - Status code: ");
                            sb.append(mwVar.e());
                            sb.append(" - Response body: ");
                            sb.append(strA);
                            t.c(context2, cVar2, sb.toString(), (Throwable) null);
                        }
                        if (mwVar.a()) {
                            aw.e++;
                            cVar.b();
                        } else {
                            cVar.d(z);
                        }
                    }

                    @Override // com.facetec.sdk.mg
                    public final void c(IOException iOException) {
                        Context context2 = context;
                        com.facetec.sdk.c cVar2 = com.facetec.sdk.c.DIAGNOSTIC_UPLOAD_ERROR;
                        StringBuilder sb = new StringBuilder("Diagnostic Upload failed with IOException: ");
                        sb.append(iOException.getMessage());
                        t.c(context2, cVar2, sb.toString(), iOException);
                        cVar.d(z);
                    }
                });
            } catch (g.a e2) {
                e = e2;
                e.printStackTrace();
            }
        } catch (g.a e3) {
            e = e3;
        }
    }

    private static void p(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        int i;
        String str2 = str;
        $11 = ($10 + 119) % 128;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        hj hjVar = new hj();
        int i2 = 0;
        int i3 = iArr[0];
        int i4 = 1;
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr = f;
        int i8 = 24;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = new Object[i4];
                    objArr2[0] = Integer.valueOf(cArr[i9]);
                    Object objD = al.d(-1287922392);
                    if (objD == null) {
                        char modifierMetaStateMask = (char) ((-1) - ((byte) KeyEvent.getModifierMetaStateMask()));
                        int edgeSlop = ViewConfiguration.getEdgeSlop();
                        int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                        Class[] clsArr = new Class[i4];
                        clsArr[0] = Integer.TYPE;
                        objD = al.c(modifierMetaStateMask, 2460 - (edgeSlop >> 16), (keyRepeatTimeout >> 16) + 24, 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, clsArr);
                    }
                    cArr2[i9] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i9++;
                    i4 = 1;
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
        char[] cArr3 = new char[i5];
        System.arraycopy(cArr, i3, cArr3, 0, i5);
        if (bArr != null) {
            char[] cArr4 = new char[i5];
            hjVar.c = 0;
            char c2 = 0;
            while (hjVar.c < i5) {
                if (bArr[hjVar.c] == 1) {
                    $10 = ($11 + 89) % 128;
                    int i10 = hjVar.c;
                    char c3 = cArr3[hjVar.c];
                    Object[] objArr3 = new Object[2];
                    objArr3[1] = Integer.valueOf(c2);
                    objArr3[i2] = Integer.valueOf(c3);
                    Object objD2 = al.d(966199657);
                    if (objD2 == null) {
                        char touchSlop = (char) (ViewConfiguration.getTouchSlop() >> 8);
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L);
                        int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', i2);
                        byte b2 = (byte) i2;
                        String str$$c = $$c((byte) i8, b2, b2);
                        Class[] clsArr2 = new Class[2];
                        clsArr2[i2] = Integer.TYPE;
                        clsArr2[1] = Integer.TYPE;
                        objD2 = al.c(touchSlop, packedPositionChild + 2055, iIndexOf + 25, -1636273263, false, str$$c, clsArr2);
                    }
                    cArr4[i10] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                } else {
                    int i11 = hjVar.c;
                    char c4 = cArr3[hjVar.c];
                    Object[] objArr4 = new Object[2];
                    objArr4[1] = Integer.valueOf(c2);
                    objArr4[i2] = Integer.valueOf(c4);
                    Object objD3 = al.d(-1755423365);
                    if (objD3 == null) {
                        byte b3 = (byte) i2;
                        objD3 = al.c((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), (ExpandableListView.getPackedPositionForGroup(i2) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i2) == 0L ? 0 : -1)) + 964, 24 - View.MeasureSpec.getMode(i2), 816916355, false, $$c((byte) 18, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i11] = ((Character) ((Method) objD3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr4[hjVar.c];
                Object[] objArr5 = {hjVar, hjVar};
                Object objD4 = al.d(-1890346561);
                if (objD4 == null) {
                    byte b4 = (byte) 0;
                    objD4 = al.c((char) ((ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 58393), 1763 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), 23 - ImageFormat.getBitsPerPixel(0), 683467591, false, $$c((byte) ($$b >>> 1), b4, b4), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                i2 = 0;
                i8 = 24;
            }
            cArr3 = cArr4;
        }
        if (i7 > 0) {
            char[] cArr5 = new char[i5];
            i = 0;
            System.arraycopy(cArr3, 0, cArr5, 0, i5);
            int i12 = i5 - i7;
            System.arraycopy(cArr5, 0, cArr3, i12, i7);
            System.arraycopy(cArr5, i7, cArr3, 0, i12);
        } else {
            i = 0;
        }
        if (!(!z)) {
            char[] cArr6 = new char[i5];
            hjVar.c = i;
            $10 = ($11 + 115) % 128;
            while (hjVar.c < i5) {
                $10 = ($11 + 55) % 128;
                cArr6[hjVar.c] = cArr3[(i5 - hjVar.c) - 1];
                hjVar.c++;
            }
            cArr3 = cArr6;
        }
        if (i6 > 0) {
            $10 = ($11 + 67) % 128;
            int i13 = 0;
            while (true) {
                hjVar.c = i13;
                if (hjVar.c >= i5) {
                    break;
                }
                cArr3[hjVar.c] = (char) (cArr3[hjVar.c] - iArr[2]);
                i13 = hjVar.c + 1;
            }
        }
        String str3 = new String(cArr3);
        int i14 = $10 + 3;
        $11 = i14 % 128;
        if (i14 % 2 != 0) {
            objArr[0] = str3;
        } else {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    public static class a {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        public static int a;
        private static int b;
        public static int c;
        private static int f;
        boolean d;
        boolean e;

        static {
            init$0();
            b = 0;
            f = 1;
        }

        /* JADX WARN: Removed duplicated region for block: B:20:0x001e  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x0026  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0026 -> B:23:0x0028). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static void g(short r6, byte r7, byte r8, java.lang.Object[] r9) {
            /*
                int r7 = r7 * 17
                int r7 = r7 + 1
                int r6 = r6 * 2
                int r6 = 101 - r6
                byte[] r0 = com.facetec.sdk.aw.a.$$a
                int r8 = r8 * 17
                int r8 = 21 - r8
                byte[] r1 = new byte[r7]
                r2 = 0
                if (r0 != 0) goto L16
                r3 = r7
                r4 = r2
                goto L28
            L16:
                r3 = r2
            L17:
                int r4 = r3 + 1
                byte r5 = (byte) r6
                r1[r3] = r5
                if (r4 != r7) goto L26
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                r9[r2] = r6
                return
            L26:
                r3 = r0[r8]
            L28:
                int r6 = r6 + r3
                int r6 = r6 + 3
                int r8 = r8 + 1
                r3 = r4
                goto L17
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aw.a.g(short, byte, byte, java.lang.Object[]):void");
        }

        static void init$0() {
            $$a = new byte[]{33, 2, 62, Ascii.ETB, 9, -5, -66, 53, -8, -1, -1, Ascii.FF, -18, -5, -56, 66, -18, 4, -64, 49, Ascii.DC4};
            $$b = 13;
        }

        public static void c(long j, long j2) throws Throwable {
            int i = f;
            int i2 = i & 29;
            int i3 = i2 + ((i ^ 29) | i2);
            b = i3 % 128;
            if (i3 % 2 != 0) {
                by.e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null);
                throw null;
            }
            Object obj = by.e.class.getField(com.appsamurai.storyly.util.ui.blur.c.c).get(null);
            int i4 = b;
            int i5 = ((((i4 | 86) << 1) - (i4 ^ 86)) - 1) % 128;
            f = i5;
            int i6 = i5 | 55;
            int i7 = i6 << 1;
            int i8 = -(i6 & (~(i5 & 55)));
            b = ((i7 & i8) + (i8 | i7)) % 128;
            try {
                Object[] objArr = {null, obj};
                byte[] bArr = $$a;
                byte b2 = (byte) (-bArr[9]);
                byte b3 = b2;
                Object[] objArr2 = new Object[1];
                g(b2, b3, b3, objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                byte b4 = (byte) (bArr[9] + 1);
                byte b5 = b4;
                Object[] objArr3 = new Object[1];
                g(b4, b5, b5, objArr3);
                Method method = cls.getMethod((String) objArr3[0], Context.class, by.e.class);
                method.setAccessible(true);
                method.invoke(null, objArr);
                b = (f + 101) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }

        a(boolean z, boolean z2) {
            this.e = z;
            this.d = z2;
        }

        public static int b() {
            int i = c;
            c = i + 1;
            if (i % 6012675 != 0) {
                return a;
            }
            int iMyPid = Process.myPid();
            a = iMyPid;
            return iMyPid;
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.aw$1 */
    final class AnonymousClass1 implements mg {
        private /* synthetic */ c a;
        private /* synthetic */ String b;
        private /* synthetic */ Context c;
        private /* synthetic */ boolean d;

        AnonymousClass1(Context context2, String str22, c cVar2, boolean z2) {
            context = context2;
            str = str22;
            cVar = cVar2;
            z = z2;
        }

        @Override // com.facetec.sdk.mg
        public final void d(mw mwVar) throws IOException {
            t.c = true;
            if (mwVar.e() != 200) {
                String strA = mwVar.b() != null ? mwVar.b().a() : "";
                Context context2 = context;
                com.facetec.sdk.c cVar2 = com.facetec.sdk.c.DIAGNOSTIC_UPLOAD_ERROR;
                StringBuilder sb = new StringBuilder("- URL: ");
                sb.append(str);
                sb.append(" - Status code: ");
                sb.append(mwVar.e());
                sb.append(" - Response body: ");
                sb.append(strA);
                t.c(context2, cVar2, sb.toString(), (Throwable) null);
            }
            if (mwVar.a()) {
                aw.e++;
                cVar.b();
            } else {
                cVar.d(z);
            }
        }

        @Override // com.facetec.sdk.mg
        public final void c(IOException iOException) {
            Context context2 = context;
            com.facetec.sdk.c cVar2 = com.facetec.sdk.c.DIAGNOSTIC_UPLOAD_ERROR;
            StringBuilder sb = new StringBuilder("Diagnostic Upload failed with IOException: ");
            sb.append(iOException.getMessage());
            t.c(context2, cVar2, sb.toString(), iOException);
            cVar.d(z);
        }
    }

    static abstract class c {
        void b() {
        }

        void d(boolean z) {
        }

        c() {
        }
    }

    static void c() {
        char[] cArr = new char[541];
        ByteBuffer.wrap("¹\u009c¹\u0089¹\u0092¹\u0093¹\u0094¸ð¸g¸D¸9¸Z¸g¸l¸m¸`¸g¸X¸d¸½¸é¸à¸Í¸·¸±¸¶¸º¸ô¸â¸è¸ô¸ï¸í¸ã¸ê¸÷¸ã¸ï¸ó¸ë¸à¸è¸è¸à¸æ¸ç¸³¸ë¸ê¸ã¸ï¸ð¸ê¸Ï¸Ì¸í¸ê¸Ê¸Ì¸ì¸è¸È¸Ö¸×¸´¸Ð¸ð¸ë¸ê¸Ê¸Õ¸è¸è¸÷¸ê¸è¸ê¸ï¸ê¸ð¸ö¸õ¸Ò¸°¸«¸Ì¸ì¸è¸Ï¸Ð¸²¸í¸è¸î¸±¸é¸³¸í¸à¸í¸\u0094¸¤¸Ç¸è¸ô¸ê¸ë¸õ¸è¸ï¸Í¸Ã¸í¸ì¸é¸õ¸Î¸Ì¸ô¸ì¸Ä¸Æ¸è¸î¸æ¸â¸î¸â¸ï¸Ï¸Î¸õ¸ê¸Ã¸Æ¸ì¸ô¸ö¸Ý¸½¸è¸è¸÷¸ê¸è¸ê¸Û¸Ü¸é¸ö¸é¸ì¸æ¸³¸î¸â¸í¸î¸ï¸í¸Ù¸æ¸ê¸é¸ì¸æ¸½¸÷¸ê¸â¸Ò¸Ò¸à¸â¸á¸à¸î¸ê¸¶¸à¸é¸ë¸â¸à¸Ý¸Ó¸ã¸í¸\u001e¹±¹·¹±¹½¹¶¹ ¹¯¹¬¹¥¹¯¹©¹²¹°¹¯¸®¸ç¸å¸Þ¸à¸â¸ë¸é¸à¸à¸î¸ð¸µ¸ã¸â¸à¸â¸à¸ã¸î¸ã¸í¸õ¸æ¸Ü¸°¸â¸è¸÷¸Þ¸ß¸ï¸á¸î¸â¸å¸ã¸ì¸Ð¸Ö¸ã¸í¸ï¸í¸Ý¸ß¸è¸õ¸é¸ô¸ð¸ê¸è¸ê¸ï¸ì¸ì¸°¸â¸ï¸ï¸æ¸ã¸¸¸ö¸é¸ê¸ê¸ã¸æ¸ï¸ï¸â¸ò¸j¸}¸z¸´¸à¸·¸à¸¹¸ü¸´¸î¸î¸æ¸æ¸î¸è¸í¸Î¸\n¸\u0003¸\t¸\u0017¸õ¸ê¸\r¸\t¸ö¸î¸\u0002¸\n¸\n¸\u0002¸\u0000¸\u0001¸²¸î¸á¸ã¸í¸Í¸Ë¸ï¸è¸ð¸Õ¸Ö¸×¸Ô¸è¸á¸ï¸õ¸Ë¸È¸ã¸ï¸Ô¸Ì¸à¸è¸è¸à¸æ¸ç¸¶¸ï¸ö¸ô¸ô¸Ø¸Ø¸ô¸ê¸Ü¸Ð¸é¸ë¸â¸à¸¾¸ï¸ã¸ê¸ë¸ð¸Ð¸Í¸â¸á¸æ¸æ¸Í¸«¸°¸Ò¸õ¸ö¸ð¸ê¸é¸ô¸ô¸ö¸ß¸Ø¸ï¸â¸ê¸÷¸õ¸ê¸î¸à¸á¸â¸Í¸Ê¸ê¸ë¸ð¸Ð¸´¸µ¸¶¸·¸³¸×¸ê¸í¸Ì¸Ï¸ê¸½¸Ò¸°¸«¸Ì¸ì¸è¸Ï¸Ð¸ð¸ë¸ê¸ã¸ï¸ð¸ê¸Ï¸Ì¸í¸ê¸Ê¸Ì¸ì¸è¸È¸Ö¸×¸«¸«¸´¸Ð¸ð¸ë¸ê¸Ê¸Õ¸è¸è¸÷¸ê¸è¸ê¸ï¸ê¸ð¸ö¸Þ¸J¸@¸ ¸4¸I¸@¸&¸*¸I¸U¸E¸3¸(¸3¸G¸9¸D¸3¸G¸_¸F¸=¸;¸5¸\"¸*¸3¸2¸T¸I¸A¸9¸.¸9¸C¸3¸*¸1¸:¸;¸=¸*¸.¸¬¸ä¸ê¸ä¸Î¸»¸Ó¸à¸Õ¸Ö¸á¸Û¸Ï¸Õ¸×¸Ö¸Ñ¸×¸Ç¸¹¸Á¸Ø¸Ò¸Ë¸Ø¸Í¸Ó¸ä¸Ø¸Ü¸Ý¸ë¸ö¸é¸Õ¸¶¸Â¸â¸Þ¸Ì¸Û¸Ú¸Ø¸Ë".getBytes("ISO-8859-1")).asCharBuffer().get(cArr, 0, 541);
        f = cArr;
        f132o = new char[]{5826, 5882, 5883, 5832, 5887, 5834, 5885, 5878, 5838, 5873, 5881, 5837, 5872, 5836, 5874, 5875, 5869, 5879, 5911, 5907, 5919, 5916, 5912, 5914, 5909, 5864, 5828, 5835, 5831};
        m = -1919674530;
        k = true;
        l = true;
    }

    static void e(Context context, e eVar) {
        b(new Object[]{context, eVar}, a.b(), a.b(), 232603451, -232603451, a.b(), a.b());
    }

    static ms b(Context context) {
        return (ms) b(new Object[]{context}, a.b(), a.b(), -1657118186, 1657118187, a.b(), a.b());
    }
}
