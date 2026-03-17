package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.telephony.cdma.CdmaCellLocation;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public final class hb implements gz {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static final Map<String, Integer> a;
    private static char[] c;
    private static int[] e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0021 -> B:11:0x0025). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, byte r6, short r7) {
        /*
            byte[] r0 = com.facetec.sdk.hb.$$a
            int r6 = 104 - r6
            int r5 = r5 * 4
            int r5 = r5 + 4
            int r7 = r7 * 2
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L15
            r6 = r5
            r4 = r7
            r3 = r2
            goto L25
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r1[r3] = r4
            if (r3 != r7) goto L21
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L21:
            r4 = r0[r5]
            int r3 = r3 + 1
        L25:
            int r5 = r5 + 1
            int r6 = r6 + r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.hb.$$c(int, byte, short):java.lang.String");
    }

    static void d() {
        e = new int[]{1853609702, -1933796408, 1480838015, 159519949, 1717973247, -463263211, -517647372, -1455815844, -712912892, 1842459660, -494282997, 672466178, -1714094743, 2076469976, -2033593734, 1177669374, -426881059, 116323107};
        c = new char[]{47356, 47220, 47213, 47207, 47200, 47206, 47212, 47221, 47214, 47187, 47193, 47210, 47287, 47337, 47351, 47342, 47333, 47168, 47175, 47174, 47180, 47176, 47179, 47189, 47176, 47168, 47165, 47168, 47190, 47180, 47290, 47338, 47338, 47354, 47106, 47119, 47117, 47106, 47110, 47352, 47353, 47338, 47349, 47355, 47358, 47351, 47351, 47354, 47286, 47330, 47329, 47328, 47342, 47338, 47349, 47351, 47338, 47330, 47327, 47320, 47336, 47351, 47338, 47336, 47338, 47327, 47314, 47264, 47314, 47328, 47330, 47329, 47328, 47342, 47338, 47349, 47351, 47338, 47330, 47283, 47338, 47349, 47338};
    }

    static void init$0() {
        $$a = new byte[]{67, 86, -53, 114};
        $$b = 50;
    }

    @Override // com.facetec.sdk.gz
    public final int c(gt gtVar) throws Throwable {
        Integer num = a.get(gtVar.i());
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    @Override // com.facetec.sdk.gz
    public final int d(gt gtVar) throws Throwable {
        Integer num = a.get(gtVar.g());
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    private static void b(int[] iArr, int i, Object[] objArr) throws Throwable {
        int i2;
        hl hlVar = new hl();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = e;
        int i3 = -915298838;
        int i4 = 0;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i5])};
                    Object objD = al.d(i3);
                    if (objD == null) {
                        objD = al.c((char) (View.resolveSizeAndState(0, 0, 0) + 28976), 1693 - (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)), 24 - (ViewConfiguration.getTapTimeout() >> 16), 1855905554, false, "H", new Class[]{Integer.TYPE});
                    }
                    iArr3[i5] = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                    i5++;
                    i3 = -915298838;
                } catch (Throwable th) {
                    Throwable cause = th.getCause();
                    if (cause == null) {
                        throw th;
                    }
                    throw cause;
                }
            }
            iArr2 = iArr3;
        }
        int length2 = iArr2.length;
        int[] iArr4 = new int[length2];
        int[] iArr5 = e;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i6 = 0;
            while (i6 < length3) {
                Object[] objArr3 = new Object[1];
                objArr3[i4] = Integer.valueOf(iArr5[i6]);
                Object objD2 = al.d(-915298838);
                if (objD2 == null) {
                    objD2 = al.c((char) (TextUtils.lastIndexOf("", '0', i4) + 28977), Drawable.resolveOpacity(i4, i4) + 1693, (Process.myTid() >> 22) + 24, 1855905554, false, "H", new Class[]{Integer.TYPE});
                }
                iArr6[i6] = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                i6++;
                i4 = 0;
            }
            i2 = i4;
            iArr5 = iArr6;
        } else {
            i2 = 0;
        }
        System.arraycopy(iArr5, i2, iArr4, i2, length2);
        hlVar.d = i2;
        while (hlVar.d < iArr.length) {
            int i7 = 16;
            cArr[i2] = (char) (iArr[hlVar.d] >> 16);
            cArr[1] = (char) iArr[hlVar.d];
            cArr[2] = (char) (iArr[hlVar.d + 1] >> 16);
            char c2 = 3;
            cArr[3] = (char) iArr[hlVar.d + 1];
            hlVar.c = (cArr[0] << 16) + cArr[1];
            hlVar.e = (cArr[2] << 16) + cArr[3];
            hl.d(iArr4);
            int i8 = 0;
            while (i8 < i7) {
                hlVar.c ^= iArr4[i8];
                int iC = hl.c(hlVar.c);
                Object[] objArr4 = new Object[4];
                objArr4[c2] = hlVar;
                objArr4[2] = hlVar;
                objArr4[1] = Integer.valueOf(iC);
                objArr4[0] = hlVar;
                Object objD3 = al.d(-1807501612);
                if (objD3 == null) {
                    byte b = (byte) 0;
                    objD3 = al.c((char) (MotionEvent.axisFromString("") + 1), ExpandableListView.getPackedPositionGroup(0L) + 407, (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1)) + 24, 866962476, false, $$c(b, (byte) (b | 34), b), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
                hlVar.c = hlVar.e;
                hlVar.e = iIntValue;
                i8++;
                i7 = 16;
                c2 = 3;
            }
            int i9 = hlVar.c;
            hlVar.c = hlVar.e;
            hlVar.e = i9;
            hlVar.e ^= iArr4[16];
            hlVar.c ^= iArr4[17];
            int i10 = hlVar.c;
            int i11 = hlVar.e;
            cArr[0] = (char) (hlVar.c >>> 16);
            cArr[1] = (char) hlVar.c;
            cArr[2] = (char) (hlVar.e >>> 16);
            cArr[3] = (char) hlVar.e;
            hl.d(iArr4);
            cArr2[hlVar.d * 2] = cArr[0];
            cArr2[(hlVar.d * 2) + 1] = cArr[1];
            cArr2[(hlVar.d * 2) + 2] = cArr[2];
            cArr2[(hlVar.d * 2) + 3] = cArr[3];
            Object[] objArr5 = {hlVar, hlVar};
            Object objD4 = al.d(-260749244);
            if (objD4 == null) {
                byte b2 = (byte) 0;
                objD4 = al.c((char) (18697 - ExpandableListView.getPackedPositionType(0L)), View.MeasureSpec.makeMeasureSpec(0, 0) + 1787, Color.argb(0, 0, 0, 0) + 24, 1469723324, false, $$c(b2, (byte) (b2 | Ascii.US), b2), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
            i2 = 0;
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    private static void f(int[] iArr, boolean z, String str, Object[] objArr) throws Throwable {
        String str2 = str;
        Object bytes = str2;
        if (str2 != null) {
            bytes = str2.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        hj hjVar = new hj();
        int i = iArr[0];
        int i2 = 1;
        int i3 = iArr[1];
        int i4 = iArr[2];
        int i5 = iArr[3];
        char[] cArr = c;
        Object obj = null;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i6 = 0;
            while (i6 < length) {
                try {
                    Object[] objArr2 = new Object[i2];
                    objArr2[0] = Integer.valueOf(cArr[i6]);
                    Object objD = al.d(-1287922392);
                    if (objD == null) {
                        char c2 = (char) (CdmaCellLocation.convertQuartSecToDecDegrees(0) > FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 1 : (CdmaCellLocation.convertQuartSecToDecDegrees(0) == FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE ? 0 : -1));
                        float minVolume = AudioTrack.getMinVolume();
                        int scrollBarFadeDuration = ViewConfiguration.getScrollBarFadeDuration();
                        Class[] clsArr = new Class[i2];
                        clsArr[0] = Integer.TYPE;
                        objD = al.c(c2, 2460 - (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)), 24 - (scrollBarFadeDuration >> 16), 349480912, false, com.appsamurai.storyly.util.ui.blur.c.c, clsArr);
                    }
                    cArr2[i6] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i6++;
                    i2 = 1;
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
        char[] cArr3 = new char[i3];
        System.arraycopy(cArr, i, cArr3, 0, i3);
        if (bArr != null) {
            char[] cArr4 = new char[i3];
            hjVar.c = 0;
            char c3 = 0;
            while (hjVar.c < i3) {
                if (bArr[hjVar.c] == 1) {
                    int i7 = hjVar.c;
                    Object[] objArr3 = {Integer.valueOf(cArr3[hjVar.c]), Integer.valueOf(c3)};
                    Object objD2 = al.d(966199657);
                    if (objD2 == null) {
                        byte b = (byte) 0;
                        objD2 = al.c((char) View.MeasureSpec.getSize(0), View.MeasureSpec.getSize(0) + 2054, 24 - KeyEvent.normalizeMetaState(0), -1636273263, false, $$c(b, (byte) (b | 6), b), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i7] = ((Character) ((Method) objD2).invoke(obj, objArr3)).charValue();
                } else {
                    int i8 = hjVar.c;
                    Object[] objArr4 = {Integer.valueOf(cArr3[hjVar.c]), Integer.valueOf(c3)};
                    Object objD3 = al.d(-1755423365);
                    if (objD3 == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objD3 = al.c((char) (KeyEvent.getMaxKeyCode() >> 16), 964 - (KeyEvent.getMaxKeyCode() >> 16), Color.alpha(0) + 24, 816916355, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    cArr4[i8] = ((Character) ((Method) objD3).invoke(obj, objArr4)).charValue();
                }
                c3 = cArr4[hjVar.c];
                Object[] objArr5 = {hjVar, hjVar};
                Object objD4 = al.d(-1890346561);
                if (objD4 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 + 1);
                    objD4 = al.c((char) (58394 - (ViewConfiguration.getMaximumDrawingCacheSize() >> 24)), 1763 - Color.blue(0), (ViewConfiguration.getLongPressTimeout() >> 16) + 24, 683467591, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
                }
                obj = null;
                ((Method) objD4).invoke(null, objArr5);
            }
            cArr3 = cArr4;
        }
        if (i5 > 0) {
            char[] cArr5 = new char[i3];
            System.arraycopy(cArr3, 0, cArr5, 0, i3);
            int i9 = i3 - i5;
            System.arraycopy(cArr5, 0, cArr3, i9, i5);
            System.arraycopy(cArr5, i5, cArr3, 0, i9);
        }
        if (z) {
            char[] cArr6 = new char[i3];
            hjVar.c = 0;
            while (hjVar.c < i3) {
                cArr6[hjVar.c] = cArr3[(i3 - hjVar.c) - 1];
                hjVar.c++;
            }
            cArr3 = cArr6;
        }
        if (i4 > 0) {
            hjVar.c = 0;
            while (hjVar.c < i3) {
                cArr3[hjVar.c] = (char) (cArr3[hjVar.c] - iArr[2]);
                hjVar.c++;
            }
        }
        objArr[0] = new String(cArr3);
    }

    static {
        init$0();
        d();
        HashMap map = new HashMap();
        Object[] objArr = new Object[1];
        b(new int[]{1875034808, 66251022}, 3 - Color.blue(0), objArr);
        map.put((String) objArr[0], 0);
        Object[] objArr2 = new Object[1];
        b(new int[]{-729135854, 2134358330}, (SystemClock.uptimeMillis() > 0L ? 1 : (SystemClock.uptimeMillis() == 0L ? 0 : -1)) + 2, objArr2);
        map.put((String) objArr2[0], 10);
        Object[] objArr3 = new Object[1];
        f(new int[]{0, 12, 126, 3}, true, "\u0000\u0000\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001", objArr3);
        map.put((String) objArr3[0], 4);
        Object[] objArr4 = new Object[1];
        b(new int[]{556448423, -1305371158, 1800630587, 1364077924, -309321168, -1304365274, 1459704979, 150750393, 852011241, -844130751}, 19 - TextUtils.getOffsetAfter("", 0), objArr4);
        map.put((String) objArr4[0], 11);
        Object[] objArr5 = new Object[1];
        b(new int[]{-541845421, 848688880, -2098321462, -489404282, -936210405, -971558294, -1343568663, -1044540780, -1239883987, -556292349, 906174014, -1559764329}, (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 20, objArr5);
        map.put((String) objArr5[0], 12);
        Object[] objArr6 = new Object[1];
        b(new int[]{-960384069, 1674626017}, 2 - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), objArr6);
        map.put((String) objArr6[0], 2);
        Object[] objArr7 = new Object[1];
        f(new int[]{12, 4, 0, 2}, false, "\u0001\u0000\u0001\u0001", objArr7);
        map.put((String) objArr7[0], 9);
        Object[] objArr8 = new Object[1];
        f(new int[]{16, 14, 94, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0001\u0001\u0001\u0001", objArr8);
        map.put((String) objArr8[0], 6);
        Object[] objArr9 = new Object[1];
        f(new int[]{30, 18, 24, 0}, true, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0001\u0000\u0001\u0000\u0000\u0001\u0001", objArr9);
        map.put((String) objArr9[0], 8);
        Object[] objArr10 = new Object[1];
        b(new int[]{-1339478542, 32494343, 1708466858, -1114579701, -1428707809, -591873244, 546248459, -1716628380, 46713530, 1577856557, -822294914, 591722207, 1807137959, 1511419423}, KeyEvent.keyCodeFromString("") + 26, objArr10);
        map.put((String) objArr10[0], 3);
        Object[] objArr11 = new Object[1];
        f(new int[]{48, 19, 0, 0}, false, "\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000\u0000\u0000\u0000\u0000\u0000\u0000\u0001\u0001\u0001", objArr11);
        map.put((String) objArr11[0], 7);
        Object[] objArr12 = new Object[1];
        f(new int[]{67, 12, 0, 2}, false, "\u0001\u0001\u0000\u0001\u0000\u0000\u0001\u0001\u0000\u0001\u0001\u0000", objArr12);
        map.put((String) objArr12[0], 5);
        Object[] objArr13 = new Object[1];
        f(new int[]{79, 4, 0, 0}, true, "\u0000\u0001\u0000\u0001", objArr13);
        map.put((String) objArr13[0], 1);
        a = map;
    }
}
