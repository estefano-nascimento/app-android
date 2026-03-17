package com.facetec.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.graphics.PointF;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import com.facetec.sdk.mx;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
final class g {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static final mr b;
    private static char[] c;
    private static long d;
    private static long e;
    private static int f;
    private static int g;
    private static int h;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0026 -> B:11:0x002a). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, short r7, short r8) {
        /*
            int r8 = r8 + 4
            byte[] r0 = com.facetec.sdk.g.$$a
            int r7 = r7 * 4
            int r1 = 1 - r7
            byte[] r1 = new byte[r1]
            r2 = 0
            int r7 = 0 - r7
            if (r0 != 0) goto L13
            r3 = r7
            r6 = r8
            r4 = r2
            goto L2a
        L13:
            int r6 = 110 - r6
            r3 = r2
            r5 = r8
            r8 = r6
            r6 = r5
        L19:
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L26
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L26:
            int r6 = r6 + 1
            r3 = r0[r6]
        L2a:
            int r8 = r8 + r3
            r3 = r4
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.g.$$c(int, short, short):java.lang.String");
    }

    static void a() {
        c = new char[]{61083, 15336, 17550, 37281, 47787, 51184, 4275, 15750, 18072, 37776, 48273, 5531, 49339, 49063, 27310, 16891, 15505, 60301, 50817, 48528, 26764, 22809, 35946, 62232, 9760, 3388, 28717, 42824, 35370, 61718, 9234, 2835, 32375, 27769, 47485, 50805, 4960, 14439, 17743, 37467, 48969, 50186, 4418, 15945, 19244, 36978, 48437, 51768, 5921, 15379, 18704, 38423, 41738, 51214, 5377, 27771, 47468, 50790, 4964, 14443, 17767, 37471, 48964, 50243, 4419, 15944, 19319, 36920, 48423, 51745, 5934, 15425, 18780, 38421, 41728, 51203, 5398, 8941, 20469, 38142, 41393, 52979, 7116, 8404, 19865, 39574};
        e = 4798776016494573852L;
        d = 9163467591977934865L;
    }

    static void init$0() {
        $$a = new byte[]{45, 43, -16, 104};
        $$b = 159;
    }

    g() {
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        h = 1;
        a = 0;
        f = 1;
        a();
        MotionEvent.axisFromString("");
        Object[] objArr = new Object[1];
        i(31 - TextUtils.indexOf("", "", 0), (char) (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), 55 - Color.alpha(0), objArr);
        b = mr.d(((String) objArr[0]).intern());
        int i = h + 59;
        g = i % 128;
        if (i % 2 != 0) {
            throw null;
        }
    }

    static mx e(Context context, String str, Object obj) throws a {
        int i = f + 59;
        a = i % 128;
        if (i % 2 == 0) {
            return d(context, str, obj, Boolean.TRUE);
        }
        d(context, str, obj, Boolean.TRUE);
        throw null;
    }

    static mx d(Context context, String str, Object obj, Boolean bool) throws a {
        mx mxVarC = a(context, str, bool).a(my.c(b, new el().d().c().c(obj))).c();
        int i = a + 43;
        f = i % 128;
        if (i % 2 == 0) {
            int i2 = 42 / 0;
        }
        return mxVarC;
    }

    static mx.a e(Context context, String str) throws Throwable {
        f = (a + 73) % 128;
        mx.a aVarA = a(context, str, Boolean.TRUE);
        int i = a + 55;
        f = i % 128;
        if (i % 2 != 0) {
            return aVarA;
        }
        throw null;
    }

    private static void j(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray;
        if (str != null) {
            $11 = ($10 + 53) % 128;
            charArray = str.toCharArray();
        } else {
            charArray = str;
        }
        hu huVar = new hu();
        char[] cArrB = hu.b(d ^ 4732878740741522786L, charArray, i);
        huVar.b = 4;
        while (huVar.b < cArrB.length) {
            huVar.e = huVar.b - 4;
            int i2 = huVar.b;
            try {
                Object[] objArr2 = {Long.valueOf(cArrB[huVar.b] ^ cArrB[huVar.b % 4]), Long.valueOf(huVar.e), Long.valueOf(d)};
                Object objD = al.d(-474326228);
                if (objD == null) {
                    char windowTouchSlop = (char) ((ViewConfiguration.getWindowTouchSlop() >> 8) + 6935);
                    int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                    float maxVolume = AudioTrack.getMaxVolume();
                    byte b2 = (byte) ($$b & 1);
                    byte b3 = (byte) (b2 - 1);
                    objD = al.c(windowTouchSlop, (keyRepeatTimeout >> 16) + 2389, (maxVolume > 0.0f ? 1 : (maxVolume == 0.0f ? 0 : -1)) + 22, 1146429908, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE});
                }
                cArrB[i2] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {huVar, huVar};
                Object objD2 = al.d(-57140341);
                if (objD2 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = b4;
                    objD2 = al.c((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), (ViewConfiguration.getJumpTapTimeout() >> 16) + 885, 33 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), 1534550387, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
                $11 = ($10 + 41) % 128;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArrB, 4, cArrB.length - 4);
    }

    private static void i(int i, char c2, int i2, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i];
        hhVar.e = 0;
        while (hhVar.e < i) {
            int i3 = $10 + 23;
            $11 = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = hhVar.e;
                try {
                    Object[] objArr2 = {Integer.valueOf(c[i2 / i4])};
                    Object objD = al.d(-719238807);
                    if (objD == null) {
                        char maximumDrawingCacheSize = (char) (45150 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24));
                        int deadChar = KeyEvent.getDeadChar(0, 0);
                        int gidForName = Process.getGidForName("");
                        byte b2 = (byte) ($$b & 5);
                        byte b3 = (byte) (b2 - 5);
                        objD = al.c(maximumDrawingCacheSize, 2150 - deadChar, 23 - gidForName, 1926116241, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE});
                    }
                    Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i4), Long.valueOf(e), Integer.valueOf(c2)};
                    Object objD2 = al.d(671690243);
                    if (objD2 == null) {
                        char c3 = (char) ((SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) - 1);
                        float minVolume = AudioTrack.getMinVolume();
                        int defaultSize = View.getDefaultSize(0, 0);
                        byte length = (byte) $$a.length;
                        byte b4 = (byte) (length - 4);
                        objD2 = al.c(c3, 1834 - (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)), defaultSize + 24, -1880730373, false, $$c(length, b4, (byte) (b4 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                    }
                    jArr[i4] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                    Object[] objArr4 = {hhVar, hhVar};
                    Object objD3 = al.d(898558648);
                    if (objD3 == null) {
                        byte b5 = (byte) 0;
                        objD3 = al.c((char) ('0' - AndroidCharacter.getMirror('0')), View.combineMeasuredStates(0, 0) + 2341, 23 - ((byte) KeyEvent.getModifierMetaStateMask()), -1839099840, false, $$c((byte) ($$b & 40), b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
                    }
                    ((Method) objD3).invoke(null, objArr4);
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            } else {
                int i5 = hhVar.e;
                Object[] objArr5 = {Integer.valueOf(c[i2 + i5])};
                Object objD4 = al.d(-719238807);
                if (objD4 == null) {
                    char absoluteGravity = (char) (45150 - Gravity.getAbsoluteGravity(0, 0));
                    float minVolume2 = AudioTrack.getMinVolume();
                    int gidForName2 = Process.getGidForName("");
                    byte b6 = (byte) ($$b & 5);
                    byte b7 = (byte) (b6 - 5);
                    objD4 = al.c(absoluteGravity, (minVolume2 > 0.0f ? 1 : (minVolume2 == 0.0f ? 0 : -1)) + 2150, 23 - gidForName2, 1926116241, false, $$c(b6, b7, (byte) (b7 - 1)), new Class[]{Integer.TYPE});
                }
                Object[] objArr6 = {Long.valueOf(((Long) ((Method) objD4).invoke(null, objArr5)).longValue()), Long.valueOf(i5), Long.valueOf(e), Integer.valueOf(c2)};
                Object objD5 = al.d(671690243);
                if (objD5 == null) {
                    char cRgb = (char) (Color.rgb(0, 0, 0) + 16777216);
                    int maximumDrawingCacheSize2 = ViewConfiguration.getMaximumDrawingCacheSize();
                    int scrollBarSize = ViewConfiguration.getScrollBarSize();
                    byte length2 = (byte) $$a.length;
                    byte b8 = (byte) (length2 - 4);
                    objD5 = al.c(cRgb, (maximumDrawingCacheSize2 >> 24) + 1834, (scrollBarSize >> 8) + 24, -1880730373, false, $$c(length2, b8, (byte) (b8 - 1)), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i5] = ((Long) ((Method) objD5).invoke(null, objArr6)).longValue();
                Object[] objArr7 = {hhVar, hhVar};
                Object objD6 = al.d(898558648);
                if (objD6 == null) {
                    byte b9 = (byte) 0;
                    objD6 = al.c((char) Color.alpha(0), 2342 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)), (ViewConfiguration.getDoubleTapTimeout() >> 16) + 24, -1839099840, false, $$c((byte) ($$b & 40), b9, (byte) (b9 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD6).invoke(null, objArr7);
            }
        }
        char[] cArr = new char[i];
        hhVar.e = 0;
        while (hhVar.e < i) {
            $11 = ($10 + 75) % 128;
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr8 = {hhVar, hhVar};
            Object objD7 = al.d(898558648);
            if (objD7 == null) {
                byte b10 = (byte) 0;
                objD7 = al.c((char) (ViewConfiguration.getDoubleTapTimeout() >> 16), 2341 - (ViewConfiguration.getWindowTouchSlop() >> 8), (ViewConfiguration.getScrollBarSize() >> 8) + 24, -1839099840, false, $$c((byte) ($$b & 40), b10, (byte) (b10 - 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD7).invoke(null, objArr8);
        }
        objArr[0] = new String(cArr);
    }

    static mx.a a(Context context, String str, Boolean bool) throws Throwable {
        f = (a + 35) % 128;
        String str2 = bj.e;
        if (str2 == null) {
            str2 = "";
        }
        mx.a aVarE = new mx.a().e(str);
        Object[] objArr = new Object[1];
        i(11 - TextUtils.getTrimmedLength(""), (char) ((-16743719) - Color.rgb(0, 0, 0)), (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr);
        mx.a aVarA = aVarE.a(((String) objArr[0]).intern(), str2);
        Object[] objArr2 = new Object[1];
        i(10 - (ViewConfiguration.getMinimumFlingVelocity() >> 16), (char) (31189 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1))), 12 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)), objArr2);
        mx.a aVarA2 = aVarA.a(((String) objArr2[0]).intern(), aw.b(bj.e));
        Object[] objArr3 = new Object[1];
        i(Color.green(0) + 12, (char) (13659 - KeyEvent.keyCodeFromString("")), 21 - TextUtils.indexOf("", "", 0, 0), objArr3);
        mx.a aVarA3 = aVarA2.a(((String) objArr3[0]).intern(), aw.b(bj.e));
        Object[] objArr4 = new Object[1];
        j("걜鄠갚㐇弡Ꝙᗪ址㧥ꩫ뿻℘螪䁟⤶볊浙\uf783匎", (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 1, objArr4);
        String strIntern = ((String) objArr4[0]).intern();
        Object[] objArr5 = new Object[1];
        j("窱ﾮ慠媰ဌྐ媦\ufffe漯쓐\uf0e4觗텄⺖昁ᑔ㯻饍ᱵ빫궩ͯ뉲䡔ᘝ涂➄튗破ힰ\uddfb糯\ue25b䇺猕ܴ", (Process.myPid() >> 22) + 1, objArr5);
        mx.a aVarA4 = aVarA3.a(strIntern, ((String) objArr5[0]).intern());
        Object[] objArr6 = new Object[1];
        j("譼愵謚쐧뫱㦣\uf074즟Ễ婯娠뾨ꂗ끚쳤≼䩨ސ뛞衸\udc3f", (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), objArr6);
        SharedPreferences sharedPreferences = context.getSharedPreferences(((String) objArr6[0]).intern(), 0);
        Object[] objArr7 = new Object[1];
        j("冕쉢凳杰혙\uf5b6鲜֊쐭露㛈玽穾ግꀌ\uee69邁\ua4c7\uda36䑭ۖ㻯瑷눒봜偾\ue19e⢑퍰\uea3cᯚ蛶䥨簉", -TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr7);
        String string = sharedPreferences.getString(((String) objArr7[0]).intern(), "");
        if (!string.equals("")) {
            Object[] objArr8 = new Object[1];
            j("烬蕗炴\u2009ᄶ䵊宅뵠\ue545븚\uf1a9쬪嬙吽朡囗", -TextUtils.indexOf((CharSequence) "", '0', 0, 0), objArr8);
            aVarA4.a(((String) objArr8[0]).intern(), string);
        }
        if (bool.booleanValue()) {
            a = (f + 61) % 128;
            if (aw.a == null) {
                Object[] objArr9 = new Object[1];
                i(22 - Color.argb(0, 0, 0, 0), (char) TextUtils.indexOf("", "", 0, 0), (KeyEvent.getMaxKeyCode() >> 16) + 33, objArr9);
                throw new a(((String) objArr9[0]).intern());
            }
            try {
                StringBuilder sb = new StringBuilder();
                Object[] objArr10 = new Object[1];
                j("窱ﾮ慠媰ဌྐ媦\ufffe漯쓐\uf0e4觗텄⺖昁ᑔ㯻饍ᱵ빫궩ͯ뉲䡔ᘝ涂➄튗破ힰ\uddfb糯\ue25b䇺猕ܴ", (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr10);
                sb.append(((String) objArr10[0]).intern());
                sb.append(aw.a);
                String lowerCase = bn.c(sb.toString()).toLowerCase();
                Object[] objArr11 = new Object[1];
                j("㗒ﯲ㖊庬飌铙퉩擡ꁽ삥砛ዑḞ⪖\ueed9轍\uf4d8", TextUtils.getOffsetBefore("", 0) + 1, objArr11);
                aVarA4.a(((String) objArr11[0]).intern(), lowerCase);
                f = (a + 107) % 128;
            } catch (Exception unused) {
                Object[] objArr12 = new Object[1];
                j("暪쏍曩曑핽쨴鿮㨁\uf302\uf89c㗨䱥䴒እꍬ톨Ꞿꕯ\ud943篬ㆺ㼏眛跍詶凖\ue2f0ᜊ\ue407\ueb98", (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1)), objArr12);
                throw new a(((String) objArr12[0]).intern());
            }
        }
        return aVarA4;
    }

    static final class a extends Exception {
        a(String str) {
            super(str);
        }
    }
}
