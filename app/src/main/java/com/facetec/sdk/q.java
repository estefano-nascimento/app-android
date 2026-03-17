package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes4.dex */
final class q {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char n;
    private static char p;
    private static char[] q;
    private static char r;
    private static char s;
    private static long t;
    private static int u;
    private static int w;
    List<aa> b = new ArrayList();
    List<String> a = new ArrayList();
    List<List<Integer>> e = new ArrayList();
    private List<List<aa>> h = new ArrayList();
    private List<List<aa>> m = new ArrayList();
    List<List<List<aa>>> d = new ArrayList();
    List<List<List<aa>>> c = new ArrayList();
    List<List<List<aa>>> g = new ArrayList();
    private x k = x.NOT_RAN;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private x f212o = x.NOT_RAN;
    x i = x.NOT_RAN;
    x j = x.NOT_RAN;
    x f = x.NOT_RAN;
    private s l = new s();

    private static String $$c(short s2, int i, int i2) {
        int i3 = 3 - (i * 4);
        int i4 = 112 - s2;
        int i5 = i2 * 2;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i5 + 1];
        int i6 = -1;
        if (bArr == null) {
            i4 = (-i4) + i5;
            i3 = i3;
            i6 = -1;
        }
        while (true) {
            int i7 = i3 + 1;
            int i8 = i6 + 1;
            bArr2[i8] = (byte) i4;
            if (i8 == i5) {
                return new String(bArr2, 0);
            }
            i4 = (-bArr[i7]) + i4;
            i3 = i7;
            i6 = i8;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        w = 0;
        u = 1;
        n = (char) 46068;
        s = (char) 39120;
        r = (char) 37235;
        p = (char) 33044;
        q = new char[]{27762, 62615, 27766, 62592, 23979, 42687, 3993, 27763, 62610, 23972, 42682, 4038, 27769, 62610, 23972, 42682, 4038, 64970, 25916, 52250, 14094, 40484};
        t = -9108671096523262730L;
    }

    static void init$0() {
        $$a = new byte[]{120, -93, 60, 33};
        $$b = 233;
    }

    q() {
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x020d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void x(int r30, char r31, int r32, java.lang.Object[] r33) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.q.x(int, char, int, java.lang.Object[]):void");
    }

