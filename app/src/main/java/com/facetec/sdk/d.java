package com.facetec.sdk;

import android.content.ContentResolver;
import android.content.Context;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.provider.Settings;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.gh;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.io.FileNotFoundException;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class d {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static byte[] b;
    private static d c;
    private static a e;
    private static /* synthetic */ boolean f;
    private static int g;
    private static int h;
    private static Object i;
    private static char[] j;
    private static int m;
    private static int n;
    private b a;
    private ab d;

    enum a {
        Old,
        New
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r6, short r7, short r8) {
        /*
            byte[] r0 = com.facetec.sdk.d.$$a
            int r8 = r8 * 4
            int r8 = r8 + 1
            int r6 = r6 + 4
            int r7 = r7 + 98
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L12
            r3 = r8
            r4 = r2
            goto L24
        L12:
            r3 = r2
        L13:
            int r4 = r3 + 1
            int r6 = r6 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            r3 = r0[r6]
        L24:
            int r3 = -r3
            int r7 = r7 + r3
            r3 = r4
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.d.$$c(short, short, short):java.lang.String");
    }

    static void e() {
        j = new char[]{47293, 47336, 47336, 47344, 47338, 47343, 47342, 47337, 47293, 47336, 47337, 47337, 47329, 47323, 47174, 47175, 47170, 47183, 47170, 47175, 47130, 47141, 47169, 47174, 47175, 47170, 47176, 47168, 47152, 47124, 47507, 47505, 47507, 47507, 47512, 47346, 47222, 47216, 47218, 47231, 47219, 47221, 47208, 47211, 47221, 47115, 47507, 47498, 47511, 47519, 47510, 47510, 47507, 47516, 47504, 47282, 47336, 47341, 47348, 47261, 47296, 47327, 47342, 47342, 47318, 47326, 47348, 47324, 47315, 47338, 47339, 47328, 47109, 47495, 47209, 47201, 47225, 47225, 47213, 47215, 47494, 47224, 47219, 47494, 47493, 47214};
    }

    static void init$0() {
        $$a = new byte[]{34, -103, 8, 97};
        $$b = 131;
    }

    private d(Context context) throws Throwable {
        this.a = new b();
        this.d = new ab(context);
        try {
            byte[] bArr = (byte[]) bm.c(new Object[]{context, g(context), h(context)}, gh.b.d(), 1741551005, gh.b.d(), -1741551003, gh.b.d(), gh.b.d());
            JSONObject jSONObject = new JSONObject(new String(bArr, 0, bArr.length, StandardCharsets.UTF_8));
            Object[] objArr = new Object[1];
            k(false, "\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000", new int[]{0, 8, 0, 0}, objArr);
            String strOptString = jSONObject.optString(((String) objArr[0]).intern(), "");
            Object[] objArr2 = new Object[1];
            k(false, "\u0001\u0001\u0000\u0000\u0000", new int[]{8, 5, 0, 0}, objArr2);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(((String) objArr2[0]).intern());
            if (!strOptString.isEmpty()) {
                this.a = b.e(new JSONObject(strOptString));
            }
            if (jSONObjectOptJSONObject != null) {
                this.d = ab.e(context, jSONObjectOptJSONObject.toString());
            }
        } catch (FileNotFoundException unused) {
        } catch (Exception e2) {
            n.b(e2);
        }
    }

    private static d a(Context context) {
        d dVar;
        synchronized (d.class) {
            h = (g + 41) % 128;
            if (c == null) {
                c = new d(context);
                g = (h + 119) % 128;
            }
            dVar = c;
        }
        return dVar;
    }

    private static b c() {
        b bVar;
        synchronized (d.class) {
            int i2 = h;
            g = (i2 + 95) % 128;
            d dVar = c;
            if (dVar == null) {
                try {
                    Object[] objArr = new Object[1];
                    k(true, "\u0001\u0001\u0001\u0000\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000", new int[]{13, 16, 88, 0}, objArr);
                    throw new RuntimeException(((String) objArr[0]).intern());
                } catch (Exception e2) {
                    n.b(e2);
                    return new b();
                }
            }
            int i3 = i2 + 109;
            g = i3 % 128;
            if (i3 % 2 != 0) {
                bVar = dVar.a;
                int i4 = 67 / 0;
            } else {
                bVar = dVar.a;
            }
        }
        return bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v2, types: [android.content.Context] */
    /* JADX WARN: Type inference failed for: r3v5, types: [int] */
    static ab e(Context context) {
        ab abVar;
        synchronized (d.class) {
            int i2 = g + 3;
            h = i2 % 128;
            try {
                if (i2 % 2 == 0) {
                    abVar = a(context).d;
                    int i3 = 6 / 0;
                } else {
                    abVar = a(context).d;
                }
                context = (h + 41) % 128;
                g = context;
            } catch (Exception unused) {
                return new ab(context);
            }
        }
        return abVar;
    }

    static a d(Context context) {
        a aVar;
        synchronized (d.class) {
            int i2 = g + 73;
            h = i2 % 128;
            if (i2 % 2 != 0) {
                f(context);
                h = (g + 101) % 128;
                aVar = e;
            } else {
                f(context);
                Object obj = null;
                obj.hashCode();
                throw null;
            }
        }
        return aVar;
    }

    static void c(Context context, ab abVar) {
        synchronized (d.class) {
            int i2 = g + 55;
            h = i2 % 128;
            try {
                if (i2 % 2 == 0) {
                    d dVarA = a(context);
                    dVarA.d = abVar;
                    dVarA.b(context);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                d dVarA2 = a(context);
                dVarA2.d = abVar;
                dVarA2.b(context);
            } catch (Exception e2) {
                n.b(e2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void b(android.content.Context r9) throws java.lang.Exception {
        /*
            r8 = this;
            int r0 = com.facetec.sdk.d.g
            int r0 = r0 + 113
            int r1 = r0 % 128
            com.facetec.sdk.d.h = r1
            int r0 = r0 % 2
            r1 = 0
            if (r0 != 0) goto L15
            boolean r0 = com.facetec.sdk.d.f
            r2 = 75
            int r2 = r2 / r1
            if (r0 != 0) goto L32
            goto L19
        L15:
            boolean r0 = com.facetec.sdk.d.f
            if (r0 != 0) goto L32
        L19:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.Thread r2 = r2.getThread()
            boolean r0 = r0.equals(r2)
            if (r0 != 0) goto L2c
            goto L32
        L2c:
            java.lang.AssertionError r9 = new java.lang.AssertionError
            r9.<init>()
            throw r9
        L32:
            com.facetec.sdk.d.c = r8
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            com.facetec.sdk.d$b r2 = r8.a
            java.lang.String r2 = r2.c()
            r3 = 8
            int[] r4 = new int[]{r1, r3, r1, r1}
            r5 = 1
            java.lang.Object[] r6 = new java.lang.Object[r5]
            java.lang.String r7 = "\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000"
            k(r1, r7, r4, r6)
            r4 = r6[r1]
            java.lang.String r4 = (java.lang.String) r4
            java.lang.String r4 = r4.intern()
            r0.put(r4, r2)
            r2 = 5
            int[] r2 = new int[]{r3, r2, r1, r1}
            java.lang.Object[] r3 = new java.lang.Object[r5]
            java.lang.String r4 = "\u0001\u0001\u0000\u0000\u0000"
            k(r1, r4, r2, r3)
            r2 = r3[r1]
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r2 = r2.intern()
            com.facetec.sdk.ab r3 = r8.d
            org.json.JSONObject r3 = r3.e()
            r0.put(r2, r3)
            r2 = 29
            r3 = 174(0xae, float:2.44E-43)
            r4 = 6
            int[] r2 = new int[]{r2, r4, r3, r4}
            java.lang.Object[] r3 = new java.lang.Object[r5]
            java.lang.String r4 = "\u0000\u0001\u0001\u0000\u0001\u0000"
            k(r1, r4, r2, r3)
            r1 = r3[r1]
            java.lang.String r1 = (java.lang.String) r1
            java.lang.String r1 = r1.intern()
            r2 = 16
            r3 = 32
            java.lang.String r2 = com.facetec.sdk.ay.a(r2, r3)
            r0.put(r1, r2)
            java.lang.String r0 = r0.toString()
            java.nio.charset.Charset r1 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r0 = r0.getBytes(r1)
            java.lang.String r1 = g(r9)
            byte[] r2 = h(r9)
            com.facetec.sdk.bm.d(r9, r1, r2, r0)
            int r9 = com.facetec.sdk.d.g
            int r9 = r9 + 73
            int r9 = r9 % 128
            com.facetec.sdk.d.h = r9
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.d.b(android.content.Context):void");
    }

    private static byte[] f(Context context) throws Exception {
        ContentResolver contentResolver = context.getContentResolver();
        Object[] objArr = new Object[1];
        k(false, "\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0001", new int[]{35, 10, 139, 0}, objArr);
        String string = Settings.Secure.getString(contentResolver, ((String) objArr[0]).intern());
        StringBuilder sb = new StringBuilder();
        sb.append(context.getPackageName());
        sb.append(string);
        Object[] objArr2 = new Object[1];
        k(false, "\u0000\u0000\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0001", new int[]{45, 10, 171, 2}, objArr2);
        sb.append(((String) objArr2[0]).intern());
        String strC = bn.c(sb.toString());
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getPackageName());
        sb2.append(string);
        Object[] objArr3 = new Object[1];
        k(false, "\u0000\u0000\u0001\u0000", new int[]{55, 4, 3, 0}, objArr3);
        sb2.append(((String) objArr3[0]).intern());
        String strC2 = bn.c(sb2.toString());
        try {
            byte[] bArrA = bm.a(context, strC);
            if (bArrA.length > 0) {
                h = (g + 85) % 128;
                try {
                    e = a.values()[bm.c(context, strC2)];
                    h = (g + 9) % 128;
                } catch (Exception unused) {
                }
                return bArrA;
            }
        } catch (FileNotFoundException unused2) {
        }
        byte[] bArrD = ay.d(32, 128);
        bm.e(context, strC, bArrD);
        a aVar = a.New;
        e = aVar;
        bm.b(context, strC2, (byte) aVar.ordinal());
        return bArrD;
    }

    private static void k(boolean z, String str, int[] iArr, Object[] objArr) throws Throwable {
        char[] cArr;
        int i2;
        int length;
        char[] cArr2;
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        hj hjVar = new hj();
        int i3 = 0;
        int i4 = iArr[0];
        byte b2 = 1;
        int i5 = iArr[1];
        int i6 = iArr[2];
        int i7 = iArr[3];
        char[] cArr3 = j;
        long j2 = 0;
        if (cArr3 != null) {
            int i8 = $11 + 119;
            $10 = i8 % 128;
            if (i8 % 2 != 0) {
                length = cArr3.length;
                cArr2 = new char[length];
            } else {
                length = cArr3.length;
                cArr2 = new char[length];
            }
            int i9 = 0;
            while (i9 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr3[i9])};
                    Object objD = al.d(-1287922392);
                    if (objD == null) {
                        objD = al.c((char) ExpandableListView.getPackedPositionGroup(j2), 2460 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 25 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, new Class[]{Integer.TYPE});
                    }
                    cArr2[i9] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i9++;
                    j2 = 0;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr3 = cArr2;
        }
        char[] cArr4 = new char[i5];
        System.arraycopy(cArr3, i4, cArr4, 0, i5);
        if (bArr != null) {
            char[] cArr5 = new char[i5];
            hjVar.c = 0;
            $11 = ($10 + 121) % 128;
            char c2 = 0;
            while (hjVar.c < i5) {
                if (bArr[hjVar.c] == b2) {
                    int i10 = hjVar.c;
                    char c3 = cArr4[hjVar.c];
                    Object[] objArr3 = new Object[2];
                    objArr3[b2] = Integer.valueOf(c2);
                    objArr3[i3] = Integer.valueOf(c3);
                    Object objD2 = al.d(966199657);
                    if (objD2 == null) {
                        byte b3 = (byte) (-1);
                        byte b4 = (byte) (b3 + 1);
                        objD2 = al.c((char) ((-1) - TextUtils.lastIndexOf("", '0')), 2055 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 24 - TextUtils.getCapsMode("", i3, i3), -1636273263, false, $$c(b3, b4, b4), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr5[i10] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                } else {
                    int i11 = hjVar.c;
                    Object[] objArr4 = {Integer.valueOf(cArr4[hjVar.c]), Integer.valueOf(c2)};
                    Object objD3 = al.d(-1755423365);
                    if (objD3 == null) {
                        byte b5 = (byte) (-1);
                        objD3 = al.c((char) (1 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1))), 964 - TextUtils.indexOf("", "", 0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 25, 816916355, false, $$c(b5, (byte) (b5 & 6), (byte) 0), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr5[i11] = ((Character) ((Method) objD3).invoke(null, objArr4)).charValue();
                }
                c2 = cArr5[hjVar.c];
                Object[] objArr5 = {hjVar, hjVar};
                Object objD4 = al.d(-1890346561);
                if (objD4 == null) {
                    byte b6 = (byte) (-1);
                    byte b7 = (byte) (b6 & 5);
                    objD4 = al.c((char) ((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 58393), 1764 - (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)), View.MeasureSpec.getMode(0) + 24, 683467591, false, $$c(b6, b7, (byte) (b7 - 5)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                i3 = 0;
                b2 = 1;
            }
            $11 = ($10 + 105) % 128;
            cArr4 = cArr5;
        }
        if (i7 > 0) {
            char[] cArr6 = new char[i5];
            System.arraycopy(cArr4, 0, cArr6, 0, i5);
            int i12 = i5 - i7;
            System.arraycopy(cArr6, 0, cArr4, i12, i7);
            System.arraycopy(cArr6, i7, cArr4, 0, i12);
        }
        if (z) {
            int i13 = $11 + 121;
            $10 = i13 % 128;
            if (i13 % 2 != 0) {
                cArr = new char[i5];
                i2 = 1;
            } else {
                cArr = new char[i5];
                i2 = 0;
            }
            while (true) {
                hjVar.c = i2;
                if (hjVar.c >= i5) {
                    break;
                }
                int i14 = $11 + 25;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    cArr[hjVar.c] = cArr4[(i5 << hjVar.c) % 1];
                    i2 = hjVar.c % 0;
                } else {
                    cArr[hjVar.c] = cArr4[(i5 - hjVar.c) - 1];
                    i2 = hjVar.c + 1;
                }
            }
            cArr4 = cArr;
        }
        if (i6 > 0) {
            $11 = ($10 + 113) % 128;
            int i15 = 0;
            while (true) {
                hjVar.c = i15;
                if (hjVar.c >= i5) {
                    break;
                }
                cArr4[hjVar.c] = (char) (cArr4[hjVar.c] - iArr[2]);
                i15 = hjVar.c + 1;
            }
        }
        objArr[0] = new String(cArr4);
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        m = 0;
        n = 1;
        g = 0;
        h = 1;
        e();
        int i2 = m;
        n = (i2 + 61) % 128;
        n = (i2 + 81) % 128;
        f = true;
        b = null;
        c = null;
        e = a.Old;
        i = new Object();
    }

    static byte[] c(Context context) throws Exception {
        synchronized (i) {
            if (b == null) {
                b = f(context);
            }
        }
        return bn.b(b);
    }

    static void c(Context context, b bVar) {
        synchronized (d.class) {
            int i2 = h + 13;
            g = i2 % 128;
            try {
                if (i2 % 2 != 0) {
                    d dVarA = a(context);
                    dVarA.a = bVar;
                    dVarA.b(context);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                d dVarA2 = a(context);
                dVarA2.a = bVar;
                dVarA2.b(context);
                g = (h + 97) % 128;
            } catch (Exception e2) {
                n.b(e2);
            }
        }
    }

    static boolean a() {
        int i2 = g + 37;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            if (!bd.f) {
                return c().a.booleanValue();
            }
            int i3 = h + 115;
            g = i3 % 128;
            if (i3 % 2 == 0) {
                return true;
            }
            throw null;
        }
        boolean z = bd.f;
        throw null;
    }

    static int d() {
        h = (g + 63) % 128;
        int iIntValue = c().c.intValue();
        g = (h + 115) % 128;
        return iIntValue;
    }

    private static String g(Context context) throws Exception {
        g = (h + 115) % 128;
        byte[] bArrC = c(context);
        Object[] objArr = new Object[1];
        k(true, "\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0000\u0001", new int[]{59, 13, 0, 0}, objArr);
        String strB = bn.b(bArrC, ((String) objArr[0]).intern());
        int i2 = g + 35;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            int i3 = 25 / 0;
        }
        return strB;
    }

    private static byte[] h(Context context) throws Exception {
        g = (h + 79) % 128;
        byte[] bArrC = c(context);
        Object[] objArr = new Object[1];
        k(false, "\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0000", new int[]{72, 14, 147, 9}, objArr);
        byte[] bArrD = bn.d(bArrC, ((String) objArr[0]).intern());
        int i2 = g + 93;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            return bArrD;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    static final class b {
        String d;
        String e;
        Integer f;
        Integer i;
        Boolean a = Boolean.FALSE;
        Integer c = 10;
        Boolean b = Boolean.FALSE;
        private Boolean h = Boolean.TRUE;

        b() {
        }

        enum c {
            ID("id"),
            APP_SEND_DIAGNOSTICS(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_DESCRIPTION),
            DIAGNOSTICS_SIZE("ds"),
            CACHE_KEY("ck"),
            IS_VERSION_DEPRECATED("vd"),
            RECENT_FAILURES("rf"),
            APPLICATION_ID("ai"),
            IS_LATEST_VERSION("lv");

            final String f;

            c(String str) {
                this.f = str;
            }
        }

        static b e(JSONObject jSONObject) throws JSONException {
            b bVar = new b();
            for (c cVar : c.values()) {
                switch (AnonymousClass3.b[cVar.ordinal()]) {
                    case 1:
                        bVar.d = jSONObject.getString(cVar.f);
                        break;
                    case 2:
                        bVar.a = Boolean.valueOf(jSONObject.getBoolean(cVar.f));
                        break;
                    case 3:
                        bVar.c = Integer.valueOf(jSONObject.getInt(cVar.f));
                        break;
                    case 4:
                        bVar.e = jSONObject.getString(cVar.f);
                        break;
                    case 5:
                        bVar.b = Boolean.valueOf(jSONObject.getBoolean(cVar.f));
                        break;
                    case 6:
                        bVar.f = Integer.valueOf(jSONObject.getInt(cVar.f));
                        break;
                    case 7:
                        bVar.i = Integer.valueOf(jSONObject.getInt(cVar.f));
                        break;
                    case 8:
                        bVar.h = Boolean.valueOf(jSONObject.getBoolean(cVar.f));
                        break;
                }
            }
            return bVar;
        }

        final String c() {
            int i;
            JSONObject jSONObject = new JSONObject();
            try {
            } catch (JSONException e) {
                e.printStackTrace();
            }
            for (c cVar : c.values()) {
                switch (AnonymousClass3.b[cVar.ordinal()]) {
                    case 1:
                        jSONObject.put(cVar.f, this.d);
                        continue;
                        break;
                    case 2:
                        jSONObject.put(cVar.f, this.a);
                        continue;
                        break;
                    case 3:
                        jSONObject.put(cVar.f, this.c);
                        continue;
                        break;
                    case 4:
                        jSONObject.put(cVar.f, this.e);
                        continue;
                        break;
                    case 5:
                        jSONObject.put(cVar.f, this.b);
                        continue;
                        break;
                    case 6:
                        jSONObject.put(cVar.f, this.f);
                        continue;
                        break;
                    case 7:
                        jSONObject.put(cVar.f, this.i);
                        continue;
                        break;
                    case 8:
                        jSONObject.put(cVar.f, this.h);
                        continue;
                        break;
                    default:
                        continue;
                        break;
                }
                e.printStackTrace();
                return jSONObject.toString();
            }
            return jSONObject.toString();
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.d$3, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[b.c.values().length];
            b = iArr;
            try {
                iArr[b.c.ID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[b.c.APP_SEND_DIAGNOSTICS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[b.c.DIAGNOSTICS_SIZE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[b.c.CACHE_KEY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[b.c.IS_VERSION_DEPRECATED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[b.c.RECENT_FAILURES.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[b.c.APPLICATION_ID.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[b.c.IS_LATEST_VERSION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }
}
