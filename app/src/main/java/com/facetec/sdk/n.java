package com.facetec.sdk;

import android.content.Context;
import android.graphics.Color;
import android.media.AudioTrack;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import java.lang.reflect.Method;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes4.dex */
final class n {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int $10;
    private static int $11;
    private static char a;
    private static int b;
    private static int c;
    private static long d;
    private static int e;

    private static String $$c(byte b2, byte b3, short s) {
        int i = 116 - b2;
        int i2 = (b3 * 2) + 4;
        int i3 = s * 2;
        byte[] bArr = $$a;
        byte[] bArr2 = new byte[i3 + 1];
        int i4 = -1;
        if (bArr == null) {
            i += i3;
            i2++;
            i4 = -1;
        }
        while (true) {
            int i5 = i4 + 1;
            bArr2[i5] = (byte) i;
            if (i5 == i3) {
                return new String(bArr2, 0);
            }
            int i6 = i2;
            i = bArr[i2] + i;
            i2 = i6 + 1;
            i4 = i5;
        }
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        e = 0;
        c = 1;
        d = -8023956523635725891L;
        b = 603544875;
        a = (char) 23851;
    }

    static void init$0() {
        $$a = new byte[]{Base64.padSymbol, 95, 90, 51};
        $$b = 224;
    }

    n() {
    }