    private static void v(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        Object obj = null;
        if (str != null) {
            int i3 = $10 + 65;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                str.toCharArray();
                obj.hashCode();
                throw null;
            }
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        ho hoVar = new ho();
        char[] cArr2 = new char[cArr.length];
        hoVar.b = 0;
        char[] cArr3 = new char[2];
        $11 = ($10 + 87) % 128;
        while (hoVar.b < cArr.length) {
            int i4 = $10 + 17;
            $11 = i4 % 128;
            if (i4 % 2 == 0) {
                cArr3[1] = cArr[hoVar.b];
                cArr3[1] = cArr[hoVar.b % 1];
                i2 = 1;
            } else {
                cArr3[0] = cArr[hoVar.b];
                cArr3[1] = cArr[hoVar.b + 1];
                i2 = 0;
            }
            int i5 = 58224;
            while (i2 < 16) {
                char c = cArr3[1];
                char c2 = cArr3[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c), Integer.valueOf((c2 + i5) ^ ((c2 << 4) + ((char) (((long) r) ^ 2174069992062419062L)))), Integer.valueOf(c2 >>> 5), Integer.valueOf(p)};
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        objD = al.c((char) TextUtils.getOffsetAfter("", 0), 211 - (ViewConfiguration.getKeyRepeatDelay() >> 16), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr3[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) n) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(s)};
                    int i6 = cCharValue + i5;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) (ViewConfiguration.getEdgeSlop() >> 16), Color.rgb(0, 0, 0) + 16777427, 23 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr3[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i5 -= 40503;
                    i2++;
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
                byte b = (byte) 0;
                byte b2 = b;
                objD3 = al.c((char) ((SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 31540), 1912 - TextUtils.lastIndexOf("", '0', 0, 0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 23, 635836640, false, $$c(b, b2, b2), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    final JSONObject b() {
        List<aa> list = this.b;
        JSONArray jSONArray = new JSONArray();
        int i = 0;
        while (i < list.size()) {
            u = (w + 77) % 128;
            jSONArray.put(list.get(i).d());
            i++;
            u = (w + 91) % 128;
        }
        JSONArray jSONArrayB = ad.b(this.h);
        JSONArray jSONArrayB2 = ad.b(this.m);
        JSONArray jSONArrayE = ad.e(this.d);
        JSONArray jSONArrayE2 = ad.e(this.c);
        JSONArray jSONArrayE3 = ad.e(this.g);
        JSONObject jSONObject = new JSONObject();
        try {
            Object[] objArr = new Object[1];
            v("ດ仟샭齝", Color.argb(0, 0, 0, 0) + 3, objArr);
            jSONObject.put(((String) objArr[0]).intern(), jSONArray.toString());
            Object[] objArr2 = new Object[1];
            v("⓳䐃샭齝", ((byte) KeyEvent.getModifierMetaStateMask()) + 4, objArr2);
            jSONObject.put(((String) objArr2[0]).intern(), this.a.toString());
            Object[] objArr3 = new Object[1];
            x((ViewConfiguration.getTapTimeout() >> 16) + 2, (char) ExpandableListView.getPackedPositionType(0L), KeyEvent.normalizeMetaState(0), objArr3);
            jSONObject.put(((String) objArr3[0]).intern(), this.e.toString());
            Object[] objArr4 = new Object[1];
            v("豔Ȟꗁ㾉샭齝", (ViewConfiguration.getFadingEdgeLength() >> 16) + 5, objArr4);
            jSONObject.put(((String) objArr4[0]).intern(), jSONArrayB.toString());
            Object[] objArr5 = new Object[1];
            v("闆㦖ꗁ㾉샭齝", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 5, objArr5);
            jSONObject.put(((String) objArr5[0]).intern(), jSONArrayB2.toString());
            Object[] objArr6 = new Object[1];
            v("ࡲ簸ꥑख嗎⻆", 4 - Process.getGidForName(""), objArr6);
            jSONObject.put(((String) objArr6[0]).intern(), jSONArrayE.toString());
            Object[] objArr7 = new Object[1];
            v("ࡲ簸ꥑख횯\ueecd", 5 - (ViewConfiguration.getTapTimeout() >> 16), objArr7);
            jSONObject.put(((String) objArr7[0]).intern(), jSONArrayE2.toString());
            Object[] objArr8 = new Object[1];
            x(TextUtils.indexOf("", "", 0, 0) + 5, (char) View.MeasureSpec.makeMeasureSpec(0, 0), 2 - Color.blue(0), objArr8);
            jSONObject.put(((String) objArr8[0]).intern(), jSONArrayE3.toString());
            Object[] objArr9 = new Object[1];
            x((ViewConfiguration.getScrollBarSize() >> 8) + 5, (char) ((SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)) - 1), 7 - (Process.myTid() >> 22), objArr9);
            jSONObject.put(((String) objArr9[0]).intern(), String.valueOf(this.k.a));
            Object[] objArr10 = new Object[1];
            x(TextUtils.indexOf("", "") + 5, (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 12 - (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)), objArr10);
            jSONObject.put(((String) objArr10[0]).intern(), String.valueOf(this.f212o.a));
            Object[] objArr11 = new Object[1];
            v("ࡲ簸䞍ヵ嗎⻆", ExpandableListView.getPackedPositionChild(0L) + 6, objArr11);
            jSONObject.put(((String) objArr11[0]).intern(), String.valueOf(this.i.a));
            Object[] objArr12 = new Object[1];
            x((ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)) + 6, (char) (37307 - ExpandableListView.getPackedPositionChild(0L)), 17 - ExpandableListView.getPackedPositionGroup(0L), objArr12);
            jSONObject.put(((String) objArr12[0]).intern(), String.valueOf(this.j.a));
            Object[] objArr13 = new Object[1];
            v("ࡲ簸䞍ヵ듫\ueea7", 4 - ExpandableListView.getPackedPositionChild(0L), objArr13);
            jSONObject.put(((String) objArr13[0]).intern(), String.valueOf(this.f.a));
            Object[] objArr14 = new Object[1];
            v("뵲\u0cff챾昽에ꩤ", (ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 5, objArr14);
            jSONObject.put(((String) objArr14[0]).intern(), new JSONObject().toString());
        } catch (JSONException unused) {
        }
        int i2 = u + 53;
        w = i2 % 128;
        if (i2 % 2 == 0) {
            return jSONObject;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
