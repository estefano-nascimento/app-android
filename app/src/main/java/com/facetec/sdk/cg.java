package com.facetec.sdk;

import android.content.Context;
import android.graphics.ImageFormat;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.fl;
import com.facetec.sdk.gh;
import java.io.File;
import java.io.FileNotFoundException;
import java.nio.charset.StandardCharsets;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class cg {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    static boolean a;
    private static String b;
    private static String c;
    private static boolean d;
    private static boolean e;
    private static LinkedList<Long> f;
    private static boolean g;
    private static int h;
    private static long i;
    private static long j;
    private static int k;
    private static int l;
    private static int n;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r7, short r8, byte r9) {
        /*
            int r8 = r8 + 4
            byte[] r0 = com.facetec.sdk.cg.$$a
            int r7 = r7 * 4
            int r7 = 1 - r7
            byte[] r1 = new byte[r7]
            r2 = 0
            if (r0 != 0) goto L11
            r3 = r7
            r9 = r8
            r5 = r2
            goto L28
        L11:
            int r9 = 120 - r9
            r3 = r2
        L14:
            int r8 = r8 + 1
            byte r4 = (byte) r9
            int r5 = r3 + 1
            r1[r3] = r4
            if (r5 != r7) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r9
            r9 = r8
            r8 = r6
        L28:
            int r8 = r8 + r3
            r3 = r5
            r6 = r9
            r9 = r8
            r8 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cg.$$c(int, short, byte):java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x00ba, code lost:
    
        if (com.facetec.sdk.cg.j != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x00de, code lost:
    
        if (com.facetec.sdk.cg.j != 0) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x00e0, code lost:
    
        r7 = com.facetec.sdk.cg.j;
        com.facetec.sdk.cg.h = (com.facetec.sdk.cg.n + 105) % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x00f7, code lost:
    
        return 0L;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:?, code lost:
    
        return java.lang.Long.valueOf(r7 + 300000);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static /* synthetic */ java.lang.Object a(int r7, int r8, int r9, int r10, int r11, java.lang.Object[] r12, int r13) {
        /*
            Method dump skipped, instruction units count: 248
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cg.a(int, int, int, int, int, java.lang.Object[], int):java.lang.Object");
    }

    static void d() {
        i = 8021565811063862953L;
    }

    static void init$0() {
        $$a = new byte[]{93, 115, -44, -107};
        $$b = 201;
    }

    cg() {
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        k = 0;
        l = 1;
        h = 0;
        n = 1;
        d();
        c = "";
        d = false;
        e = false;
        b = "";
        a = false;
        k = (l + 19) % 128;
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void m(java.lang.String r33, int r34, java.lang.Object[] r35) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cg.m(java.lang.String, int, java.lang.Object[]):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        com.facetec.sdk.cg.f = new java.util.LinkedList<>();
        com.facetec.sdk.cg.j = 0;
        com.facetec.sdk.cg.g = false;
        com.facetec.sdk.cg.c = r10.getPackageName();
        com.facetec.sdk.cg.b = android.provider.Settings.Secure.getString(r10.getContentResolver(), "android_id");
        com.facetec.sdk.cg.e = ((java.lang.Boolean) a(692831660, com.facetec.sdk.fl.AnonymousClass10.a(), -692831658, com.facetec.sdk.fl.AnonymousClass10.a(), com.facetec.sdk.fl.AnonymousClass10.a(), new java.lang.Object[]{r10}, com.facetec.sdk.fl.AnonymousClass10.a())).booleanValue();
        com.facetec.sdk.cg.d = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0068, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:5:0x0012, code lost:
    
        if (com.facetec.sdk.cg.d != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
    
        if (com.facetec.sdk.cg.d != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        com.facetec.sdk.cg.n = (r0 + 105) % 128;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static void c(android.content.Context r10) {
        /*
            int r0 = com.facetec.sdk.cg.h
            int r1 = r0 + 101
            int r2 = r1 % 128
            com.facetec.sdk.cg.n = r2
            int r1 = r1 % 2
            r2 = 0
            if (r1 != 0) goto L15
            boolean r1 = com.facetec.sdk.cg.d
            r3 = 21
            int r3 = r3 / r2
            if (r1 == 0) goto L20
            goto L19
        L15:
            boolean r1 = com.facetec.sdk.cg.d
            if (r1 == 0) goto L20
        L19:
            int r0 = r0 + 105
            int r0 = r0 % 128
            com.facetec.sdk.cg.n = r0
            return
        L20:
            java.util.LinkedList r0 = new java.util.LinkedList
            r0.<init>()
            com.facetec.sdk.cg.f = r0
            r0 = 0
            com.facetec.sdk.cg.j = r0
            com.facetec.sdk.cg.g = r2
            java.lang.String r0 = r10.getPackageName()
            com.facetec.sdk.cg.c = r0
            android.content.ContentResolver r0 = r10.getContentResolver()
            java.lang.String r1 = "android_id"
            java.lang.String r0 = android.provider.Settings.Secure.getString(r0, r1)
            com.facetec.sdk.cg.b = r0
            r0 = 1
            java.lang.Object[] r8 = new java.lang.Object[r0]
            r8[r2] = r10
            int r6 = com.facetec.sdk.fl.AnonymousClass10.a()
            int r9 = com.facetec.sdk.fl.AnonymousClass10.a()
            r3 = 692831660(0x294bc5ac, float:4.5246508E-14)
            int r4 = com.facetec.sdk.fl.AnonymousClass10.a()
            r5 = -692831658(0xffffffffd6b43a56, float:-9.908132E13)
            int r7 = com.facetec.sdk.fl.AnonymousClass10.a()
            java.lang.Object r10 = a(r3, r4, r5, r6, r7, r8, r9)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            com.facetec.sdk.cg.e = r10
            com.facetec.sdk.cg.d = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.cg.c(android.content.Context):void");
    }

    static void a(Context context) {
        int i2 = n + 43;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (d) {
            f.add(Long.valueOf(new Date().getTime()));
            h(context);
            n = (h + 97) % 128;
        }
    }

    static void d(Context context) {
        int i2 = n;
        int i3 = i2 + 83;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!d) {
            h = (i2 + 29) % 128;
            return;
        }
        if (!f.isEmpty()) {
            n = (h + 19) % 128;
            f.removeLast();
        }
        a(context);
    }

    static void e(Context context) {
        int i2 = h;
        int i3 = i2 + 33;
        n = i3 % 128;
        if (i3 % 2 == 0) {
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        if (!g) {
            int i4 = i2 + 9;
            n = i4 % 128;
            g = i4 % 2 != 0;
            while (f.size() > 3) {
                f.removeFirst();
            }
            h(context);
        }
        n = (h + 73) % 128;
    }

    static void e(Context context, int i2) {
        int i3 = n + 79;
        h = i3 % 128;
        if (i3 % 2 != 0) {
            throw null;
        }
        if (e || i2 <= 0) {
            return;
        }
        long time = new Date().getTime();
        int i4 = 0;
        while (i4 < i2) {
            f.add(Long.valueOf(time));
            i4++;
            h = (n + 23) % 128;
        }
        h(context);
    }

    static void b(Context context) {
        int i2 = h + 109;
        n = i2 % 128;
        Object obj = null;
        if (i2 % 2 == 0) {
            obj.hashCode();
            throw null;
        }
        if (d) {
            if (!f.isEmpty()) {
                f.removeLast();
                h(context);
            }
            int i3 = n + 105;
            h = i3 % 128;
            if (i3 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
    }

    static boolean f(Context context) {
        if (bd.d) {
            n = (h + 99) % 128;
            return false;
        }
        long jLongValue = ((Long) a(56797156, fl.AnonymousClass10.a(), -56797155, fl.AnonymousClass10.a(), fl.AnonymousClass10.a(), new Object[]{context}, fl.AnonymousClass10.a())).longValue();
        if (jLongValue > 0) {
            return new Date().getTime() < jLongValue;
        }
        h = (n + 97) % 128;
        return false;
    }

    private static /* synthetic */ Object b(Object[] objArr) {
        long j2;
        Context context = (Context) objArr[0];
        n = (h + 117) % 128;
        Object obj = null;
        if (!f.isEmpty()) {
            long size = f.size();
            long jLongValue = f.peekLast().longValue();
            if (a) {
                int i2 = n + 85;
                h = i2 % 128;
                if (i2 % 2 != 0) {
                    obj.hashCode();
                    throw null;
                }
                j2 = 600000;
            } else {
                j2 = 300000;
            }
            while (!f.isEmpty()) {
                h = (n + 45) % 128;
                if (f.peekFirst().longValue() >= jLongValue - j2) {
                    break;
                }
                f.removeFirst();
            }
            if (f.size() >= (a ? 16L : 14L)) {
                j = jLongValue;
                f.clear();
            }
            if (f.size() != size) {
                h(context);
            }
        }
        return null;
    }

    private static /* synthetic */ Object d(Object[] objArr) {
        boolean z = false;
        Context context = (Context) objArr[0];
        int i2 = h + 17;
        n = i2 % 128;
        try {
            if (i2 % 2 == 0) {
                l(context);
            } else {
                l(context);
                z = true;
            }
        } catch (FileNotFoundException unused) {
        } catch (Exception e2) {
            ay.c(e2.getMessage());
            e2.getStackTrace();
        }
        h = (n + 43) % 128;
        return Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void k(Context context) {
        n = (h + 57) % 128;
        try {
            c(context.getCacheDir());
            int i2 = h + 81;
            n = i2 % 128;
            if (i2 % 2 == 0) {
                throw null;
            }
        } catch (Exception e2) {
            ay.c(e2.getMessage());
        }
    }

    private static void h(final Context context) {
        int i2 = h;
        n = (i2 + 27) % 128;
        if (context == null) {
            n = (i2 + 39) % 128;
        } else {
            dk.b(new Runnable() { // from class: com.facetec.sdk.cg$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    cg.k(context);
                }
            });
        }
    }

    private static void l(Context context) throws Exception {
        byte[] bArr = (byte[]) bm.c(new Object[]{new File(context.getCacheDir(), a()), b()}, gh.b.d(), -1300678471, gh.b.d(), 1300678472, gh.b.d(), gh.b.d());
        JSONObject jSONObject = new JSONObject(new String(bArr, 0, bArr.length, StandardCharsets.UTF_8));
        f.clear();
        Object[] objArr = new Object[1];
        m("\uee89\u2436", ExpandableListView.getPackedPositionGroup(0L) + 51893, objArr);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(((String) objArr[0]).intern());
        if (jSONArrayOptJSONArray != null) {
            int i2 = 0;
            while (i2 < jSONArrayOptJSONArray.length()) {
                f.add(Long.valueOf(jSONArrayOptJSONArray.getLong(i2)));
                i2++;
                h = (n + 3) % 128;
            }
            Collections.sort(f);
        }
        Object[] objArr2 = new Object[1];
        m("\uee83\ud8b8", 13859 - KeyEvent.keyCodeFromString(""), objArr2);
        j = jSONObject.optLong(((String) objArr2[0]).intern(), 0L);
        Object[] objArr3 = new Object[1];
        m("\uee87\ue43f", TextUtils.indexOf("", "", 0) + 2741, objArr3);
        g = jSONObject.optBoolean(((String) objArr3[0]).intern(), false);
        n = (h + 93) % 128;
    }

    private static void c(File file) throws Exception {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<Long> it = f.iterator();
        while (it.hasNext()) {
            h = (n + 107) % 128;
            jSONArray.put(it.next().longValue());
        }
        Object[] objArr = new Object[1];
        m("\uee89\u2436", (ViewConfiguration.getEdgeSlop() >> 16) + 51893, objArr);
        jSONObject.put(((String) objArr[0]).intern(), jSONArray);
        Object[] objArr2 = new Object[1];
        m("\uee83\ud8b8", 13859 - Gravity.getAbsoluteGravity(0, 0), objArr2);
        jSONObject.put(((String) objArr2[0]).intern(), j);
        Object[] objArr3 = new Object[1];
        m("\uee87\ue43f", 2741 - KeyEvent.keyCodeFromString(""), objArr3);
        jSONObject.put(((String) objArr3[0]).intern(), g);
        Object[] objArr4 = new Object[1];
        m("\uee9d", 42588 - ExpandableListView.getPackedPositionChild(0L), objArr4);
        jSONObject.put(((String) objArr4[0]).intern(), ay.a(16, 128));
        bm.b(new File(file, a()), b(), jSONObject.toString().getBytes(StandardCharsets.UTF_8));
        int i2 = n + 119;
        h = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 40 / 0;
        }
    }

    private static String a() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        sb.append(b);
        Object[] objArr = new Object[1];
        m("\uee83\uebd1\ue42e\ue177\ufbc4\uf40f\uf17d쮇쐁셟\udba9퓱텼ꮛꓯꄤ뮚듼넳讍蓗", 1362 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr);
        sb.append(((String) objArr[0]).intern());
        String strC = bn.c(sb.toString());
        int i2 = n + 105;
        h = i2 % 128;
        if (i2 % 2 == 0) {
            return strC;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static byte[] b() throws Exception {
        StringBuilder sb = new StringBuilder();
        sb.append(c);
        sb.append(b);
        Object[] objArr = new Object[1];
        m("\uee83뛭幖\ue7c3輴咻ﰕ葋ⷬ\uf55f體", ImageFormat.getBitsPerPixel(0) + 22638, objArr);
        sb.append(((String) objArr[0]).intern());
        byte[] bArrD = bn.d(sb.toString());
        n = (h + 79) % 128;
        return bArrD;
    }

    private static boolean j(Context context) {
        return ((Boolean) a(692831660, fl.AnonymousClass10.a(), -692831658, fl.AnonymousClass10.a(), fl.AnonymousClass10.a(), new Object[]{context}, fl.AnonymousClass10.a())).booleanValue();
    }

    private static void g(Context context) {
        a(634466043, fl.AnonymousClass10.a(), -634466043, fl.AnonymousClass10.a(), fl.AnonymousClass10.a(), new Object[]{context}, fl.AnonymousClass10.a());
    }

    static long i(Context context) {
        return ((Long) a(56797156, fl.AnonymousClass10.a(), -56797155, fl.AnonymousClass10.a(), fl.AnonymousClass10.a(), new Object[]{context}, fl.AnonymousClass10.a())).longValue();
    }
}
