package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.PointF;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import java.lang.reflect.Method;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
final class qc {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    private static int f;
    private static int g;
    private static int h;
    private static byte[] l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static short[] f213o;
    int a;
    boolean b;
    boolean c;
    final byte[] d;
    int e;
    qc i;
    qc j;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0027). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(byte r5, byte r6, byte r7) {
        /*
            int r5 = r5 * 3
            int r5 = 71 - r5
            byte[] r0 = com.facetec.sdk.qc.$$a
            int r7 = r7 * 2
            int r6 = r6 * 2
            int r6 = r6 + 4
            int r1 = r7 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L17
            r4 = r6
            r5 = r7
            r3 = r2
            goto L27
        L17:
            r3 = r2
        L18:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r7) goto L23
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L23:
            r4 = r0[r6]
            int r3 = r3 + 1
        L27:
            int r6 = r6 + 1
            int r5 = r5 + r4
            goto L18
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qc.$$c(byte, byte, byte):java.lang.String");
    }

    static {
        init$0();
        h = -414752117;
        g = -1358030248;
        f = -1351302353;
        l = new byte[]{-76, 102, -97, 111, -108, 72, 75, -87, -105, 99, -101, 80, -93, -123, 123, -103, -67, 103, 111, 98, -124, 118, -127, 110, 127};
    }

    static void init$0() {
        $$a = new byte[]{Ascii.NAK, -86, -34, -94};
        $$b = 106;
    }

    qc() {
        this.d = new byte[8192];
        this.b = true;
        this.c = false;
    }

    qc(byte[] bArr, int i, int i2) {
        this.d = bArr;
        this.e = i;
        this.a = i2;
        this.c = true;
        this.b = false;
    }

    final qc b() {
        this.c = true;
        return new qc(this.d, this.e, this.a);
    }

    @Nullable
    public final qc e() {
        qc qcVar = this.j;
        qc qcVar2 = qcVar != this ? qcVar : null;
        qc qcVar3 = this.i;
        qcVar3.j = qcVar;
        this.j.i = qcVar3;
        this.j = null;
        this.i = null;
        return qcVar2;
    }

    public final qc b(qc qcVar) {
        qcVar.i = this;
        qcVar.j = this.j;
        this.j.i = qcVar;
        this.j = qcVar;
        return qcVar;
    }

    public final void d(qc qcVar, int i) {
        if (!qcVar.b) {
            throw new IllegalArgumentException();
        }
        int i2 = qcVar.a;
        int i3 = i2 + i;
        if (i3 > 8192) {
            if (qcVar.c) {
                throw new IllegalArgumentException();
            }
            int i4 = qcVar.e;
            if (i3 - i4 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = qcVar.d;
            try {
                Object[] objArr = {bArr, Integer.valueOf(i4), bArr, 0, Integer.valueOf(i2 - i4)};
                Object[] objArr2 = new Object[1];
                k((AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) - 8050903, (short) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), (-1212774629) - (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) - 54, (byte) (1 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1))), objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                k((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) - 8050913, (short) KeyEvent.normalizeMetaState(0), (-1212774612) - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (-55) - ExpandableListView.getPackedPositionGroup(0L), (byte) (ViewConfiguration.getEdgeSlop() >> 16), objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                qcVar.a -= qcVar.e;
                qcVar.e = 0;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        Object[] objArr4 = {this.d, Integer.valueOf(this.e), qcVar.d, Integer.valueOf(qcVar.a), Integer.valueOf(i)};
        Object[] objArr5 = new Object[1];
        k((-8050903) - Color.argb(0, 0, 0, 0), (short) (TextUtils.lastIndexOf("", '0') + 1), Color.green(0) - 1212774629, Drawable.resolveOpacity(0, 0) - 55, (byte) TextUtils.indexOf("", ""), objArr5);
        Class<?> cls2 = Class.forName((String) objArr5[0]);
        Object[] objArr6 = new Object[1];
        k((-8050912) - (ViewConfiguration.getKeyRepeatDelay() >> 16), (short) ((-1) - TextUtils.indexOf((CharSequence) "", '0', 0)), TextUtils.getOffsetAfter("", 0) - 1212774613, TextUtils.getCapsMode("", 0, 0) - 55, (byte) (ViewConfiguration.getMaximumFlingVelocity() >> 16), objArr6);
        cls2.getMethod((String) objArr6[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr4);
        qcVar.a += i;
        this.e += i;
    }

    private static void k(int i, short s, int i2, int i3, byte b, Object[] objArr) throws Throwable {
        long j;
        hm hmVar = new hm();
        StringBuilder sb = new StringBuilder();
        try {
            Object[] objArr2 = {Integer.valueOf(i3), Integer.valueOf(g)};
            Object objD = al.d(-852176267);
            if (objD == null) {
                byte b2 = (byte) 1;
                byte b3 = (byte) (b2 - 1);
                objD = al.c((char) ((-1) - ImageFormat.getBitsPerPixel(0)), Gravity.getAbsoluteGravity(0, 0) + 2222, 24 - KeyEvent.keyCodeFromString(""), 1792780429, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE, Integer.TYPE});
            }
            int iIntValue = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
            int i4 = iIntValue == -1 ? 1 : 0;
            if (i4 == 0) {
                j = 1009991189275744878L;
            } else {
                byte[] bArr = l;
                if (bArr != null) {
                    int length = bArr.length;
                    byte[] bArr2 = new byte[length];
                    for (int i5 = 0; i5 < length; i5++) {
                        Object[] objArr3 = {Integer.valueOf(bArr[i5])};
                        Object objD2 = al.d(-1856077218);
                        if (objD2 == null) {
                            objD2 = al.c((char) (Process.myTid() >> 22), TextUtils.getOffsetBefore("", 0) + 94, (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)) + 23, 917633190, false, "E", new Class[]{Integer.TYPE});
                        }
                        bArr2[i5] = ((Byte) ((Method) objD2).invoke(null, objArr3)).byteValue();
                    }
                    bArr = bArr2;
                }
                if (bArr != null) {
                    byte[] bArr3 = l;
                    Object[] objArr4 = {Integer.valueOf(i2), Integer.valueOf(h)};
                    Object objD3 = al.d(-852176267);
                    if (objD3 == null) {
                        byte b4 = (byte) 1;
                        byte b5 = (byte) (b4 - 1);
                        objD3 = al.c((char) (ViewConfiguration.getFadingEdgeLength() >> 16), 2221 - TextUtils.lastIndexOf("", '0', 0, 0), TextUtils.indexOf("", "", 0, 0) + 24, 1792780429, false, $$c(b4, b5, b5), new Class[]{Integer.TYPE, Integer.TYPE});
                    }
                    iIntValue = (byte) (((byte) (((long) bArr3[((Integer) ((Method) objD3).invoke(null, objArr4)).intValue()]) ^ 1009991189275744878L)) + ((int) (((long) g) ^ 1009991189275744878L)));
                    j = 1009991189275744878L;
                } else {
                    j = 1009991189275744878L;
                    iIntValue = (short) (((short) (((long) f213o[i2 + ((int) (((long) h) ^ 1009991189275744878L))]) ^ 1009991189275744878L)) + ((int) (((long) g) ^ 1009991189275744878L)));
                }
            }
            if (iIntValue > 0) {
                hmVar.b = ((i2 + iIntValue) - 2) + ((int) (((long) h) ^ j)) + i4;
                Object[] objArr5 = {hmVar, Integer.valueOf(i), Integer.valueOf(f), sb};
                Object objD4 = al.d(-1371371196);
                if (objD4 == null) {
                    byte b6 = (byte) 0;
                    objD4 = al.c((char) (1 - (SystemClock.elapsedRealtimeNanos() > 0L ? 1 : (SystemClock.elapsedRealtimeNanos() == 0L ? 0 : -1))), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 886, 31 - TextUtils.indexOf((CharSequence) "", '0', 0, 0), 162395068, false, $$c(b6, b6, b6), new Class[]{Object.class, Integer.TYPE, Integer.TYPE, Object.class});
                }
                ((StringBuilder) ((Method) objD4).invoke(null, objArr5)).append(hmVar.c);
                hmVar.d = hmVar.c;
                byte[] bArr4 = l;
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
                        byte[] bArr6 = l;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((byte) (((byte) (((long) bArr6[r7]) ^ 1009991189275744878L)) + s)) ^ b));
                    } else {
                        short[] sArr = f213o;
                        hmVar.b = hmVar.b - 1;
                        hmVar.c = (char) (hmVar.d + (((short) (((short) (((long) sArr[r7]) ^ 1009991189275744878L)) + s)) ^ b));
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
}
