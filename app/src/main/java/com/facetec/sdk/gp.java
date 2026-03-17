package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.ol;
import com.google.common.base.Ascii;
import com.samsung.android.sdk.samsungpay.v2.AppToAppConstants;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.Array;
import java.lang.reflect.Method;
import java.sql.Timestamp;
import java.util.Date;

/* JADX INFO: loaded from: classes4.dex */
final class gp extends fd<Timestamp> {
    static final fb a = new fb() { // from class: com.facetec.sdk.gp.5
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static int $10;
        private static int $11;
        private static char a;
        private static char b;
        private static char c;
        private static char[] d;
        private static char e;
        private static int i;
        private static int j;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r7, byte r8, int r9) {
            /*
                byte[] r0 = com.facetec.sdk.gp.AnonymousClass5.$$a
                int r9 = r9 * 3
                int r9 = r9 + 1
                int r8 = r8 + 4
                byte[] r1 = new byte[r9]
                r2 = 0
                if (r0 != 0) goto L11
                r3 = r8
                r7 = r9
                r4 = r2
                goto L28
            L11:
                int r7 = 112 - r7
                r3 = r2
            L14:
                int r8 = r8 + 1
                int r4 = r3 + 1
                byte r5 = (byte) r7
                r1[r3] = r5
                if (r4 != r9) goto L23
                java.lang.String r7 = new java.lang.String
                r7.<init>(r1, r2)
                return r7
            L23:
                r3 = r0[r8]
                r6 = r3
                r3 = r8
                r8 = r6
            L28:
                int r7 = r7 + r8
                r8 = r3
                r3 = r4
                goto L14
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.gp.AnonymousClass5.$$c(int, byte, int):java.lang.String");
        }

        static {
            init$0();
            $10 = 0;
            $11 = 1;
            i = 0;
            j = 1;
            a = (char) 63786;
            e = (char) 62188;
            c = (char) 37047;
            b = (char) 40994;
            d = new char[]{47269, 47308, 47297, 47291, 47315, 47341, 47343, 47348, 47336, 47330, 47302, 47286, 47312, 47335, 47343, 47338, 47309, 47289, 47298, 47291, 47315, 47341, 47343, 47348, 47336, 47330, 47308, 47283, 47300, 47309, 47312, 47269, 47300, 47309, 47312, 47291, 47289, 47298, 47291, 47315, 47341, 47343, 47348, 47336, 47330, 47308, 47283, 47308, 47297, 47291, 47315, 47341, 47343, 47348, 47336, 47330, 47302, 47286, 47312, 47335, 47343, 47338, 47286, 47341, 47331, 47342, 47346, 47338, 47336, 47349, 47338, 47325, 47292, 47317, 47349, 47341, 47336, 47349, 47338, 47341, 47308, 47309, 47330, 47336, 47348, 47293, 47343, 47330, 47328, 47331, 47331, 47315, 47325, 47330, 47328, 47330, 47331, 47334, 47324, 47334, 47336, 47330, 47353, 47203, 47207, 47222, 47220, 47222, 47223, 47210, 47200, 47210, 47228, 47222, 47219, 47218, 47264, 47327, 47342, 47342, 47340, 47331, 47341, 47343, 47348, 47336, 47330, 47309, 47308, 47341, 47338, 47349, 47336, 47341, 47349, 47317, 47307, 47338, 47305, 47291, 47324, 47334, 47331, 47330, 47328, 47330, 47335, 47171, 47177, 47190, 47183, 47182, 47190, 47191, 47181, 47170, 47298, 47356, 47330, 47331, 47341, 47294, 47336, 47313, 47319, 47334, 47343, 47349, 47348, 47345, 47349, 47329, 47343, 47343, 47299, 47316, 47336, 47328, 47336, 47351, 47337, 47338, 47346, 47319, 47308, 47328, 47343, 47351, 47317, 47292, 47312, 47343, 47351, 47338, 47331, 47331, 47330, 47334, 47284, 47331, 47341, 47343, 47348, 47336, 47330, 47309, 47308, 47341, 47338, 47349, 47336, 47341, 47349, 47317, 47307, 47338, 47305, 47300, 47322, 47340, 47342, 47331, 47342, 47344, 47351, 47343, 47294, 47349, 47324, 47321, 47346, 47336, 47319, 47325, 47350, 47341, 47337, 47282, 47339, 47348, 47348, 47347, 47352, 47344, 47321, 47321, 47345, 47351, 47350, 47344, 47350, 47350, 47339, 47339, 47345, 47351};
        }

        static void init$0() {
            $$a = new byte[]{Ascii.EM, 104, Ascii.SI, -25};
            $$b = 29;
        }

        @Override // com.facetec.sdk.fb
        public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
            j = (i + 93) % 128;
            if (gwVar.a() != Timestamp.class) {
                return null;
            }
            gp gpVar = new gp(eoVar.e(Date.class), (byte) 0);
            int i2 = i + 49;
            j = i2 % 128;
            if (i2 % 2 == 0) {
                int i3 = 32 / 0;
            }
            return gpVar;
        }

        private static void f(String str, int i2, Object[] objArr) throws Throwable {
            char[] charArray;
            int i3;
            if (str != null) {
                int i4 = $11 + 81;
                $10 = i4 % 128;
                if (i4 % 2 != 0) {
                    str.toCharArray();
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
            while (hoVar.b < cArr.length) {
                int i5 = $11 + 1;
                $10 = i5 % 128;
                int i6 = 58224;
                if (i5 % 2 != 0) {
                    cArr3[0] = cArr[hoVar.b];
                    cArr3[1] = cArr[hoVar.b];
                    i3 = 1;
                } else {
                    cArr3[0] = cArr[hoVar.b];
                    cArr3[1] = cArr[hoVar.b + 1];
                    i3 = 0;
                }
                while (i3 < 16) {
                    char c2 = cArr3[1];
                    char c3 = cArr3[0];
                    try {
                        Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(((c3 << 4) + ((char) (((long) c) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c3 >>> 5), Integer.valueOf(b)};
                        int i7 = c3 + i6;
                        Object objD = al.d(1497828241);
                        if (objD == null) {
                            objD = al.c((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), 211 - ExpandableListView.getPackedPositionGroup(0L), (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 23, -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                        cArr3[1] = cCharValue;
                        Object[] objArr3 = {Integer.valueOf(cArr3[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) a) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(e)};
                        int i8 = cCharValue + i6;
                        Object objD2 = al.d(1497828241);
                        if (objD2 == null) {
                            objD2 = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 211 - TextUtils.indexOf("", "", 0), 23 - TextUtils.indexOf("", "", 0, 0), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                        }
                        cArr3[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                        i6 -= 40503;
                        i3++;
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
                    byte b3 = (byte) (b2 - 1);
                    objD3 = al.c((char) (31541 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 1913, Color.rgb(0, 0, 0) + 16777239, 635836640, false, $$c(b2, b3, (byte) (b3 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            String str2 = new String(cArr2, 0, i2);
            int i9 = $10 + 75;
            $11 = i9 % 128;
            if (i9 % 2 == 0) {
                throw null;
            }
            objArr[0] = str2;
        }

        private static void g(String str, int[] iArr, boolean z, Object[] objArr) throws Throwable {
            int i2;
            char[] cArr;
            char[] cArr2;
            char c2;
            byte[] bArr;
            char[] cArr3;
            String str2 = str;
            int i3 = $10;
            $11 = (i3 + 97) % 128;
            Object obj = str2;
            if (str2 != null) {
                $11 = (i3 + 85) % 128;
                byte[] bytes = str2.getBytes("ISO-8859-1");
                $10 = ($11 + 3) % 128;
                obj = bytes;
            }
            byte[] bArr2 = (byte[]) obj;
            hj hjVar = new hj();
            int i4 = 0;
            int i5 = iArr[0];
            byte b2 = 1;
            int i6 = iArr[1];
            int i7 = iArr[2];
            int i8 = iArr[3];
            char[] cArr4 = d;
            if (cArr4 != null) {
                int length = cArr4.length;
                char[] cArr5 = new char[length];
                int i9 = 0;
                while (i9 < length) {
                    try {
                        Object[] objArr2 = new Object[1];
                        objArr2[i4] = Integer.valueOf(cArr4[i9]);
                        Object objD = al.d(-1287922392);
                        if (objD == null) {
                            cArr3 = cArr4;
                            objD = al.c((char) (Color.rgb(i4, i4, i4) + 16777216), 2460 - TextUtils.getOffsetBefore("", i4), 23 - ((byte) KeyEvent.getModifierMetaStateMask()), 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, new Class[]{Integer.TYPE});
                        } else {
                            cArr3 = cArr4;
                        }
                        cArr5[i9] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                        i9++;
                        cArr4 = cArr3;
                        i4 = 0;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause == null) {
                            throw th;
                        }
                        throw cause;
                    }
                }
                cArr4 = cArr5;
            }
            char[] cArr6 = new char[i6];
            System.arraycopy(cArr4, i5, cArr6, 0, i6);
            if (bArr2 != null) {
                int i10 = $10 + 25;
                $11 = i10 % 128;
                if (i10 % 2 == 0) {
                    cArr2 = new char[i6];
                    hjVar.c = 1;
                    c2 = 1;
                } else {
                    cArr2 = new char[i6];
                    hjVar.c = 0;
                    c2 = 0;
                }
                while (hjVar.c < i6) {
                    if (bArr2[hjVar.c] == b2) {
                        $10 = ($11 + 29) % 128;
                        int i11 = hjVar.c;
                        char c3 = cArr6[hjVar.c];
                        Object[] objArr3 = new Object[2];
                        objArr3[b2] = Integer.valueOf(c2);
                        objArr3[0] = Integer.valueOf(c3);
                        Object objD2 = al.d(966199657);
                        if (objD2 == null) {
                            char cGreen = (char) Color.green(0);
                            int iLastIndexOf = TextUtils.lastIndexOf("", '0');
                            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
                            byte b3 = (byte) ($$b >>> b2);
                            byte b4 = (byte) (-1);
                            objD2 = al.c(cGreen, 2053 - iLastIndexOf, 23 - iIndexOf, -1636273263, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr2[i11] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    } else {
                        int i12 = hjVar.c;
                        Object[] objArr4 = {Integer.valueOf(cArr6[hjVar.c]), Integer.valueOf(c2)};
                        Object objD3 = al.d(-1755423365);
                        if (objD3 == null) {
                            byte b5 = (byte) (-1);
                            objD3 = al.c((char) (ViewConfiguration.getLongPressTimeout() >> 16), View.MeasureSpec.getMode(0) + 964, 24 - ((Process.getThreadPriority(0) + 20) >> 6), 816916355, false, $$c((byte) ($$b & 42), b5, (byte) (b5 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                        }
                        cArr2[i12] = ((Character) ((Method) objD3).invoke(null, objArr4)).charValue();
                    }
                    c2 = cArr2[hjVar.c];
                    Object[] objArr5 = {hjVar, hjVar};
                    Object objD4 = al.d(-1890346561);
                    if (objD4 == null) {
                        byte b6 = (byte) (-1);
                        bArr = bArr2;
                        objD4 = al.c((char) (58395 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1))), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1762, 24 - (ViewConfiguration.getWindowTouchSlop() >> 8), 683467591, false, $$c((byte) ($$b & 43), b6, (byte) (b6 + 1)), new Class[]{Object.class, Object.class});
                    } else {
                        bArr = bArr2;
                    }
                    ((Method) objD4).invoke(null, objArr5);
                    bArr2 = bArr;
                    b2 = 1;
                }
                cArr6 = cArr2;
            }
            if (i8 > 0) {
                $10 = ($11 + 65) % 128;
                char[] cArr7 = new char[i6];
                System.arraycopy(cArr6, 0, cArr7, 0, i6);
                int i13 = i6 - i8;
                System.arraycopy(cArr7, 0, cArr6, i13, i8);
                System.arraycopy(cArr7, i8, cArr6, 0, i13);
            }
            if (z) {
                int i14 = $11 + 109;
                $10 = i14 % 128;
                if (i14 % 2 != 0) {
                    cArr = new char[i6];
                    i2 = 1;
                    hjVar.c = 1;
                } else {
                    i2 = 1;
                    cArr = new char[i6];
                    hjVar.c = 0;
                }
                while (hjVar.c < i6) {
                    cArr[hjVar.c] = cArr6[(i6 - hjVar.c) - i2];
                    hjVar.c += i2;
                }
                cArr6 = cArr;
            }
            if (i7 > 0) {
                int i15 = 0;
                while (true) {
                    hjVar.c = i15;
                    if (hjVar.c >= i6) {
                        break;
                    }
                    $11 = ($10 + 9) % 128;
                    cArr6[hjVar.c] = (char) (cArr6[hjVar.c] - iArr[2]);
                    i15 = hjVar.c + 1;
                }
            }
            objArr[0] = new String(cArr6);
        }

        /* JADX WARN: Type inference failed for: r9v0 */
        /* JADX WARN: Type inference failed for: r9v5 */
        public static Object[] a(Context context, int i2, int i3) {
            int i4;
            int i5 = 1;
            int i6 = 0;
            if (context == null) {
                Object[] objArr = {null, new int[]{i2}, new int[]{i2}, new int[]{(~(i & i)) & i}};
                int i7 = ~i2;
                int i8 = (i3 - (~(((((((~(i2 | (-48746697))) | 37752840) | (~(786945755 | i7))) * 886) + 1182029207) + (((~(48746696 | i7)) | 775951899) * (-1772))) + ((~(i7 | 775951899)) * 886)))) - 1;
                int i9 = i8 << 13;
                int i10 = (~(i8 & i9)) & (i8 | i9);
                int i11 = i10 >>> 17;
                int i12 = (i10 & (~i11)) | ((~i10) & i11);
                int i13 = i12 << 5;
                int i14 = i12 | i13;
                return objArr;
            }
            try {
                int gidForName = Process.getGidForName("");
                int i15 = (gidForName * (-1939)) + 37869;
                int i16 = ~i2;
                int i17 = ~(i16 | 39);
                int i18 = -(-(((~((gidForName ^ (-40)) | (gidForName & (-40)))) | i17) * (-970)));
                int i19 = (i15 & i18) + (i15 | i18);
                int i20 = ~gidForName;
                int i21 = -(-((~((i20 ^ 39) | (i20 & 39))) * 1940));
                int i22 = (i19 & i21) + (i21 | i19);
                int i23 = ~(i20 | (-40));
                int i24 = ((i23 ^ i17) | (i17 & i23)) * 970;
                Object[] objArr2 = new Object[1];
                f("\uf393\ue671䶾⾢㹲\ue4da뚗龾諶県\u1c3a\udb4f켙엡㹈\ude14됺맸㢭鉗Ᾰ乿씀ﳄ팈肐⥶讶\udd38椔\u1c3a\udb4fㅝ䉗툎旰瓙⟦", ((i22 | i24) << 1) - (i24 ^ i22), objArr2);
                Object[] objArr3 = (Object[]) Array.newInstance(Class.forName((String) objArr2[0]), 2);
                Object[] objArr4 = new Object[1];
                g("\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0000", new int[]{0, 31, 0, 0}, false, objArr4);
                try {
                    Object[] objArr5 = {(String) objArr4[0]};
                    int iCombineMeasuredStates = View.combineMeasuredStates(0, 0);
                    int iA = ol.AnonymousClass1.a();
                    int i25 = ~iA;
                    int i26 = ~((i25 ^ (-39)) | (i25 & (-39)));
                    int i27 = ~((iCombineMeasuredStates ^ 38) | (iCombineMeasuredStates & 38) | iA);
                    int i28 = (iCombineMeasuredStates * (-830)) + 31616 + (((i26 ^ i27) | (i26 & i27)) * (-831));
                    int i29 = (iCombineMeasuredStates ^ (-39)) | (iCombineMeasuredStates & (-39));
                    int i30 = (~((i29 ^ iA) | (i29 & iA))) * (-1662);
                    int i31 = (i28 ^ i30) + ((i28 & i30) << 1);
                    int i32 = ~iCombineMeasuredStates;
                    int i33 = ~((i25 ^ i32) | (i25 & i32));
                    int i34 = ~((iCombineMeasuredStates & iA) | (iCombineMeasuredStates ^ iA));
                    int i35 = (i33 ^ i34) | (i33 & i34);
                    int i36 = ~((iA ^ 38) | (iA & 38));
                    int i37 = -(-(((i35 ^ i36) | (i35 & i36)) * 831));
                    Object[] objArr6 = new Object[1];
                    f("\uf393\ue671䶾⾢㹲\ue4da뚗龾諶県\u1c3a\udb4f켙엡㹈\ude14됺맸㢭鉗Ᾰ乿씀ﳄ팈肐⥶讶\udd38椔\u1c3a\udb4fㅝ䉗툎旰瓙⟦", (i31 & i37) + (i37 | i31), objArr6);
                    objArr3[0] = Class.forName((String) objArr6[0]).getDeclaredConstructor(String.class).newInstance(objArr5);
                    Object[] objArr7 = new Object[1];
                    g("\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000", new int[]{31, 31, 0, 0}, false, objArr7);
                    try {
                        Object[] objArr8 = {(String) objArr7[0]};
                        int gidForName2 = Process.getGidForName("");
                        int i38 = gidForName2 * 714;
                        int i39 = ((i38 | (-27768)) << 1) - (i38 ^ (-27768));
                        int i40 = ~gidForName2;
                        int i41 = (~((i40 & i16) | (i40 ^ i16))) | (~((i40 & 39) | (i40 ^ 39)));
                        int i42 = (gidForName2 & (-40)) | (gidForName2 ^ (-40));
                        int i43 = ~((i42 ^ i2) | (i42 & i2));
                        int i44 = ((i41 ^ i43) | (i41 & i43)) * (-713);
                        int i45 = (i39 ^ i44) + ((i44 & i39) << 1);
                        int i46 = i43 * 1426;
                        int i47 = (i45 & i46) + (i46 | i45);
                        int i48 = (~((i16 & (-40)) | (i16 ^ (-40)))) * 713;
                        Object[] objArr9 = new Object[1];
                        f("\uf393\ue671䶾⾢㹲\ue4da뚗龾諶県\u1c3a\udb4f켙엡㹈\ude14됺맸㢭鉗Ᾰ乿씀ﳄ팈肐⥶讶\udd38椔\u1c3a\udb4fㅝ䉗툎旰瓙⟦", (i47 & i48) + (i48 | i47), objArr9);
                        objArr3[1] = Class.forName((String) objArr9[0]).getDeclaredConstructor(String.class).newInstance(objArr8);
                        try {
                            Object[] objArr10 = new Object[1];
                            g("\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", new int[]{62, 23, 0, 3}, true, objArr10);
                            Class<?> cls = Class.forName((String) objArr10[0]);
                            Object[] objArr11 = new Object[1];
                            g("\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000", new int[]{85, 17, 0, 0}, true, objArr11);
                            Object objInvoke = cls.getMethod((String) objArr11[0], null).invoke(context, null);
                            try {
                                Object[] objArr12 = new Object[1];
                                g("\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001", new int[]{62, 23, 0, 3}, true, objArr12);
                                Class<?> cls2 = Class.forName((String) objArr12[0]);
                                int i49 = -(-View.MeasureSpec.getSize(0));
                                Object[] objArr13 = new Object[1];
                                f("鍮ꮆ⣚祀\uf800銑䇄稗鍮ꮆ貿\uf117㴬钦", ((i49 | 14) << 1) - (i49 ^ 14), objArr13);
                                try {
                                    Object[] objArr14 = {cls2.getMethod((String) objArr13[0], null).invoke(context, null), 64};
                                    int i50 = -ImageFormat.getBitsPerPixel(0);
                                    Object[] objArr15 = new Object[1];
                                    f("獵뿡킅ⅇᲸ졺\ued99尺襺鱖ᝫꚋﳻ娠ꢐ챳ဩ䎩쟌\ue554\uf800銑䇄稗鍮ꮆ\uded9\ue484鑢⥈鍮ꮆꮥ묱", (i50 & 32) + (i50 | 32), objArr15);
                                    Class<?> cls3 = Class.forName((String) objArr15[0]);
                                    Object[] objArr16 = new Object[1];
                                    g("\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001", new int[]{102, 14, 140, 12}, true, objArr16);
                                    Object objInvoke2 = cls3.getMethod((String) objArr16[0], String.class, Integer.TYPE).invoke(objInvoke, objArr14);
                                    Object[] objArr17 = new Object[1];
                                    g("\u0001\u0001\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0000\u0001\u0000\u0000\u0000\u0000\u0000", new int[]{116, 30, 0, 4}, false, objArr17);
                                    Class<?> cls4 = Class.forName((String) objArr17[0]);
                                    Object[] objArr18 = new Object[1];
                                    g("\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001", new int[]{146, 10, 95, 3}, true, objArr18);
                                    Object[] objArr19 = (Object[]) cls4.getField((String) objArr18[0]).get(objInvoke2);
                                    int length = objArr19.length;
                                    int i51 = 0;
                                    while (i51 < length) {
                                        Object obj = objArr19[i51];
                                        Object[] objArr20 = new Object[i5];
                                        g("\u0001\u0000\u0001\u0001\u0001", new int[]{156, 5, 53, i6}, i6, objArr20);
                                        String str = (String) objArr20[i6];
                                        try {
                                            Object[] objArr21 = new Object[i5];
                                            objArr21[i6] = str;
                                            Object[] objArr22 = new Object[i5];
                                            g("\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000", new int[]{161, 37, i6, 9}, i6, objArr22);
                                            Class<?> cls5 = Class.forName((String) objArr22[i6]);
                                            int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i6, i6);
                                            int iA2 = ol.AnonymousClass1.a();
                                            int i52 = ~iMakeMeasureSpec;
                                            int i53 = ~iA2;
                                            int i54 = ~((i52 ^ i53) | (i52 & i53));
                                            int i55 = ~(iA2 | (-12));
                                            Object[] objArr23 = objArr19;
                                            int i56 = ~((iA2 & (-12)) | (iA2 ^ (-12)));
                                            int i57 = length;
                                            int i58 = ~((i53 ^ 11) | (i53 & 11));
                                            int i59 = ~((i52 ^ iA2) | (iA2 & i52));
                                            int i60 = ~((i53 ^ iMakeMeasureSpec) | (i53 & iMakeMeasureSpec));
                                            int i61 = i51;
                                            Object[] objArr24 = new Object[1];
                                            f("鍮ꮆ\u2e76ㆆ\u1aec놗믇秣ㅝ䉗›\udfb6", (((((iMakeMeasureSpec * (-574)) - 6314) + (((i54 ^ i55) | (i55 & i54)) * 1150)) + (((i56 ^ i58) | (i56 & i58)) * (-575))) - (~(((i59 & i60) | (i60 ^ i59)) * 575))) - 1, objArr24);
                                            Object objInvoke3 = cls5.getMethod((String) objArr24[0], String.class).invoke(null, objArr21);
                                            try {
                                                Object[] objArr25 = new Object[1];
                                                g("\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001", new int[]{198, 28, 0, 0}, false, objArr25);
                                                Class<?> cls6 = Class.forName((String) objArr25[0]);
                                                Object[] objArr26 = new Object[1];
                                                g("\u0000\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u0000", new int[]{226, 11, 0, 11}, false, objArr26);
                                                try {
                                                    Object[] objArr27 = {new ByteArrayInputStream((byte[]) cls6.getMethod((String) objArr26[0], null).invoke(obj, null))};
                                                    Object[] objArr28 = new Object[1];
                                                    g("\u0000\u0001\u0001\u0001\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0001\u0001\u0001\u0000\u0000", new int[]{161, 37, 0, 9}, false, objArr28);
                                                    Class<?> cls7 = Class.forName((String) objArr28[0]);
                                                    Object[] objArr29 = new Object[1];
                                                    g("\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0001\u0001\u0000\u0000\u0001\u0001", new int[]{237, 19, 9, 16}, true, objArr29);
                                                    Object objInvoke4 = cls7.getMethod((String) objArr29[0], InputStream.class).invoke(objInvoke3, objArr27);
                                                    int length2 = objArr3.length;
                                                    int i62 = 0;
                                                    while (i62 < 2) {
                                                        Object obj2 = objArr3[i62];
                                                        try {
                                                            int i63 = -TextUtils.indexOf("", "");
                                                            int iA3 = ol.AnonymousClass1.a();
                                                            int i64 = (i63 * 367) + 12478;
                                                            int i65 = -(-(((i63 ^ 34) | (i63 & 34)) * (-366)));
                                                            int i66 = ((((i64 | i65) << 1) - (i64 ^ i65)) - (~(((~((iA3 & (-35)) | (iA3 ^ (-35)))) | i63) * (-366)))) - 1;
                                                            int i67 = ~i63;
                                                            int i68 = ~((i67 ^ 34) | (i67 & 34));
                                                            int i69 = (i63 ^ (-35)) | (i63 & (-35));
                                                            int i70 = ~((i69 ^ iA3) | (i69 & iA3));
                                                            int i71 = ((i70 ^ i68) | (i70 & i68)) * 366;
                                                            Object[] objArr30 = new Object[1];
                                                            f("\uf393\ue671䶾⾢͙㊪룊딺࿙ꠀ옾䷔ᵪ﨧굔뗓ᱱ줶팈肐⥶讶౩᷹\ud8d4갨\uf606哳믠≆\ude29쬿㙠㵗", ((i66 | i71) << 1) - (i71 ^ i66), objArr30);
                                                            Class<?> cls8 = Class.forName((String) objArr30[0]);
                                                            int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout() >> 16;
                                                            int iA4 = ol.AnonymousClass1.a();
                                                            int i72 = (jumpTapTimeout * AppToAppConstants.ERROR_CARD_ALREADY_REGISTERED) - 11500;
                                                            int i73 = ~((jumpTapTimeout & (-24)) | (jumpTapTimeout ^ (-24)));
                                                            int i74 = ~jumpTapTimeout;
                                                            int i75 = (i74 ^ 23) | (i74 & 23);
                                                            int i76 = ~((i75 & iA4) | (i75 ^ iA4));
                                                            int i77 = -(-(((i73 & i76) | (i73 ^ i76)) * 501));
                                                            int i78 = ((i72 | i77) << 1) - (i72 ^ i77);
                                                            int i79 = -(-((~((i74 & (-24)) | (i74 ^ (-24)))) * 1002));
                                                            int i80 = i74 | (~iA4);
                                                            Object[] objArr31 = new Object[1];
                                                            f("鍮ꮆ\udbd1桏堫ౘ晊좯䠭ųꢖ\uec27씀ﳄ쎦⫦\u12d7穏㌭徆ԥ㙍◇턤", (((i78 | i79) << 1) - (i79 ^ i78)) + ((~((i80 ^ 23) | (i80 & 23))) * 501), objArr31);
                                                            if (obj2.equals(cls8.getMethod((String) objArr31[0], null).invoke(objInvoke4, null))) {
                                                                Object[] objArr32 = {null, new int[]{i2}, new int[]{(~(i2 & 1)) & (i2 | 1)}, new int[]{i ^ (i << 5)}};
                                                                int i81 = -(-((((~(387371421 | i16)) * (-560)) - 1264850797) + ((~((-134284355) | i2)) * (-560)) + (((~(437327174 | i16)) | 84328601) * 560) + 16));
                                                                int i82 = (i3 & i81) + (i3 | i81);
                                                                int i83 = i82 << 13;
                                                                int i84 = (~(i83 & i82)) & (i83 | i82);
                                                                int i85 = i84 >>> 17;
                                                                int i86 = (~(i84 & i85)) & (i84 | i85);
                                                                return objArr32;
                                                            }
                                                            int i87 = i62 + 22;
                                                            i62 = (i87 ^ (-21)) + ((i87 & (-21)) << 1);
                                                        } catch (Throwable th) {
                                                            Throwable cause = th.getCause();
                                                            if (cause != null) {
                                                                throw cause;
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                    i51 = (i61 ^ 1) + ((i61 & 1) << 1);
                                                    objArr19 = objArr23;
                                                    length = i57;
                                                    i5 = 1;
                                                    i6 = 0;
                                                } catch (Throwable th2) {
                                                    Throwable cause2 = th2.getCause();
                                                    if (cause2 != null) {
                                                        throw cause2;
                                                    }
                                                    throw th2;
                                                }
                                            } catch (Throwable th3) {
                                                Throwable cause3 = th3.getCause();
                                                if (cause3 != null) {
                                                    throw cause3;
                                                }
                                                throw th3;
                                            }
                                        } catch (Throwable th4) {
                                            Throwable cause4 = th4.getCause();
                                            if (cause4 != null) {
                                                throw cause4;
                                            }
                                            throw th4;
                                        }
                                    }
                                    i4 = i5;
                                } catch (Throwable th5) {
                                    Throwable cause5 = th5.getCause();
                                    if (cause5 != null) {
                                        throw cause5;
                                    }
                                    throw th5;
                                }
                            } catch (Throwable th6) {
                                Throwable cause6 = th6.getCause();
                                if (cause6 != null) {
                                    throw cause6;
                                }
                                throw th6;
                            }
                        } catch (Throwable th7) {
                            Throwable cause7 = th7.getCause();
                            if (cause7 != null) {
                                throw cause7;
                            }
                            throw th7;
                        }
                    } catch (Throwable th8) {
                        Throwable cause8 = th8.getCause();
                        if (cause8 != null) {
                            throw cause8;
                        }
                        throw th8;
                    }
                } catch (Throwable th9) {
                    Throwable cause9 = th9.getCause();
                    if (cause9 != null) {
                        throw cause9;
                    }
                    throw th9;
                }
            } catch (Throwable unused) {
                i4 = 1;
            }
            int[] iArr = new int[i4];
            int[] iArr2 = new int[i4];
            iArr[0] = i2;
            iArr2[0] = i2;
            Object[] objArr33 = new Object[4];
            objArr33[0] = null;
            objArr33[i4] = iArr;
            objArr33[2] = iArr2;
            objArr33[3] = new int[i4];
            int i88 = (int) Runtime.getRuntime().totalMemory();
            int i89 = ~i88;
            int i90 = (((~((-101711898) | i89)) | (~(530578431 | i88))) * 988) + 810126967 + (((~(i88 | (-395832062))) | 294120164 | (~(i89 | 530578431))) * 988);
            int iA5 = ol.AnonymousClass1.a();
            int i91 = i90 * (-755);
            int i92 = ~i90;
            int i93 = (i91 << 1) - i91;
            int i94 = ~((i92 ^ (-1)) | i92);
            int i95 = (i93 - (~(i94 * 1512))) - 1;
            int i96 = ~(i90 | iA5);
            int i97 = ((i94 ^ i96) | (i94 & i96)) * (-756);
            int i98 = (i95 ^ i97) + ((i97 & i95) << 1);
            int i99 = ~iA5;
            int i100 = ((i99 ^ i90) | (i99 & i90)) * 756;
            int i101 = i3 + (i98 & i100) + (i100 | i98);
            int i102 = i101 << 13;
            int i103 = (~(i101 & i102)) & (i101 | i102);
            int i104 = i103 >>> 17;
            int i105 = (~(i103 & i104)) & (i103 | i104);
            ((int[]) objArr33[3])[0] = i105 ^ (i105 << 5);
            return objArr33;
        }
    };
    private final fd<Date> d;

    /* synthetic */ gp(fd fdVar, byte b) {
        this(fdVar);
    }

    @Override // com.facetec.sdk.fd
    public final /* bridge */ /* synthetic */ void a(gu guVar, Timestamp timestamp) throws IOException {
        this.d.a(guVar, timestamp);
    }

    private gp(fd<Date> fdVar) {
        this.d = fdVar;
    }

    @Override // com.facetec.sdk.fd
    public final /* synthetic */ Timestamp b(gt gtVar) throws IOException {
        Date dateB = this.d.b(gtVar);
        if (dateB != null) {
            return new Timestamp(dateB.getTime());
        }
        return null;
    }
}
