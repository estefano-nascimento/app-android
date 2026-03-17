package com.facetec.sdk;

import android.graphics.Color;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.internal.CoreConstants;
import java.lang.reflect.Method;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;

/* JADX INFO: loaded from: classes4.dex */
abstract class aq {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static int $10;
    private static int $11;
    private static char[] a;
    private static int c;
    private static int d;
    private static char e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$f(byte r7, short r8, byte r9) {
        /*
            int r8 = r8 * 3
            int r8 = 121 - r8
            byte[] r0 = com.facetec.sdk.aq.$$d
            int r9 = r9 * 3
            int r9 = r9 + 1
            int r7 = r7 * 3
            int r7 = r7 + 4
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L17
            r3 = r8
            r4 = r2
            r8 = r7
            goto L2b
        L17:
            r3 = r2
        L18:
            int r4 = r3 + 1
            byte r5 = (byte) r8
            r1[r3] = r5
            if (r4 != r9) goto L25
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L25:
            r3 = r0[r7]
            r6 = r8
            r8 = r7
            r7 = r3
            r3 = r6
        L2b:
            int r7 = -r7
            int r7 = r7 + r3
            int r8 = r8 + 1
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.aq.$$f(byte, short, byte):java.lang.String");
    }

    static {
        init$0();
        $10 = 0;
        $11 = 1;
        d = 0;
        c = 1;
        a = new char[]{4467, 4453, 4471, 4428};
        e = (char) 9390;
    }

    static void init$0() {
        $$d = new byte[]{43, 4, 36, -84};
        $$e = 170;
    }

    protected aq() {
    }

    protected static byte[] a(Cipher cipher, byte[] bArr) throws Exception {
        c = (d + 41) % 128;
        try {
            byte[] bArrDoFinal = cipher.doFinal(bArr);
            int i = c + 93;
            d = i % 128;
            if (i % 2 != 0) {
                int i2 = 96 / 0;
            }
            return bArrDoFinal;
        } catch (Exception e2) {
            n.b(e2);
            return null;
        }
    }

    protected static byte[] e(Cipher cipher, byte[] bArr) throws Exception {
        int i = d + 119;
        c = i % 128;
        Object obj = null;
        try {
            if (i % 2 != 0) {
                return cipher.doFinal(bArr);
            }
            cipher.doFinal(bArr);
            obj.hashCode();
            throw null;
        } catch (Exception e2) {
            n.b(e2);
            return null;
        }
    }

    protected static byte[] a() throws Exception {
        SecureRandom secureRandom = new SecureRandom();
        try {
            Object[] objArr = new Object[1];
            l((byte) ((Process.myTid() >> 22) + 40), TextUtils.lastIndexOf("", '0') + 4, "\u0000\u0002㗱", objArr);
            KeyGenerator keyGenerator = KeyGenerator.getInstance(((String) objArr[0]).intern());
            keyGenerator.init(128, secureRandom);
            byte[] encoded = keyGenerator.generateKey().getEncoded();
            int i = c + 9;
            d = i % 128;
            if (i % 2 == 0) {
                return encoded;
            }
            throw null;
        } catch (NoSuchAlgorithmException e2) {
            throw new Exception(ay.c(e2.getMessage()));
        }
    }

    private static void l(byte b, int i, String str, Object[] objArr) throws Throwable {
        char[] charArray;
        int i2;
        long j;
        if (str != null) {
            charArray = str.toCharArray();
            $10 = ($11 + 23) % 128;
        } else {
            charArray = str;
        }
        char[] cArr = charArray;
        hr hrVar = new hr();
        char[] cArr2 = a;
        int i3 = -1887519861;
        if (cArr2 != null) {
            $11 = ($10 + 109) % 128;
            int length = cArr2.length;
            char[] cArr3 = new char[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr2[i4])};
                    Object objD = al.d(i3);
                    if (objD == null) {
                        byte b2 = (byte) 0;
                        objD = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 1858 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 32 - TextUtils.getTrimmedLength(""), 680640883, false, $$f(b2, b2, b2), new Class[]{Integer.TYPE});
                    }
                    cArr3[i4] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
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
            cArr2 = cArr3;
        }
        Object[] objArr3 = {Integer.valueOf(e)};
        Object objD2 = al.d(-1887519861);
        long j2 = 0;
        char c2 = 6;
        if (objD2 == null) {
            byte b3 = (byte) 0;
            objD2 = al.c((char) ExpandableListView.getPackedPositionGroup(0L), ((Process.getThreadPriority(0) + 20) >> 6) + 1858, 32 - View.resolveSizeAndState(0, 0, 0), 680640883, false, $$f(b3, b3, b3), new Class[]{Integer.TYPE});
        }
        char cCharValue = ((Character) ((Method) objD2).invoke(null, objArr3)).charValue();
        char[] cArr4 = new char[i];
        if (i % 2 != 0) {
            i2 = i - 1;
            cArr4[i2] = (char) (cArr[i2] - b);
        } else {
            i2 = i;
        }
        if (i2 > 1) {
            char c3 = 11;
            $10 = ($11 + 11) % 128;
            hrVar.c = 0;
            while (hrVar.c < i2) {
                $11 = ($10 + 85) % 128;
                hrVar.a = cArr[hrVar.c];
                hrVar.d = cArr[hrVar.c + 1];
                if (hrVar.a == hrVar.d) {
                    cArr4[hrVar.c] = (char) (hrVar.a - b);
                    cArr4[hrVar.c + 1] = (char) (hrVar.d - b);
                    j = j2;
                } else {
                    Object[] objArr4 = new Object[13];
                    objArr4[12] = hrVar;
                    objArr4[c3] = Integer.valueOf(cCharValue);
                    objArr4[10] = hrVar;
                    objArr4[9] = hrVar;
                    objArr4[8] = Integer.valueOf(cCharValue);
                    objArr4[7] = hrVar;
                    objArr4[c2] = hrVar;
                    objArr4[5] = Integer.valueOf(cCharValue);
                    objArr4[4] = hrVar;
                    objArr4[3] = hrVar;
                    objArr4[2] = Integer.valueOf(cCharValue);
                    objArr4[1] = hrVar;
                    objArr4[0] = hrVar;
                    Object objD3 = al.d(1053249030);
                    if (objD3 == null) {
                        char cGreen = (char) Color.green(0);
                        int keyRepeatTimeout = ViewConfiguration.getKeyRepeatTimeout();
                        int capsMode = TextUtils.getCapsMode("", 0, 0);
                        Class[] clsArr = new Class[13];
                        clsArr[0] = Object.class;
                        clsArr[1] = Object.class;
                        clsArr[2] = Integer.TYPE;
                        clsArr[3] = Object.class;
                        clsArr[4] = Object.class;
                        clsArr[5] = Integer.TYPE;
                        clsArr[c2] = Object.class;
                        clsArr[7] = Object.class;
                        clsArr[8] = Integer.TYPE;
                        clsArr[9] = Object.class;
                        clsArr[10] = Object.class;
                        clsArr[11] = Integer.TYPE;
                        clsArr[12] = Object.class;
                        objD3 = al.c(cGreen, 234 - (keyRepeatTimeout >> 16), capsMode + 24, -1725418242, false, "u", clsArr);
                    }
                    if (((Integer) ((Method) objD3).invoke(null, objArr4)).intValue() == hrVar.i) {
                        Object[] objArr5 = new Object[11];
                        objArr5[10] = hrVar;
                        objArr5[9] = Integer.valueOf(cCharValue);
                        objArr5[8] = hrVar;
                        objArr5[7] = Integer.valueOf(cCharValue);
                        objArr5[c2] = Integer.valueOf(cCharValue);
                        objArr5[5] = hrVar;
                        objArr5[4] = hrVar;
                        objArr5[3] = Integer.valueOf(cCharValue);
                        objArr5[2] = Integer.valueOf(cCharValue);
                        objArr5[1] = hrVar;
                        objArr5[0] = hrVar;
                        Object objD4 = al.d(764455884);
                        if (objD4 == null) {
                            char windowTouchSlop = (char) (ViewConfiguration.getWindowTouchSlop() >> 8);
                            int maxKeyCode = KeyEvent.getMaxKeyCode();
                            long jUptimeMillis = SystemClock.uptimeMillis();
                            c3 = 11;
                            Class[] clsArr2 = new Class[11];
                            clsArr2[0] = Object.class;
                            clsArr2[1] = Object.class;
                            clsArr2[2] = Integer.TYPE;
                            clsArr2[3] = Integer.TYPE;
                            clsArr2[4] = Object.class;
                            clsArr2[5] = Object.class;
                            clsArr2[c2] = Integer.TYPE;
                            clsArr2[7] = Integer.TYPE;
                            clsArr2[8] = Object.class;
                            clsArr2[9] = Integer.TYPE;
                            clsArr2[10] = Object.class;
                            j = 0;
                            objD4 = al.c(windowTouchSlop, (maxKeyCode >> 16) + 141, (jUptimeMillis > 0L ? 1 : (jUptimeMillis == 0L ? 0 : -1)) + 23, -1971334860, false, CoreConstants.Wrapper.Type.CORDOVA, clsArr2);
                        } else {
                            c3 = 11;
                            j = 0;
                        }
                        int iIntValue = ((Integer) ((Method) objD4).invoke(null, objArr5)).intValue();
                        int i5 = hrVar.e;
                        int i6 = hrVar.i;
                        cArr4[hrVar.c] = cArr2[iIntValue];
                        cArr4[hrVar.c + 1] = cArr2[(i5 * cCharValue) + i6];
                    } else {
                        c3 = 11;
                        j = 0;
                        if (hrVar.b == hrVar.e) {
                            $11 = ($10 + 17) % 128;
                            hrVar.j = ((hrVar.j + cCharValue) - 1) % cCharValue;
                            hrVar.i = ((hrVar.i + cCharValue) - 1) % cCharValue;
                            int i7 = hrVar.b;
                            int i8 = hrVar.j;
                            int i9 = hrVar.e;
                            int i10 = hrVar.i;
                            cArr4[hrVar.c] = cArr2[(i7 * cCharValue) + i8];
                            cArr4[hrVar.c + 1] = cArr2[(i9 * cCharValue) + i10];
                        } else {
                            int i11 = hrVar.b;
                            int i12 = hrVar.i;
                            int i13 = hrVar.e;
                            int i14 = hrVar.j;
                            cArr4[hrVar.c] = cArr2[(i11 * cCharValue) + i12];
                            cArr4[hrVar.c + 1] = cArr2[(i13 * cCharValue) + i14];
                            $10 = ($11 + 125) % 128;
                        }
                    }
                }
                hrVar.c += 2;
                j2 = j;
                c2 = 6;
            }
        }
        int i15 = 0;
        while (i15 < i) {
            cArr4[i15] = (char) (cArr4[i15] ^ 13722);
            i15++;
            $10 = ($11 + 17) % 128;
        }
        objArr[0] = new String(cArr4);
    }
}
