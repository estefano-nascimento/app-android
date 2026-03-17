package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import java.lang.reflect.Method;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
final class qb extends pq {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static long h;
    private static char[] j;
    private transient byte[][] d;
    private transient int[] e;

    /* JADX WARN: Removed duplicated region for block: B:20:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0025  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:22:0x0025 -> B:23:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$f(short r6, short r7, int r8) {
        /*
            int r7 = r7 + 4
            int r8 = r8 + 102
            byte[] r0 = com.facetec.sdk.qb.$$d
            int r6 = r6 * 4
            int r1 = 1 - r6
            byte[] r1 = new byte[r1]
            r2 = 0
            int r6 = 0 - r6
            if (r0 != 0) goto L15
            r3 = r6
            r8 = r7
            r4 = r2
            goto L2b
        L15:
            r3 = r2
        L16:
            int r7 = r7 + 1
            byte r4 = (byte) r8
            r1[r3] = r4
            int r4 = r3 + 1
            if (r3 != r6) goto L25
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L25:
            r3 = r0[r7]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r5
        L2b:
            int r7 = r7 + r3
            r3 = r4
            r5 = r8
            r8 = r7
            r7 = r5
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qb.$$f(short, short, int):java.lang.String");
    }

    static {
        init$0();
        j = new char[]{64357, 5006, 10937, 16846, 22689, 30467, 36398, 42305, 48232, 54465, 58268, 64214, 4604, 10267, 18218, 24130, 20259, 42960, 40688, 62851, 60603, 49985, 14957, 4370, 2107};
        h = -1419279281276156678L;
    }

    static void init$0() {
        $$d = new byte[]{116, -106, 85, 96};
        $$e = 23;
    }

    qb(pk pkVar, int i) {
        super(null);
        qd.b(pkVar.b, 0L, i);
        qc qcVar = pkVar.c;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            if (qcVar.a == qcVar.e) {
                throw new AssertionError("s.limit == s.pos");
            }
            i3 += qcVar.a - qcVar.e;
            i4++;
            qcVar = qcVar.j;
        }
        this.d = new byte[i4][];
        this.e = new int[i4 << 1];
        qc qcVar2 = pkVar.c;
        int i5 = 0;
        while (i2 < i) {
            this.d[i5] = qcVar2.d;
            i2 += qcVar2.a - qcVar2.e;
            if (i2 > i) {
                i2 = i;
            }
            int[] iArr = this.e;
            iArr[i5] = i2;
            iArr[this.d.length + i5] = qcVar2.e;
            qcVar2.c = true;
            i5++;
            qcVar2 = qcVar2.j;
        }
    }

    private static void l(char c, int i, int i2, Object[] objArr) throws Throwable {
        hh hhVar = new hh();
        long[] jArr = new long[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            int i3 = hhVar.e;
            try {
                Object[] objArr2 = {Integer.valueOf(j[i + i3])};
                Object objD = al.d(-719238807);
                if (objD == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    objD = al.c((char) (Color.red(0) + 45150), AndroidCharacter.getMirror('0') + 2102, (ViewConfiguration.getDoubleTapTimeout() >> 16) + 24, 1926116241, false, $$f(b, b2, (byte) (b2 + 4)), new Class[]{Integer.TYPE});
                }
                Object[] objArr3 = {Long.valueOf(((Long) ((Method) objD).invoke(null, objArr2)).longValue()), Long.valueOf(i3), Long.valueOf(h), Integer.valueOf(c)};
                Object objD2 = al.d(671690243);
                if (objD2 == null) {
                    byte b3 = (byte) 0;
                    objD2 = al.c((char) View.MeasureSpec.getSize(0), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 1834, (ViewConfiguration.getScrollDefaultDelay() >> 16) + 24, -1880730373, false, $$f(b3, (byte) (b3 - 1), (byte) $$d.length), new Class[]{Long.TYPE, Long.TYPE, Long.TYPE, Integer.TYPE});
                }
                jArr[i3] = ((Long) ((Method) objD2).invoke(null, objArr3)).longValue();
                Object[] objArr4 = {hhVar, hhVar};
                Object objD3 = al.d(898558648);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objD3 = al.c((char) View.MeasureSpec.getMode(0), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 2342, (ViewConfiguration.getTouchSlop() >> 8) + 24, -1839099840, false, $$f(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
        char[] cArr = new char[i2];
        hhVar.e = 0;
        while (hhVar.e < i2) {
            cArr[hhVar.e] = (char) jArr[hhVar.e];
            Object[] objArr5 = {hhVar, hhVar};
            Object objD4 = al.d(898558648);
            if (objD4 == null) {
                byte b6 = (byte) 0;
                byte b7 = (byte) (b6 - 1);
                objD4 = al.c((char) (MotionEvent.axisFromString("") + 1), 2341 - ExpandableListView.getPackedPositionGroup(0L), (PointF.length(0.0f, 0.0f) > 0.0f ? 1 : (PointF.length(0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, -1839099840, false, $$f(b6, b7, (byte) (b7 + 1)), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr);
    }

    @Override // com.facetec.sdk.pq
    public final String e() {
        return g().e();
    }

    @Override // com.facetec.sdk.pq
    public final String d() {
        return g().d();
    }

    @Override // com.facetec.sdk.pq
    public final String a() {
        return g().a();
    }

    @Override // com.facetec.sdk.pq
    public final pq h() {
        return g().h();
    }

    @Override // com.facetec.sdk.pq
    public final pq c() {
        return g().c();
    }

    @Override // com.facetec.sdk.pq
    public final pq b() {
        return g().b();
    }

    @Override // com.facetec.sdk.pq
    public final pq a(int i, int i2) {
        return g().a(i, i2);
    }

    @Override // com.facetec.sdk.pq
    public final byte c(int i) {
        qd.b(this.e[this.d.length - 1], i, 1L);
        int iA = a(i);
        int i2 = iA == 0 ? 0 : this.e[iA - 1];
        int[] iArr = this.e;
        byte[][] bArr = this.d;
        return bArr[iA][(i - i2) + iArr[bArr.length + iA]];
    }

    private int a(int i) {
        int iBinarySearch = Arrays.binarySearch(this.e, 0, this.d.length, i + 1);
        return iBinarySearch >= 0 ? iBinarySearch : ~iBinarySearch;
    }

    @Override // com.facetec.sdk.pq
    public final int j() {
        return this.e[this.d.length - 1];
    }

    @Override // com.facetec.sdk.pq
    public final byte[] i() throws Throwable {
        int[] iArr = this.e;
        byte[][] bArr = this.d;
        byte[] bArr2 = new byte[iArr[bArr.length - 1]];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr2 = this.e;
            int i3 = iArr2[length + i];
            int i4 = iArr2[i];
            try {
                Object[] objArr = {this.d[i], Integer.valueOf(i3), bArr2, Integer.valueOf(i2), Integer.valueOf(i4 - i2)};
                Object[] objArr2 = new Object[1];
                l((char) ((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 38677), (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), 16 - (ViewConfiguration.getKeyRepeatTimeout() >> 16), objArr2);
                Class<?> cls = Class.forName((String) objArr2[0]);
                Object[] objArr3 = new Object[1];
                l((char) (9048 - (ViewConfiguration.getScrollBarSize() >> 8)), TextUtils.indexOf((CharSequence) "", '0', 0, 0) + 17, TextUtils.indexOf((CharSequence) "", '0', 0) + 10, objArr3);
                cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
                i++;
                i2 = i4;
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause != null) {
                    throw cause;
                }
                throw th;
            }
        }
        return bArr2;
    }

    @Override // com.facetec.sdk.pq
    final void b(pk pkVar) {
        int length = this.d.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int[] iArr = this.e;
            int i3 = iArr[length + i];
            int i4 = iArr[i];
            qc qcVar = new qc(this.d[i], i3, (i3 + i4) - i2);
            if (pkVar.c == null) {
                qcVar.i = qcVar;
                qcVar.j = qcVar;
                pkVar.c = qcVar;
            } else {
                pkVar.c.i.b(qcVar);
            }
            i++;
            i2 = i4;
        }
        pkVar.b += (long) i2;
    }

    @Override // com.facetec.sdk.pq
    public final boolean a(int i, pq pqVar, int i2, int i3) {
        if (j() - i3 < 0) {
            return false;
        }
        int iA = a(0);
        while (i3 > 0) {
            int i4 = iA == 0 ? 0 : this.e[iA - 1];
            int iMin = Math.min(i3, ((this.e[iA] - i4) + i4) - i);
            int[] iArr = this.e;
            byte[][] bArr = this.d;
            if (!pqVar.b(i2, bArr[iA], (i - i4) + iArr[bArr.length + iA], iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iA++;
        }
        return true;
    }

    @Override // com.facetec.sdk.pq
    public final boolean b(int i, byte[] bArr, int i2, int i3) {
        if (i < 0 || i > j() - i3 || i2 < 0 || i2 > bArr.length - i3) {
            return false;
        }
        int iA = a(i);
        while (i3 > 0) {
            int i4 = iA == 0 ? 0 : this.e[iA - 1];
            int iMin = Math.min(i3, ((this.e[iA] - i4) + i4) - i);
            int[] iArr = this.e;
            byte[][] bArr2 = this.d;
            if (!qd.b(bArr2[iA], (i - i4) + iArr[bArr2.length + iA], bArr, i2, iMin)) {
                return false;
            }
            i += iMin;
            i2 += iMin;
            i3 -= iMin;
            iA++;
        }
        return true;
    }

    private pq g() {
        return new pq(i());
    }

    @Override // com.facetec.sdk.pq
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pq) {
            pq pqVar = (pq) obj;
            if (pqVar.j() == j() && a(0, pqVar, 0, j())) {
                return true;
            }
        }
        return false;
    }

    @Override // com.facetec.sdk.pq
    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int length = this.d.length;
        int i2 = 0;
        int i3 = 1;
        int i4 = 0;
        while (i2 < length) {
            byte[] bArr = this.d[i2];
            int[] iArr = this.e;
            int i5 = iArr[length + i2];
            int i6 = iArr[i2];
            for (int i7 = i5; i7 < (i6 - i4) + i5; i7++) {
                i3 = (i3 * 31) + bArr[i7];
            }
            i2++;
            i4 = i6;
        }
        this.c = i3;
        return i3;
    }

    @Override // com.facetec.sdk.pq
    public final String toString() {
        return g().toString();
    }

    private Object writeReplace() {
        return g();
    }
}