    static void b(Throwable th) {
        Method methodD;
        int i = e + 69;
        c = i % 128;
        Object obj = null;
        if (i % 2 != 0) {
            String strC = bj.c((Context) null);
            if (strC != null) {
                e = (c + 21) % 128;
                Object[] objArr = new Object[1];
                f(1 - (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)), "٭僥祔\uea93", (char) Color.green(0), "鵌ꐼ禤쎰\uea9b\uaa39烉ီ㉳覈骙ꡬ", "\uf496큺⟎\uedaf", objArr);
                if (strC.startsWith(((String) objArr[0]).intern()) && (methodD = d()) != null) {
                    try {
                        methodD.invoke(null, th);
                    } catch (Exception unused) {
                    }
                }
            }
            Log.getStackTraceString(th);
            int i2 = c + 49;
            e = i2 % 128;
            if (i2 % 2 == 0) {
                return;
            }
            obj.hashCode();
            throw null;
        }
        bj.c((Context) null);
        throw null;
    }

    private static Method d() {
        e = (c + 59) % 128;
        try {
            Object[] objArr = new Object[1];
            f((ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) - 1521995267, "ﻆ䠱䂥⭰", (char) (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), "\ue2a7哞识➓屩ћญ凞ꢱ㡟\uf1c6휖뒐婓蚓令롏\u0abb⑤靦ꢦ◜뗈＋떔施冽\uf697鿻\ude5e㭫퐛㚆\ue1ca쇸", "\uf496큺⟎\uedaf", objArr);
            Class<?> cls = Class.forName(((String) objArr[0]).intern());
            Object[] objArr2 = new Object[1];
            f(ViewConfiguration.getPressedStateDuration() >> 16, "\ue12c\ue870㖲렰", (char) (1 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))), "楚黦彩ද\ue152\uf7faΣ➾釄챍휠ᡳ", "\uf496큺⟎\uedaf", objArr2);
            Method method = cls.getMethod(((String) objArr2[0]).intern(), Throwable.class);
            int i = c + 19;
            e = i % 128;
            if (i % 2 == 0) {
                return method;
            }
            throw null;
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
            return null;
        }
    }

    private static void f(int i, String str, char c2, String str2, String str3, Object[] objArr) throws Throwable {
        char[] charArray;
        char c3;
        int i2 = ($10 + 119) % 128;
        $11 = i2;
        int i3 = 0;
        if (str3 != null) {
            int i4 = i2 + 33;
            $10 = i4 % 128;
            if (i4 % 2 != 0) {
                charArray = str3.toCharArray();
                int i5 = 77 / 0;
            } else {
                charArray = str3.toCharArray();
            }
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
        System.arraycopy(charArray3, 0, cArr2, 0, length);
        System.arraycopy(cArr, 0, cArr3, 0, length2);
        cArr2[0] = (char) (cArr2[0] ^ c2);
        cArr3[2] = (char) (cArr3[2] + ((char) i));
        int length3 = charArray2.length;
        char[] cArr4 = new char[length3];
        hsVar.d = 0;
        while (hsVar.d < length3) {
            $11 = ($10 + 105) % 128;
            try {
                Object[] objArr2 = new Object[1];
                objArr2[i3] = hsVar;
                Object objD = al.d(-1265265027);
                if (objD == null) {
                    char cIndexOf = (char) TextUtils.indexOf("", "");
                    float fComplexToFraction = TypedValue.complexToFraction(i3, 0.0f, 0.0f);
                    int deadChar = KeyEvent.getDeadChar(i3, i3);
                    byte b2 = (byte) 5;
                    byte b3 = (byte) (b2 - 5);
                    String str$$c = $$c(b2, b3, b3);
                    Class[] clsArr = new Class[1];
                    clsArr[i3] = Object.class;
                    objD = al.c(cIndexOf, 988 - (fComplexToFraction > 0.0f ? 1 : (fComplexToFraction == 0.0f ? 0 : -1)), deadChar + 24, 326823045, false, str$$c, clsArr);
                }
                int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                Object[] objArr3 = new Object[1];
                objArr3[i3] = hsVar;
                Object objD2 = al.d(1957241543);
                if (objD2 == null) {
                    char modifierMetaStateMask = (char) (((byte) KeyEvent.getModifierMetaStateMask()) + 1);
                    int jumpTapTimeout = ViewConfiguration.getJumpTapTimeout();
                    int pressedStateDuration = ViewConfiguration.getPressedStateDuration();
                    byte b4 = (byte) i3;
                    String str$$c2 = $$c((byte) 8, b4, b4);
                    Class[] clsArr2 = new Class[1];
                    clsArr2[i3] = Object.class;
                    objD2 = al.c(modifierMetaStateMask, 1505 - (jumpTapTimeout >> 16), (pressedStateDuration >> 16) + 24, -750364609, false, str$$c2, clsArr2);
                }
                int iIntValue2 = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                char c4 = cArr2[hsVar.d % 4];
                Object[] objArr4 = new Object[3];
                objArr4[2] = Integer.valueOf(cArr3[iIntValue]);
                objArr4[1] = Integer.valueOf(c4 * 32718);
                objArr4[i3] = hsVar;
                Object objD3 = al.d(-1182647832);
                if (objD3 == null) {
                    char scrollDefaultDelay = (char) (26699 - (ViewConfiguration.getScrollDefaultDelay() >> 16));
                    int maximumFlingVelocity = ViewConfiguration.getMaximumFlingVelocity();
                    int iGreen = Color.green(i3);
                    byte b5 = (byte) 2;
                    byte b6 = (byte) (b5 - 2);
                    objD3 = al.c(scrollDefaultDelay, (maximumFlingVelocity >> 16) + 639, iGreen + 23, 510477072, false, $$c(b5, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE});
                }
                ((Method) objD3).invoke(null, objArr4);
                Object[] objArr5 = {Integer.valueOf(cArr2[iIntValue2] * 32718), Integer.valueOf(cArr3[iIntValue])};
                Object objD4 = al.d(1279455729);
                if (objD4 == null) {
                    char c5 = (char) (409 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)));
                    int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0);
                    float minVolume = AudioTrack.getMinVolume();
                    byte b7 = (byte) 0;
                    String str$$c3 = $$c(b7, b7, b7);
                    c3 = 2;
                    objD4 = al.c(c5, iIndexOf + 2199, 24 - (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)), -340948215, false, str$$c3, new Class[]{Integer.TYPE, Integer.TYPE});
                } else {
                    c3 = 2;
                }
                cArr3[iIntValue2] = ((Character) ((Method) objD4).invoke(null, objArr5)).charValue();
                cArr2[iIntValue2] = hsVar.b;
                cArr4[hsVar.d] = (char) (((((long) (cArr2[iIntValue2] ^ charArray2[hsVar.d])) ^ (d ^ 9010024738234916139L)) ^ ((long) ((int) (((long) b) ^ 9010024738234916139L)))) ^ ((long) ((char) (((long) a) ^ 9010024738234916139L))));
                hsVar.d++;
                i3 = 0;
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
}
