package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* JADX INFO: loaded from: classes4.dex */
final class bn {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final char[] b;
    private static char c;
    private static char[] d;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0029 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(short r5, short r6, short r7) {
        /*
            int r6 = r6 * 3
            int r6 = 3 - r6
            int r5 = r5 * 3
            byte[] r0 = com.facetec.sdk.bn.$$a
            int r1 = r5 + 1
            byte[] r1 = new byte[r1]
            r2 = -1
            if (r0 != 0) goto L12
            r3 = r5
            r7 = r6
            goto L2b
        L12:
            int r7 = r7 * 2
            int r7 = 121 - r7
            r4 = r7
            r7 = r6
            r6 = r4
        L19:
            int r2 = r2 + 1
            byte r3 = (byte) r6
            r1[r2] = r3
            int r7 = r7 + 1
            if (r2 != r5) goto L29
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6)
            return r5
        L29:
            r3 = r0[r7]
        L2b:
            int r6 = r6 + r3
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.bn.$$c(short, short, short):java.lang.String");
    }

    static void e() {
        d = new char[]{4453, 4448, 4416, 4439, 4440, 4421, 4476, 4435, 4455, 4420, 4451, 4444, 4450, 4418, 4443, 4441, 4442, 4431, 4449, 4376, 4454, 4477, 4433, 4422, 4437};
        c = (char) 9385;
    }

    static void init$0() {
        $$a = new byte[]{4, 82, 123, 32};
        $$b = 55;
    }

    bn() {
    }

    static String c(String str) throws Exception {
        return e(b(str.getBytes(StandardCharsets.UTF_8)));
    }

    static byte[] d(String str) throws Exception {
        return b(str.getBytes(StandardCharsets.UTF_8));
    }

    static byte[] b(byte[]... bArr) throws Exception {
        return MessageDigest.getInstance("SHA-256").digest(c(bArr));
    }

    static String b(byte[] bArr, String str) throws Exception {
        return e(d(bArr, str.getBytes(StandardCharsets.UTF_8)));
    }

    static byte[] d(byte[] bArr, String str) throws Exception {
        return d(bArr, str.getBytes(StandardCharsets.UTF_8));
    }

    private static byte[] d(byte[] bArr, byte[]... bArr2) throws Exception {
        SecretKeySpec secretKeySpec = new SecretKeySpec(bArr, "HmacSHA256");
        Mac mac = Mac.getInstance("HmacSHA256");
        mac.init(secretKeySpec);
        return mac.doFinal(c(bArr2));
    }

    private static byte[] c(byte[]... bArr) throws Throwable {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            try {
                Object[] objArr = {bArr4, 0, bArr3, Integer.valueOf(length2), Integer.valueOf(bArr4.length)};
                Object[] objArr2 = new Object[1];
                a(ExpandableListView.getPackedPositionType(0L) + 16, "\r\u0001\u0003\u0004\u000f\u0011\u0004\u0000\u0018\u0011\u0002\u000f\b\n\t\f", (byte) (TextUtils.indexOf((CharSequence) "", '0', 0) + 93), objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                a(8 - TextUtils.lastIndexOf("", '0', 0, 0), "\u0004\b\b\u0004\u0013\u0016\u0012\u0014㗫", (byte) (TextUtils.lastIndexOf("", '0', 0) + 9), objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                length2 += bArr4.length;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return bArr3;
    }

    static {
        init$0();
        e();
        b = "0123456789ABCDEF".toCharArray();
    }

    static String e(byte[] bArr) {
        char[] cArr = new char[bArr.length << 1];
        for (int i = 0; i < bArr.length; i++) {
            byte b2 = bArr[i];
            int i2 = i << 1;
            char[] cArr2 = b;
            cArr[i2] = cArr2[(b2 & 255) >>> 4];
            cArr[i2 + 1] = cArr2[b2 & Ascii.SI];
        }
        return new String(cArr);
    }

    private static void a(int i, String str, byte b2, Object[] objArr) throws Throwable {
        int i2;
        char[] charArray = str != null ? str.toCharArray() : str;
        hr hrVar = new hr();
        char[] cArr = d;
        int i3 = -1887519861;
        char c2 = 0;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i4])};
                    Object objD = al.d(i3);
                    if (objD == null) {
                        byte b3 = (byte) 0;
                        byte b4 = b3;
                        objD = al.c((char) Color.red(0), Process.getGidForName("") + 1859, 32 - Color.red(0), 680640883, false, $$c(b3, b4, b4), new Class[]{Integer.TYPE});
                    }
                    cArr2[i4] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i4++;
                    i3 = -1887519861;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            cArr = cArr2;
        }
        Object[] objArr3 = {Integer.valueOf(c)};
        Object objD2 = al.d(-1887519861);
        if (objD2 == null) {
            byte b5 = (byte) 0;
            byte b6 = b5;
            objD2 = al.c((char) Color.red(0), (ViewConfiguration.getTapTimeout() >> 16) + 1858, 32 - Drawable.resolveOpacity(0, 0), 680640883, false, $$c(b5, b6, b6), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
        char[] cArr3 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr3[i2] = (char) (charArray[i2] - b2);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            hrVar.c = 0;
            while (hrVar.c < i2) {
                hrVar.a = charArray[hrVar.c];
                hrVar.d = charArray[hrVar.c + 1];
                if (hrVar.a == hrVar.d) {
                    cArr3[hrVar.c] = (char) (hrVar.a - b2);
                    cArr3[hrVar.c + 1] = (char) (hrVar.d - b2);
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = hrVar;
                    objArr4[11] = Integer.valueOf(cCharValue);
                    objArr4[10] = hrVar;
                    objArr4[9] = hrVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = hrVar;
                    objArr4[6] = hrVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = hrVar;
                    objArr4[3] = hrVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[1] = hrVar;
                    objArr4[c2] = hrVar;
                    Object objD3 = al.d(1053249030);
                    if (objD3 == null) {
                        char scrollDefaultDelay = (char) (ViewConfiguration.getScrollDefaultDelay() >> 16);
                        int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();
                        int packedPositionChild = ExpandableListView.getPackedPositionChild(0L);
                        Class[] clsArr = new Class[13];
                        clsArr[c2] = Object.class;
                        clsArr[1] = Object.class;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Object.class;
                        clsArr[4] = Object.class;
                        clsArr[5] = Integer.TYPE;
                        clsArr[6] = Object.class;
                        clsArr[7] = Object.class;
                        clsArr[8] = Integer.TYPE;
                        clsArr[9] = Object.class;
                        clsArr[10] = Object.class;
                        clsArr[11] = Integer.TYPE;
                        clsArr[12] = Object.class;
                        objD3 = al.c(scrollDefaultDelay, (scrollBarFadeDuration >> 16) + 234, packedPositionChild + 25, -1725418242, false, "u", clsArr);
                    }
                    if (((Integer) ((Method) objD3).invoke(null, objArr4)).intValue() == hrVar.i) {
                        Object[] objArr5 = {hrVar, hrVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), hrVar, hrVar, Integer.valueOf(cCharValue), Integer.valueOf(cCharValue), hrVar, Integer.valueOf(cCharValue), hrVar};
                        Object objD4 = al.d(764455884);
                        if (objD4 == null) {
                            objD4 = al.c((char) ((Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1)) - 1), 140 - ImageFormat.getBitsPerPixel(0), (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1)) + 24, -1971334860, false, CoreConstants.Wrapper.Type.CORDOVA, new Class[]{Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Object.class, Integer.TYPE, Integer.TYPE, Object.class, Integer.TYPE, Object.class});
                        }
                        int iIntValue = ((Integer) ((Method) objD4).invoke(null, objArr5)).intValue();
                        int i5 = hrVar.e;
                        int i6 = hrVar.i;
                        cArr3[hrVar.c] = cArr[iIntValue];
                        cArr3[hrVar.c + 1] = cArr[(i5 * cCharValue) + i6];
                    } else if (hrVar.b == hrVar.e) {
                        hrVar.j = ((hrVar.j + cCharValue) - 1) % cCharValue;
                        hrVar.i = ((hrVar.i + cCharValue) - 1) % cCharValue;
                        int i7 = hrVar.b;
                        int i8 = hrVar.j;
                        int i9 = hrVar.e;
                        int i10 = hrVar.i;
                        cArr3[hrVar.c] = cArr[(i7 * cCharValue) + i8];
                        cArr3[hrVar.c + 1] = cArr[(i9 * cCharValue) + i10];
                    } else {
                        int i11 = hrVar.b;
                        int i12 = hrVar.i;
                        int i13 = hrVar.e;
                        int i14 = hrVar.j;
                        cArr3[hrVar.c] = cArr[(i11 * cCharValue) + i12];
                        cArr3[hrVar.c + 1] = cArr[(i13 * cCharValue) + i14];
                    }
                }
                hrVar.c += 2;
                c2 = 0;
            }
        }
        for (int i15 = 0; i15 < i; i15++) {
            cArr3[i15] = (char) (cArr3[i15] ^ 13722);
        }
        objArr[0] = new String(cArr3);
    }
}
