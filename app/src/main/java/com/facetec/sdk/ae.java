package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import java.util.Arrays;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
final class ae extends aq {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static int a;
    private static long b;
    private static int c;
    private static char e;
    private static int g;
    private static int h;
    private static int i;
    private static int j;
    private final SecretKeySpec d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0020 -> B:11:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, int r6, short r7) {
        /*
            int r7 = r7 * 2
            int r6 = r6 * 3
            int r6 = r6 + 4
            int r5 = 116 - r5
            byte[] r0 = com.facetec.sdk.ae.$$a
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L14
            r4 = r7
            r3 = r2
            goto L24
        L14:
            r3 = r2
        L15:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L20
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L20:
            r4 = r0[r6]
            int r3 = r3 + 1
        L24:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ae.$$c(int, int, short):java.lang.String");
    }

    static void d() {
        b = 9010024738234916139L;
        c = 603544875;
        e = (char) 2224;
    }

    static void e() {
        a = 780577493;
    }

    static void init$0() {
        $$a = new byte[]{Ascii.CR, -62, 52, 97};
        $$b = 81;
    }

    ae(byte[] bArr) throws Exception {
        int iRed = Color.red(0);
        Object[] objArr = new Object[1];
        f((-2109967422) - iRed, "싷㱳龂ᕻ", (char) (31646 - Process.getGidForName("")), "쿘辮턆", "\u0000\u0000\u0000\u0000", objArr);
        this.d = new SecretKeySpec(bArr, ((String) objArr[0]).intern());
    }

    public final byte[] a(byte[] bArr) throws Throwable {
        try {
            byte[] bArrA = a();
            IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrA);
            Object[] objArr = new Object[1];
            f(ViewConfiguration.getPressedStateDuration() >> 16, "旟\uf05dޒஜ", (char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), "颗广\ue9d6Ⴡᇼ協䉹敓ண䖎孉齔뮗诟輠⋮⇢灯봋Ɑ", "\u0000\u0000\u0000\u0000", objArr);
            Cipher cipher = Cipher.getInstance(((String) objArr[0]).intern());
            try {
                cipher.init(1, this.d, ivParameterSpec);
                byte[] bArrA2 = a(cipher, bArr);
                byte[] bArr2 = new byte[bArrA2.length + bArrA.length];
                int length = bArrA.length;
                int i2 = j;
                h = (i2 + 57) % 128;
                h = (i2 + 79) % 128;
                try {
                    Object[] objArr2 = {bArrA, 0, bArr2, 0, Integer.valueOf(length)};
                    Object[] objArr3 = new Object[1];
                    k(true, 16 - (ViewConfiguration.getJumpTapTimeout() >> 16), "\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ\u0005\f\uffff\nￌ", TextUtils.getOffsetBefore("", 0) + 142, 4 - (ViewConfiguration.getScrollBarSize() >> 8), objArr3);
                    Class<?> cls = Class.forName((String) objArr3[0]);
                    Object[] objArr4 = new Object[1];
                    k(true, (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) + 8, "\u0002\ufff6\f\ufff4\u0005\u0005\ufff4\f\u0003", 152 - ((byte) KeyEvent.getModifierMetaStateMask()), Color.red(0) + 7, objArr4);
                    cls.getMethod((String) objArr4[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr2);
                    int length2 = bArrA.length;
                    int length3 = bArrA2.length;
                    h = (j + 101) % 128;
                    try {
                        Object[] objArr5 = {bArrA2, 0, bArr2, Integer.valueOf(length2), Integer.valueOf(length3)};
                        Object[] objArr6 = new Object[1];
                        k(true, (ViewConfiguration.getWindowTouchSlop() >> 8) + 16, "\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ\u0005\f\uffff\nￌ", 142 - (ViewConfiguration.getScrollDefaultDelay() >> 16), 3 - TextUtils.indexOf((CharSequence) "", '0'), objArr6);
                        Class<?> cls2 = Class.forName((String) objArr6[0]);
                        Object[] objArr7 = new Object[1];
                        k(true, (KeyEvent.getMaxKeyCode() >> 16) + 9, "\u0002\ufff6\f\ufff4\u0005\u0005\ufff4\f\u0003", 152 - TextUtils.indexOf((CharSequence) "", '0'), 7 - Color.red(0), objArr7);
                        cls2.getMethod((String) objArr7[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr5);
                        return bArr2;
                    } catch (Throwable th) {
                        Throwable cause = th.getCause();
                        if (cause != null) {
                            throw cause;
                        }
                        throw th;
                    }
                } catch (Throwable th2) {
                    Throwable cause2 = th2.getCause();
                    if (cause2 != null) {
                        throw cause2;
                    }
                    throw th2;
                }
            } catch (Exception unused) {
                return null;
            }
        } catch (Exception unused2) {
            return null;
        }
    }

    public final byte[] b(byte[] bArr) throws Exception {
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, 0, 16);
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, 16, bArr.length);
        IvParameterSpec ivParameterSpec = new IvParameterSpec(bArrCopyOfRange);
        Object[] objArr = new Object[1];
        f(View.MeasureSpec.getSize(0), "旟\uf05dޒஜ", (char) (ViewConfiguration.getDoubleTapTimeout() >> 16), "颗广\ue9d6Ⴡᇼ協䉹敓ண䖎孉齔뮗诟輠⋮⇢灯봋Ɑ", "\u0000\u0000\u0000\u0000", objArr);
        Cipher cipher = Cipher.getInstance(((String) objArr[0]).intern());
        cipher.init(2, this.d, ivParameterSpec);
        byte[] bArrE = e(cipher, bArrCopyOfRange2);
        int i2 = h + 3;
        j = i2 % 128;
        if (i2 % 2 != 0) {
            return bArrE;
        }
        throw null;
    }

    private static void k(boolean z, int i2, String str, int i3, int i4, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hp hpVar = new hp();
        char[] cArr = new char[i2];
        hpVar.d = 0;
        while (hpVar.d < i2) {
            hpVar.b = charArray[hpVar.d];
            cArr[hpVar.d] = (char) (i3 + hpVar.b);
            int i5 = hpVar.d;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i5]), Integer.valueOf(a)};
                Object objD = al.d(-1738479149);
                if (objD == null) {
                    byte b2 = (byte) 3;
                    byte b3 = (byte) (b2 - 3);
                    objD = al.c((char) (TextUtils.lastIndexOf("", '0', 0) + 19486), 730 - (ViewConfiguration.getFadingEdgeLength() >> 16), 24 - (ViewConfiguration.getTapTimeout() >> 16), 1066373931, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {hpVar, hpVar};
                Object objD2 = al.d(1965925374);
                if (objD2 == null) {
                    objD2 = al.c((char) (24338 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1))), KeyEvent.normalizeMetaState(0) + 1621, (ViewConfiguration.getTouchSlop() >> 8) + 24, -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD2).invoke(null, objArr3);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        if (i4 > 0) {
            hpVar.a = i4;
            char[] cArr2 = new char[i2];
            System.arraycopy(cArr, 0, cArr2, 0, i2);
            System.arraycopy(cArr2, 0, cArr, i2 - hpVar.a, hpVar.a);
            System.arraycopy(cArr2, hpVar.a, cArr, 0, i2 - hpVar.a);
        }
        if (z) {
            char[] cArr3 = new char[i2];
            hpVar.d = 0;
            while (hpVar.d < i2) {
                cArr3[hpVar.d] = cArr[(i2 - hpVar.d) - 1];
                Object[] objArr4 = {hpVar, hpVar};
                Object objD3 = al.d(1965925374);
                if (objD3 == null) {
                    objD3 = al.c((char) (24338 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1))), (ViewConfiguration.getJumpTapTimeout() >> 16) + 1621, 25 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    private static void f(int i2, String str, char c2, String str2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char c3;
        int i3 = $11 + 101;
        $10 = i3 % 128;
        Object obj = null;
        if (i3 % 2 != 0) {
            obj.hashCode();
            throw null;
        }
        if (str3 != null) {
            charArray = str3.toCharArray();
            $10 = ($11 + 119) % 128;
        } else {
            charArray = str3;
        }
        char[] cArr = charArray;
        char[] charArray2 = str2 != null ? str2.toCharArray() : str2;
        char[] charArray3 = str != null ? str.toCharArray() : str;
        hs hsVar = new hs();
        int length = charArray3.length;
        char[] cArr2 = new char[length];
        int length2 = cArr.length;
        char[] cArr3 = new char[length2];
        int i4 = 0;
        System.arraycopy(charArray3, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i2));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hsVar.d = 0;
        while (hsVar.d < length3) {
            $11 = ($10 + 11) % 128;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i4] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char c4 = (char) (ExpandableListView.getPackedPositionForGroup(i4) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(i4) == 0L ? 0 : -1));
                    int scrollBarSize = ViewConfiguration.getScrollBarSize();
                    int iLastIndexOf = TextUtils.lastIndexOf("", '0', i4, i4);
                    byte b2 = (byte) 5;
                    byte b3 = (byte) (b2 - 5);
                    String str$$c = $$c(b2, b3, b3);
                    Class[] clsArr = new Class[1];
                    clsArr[i4] = Object.class;
                    objD = al.c(c4, (scrollBarSize >> 8) + 988, iLastIndexOf + 25, 326823045, false, str$$c, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(obj, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i4] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    byte b4 = (byte) i4;
                    objD2 = al.c((char) (ViewConfiguration.getScrollDefaultDelay() >> 16), KeyEvent.keyCodeFromString("") + 1505, ExpandableListView.getPackedPositionType(0L) + 24, -750364609, false, $$c((byte) 8, b4, b4), new Class[]{Object.class});
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                Object[] objArr4 = {hsVar, Integer.valueOf(cArr2[hsVar.d % 4] * 32718), Integer.valueOf(cArr3[iIntValue])};
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    byte b5 = (byte) 2;
                    byte b6 = (byte) (b5 - 2);
                    objD3 = al.c((char) (26699 - View.combineMeasuredStates(0, 0)), Color.rgb(0, 0, 0) + 16777855, 23 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 510477072, false, $$c(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr2[iIntValue2] * 32718), Integer.valueOf(cArr3[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    char packedPositionType = (char) (409 - ExpandableListView.getPackedPositionType(0L));
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0');
                    int scrollBarSize2 = ViewConfiguration.getScrollBarSize();
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    String str$$c2 = $$c(b7, b8, b8);
                    c3 = 2;
                    objD4 = al.c(packedPositionType, 2197 - iIndexOf, 24 - (scrollBarSize2 >> 8), -340948215, false, str$$c2, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr3[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr2[iIntValue2] = hsVar.b;
                cArr4[hsVar.d] = (char) (((((long) (cArr2[iIntValue2] ^ charArray2[hsVar.d])) ^ (b ^ 9010024738234916139L)) ^ ((long) ((int) (((long) c) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) e) ^ 9010024738234916139L))));
                hsVar.d++;
                obj = null;
                i4 = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        objArr[0] = new String(cArr4);
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        g = 0;
        i = 1;
        h = 0;
        j = 1;
        e();
        d();
        ViewConfiguration.getScrollFriction();
        SystemClock.currentThreadTimeMillis();
        i = (g + 69) % 128;
    }
}
