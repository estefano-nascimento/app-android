package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facetec.sdk.ab;
import com.fasterxml.jackson.core.json.ByteSourceJsonBootstrapper;
import com.google.common.base.Ascii;
import com.google.common.primitives.SignedBytes;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class ab {
    private Context b;
    List<v> a = new ArrayList();
    private int c = 2;
    private int h = 0;
    int e = 0;
    int d = 0;
    private boolean j = false;
    private boolean f = false;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static final class b {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final b a;
        public static final b b;
        public static final b c;
        public static final b d;
        public static final b e;
        public static final b f;
        private static char[] h;
        private static long i;
        private static final /* synthetic */ b[] j;
        private static int k;
        private static int l;
        private static int m;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static int f124o;
        final String g;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x002c). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r6, short r7, int r8) {
            /*
                byte[] r0 = com.facetec.sdk.ab.b.$$a
                int r7 = 106 - r7
                int r8 = r8 * 2
                int r8 = 4 - r8
                int r6 = r6 * 4
                int r1 = 1 - r6
                byte[] r1 = new byte[r1]
                r2 = 0
                int r6 = 0 - r6
                if (r0 != 0) goto L17
                r3 = r8
                r4 = r2
                r8 = r6
                goto L2c
            L17:
                r3 = r2
            L18:
                byte r4 = (byte) r7
                r1[r3] = r4
                if (r3 != r6) goto L23
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L23:
                r4 = r0[r8]
                int r3 = r3 + 1
                r5 = r8
                r8 = r7
                r7 = r4
                r4 = r3
                r3 = r5
            L2c:
                int r7 = -r7
                int r3 = r3 + 1
                int r7 = r7 + r8
                r8 = r3
                r3 = r4
                goto L18
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ab.b.$$c(int, short, int):java.lang.String");
        }

        static void c() {
            h = new char[]{27752};
            i = 5852963399183560383L;
        }

        static void init$0() {
            $$a = new byte[]{SignedBytes.MAX_POWER_OF_TWO, Ascii.SYN, ByteSourceJsonBootstrapper.UTF8_BOM_1, -83};
            $$b = 219;
        }

        private static /* synthetic */ b[] a() {
            int i2 = m + 81;
            k = i2 % 128;
            if (i2 % 2 == 0) {
                return new b[]{c, a, e, d, b, f};
            }
            b[] bVarArr = new b[61];
            bVarArr[0] = c;
            bVarArr[1] = a;
            bVarArr[4] = e;
            bVarArr[2] = d;
            bVarArr[5] = b;
            bVarArr[5] = f;
            return bVarArr;
        }

        public static b valueOf(String str) {
            int i2 = k + 47;
            m = i2 % 128;
            b bVar = (b) Enum.valueOf(b.class, str);
            if (i2 % 2 == 0) {
                int i3 = 75 / 0;
            }
            return bVar;
        }

        public static b[] values() {
            m = (k + 73) % 128;
            b[] bVarArr = (b[]) j.clone();
            m = (k + 7) % 128;
            return bVarArr;
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            l = 0;
            f124o = 1;
            k = 0;
            m = 1;
            c();
            c = new b("HASH_SET_ARRAY", 0, "haia");
            a = new b("VERSION", 1, "v");
            Object[] objArr = new Object[1];
            n(-TextUtils.lastIndexOf("", '0'), (char) View.MeasureSpec.getMode(0), ViewConfiguration.getWindowTouchSlop() >> 8, objArr);
            e = new b("REVISION", 2, ((String) objArr[0]).intern());
            d = new b("SIZE", 3, "s");
            b = new b("SESSION_COUNT", 4, "sc");
            f = new b("TAMPERING_DETECTED", 5, "td");
            j = a();
            int i2 = f124o + 103;
            l = i2 % 128;
            if (i2 % 2 != 0) {
                throw null;
            }
        }

        private b(String str, int i2, String str2) {
            this.g = str2;
        }

        private static void n(int i2, char c2, int i3, Object[] objArr) throws Throwable {
            hh hhVar = new hh();
            long[] jArr = new long[i2];
            hhVar.e = 0;
            while (hhVar.e < i2) {
                $10 = ($11 + 13) % 128;
                int i4 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(h[i3 + i4])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        byte b2 = (byte) 0;
                        byte b3 = (byte) (b2 + 1);
                        objD = al.c((char) (45149 - ((byte) KeyEvent.getModifierMetaStateMask())), 2151 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), 23 - TextUtils.lastIndexOf("", '0', 0, 0), 1926116241, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(i), Integer.valueOf(c2)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        byte b4 = (byte) 0;
                        byte b5 = b4;
                        objD2 = al.c((char) Drawable.resolveOpacity(0, 0), Color.red(0) + 1834, 25 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), -1880730373, false, $$c(b4, b5, b5), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        char cResolveSizeAndState = (char) View.resolveSizeAndState(0, 0, 0);
                        int iKeyCodeFromString = KeyEvent.keyCodeFromString("");
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        byte length = (byte) $$a.length;
                        objD3 = al.c(cResolveSizeAndState, 2341 - iKeyCodeFromString, (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) + 23, -1839099840, false, $$c((byte) 0, length, (byte) (length - 4)), new Class[]{Object.class, Object.class});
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
                    char cArgb = (char) Color.argb(0, 0, 0, 0);
                    int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
                    byte length2 = (byte) $$a.length;
                    objD4 = al.c(cArgb, (scrollBarFadeDuration >> 16) + 2341, 23 - iIndexOf, -1839099840, false, $$c((byte) 0, length2, (byte) (length2 - 4)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
            }
            String str = new String(cArr);
            $11 = ($10 + 115) % 128;
            objArr[0] = str;
        }
    }

    static final class e {
        int a;
        int d;

        e(int i, int i2) {
            this.d = i;
            this.a = i2;
        }
    }

    ab(Context context) {
        this.b = context.getApplicationContext();
    }

    final List<e> c() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < this.a.size(); i++) {
            e eVar = new e(i, i);
            if (this.a.get(i).b == x.DETECTED) {
                eVar.a -= this.a.size();
            }
            if (this.a.get(i).e == x.DETECTED) {
                eVar.a -= this.a.size();
            }
            if (this.a.get(i).h == x.DETECTED) {
                eVar.a -= this.a.size();
            }
            arrayList.add(eVar);
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.facetec.sdk.ab$$ExternalSyntheticLambda0
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ab.a((ab.e) obj, (ab.e) obj2);
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ int a(e eVar, e eVar2) {
        return eVar.a - eVar2.a;
    }

    final JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        Iterator<v> it = this.a.iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next().b());
        }
        try {
            for (b bVar : b.values()) {
                switch (AnonymousClass4.c[bVar.ordinal()]) {
                    case 1:
                        jSONObject.put(bVar.g, jSONArray);
                        break;
                    case 2:
                        jSONObject.put(bVar.g, this.c);
                        break;
                    case 3:
                        jSONObject.put(bVar.g, this.h);
                        break;
                    case 4:
                        jSONObject.put(bVar.g, this.e);
                        break;
                    case 5:
                        jSONObject.put(bVar.g, this.d);
                        break;
                    case 6:
                        jSONObject.put(bVar.g, this.j);
                        break;
                }
            }
        } catch (JSONException e2) {
            Context context = this.b;
            c cVar = c.F2F_ERROR;
            StringBuilder sb = new StringBuilder("Error 4470: ");
            sb.append(e2.getMessage());
            t.c(context, cVar, sb.toString(), e2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ab$4, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass4 {
        static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[b.values().length];
            c = iArr;
            try {
                iArr[b.c.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[b.a.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                c[b.e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                c[b.d.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                c[b.b.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                c[b.f.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static ab e(Context context, String str) {
        ab abVar = new ab(context);
        if (str != null && !str.isEmpty()) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONArray jSONArray = jSONObject.getJSONArray(b.c.g);
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(v.b(jSONArray.getJSONObject(i).toString()));
                }
                for (b bVar : b.values()) {
                    switch (AnonymousClass4.c[bVar.ordinal()]) {
                        case 1:
                            abVar.a = arrayList;
                            break;
                        case 2:
                            abVar.c = jSONObject.getInt(bVar.g);
                            break;
                        case 3:
                            abVar.h = jSONObject.getInt(bVar.g);
                            break;
                        case 4:
                            abVar.e = jSONObject.getInt(bVar.g);
                            break;
                        case 5:
                            abVar.d = jSONObject.getInt(bVar.g);
                            break;
                        case 6:
                            abVar.j = jSONObject.getBoolean(bVar.g);
                            break;
                    }
                }
                abVar.f = true;
                abVar.h++;
            } catch (Exception e2) {
                abVar.j = true;
                c cVar = c.F2F_ERROR;
                StringBuilder sb = new StringBuilder("Error 4471: ");
                sb.append(e2.getMessage());
                t.c(context, cVar, sb.toString(), e2);
            }
        }
        return abVar;
    }
}
