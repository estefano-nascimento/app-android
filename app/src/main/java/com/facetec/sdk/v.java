package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.extractor.extractor.ts.TsExtractor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class v {
    List<List<Integer>> a = new ArrayList();
    int c = 0;
    int d = 0;
    x b = x.NOT_RAN;
    x e = x.NOT_RAN;
    x h = x.NOT_RAN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    static final class e {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        public static final e a;
        public static final e b;
        public static final e c;
        public static final e d;
        public static final e e;
        private static final /* synthetic */ e[] f;
        private static char g;
        private static char h;
        public static final e j;
        private static int k;
        private static int l;
        private static char m;
        private static int n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        private static char f215o;
        private static int r;
        final String i;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001e  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0024 -> B:11:0x002a). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(short r6, int r7, int r8) {
            /*
                int r6 = r6 * 4
                int r6 = 1 - r6
                byte[] r0 = com.facetec.sdk.v.e.$$a
                int r8 = r8 + 4
                int r7 = r7 * 2
                int r7 = 112 - r7
                byte[] r1 = new byte[r6]
                r2 = 0
                if (r0 != 0) goto L14
                r3 = r8
                r4 = r2
                goto L2a
            L14:
                r3 = r2
            L15:
                int r8 = r8 + 1
                byte r4 = (byte) r7
                r1[r3] = r4
                int r3 = r3 + 1
                if (r3 != r6) goto L24
                java.lang.String r6 = new java.lang.String
                r6.<init>(r1, r2)
                return r6
            L24:
                r4 = r0[r8]
                r5 = r3
                r3 = r8
                r8 = r4
                r4 = r5
            L2a:
                int r7 = r7 + r8
                r8 = r3
                r3 = r4
                goto L15
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.v.e.$$c(short, int, int):java.lang.String");
        }

        static void a() {
            g = (char) 1650;
            h = (char) 54693;
            f215o = (char) 65362;
            m = (char) 58470;
        }

        static void init$0() {
            $$a = new byte[]{124, 16, -27, -110};
            $$b = TsExtractor.TS_STREAM_TYPE_E_AC3;
        }

        private static /* synthetic */ e[] d() {
            int i = n + 101;
            l = i % 128;
            if (i % 2 == 0) {
                return new e[]{b, e, c, a, d, j};
            }
            e[] eVarArr = new e[51];
            eVarArr[1] = b;
            eVarArr[0] = e;
            eVarArr[3] = c;
            eVarArr[5] = a;
            eVarArr[5] = d;
            eVarArr[4] = j;
            return eVarArr;
        }

        public static e valueOf(String str) {
            int i = n + 69;
            l = i % 128;
            e eVar = (e) Enum.valueOf(e.class, str);
            if (i % 2 == 0) {
                return eVar;
            }
            Object obj = null;
            obj.hashCode();
            throw null;
        }

        public static e[] values() {
            int i = l + 27;
            n = i % 128;
            if (i % 2 == 0) {
                throw null;
            }
            e[] eVarArr = (e[]) f.clone();
            l = (n + 49) % 128;
            return eVarArr;
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            k = 0;
            r = 1;
            l = 0;
            n = 1;
            a();
            Object[] objArr = new Object[1];
            p("ᛔ牐", (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 3, objArr);
            b = new e("HASH_SET", 0, ((String) objArr[0]).intern());
            e = new e("SIZE", 1, "s");
            c = new e("SESSION_COUNT", 2, "sc");
            a = new e("INTRA_SESSION_LOOP_DETECTION_LEVEL", 3, "l1");
            d = new e("INTRA_FACETEC_SESSION_LOOP_DETECTION_LEVEL", 4, "l2");
            j = new e("INTER_FACETEC_SESSION_LOOP_DETECTION_LEVEL", 5, "l3");
            f = d();
            int i = k + 41;
            r = i % 128;
            if (i % 2 == 0) {
                int i2 = 69 / 0;
            }
        }

        private e(String str, int i, String str2) {
            this.i = str2;
        }

        private static void p(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray;
            if (str != null) {
                $10 = ($11 + 113) % 128;
                charArray = str.toCharArray();
            } else {
                charArray = str;
            }
            char[] cArr = charArray;
            ho hoVar = new ho();
            char[] cArr2 = new char[cArr.length];
            hoVar.b = 0;
            char[] cArr3 = new char[2];
            while (hoVar.b < cArr.length) {
                cArr3[0] = cArr[hoVar.b];
                cArr3[1] = cArr[hoVar.b + 1];
                int i2 = 58224;
                for (int i3 = 0; i3 < 16; i3++) {
                    $11 = ($10 + 21) % 128;
                    char c2 = cArr3[1];
                    char c3 = cArr3[0];
                    try {
                        Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(((c3 << 4) + ((char) (((long) f215o) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c3 >>> 5), Integer.valueOf(m)};
                        int i4 = c3 + i2;
                        Object objD = al.d(1497828241);
                        if (objD == null) {
                            objD = al.c((char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 211 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), 24 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                        cArr3[1] = cCharValue;
                        Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) g) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(h)};
                        int i5 = cCharValue + i2;
                        Object objD2 = al.d(1497828241);
                        if (objD2 == null) {
                            objD2 = al.c((char) (AndroidCharacter.getMirror('0') - '0'), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 210, 22 - MotionEvent.axisFromString(""), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        cArr3[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                        i2 -= 40503;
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
                    byte b2 = (byte) 0;
                    byte b3 = b2;
                    objD3 = al.c((char) (31541 - View.MeasureSpec.getSize(0)), (ViewConfiguration.getScrollBarSize() >> 8) + 1913, 23 - View.getDefaultSize(0, 0), 635836640, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr2, 0, i);
        }
    }

    v() {
    }

    final JSONObject b() {
        JSONObject jSONObject = new JSONObject();
        try {
            for (e eVar : e.values()) {
                switch (AnonymousClass2.b[eVar.ordinal()]) {
                    case 1:
                        jSONObject.put(eVar.i, new JSONArray((Collection) this.a));
                        break;
                    case 2:
                        jSONObject.put(eVar.i, this.c);
                        break;
                    case 3:
                        jSONObject.put(eVar.i, this.d);
                        break;
                    case 4:
                        jSONObject.put(eVar.i, this.b.a);
                        break;
                    case 5:
                        jSONObject.put(eVar.i, this.e.a);
                        break;
                    case 6:
                        jSONObject.put(eVar.i, this.h.a);
                        break;
                }
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: com.facetec.sdk.v$2, reason: invalid class name */
    static final /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[e.values().length];
            b = iArr;
            try {
                iArr[e.b.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[e.e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[e.c.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[e.a.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[e.d.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[e.j.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    static v b(String str) {
        v vVar = new v();
        try {
            JSONObject jSONObject = new JSONObject(str);
            JSONArray jSONArray = jSONObject.getJSONArray(e.b.i);
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONArray jSONArray2 = jSONArray.getJSONArray(i);
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                    arrayList2.add(Integer.valueOf(jSONArray2.getInt(i2)));
                }
                arrayList.add(arrayList2);
            }
            for (e eVar : e.values()) {
                switch (AnonymousClass2.b[eVar.ordinal()]) {
                    case 1:
                        vVar.a = arrayList;
                        break;
                    case 2:
                        vVar.c = jSONObject.getInt(eVar.i);
                        break;
                    case 3:
                        vVar.d = jSONObject.getInt(eVar.i);
                        break;
                    case 4:
                        vVar.b = x.a(jSONObject.getInt(eVar.i));
                        break;
                    case 5:
                        vVar.e = x.a(jSONObject.getInt(eVar.i));
                        break;
                    case 6:
                        vVar.h = x.a(jSONObject.getInt(eVar.i));
                        break;
                }
            }
        } catch (Exception unused) {
        }
        return vVar;
    }
}
