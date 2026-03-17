package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.Ascii;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Method;
import kotlin.io.encoding.Base64;

/* JADX INFO: loaded from: classes4.dex */
final class pl {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final byte[] a;
    private static char b;
    private static char c;
    private static char d;
    private static char e;

    private static String $$c(byte b2, short s, int i) {
        byte[] bArr = $$a;
        int i2 = (i * 3) + 4;
        int i3 = s * 4;
        int i4 = 112 - (b2 * 3);
        byte[] bArr2 = new byte[i3 + 1];
        int i5 = -1;
        if (bArr == null) {
            i4 += i3;
            i2++;
            i5 = -1;
        }
        while (true) {
            int i6 = i5 + 1;
            bArr2[i6] = (byte) i4;
            if (i6 == i3) {
                return new String(bArr2, 0);
            }
            int i7 = i2;
            i4 = bArr[i2] + i4;
            i2 = i7 + 1;
            i5 = i6;
        }
    }

    static {
        init$0();
        b();
        a = new byte[]{65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 43, 47};
    }

    static void b() {
        e = (char) 22019;
        d = (char) 26035;
        b = (char) 29286;
        c = (char) 59062;
    }

    static void init$0() {
        $$a = new byte[]{Ascii.SO, -110, -105, 88};
        $$b = 14;
    }

