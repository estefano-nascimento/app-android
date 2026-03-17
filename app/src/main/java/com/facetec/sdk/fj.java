package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;

/* JADX INFO: loaded from: classes4.dex */
public final class fj {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int a;
    private static int b;
    private static byte[] c;
    private static final int d;
    private static int e;
    private static short[] f;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001f  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0025 -> B:11:0x002c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r6, int r7, byte r8) {
        /*
            int r8 = r8 * 3
            int r8 = 71 - r8
            byte[] r0 = com.facetec.sdk.fj.$$a
            int r7 = r7 * 3
            int r7 = 3 - r7
            int r6 = r6 * 3
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r8 = r7
            r3 = r2
            goto L2c
        L17:
            r3 = r2
        L18:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r4 = r0[r7]
            int r3 = r3 + 1
            r5 = r8
            r8 = r7
            r7 = r5
        L2c:
            int r4 = -r4
            int r7 = r7 + r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.fj.$$c(int, int, byte):java.lang.String");
    }

    static void a() {
        e = -554775552;
        a = -1358030226;
        b = 2044688482;
        c = new byte[]{126, -33, -12, -60, -51, -95, -96, Ascii.RS, -52, -40, -16, -119, Ascii.CAN, -6, -48, -50, 101, 120, 125, 112, 104, 124, 96, 93, -125, 78, 97};
    }

    public static boolean c() {
        return d >= 9;
    }

    static void init$0() {
        $$a = new byte[]{94, -24, 53, 108};
        $$b = 59;
    }

    private static int a(String str) {
        try {
            String[] strArrSplit = str.split("[._]");
            int i = Integer.parseInt(strArrSplit[0]);
            return (i != 1 || strArrSplit.length <= 1) ? i : Integer.parseInt(strArrSplit[1]);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private static int c(String str) {
        try {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < str.length(); i++) {
                char cCharAt = str.charAt(i);
                if (!Character.isDigit(cCharAt)) {
                    break;
                }
                sb.append(cCharAt);
            }
            return Integer.parseInt(sb.toString());
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    private static void g(int i, short s, int i2, int i3, byte b2, Object[] objArr) throws Throwable {
        long j;
        hm hmVar = new hm();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(a)};
            Object objD = al.d(-852176267);
            if (objD == null) {
                byte b3 = (byte) 0;
                byte b4 = b3;
                objD = al.c((char) (Process.myPid() >> 22), KeyEvent.normalizeMetaState(0) + 2222, (ViewConfiguration.getTouchSlop() >> 8) + 24, 1792780429, false, $$c(b3, b4, (byte) (b4 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
            int i4 = iIntValue == -1 ? 1 : 0;
            if (i4 == 0) {
                j = 1009991189275744878L;
            } else {
                byte[] bArr = c;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i5])};
                        Object objD2 = al.d(-1856077218);
                        if (objD2 == null) {
                            objD2 = al.c((char) ((-1) - ExpandableListView.getPackedPositionChild(0L)), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 93, 23 - (ViewConfiguration.getEdgeSlop() >> 16), 917633190, false, "E", new Class[]{Integer.TYPE});
                        }
                        bArr2[i5] = ((Byte) ((Method) objD2).invoke(null, objArr3)).byteValue();
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = c;
                    Object[] objArr4 = {Integer.valueOf(i2), Integer.valueOf(e)};
                    Object objD3 = al.d(-852176267);
                    if (objD3 == null) {
                        byte b5 = (byte) 0;
                        byte b6 = b5;
                        objD3 = al.c((char) (ViewConfiguration.getEdgeSlop() >> 16), 2222 - TextUtils.indexOf("", "", 0), 24 - View.MeasureSpec.makeMeasureSpec(0, 0), 1792780429, false, $$c(b5, b6, (byte) (b6 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objD3).invoke(null, objArr4)).intValue()]) ^ 1009991189275744878L)) + ((int) (((long) a) ^ 1009991189275744878L)));
                    j = 1009991189275744878L;
                } else {
                    j = 1009991189275744878L;
                    iIntValue = (short) (((short) (((long) f[i2 + ((int) (((long) e) ^ 1009991189275744878L))]) ^ 1009991189275744878L)) + ((int) (((long) a) ^ 1009991189275744878L)));
                }
            }
            if (iIntValue > 0) {
                hmVar.b = ((i2 + iIntValue) - 2) + ((int) (((long) e) ^ j)) + i4;
                Object[] objArr5 = {hmVar, Integer.valueOf(i), Integer.valueOf(b), sb};
                Object objD4 = al.d(-1371371196);
                if (objD4 == null) {
                    byte b7 = (byte) 0;
                    byte b8 = b7;
                    objD4 = al.c((char) View.MeasureSpec.getMode(0), 886 - (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)), TextUtils.indexOf("", "", 0, 0) + 32, 162395068, false, $$c(b7, b8, b8), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objD4).invoke(null, objArr5)).append(hmVar.c);
                hmVar.d = hmVar.c;
                byte[] bArr4 = c;
                if (bArr4 != null) {
                    int length2 = bArr4.length;
                    byte[] bArr5 = new byte[length2];
                    for (int i6 = 0; i6 < length2; i6++) {
                        bArr5[i6] = (byte) (((long) bArr4[i6]) ^ 1009991189275744878L);
                    }
                    bArr4 = bArr5;
                }
                boolean z = bArr4 != null;
                hmVar.e = 1;
                while (hmVar.e < iIntValue) {
                    if (z) {
                        byte[] bArr6 = c;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((byte) (((byte) (((long) bArr6[r7]) ^ 1009991189275744878L)) + s)) ^ b2));
                    } else {
                        short[] sArr = f;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((short) (((short) (((long) sArr[r7]) ^ 1009991189275744878L)) + s)) ^ b2));
                    }
                    sb.append(hmVar.c);
                    hmVar.d = hmVar.c;
                    hmVar.e++;
                }
            }
            objArr[0] = sb.toString();
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }

    static {
        init$0();
        a();
        try {
            int iIndexOf = TextUtils.indexOf((CharSequence) "", '0', 0);
            Object[] objArr = new Object[1];
            g(iIndexOf + 690921055, (short) (TextUtils.indexOf("", "", 0) + 87), TextUtils.lastIndexOf("", '0', 0) - 1910560365, (-1) - (ViewConfiguration.getKeyRepeatTimeout() >> 16), (byte) ExpandableListView.getPackedPositionType(0L), objArr);
            Class<?> cls = Class.forName((String) objArr[0]);
            int iLastIndexOf = TextUtils.lastIndexOf("", '0', 0);
            Object[] objArr2 = new Object[1];
            g(690921050 - iLastIndexOf, (short) ((-17) - TextUtils.getTrimmedLength("")), (-1910560350) - (ViewConfiguration.getScrollBarFadeDuration() >> 16), -(ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (byte) (ViewConfiguration.getPressedStateDuration() >> 16), objArr2);
            String str = (String) cls.getMethod((String) objArr2[0], String.class).invoke(null, "java.version");
            int iA = a(str);
            if (iA == -1) {
                iA = c(str);
            }
            if (iA == -1) {
                iA = 6;
            }
            d = iA;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause == null) {
                throw th;
            }
            throw cause;
        }
    }
}
