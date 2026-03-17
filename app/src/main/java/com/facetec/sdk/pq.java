package com.facetec.sdk;

import android.os.Process;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.google.common.base.Ascii;
import io.ktor.util.date.GMTDateParser;
import java.io.EOFException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import javax.annotation.Nullable;
import org.bouncycastle.pqc.jcajce.spec.McElieceCCA2KeyGenParameterSpec;

/* JADX INFO: loaded from: classes4.dex */
public class pq implements Serializable, Comparable<pq> {
    private static final byte[] $$a = null;
    private static final int $$b = 0;
    public static final pq b;
    private static char[] d;
    private static int[] f;
    final byte[] a;
    transient int c;
    private transient String e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$c(int r5, int r6, int r7) {
        /*
            int r6 = r6 * 4
            int r5 = r5 * 3
            int r5 = 73 - r5
            int r7 = r7 * 2
            int r7 = 4 - r7
            byte[] r0 = com.facetec.sdk.pq.$$a
            int r1 = r6 + 1
            byte[] r1 = new byte[r1]
            r2 = 0
            if (r0 != 0) goto L16
            r4 = r6
            r3 = r2
            goto L26
        L16:
            r3 = r2
        L17:
            byte r4 = (byte) r5
            r1[r3] = r4
            if (r3 != r6) goto L22
            java.lang.String r5 = new java.lang.String
            r5.<init>(r1, r2)
            return r5
        L22:
            r4 = r0[r7]
            int r3 = r3 + 1
        L26:
            int r5 = r5 + r4
            int r7 = r7 + 1
            goto L17
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pq.$$c(int, int, int):java.lang.String");
    }

    static void f() {
        f = new int[]{-1561034042, -1074719583, -356907353, 1323302432, -417228760, 714309887, -1057771815, -99671634, -557536591, 2116243434, 324769606, 1843870975, 1773264121, 550591371, -1938024724, -1969035102, 338737829, 2093897126};
    }

    static void init$0() {
        $$a = new byte[]{45, -27, 52, 19};
        $$b = 67;
    }

    @Override // java.lang.Comparable
    public /* synthetic */ int compareTo(pq pqVar) {
        pq pqVar2 = pqVar;
        int iJ = j();
        int iJ2 = pqVar2.j();
        int iMin = Math.min(iJ, iJ2);
        for (int i = 0; i < iMin; i++) {
            int iC = c(i) & 255;
            int iC2 = pqVar2.c(i) & 255;
            if (iC != iC2) {
                return iC < iC2 ? -1 : 1;
            }
        }
        if (iJ == iJ2) {
            return 0;
        }
        return iJ < iJ2 ? -1 : 1;
    }

    static {
        init$0();
        f();
        d = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
        b = d(new byte[0]);
    }

    pq(byte[] bArr) {
        this.a = bArr;
    }

    public static pq d(byte... bArr) {
        if (bArr == null) {
            throw new IllegalArgumentException("data == null");
        }
        return new pq((byte[]) bArr.clone());
    }

    private static void k(int[] iArr, int i, Object[] objArr) throws Throwable {
        hl hlVar = new hl();
        char[] cArr = new char[4];
        char[] cArr2 = new char[iArr.length * 2];
        int[] iArr2 = f;
        int i2 = -915298838;
        long j = 0;
        int i3 = 1;
        if (iArr2 != null) {
            int length = iArr2.length;
            int[] iArr3 = new int[length];
            int i4 = 0;
            while (i4 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(iArr2[i4])};
                    Object objD = al.d(i2);
                    if (objD == null) {
                        objD = al.c((char) (MotionEvent.axisFromString("") + 28977), ExpandableListView.getPackedPositionChild(j) + 1694, 24 - (ViewConfiguration.getPressedStateDuration() >> 16), 1855905554, false, "H", new Class[]{Integer.TYPE});
                    }
                    iArr3[i4] = ((Integer) ((Method) objD).invoke(null, objArr2)).intValue();
                    i4++;
                    i2 = -915298838;
                    j = 0;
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
        int[] iArr5 = f;
        if (iArr5 != null) {
            int length3 = iArr5.length;
            int[] iArr6 = new int[length3];
            int i5 = 0;
            while (i5 < length3) {
                Object[] objArr3 = new Object[i3];
                objArr3[0] = Integer.valueOf(iArr5[i5]);
                Object objD2 = al.d(-915298838);
                if (objD2 == null) {
                    char packedPositionGroup = (char) (28976 - ExpandableListView.getPackedPositionGroup(0L));
                    long elapsedCpuTime = Process.getElapsedCpuTime();
                    float fComplexToFloat = TypedValue.complexToFloat(0);
                    Class[] clsArr = new Class[i3];
                    clsArr[0] = Integer.TYPE;
                    objD2 = al.c(packedPositionGroup, 1694 - (elapsedCpuTime > 0L ? 1 : (elapsedCpuTime == 0L ? 0 : -1)), 24 - (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)), 1855905554, false, "H", clsArr);
                }
                iArr6[i5] = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                i5++;
                i3 = 1;
            }
            iArr5 = iArr6;
        }
        System.arraycopy(iArr5, 0, iArr4, 0, length2);
        hlVar.d = 0;
        while (hlVar.d < iArr.length) {
            cArr[0] = (char) (iArr[hlVar.d] >> 16);
            cArr[1] = (char) iArr[hlVar.d];
            cArr[2] = (char) (iArr[hlVar.d + 1] >> 16);
            cArr[3] = (char) iArr[hlVar.d + 1];
            hlVar.c = (cArr[0] << 16) + cArr[1];
            hlVar.e = (cArr[2] << 16) + cArr[3];
            hl.d(iArr4);
            int i6 = 0;
            for (int i7 = 16; i6 < i7; i7 = 16) {
                hlVar.c ^= iArr4[i6];
                Object[] objArr4 = {hlVar, Integer.valueOf(hl.c(hlVar.c)), hlVar, hlVar};
                Object objD3 = al.d(-1807501612);
                if (objD3 == null) {
                    char scrollBarSize = (char) (ViewConfiguration.getScrollBarSize() >> 8);
                    int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                    int gidForName = Process.getGidForName("");
                    byte b2 = (byte) ($$b & 5);
                    byte b3 = (byte) (b2 - 1);
                    objD3 = al.c(scrollBarSize, 407 - (doubleTapTimeout >> 16), 23 - gidForName, 866962476, false, $$c(b2, b3, b3), new Class[]{Object.class, Integer.TYPE, Object.class, Object.class});
                }
                int iIntValue = ((Integer) ((Method) objD3).invoke(null, objArr4)).intValue();
                hlVar.c = hlVar.e;
                hlVar.e = iIntValue;
                i6++;
            }
            int i8 = hlVar.c;
            hlVar.c = hlVar.e;
            hlVar.e = i8;
            hlVar.e ^= iArr4[16];
            hlVar.c ^= iArr4[17];
            int i9 = hlVar.c;
            int i10 = hlVar.e;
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
                byte b4 = (byte) 0;
                byte b5 = b4;
                objD4 = al.c((char) (18696 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1))), 1788 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), (ViewConfiguration.getKeyRepeatDelay() >> 16) + 24, 1469723324, false, $$c(b4, b5, b5), new Class[]{Object.class, Object.class});
            }
            ((Method) objD4).invoke(null, objArr5);
        }
        objArr[0] = new String(cArr2, 0, i);
    }

    public static pq d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("s == null");
        }
        pq pqVar = new pq(str.getBytes(qd.e));
        pqVar.e = str;
        return pqVar;
    }

    public String e() {
        String str = this.e;
        if (str != null) {
            return str;
        }
        String str2 = new String(this.a, qd.e);
        this.e = str2;
        return str2;
    }

    public String d() {
        return pl.c(this.a);
    }

    public pq c() {
        return a(McElieceCCA2KeyGenParameterSpec.SHA1);
    }

    public pq b() {
        return a("SHA-256");
    }

    private pq a(String str) {
        try {
            return d(MessageDigest.getInstance(str).digest(this.a));
        } catch (NoSuchAlgorithmException e) {
            throw new AssertionError(e);
        }
    }

    @Nullable
    public static pq e(String str) throws Throwable {
        if (str == null) {
            throw new IllegalArgumentException("base64 == null");
        }
        byte[] bArrC = pl.c(str);
        if (bArrC != null) {
            return new pq(bArrC);
        }
        return null;
    }

    public String a() {
        byte[] bArr = this.a;
        char[] cArr = new char[bArr.length << 1];
        int length = bArr.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            byte b2 = bArr[i2];
            char[] cArr2 = d;
            cArr[i] = cArr2[(b2 >> 4) & 15];
            cArr[i + 1] = cArr2[b2 & Ascii.SI];
            i2++;
            i += 2;
        }
        return new String(cArr);
    }

    public static pq c(String str) {
        if (str.length() % 2 != 0) {
            throw new IllegalArgumentException("Unexpected hex string: ".concat(String.valueOf(str)));
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i << 1;
            bArr[i] = (byte) ((c(str.charAt(i2)) << 4) + c(str.charAt(i2 + 1)));
        }
        return d(bArr);
    }

    private static int c(char c) {
        if (c >= '0' && c <= '9') {
            return c - '0';
        }
        if (c >= 'a' && c <= 'f') {
            return c - 'W';
        }
        if (c < 'A' || c > 'F') {
            throw new IllegalArgumentException("Unexpected hex digit: ".concat(String.valueOf(c)));
        }
        return c - '7';
    }

    public pq h() {
        int i = 0;
        while (true) {
            byte[] bArr = this.a;
            if (i >= bArr.length) {
                return this;
            }
            byte b2 = bArr[i];
            if (b2 >= 65 && b2 <= 90) {
                byte[] bArr2 = (byte[]) bArr.clone();
                bArr2[i] = (byte) (b2 + 32);
                for (int i2 = i + 1; i2 < bArr2.length; i2++) {
                    byte b3 = bArr2[i2];
                    if (b3 >= 65 && b3 <= 90) {
                        bArr2[i2] = (byte) (b3 + 32);
                    }
                }
                return new pq(bArr2);
            }
            i++;
        }
    }

    public pq a(int i, int i2) throws Throwable {
        if (i < 0) {
            throw new IllegalArgumentException("beginIndex < 0");
        }
        byte[] bArr = this.a;
        if (i2 > bArr.length) {
            StringBuilder sb = new StringBuilder("endIndex > length(");
            sb.append(this.a.length);
            sb.append(")");
            throw new IllegalArgumentException(sb.toString());
        }
        int i3 = i2 - i;
        if (i3 < 0) {
            throw new IllegalArgumentException("endIndex < beginIndex");
        }
        if (i == 0 && i2 == bArr.length) {
            return this;
        }
        byte[] bArr2 = new byte[i3];
        try {
            Object[] objArr = {bArr, Integer.valueOf(i), bArr2, 0, Integer.valueOf(i3)};
            Object[] objArr2 = new Object[1];
            k(new int[]{-19658290, 607735792, 226367612, -550316037, 1350200423, -2114285816, -1093579160, -1580471059}, 16 - TextUtils.indexOf("", "", 0), objArr2);
            Class<?> cls = Class.forName((String) objArr2[0]);
            Object[] objArr3 = new Object[1];
            k(new int[]{-2102205139, 1498796260, -766284188, 1254027773, 16922930, 586791462}, 9 - (Process.myPid() >> 22), objArr3);
            cls.getMethod((String) objArr3[0], Object.class, Integer.TYPE, Object.class, Integer.TYPE, Integer.TYPE).invoke(null, objArr);
            return new pq(bArr2);
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }

    public byte c(int i) {
        return this.a[i];
    }

    public int j() {
        return this.a.length;
    }

    public byte[] i() {
        return (byte[]) this.a.clone();
    }

    void b(pk pkVar) {
        byte[] bArr = this.a;
        pkVar.e(bArr, 0, bArr.length);
    }

    public boolean a(int i, pq pqVar, int i2, int i3) {
        return pqVar.b(0, this.a, 0, i3);
    }

    public boolean b(int i, byte[] bArr, int i2, int i3) {
        if (i < 0) {
            return false;
        }
        byte[] bArr2 = this.a;
        return i <= bArr2.length - i3 && i2 >= 0 && i2 <= bArr.length - i3 && qd.b(bArr2, i, bArr, i2, i3);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof pq) {
            pq pqVar = (pq) obj;
            int iJ = pqVar.j();
            byte[] bArr = this.a;
            if (iJ == bArr.length && pqVar.b(0, bArr, 0, bArr.length)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.a);
        this.c = iHashCode;
        return iHashCode;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0032, code lost:
    
        r3 = -1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instruction units count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pq.toString():java.lang.String");
    }

    private void readObject(ObjectInputStream objectInputStream) throws IOException {
        int i = objectInputStream.readInt();
        if (objectInputStream == null) {
            throw new IllegalArgumentException("in == null");
        }
        if (i < 0) {
            throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(i)));
        }
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int i3 = objectInputStream.read(bArr, i2, i - i2);
            if (i3 == -1) {
                throw new EOFException();
            }
            i2 += i3;
        }
        pq pqVar = new pq(bArr);
        try {
            Field declaredField = pq.class.getDeclaredField("a");
            declaredField.setAccessible(true);
            declaredField.set(this, pqVar.a);
        } catch (IllegalAccessException unused) {
            throw new AssertionError();
        } catch (NoSuchFieldException unused2) {
            throw new AssertionError();
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.writeInt(this.a.length);
        objectOutputStream.write(this.a);
    }
}