    public static byte[] c(String str) throws Throwable {
        int i;
        char cCharAt;
        int length = str.length();
        while (length > 0 && ((cCharAt = str.charAt(length - 1)) == '=' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == ' ' || cCharAt == '\t')) {
            length--;
        }
        int i2 = (int) ((((long) length) * 6) / 8);
        byte[] bArr = new byte[i2];
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 0; i6 < length; i6++) {
            char cCharAt2 = str.charAt(i6);
            if (cCharAt2 >= 'A' && cCharAt2 <= 'Z') {
                i = cCharAt2 - 'A';
            } else if (cCharAt2 >= 'a' && cCharAt2 <= 'z') {
                i = cCharAt2 - 'G';
            } else if (cCharAt2 >= '0' && cCharAt2 <= '9') {
                i = cCharAt2 + 4;
            } else if (cCharAt2 == '+' || cCharAt2 == '-') {
                i = 62;
            } else if (cCharAt2 == '/' || cCharAt2 == '_') {
                i = 63;
            } else {
                if (cCharAt2 != '\n' && cCharAt2 != '\r' && cCharAt2 != ' ' && cCharAt2 != '\t') {
                    return null;
                }
            }
            i5 = (i5 << 6) | ((byte) i);
            i3++;
            if (i3 % 4 == 0) {
                bArr[i4] = (byte) (i5 >> 16);
                bArr[i4 + 1] = (byte) (i5 >> 8);
                bArr[i4 + 2] = (byte) i5;
                i4 += 3;
            }
        }
        int i7 = i3 % 4;
        if (i7 == 1) {
            return null;
        }
        if (i7 == 2) {
            bArr[i4] = (byte) ((i5 << 12) >> 16);
            i4++;
        } else if (i7 == 3) {
            int i8 = i5 << 6;
            bArr[i4] = (byte) (i8 >> 16);
            bArr[i4 + 1] = (byte) (i8 >> 8);
            i4 += 2;
        }
        if (i4 == i2) {
            return bArr;
        }
        byte[] bArr2 = new byte[i4];
        try {
            Object[] objArr = {bArr, 0, bArr2, 0, Integer.valueOf(i4)};
            Object[] objArr2 = new Object[1];
            f("㖠\uf47b⭖챁に恲人鲔ꪞ\udf47钥\u1977\ud974ȼꪗ熦", 16 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            f("爖㮔宀쯂έꪣ䰬쐑閶狥", 9 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr3);
            cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
            return bArr2;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    private static void f(String str, int i, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        ho hoVar = new ho();
        char[] cArr = new char[charArray.length];
        hoVar.b = 0;
        char[] cArr2 = new char[2];
        while (hoVar.b < charArray.length) {
            cArr2[0] = charArray[hoVar.b];
            cArr2[1] = charArray[hoVar.b + 1];
            int i2 = 58224;
            for (int i3 = 0; i3 < 16; i3++) {
                char c2 = cArr2[1];
                char c3 = cArr2[0];
                try {
                    Object[] objArr2 = {Integer.valueOf(c2), Integer.valueOf(((c3 << 4) + ((char) (((long) b) ^ 2174069992062419062L))) ^ i), Integer.valueOf(c3 >>> 5), Integer.valueOf(c)};
                    int i4 = c3 + i2;
                    Object objD = al.d(1497828241);
                    if (objD == null) {
                        objD = al.c((char) (Process.myPid() >> 22), TextUtils.indexOf((CharSequence) "", '0', 0) + 212, 23 - View.resolveSizeAndState(0, 0, 0), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    char cCharValue = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    cArr2[1] = cCharValue;
                    Object[] objArr3 = {Integer.valueOf(cArr2[0]), Integer.valueOf(((cCharValue << 4) + ((char) (((long) e) ^ 2174069992062419062L))) ^ i), Integer.valueOf(cCharValue >>> 5), Integer.valueOf(d)};
                    int i5 = cCharValue + i2;
                    Object objD2 = al.d(1497828241);
                    if (objD2 == null) {
                        objD2 = al.c((char) View.MeasureSpec.getSize(0), 211 - View.resolveSize(0, 0), 23 - Color.blue(0), -22515351, false, "s", new Class[]{Integer.TYPE, Integer.TYPE, Integer.TYPE, Integer.TYPE});
                    }
                    cArr2[0] = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
                    i2 -= 40503;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr[hoVar.b] = cArr2[0];
            cArr[hoVar.b + 1] = cArr2[1];
            Object[] objArr4 = {hoVar, hoVar};
            Object objD3 = al.d(-2113314280);
            if (objD3 == null) {
                byte b2 = (byte) 0;
                objD3 = al.c((char) (31540 - Process.getGidForName("")), 1912 - ExpandableListView.getPackedPositionChild(0L), (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)) + 22, 635836640, false, $$c(b2, b2, b2), new Class[]{Object.class, Object.class});
            }
            ((Method) objD3).invoke(null, objArr4);
        }
        objArr[0] = new String(cArr, 0, i);
    }

    public static String c(byte[] bArr) {
        return d(bArr, a);
    }

    private static String d(byte[] bArr, byte[] bArr2) {
        byte[] bArr3 = new byte[((bArr.length + 2) / 3) << 2];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            bArr3[i2] = bArr2[(bArr[i] & 255) >> 2];
            int i3 = i + 1;
            bArr3[i2 + 1] = bArr2[((bArr[i] & 3) << 4) | ((bArr[i3] & 255) >> 4)];
            byte b2 = bArr[i3];
            int i4 = i + 2;
            bArr3[i2 + 2] = bArr2[((b2 & Ascii.SI) << 2) | ((bArr[i4] & 255) >> 6)];
            bArr3[i2 + 3] = bArr2[bArr[i4] & 63];
            i += 3;
            i2 += 4;
        }
        int length2 = bArr.length % 3;
        if (length2 == 1) {
            bArr3[i2] = bArr2[(bArr[length] & 255) >> 2];
            bArr3[i2 + 1] = bArr2[(bArr[length] & 3) << 4];
            bArr3[i2 + 2] = Base64.padSymbol;
            bArr3[i2 + 3] = Base64.padSymbol;
        } else if (length2 == 2) {
            bArr3[i2] = bArr2[(bArr[length] & 255) >> 2];
            byte b3 = bArr[length];
            int i5 = length + 1;
            bArr3[i2 + 1] = bArr2[((b3 & 3) << 4) | ((bArr[i5] & 255) >> 4)];
            bArr3[i2 + 2] = bArr2[(bArr[i5] & Ascii.SI) << 2];
            bArr3[i2 + 3] = Base64.padSymbol;
        }
        try {
            return new String(bArr3, C.ASCII_NAME);
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }
}
