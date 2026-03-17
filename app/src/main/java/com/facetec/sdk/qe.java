package com.facetec.sdk;

import android.graphics.Color;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class qe {
    private static final byte[] $$g = null;
    private static final int $$h = 0;
    public static final qe c;
    private static int d;
    private long a;
    private long b;
    private boolean e;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0026). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$i(byte r6, int r7, byte r8) {
        /*
            byte[] r0 = com.facetec.sdk.qe.$$g
            int r6 = r6 * 3
            int r6 = r6 + 113
            int r7 = r7 + 4
            int r8 = r8 * 3
            int r8 = r8 + 1
            byte[] r1 = new byte[r8]
            r2 = 0
            if (r0 != 0) goto L14
            r3 = r8
            r4 = r2
            goto L26
        L14:
            r3 = r2
        L15:
            int r4 = r3 + 1
            byte r5 = (byte) r6
            r1[r3] = r5
            if (r4 != r8) goto L22
            java.lang.String r6 = new java.lang.String
            r6.<init>(r1, r2)
            return r6
        L22:
            int r7 = r7 + 1
            r3 = r0[r7]
        L26:
            int r3 = -r3
            int r6 = r6 + r3
            r3 = r4
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.qe.$$i(byte, int, byte):java.lang.String");
    }

    static void g() {
        d = 780577492;
    }

    static void init$0() {
        $$g = new byte[]{94, -24, 53, 108};
        $$h = 204;
    }

    public boolean a_() {
        return this.e;
    }

    public qe c(long j) {
        this.e = true;
        this.a = j;
        return this;
    }

    public qe c_() {
        this.b = 0L;
        return this;
    }

    public qe d_() {
        this.e = false;
        return this;
    }

    public long e_() {
        return this.b;
    }

    static {
        init$0();
        g();
        c = new qe() { // from class: com.facetec.sdk.qe.2
            @Override // com.facetec.sdk.qe
            public final qe a(long j, TimeUnit timeUnit) {
                return this;
            }

            @Override // com.facetec.sdk.qe
            public final qe c(long j) {
                return this;
            }

            @Override // com.facetec.sdk.qe
            public final void j() throws IOException {
            }
        };
    }

    public qe a(long j, TimeUnit timeUnit) {
        if (j < 0) {
            throw new IllegalArgumentException("timeout < 0: ".concat(String.valueOf(j)));
        }
        if (timeUnit == null) {
            throw new IllegalArgumentException("unit == null");
        }
        this.b = timeUnit.toNanos(j);
        return this;
    }

    private static void n(boolean z, int i, String str, int i2, int i3, Object[] objArr) throws Throwable {
        char[] charArray = str != null ? str.toCharArray() : str;
        hp hpVar = new hp();
        char[] cArr = new char[i];
        hpVar.d = 0;
        while (hpVar.d < i) {
            hpVar.b = charArray[hpVar.d];
            cArr[hpVar.d] = (char) (i2 + hpVar.b);
            int i4 = hpVar.d;
            try {
                Object[] objArr2 = {Integer.valueOf(cArr[i4]), Integer.valueOf(d)};
                Object objD = al.d(-1738479149);
                if (objD == null) {
                    byte b = (byte) 0;
                    byte b2 = (byte) (b - 1);
                    objD = al.c((char) (Color.rgb(0, 0, 0) + 16796701), 730 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 24 - View.MeasureSpec.makeMeasureSpec(0, 0), 1066373931, false, $$i(b, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE, Integer.TYPE});
                }
                cArr[i4] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                Object[] objArr3 = {hpVar, hpVar};
                Object objD2 = al.d(1965925374);
                if (objD2 == null) {
                    objD2 = al.c((char) (((Process.getThreadPriority(0) + 20) >> 6) + 24338), TextUtils.indexOf((CharSequence) "", '0') + 1622, 24 - (ViewConfiguration.getTouchSlop() >> 8), -758982394, false, "v", new Class[]{Object.class, Object.class});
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
        if (i3 > 0) {
            hpVar.a = i3;
            char[] cArr2 = new char[i];
            System.arraycopy(cArr, 0, cArr2, 0, i);
            System.arraycopy(cArr2, 0, cArr, i - hpVar.a, hpVar.a);
            System.arraycopy(cArr2, hpVar.a, cArr, 0, i - hpVar.a);
        }
        if (z) {
            char[] cArr3 = new char[i];
            hpVar.d = 0;
            while (hpVar.d < i) {
                cArr3[hpVar.d] = cArr[(i - hpVar.d) - 1];
                Object[] objArr4 = {hpVar, hpVar};
                Object objD3 = al.d(1965925374);
                if (objD3 == null) {
                    objD3 = al.c((char) ((ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 24338), View.resolveSize(0, 0) + 1621, (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 23, -758982394, false, "v", new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            cArr = cArr3;
        }
        objArr[0] = new String(cArr);
    }

    public long b_() {
        if (this.e) {
            return this.a;
        }
        throw new IllegalStateException("No deadline");
    }

    public void j() throws Throwable {
        if (Thread.interrupted()) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException("interrupted");
        }
        if (this.e) {
            long j = this.a;
            try {
                Object[] objArr = new Object[1];
                n(true, 16 - (ViewConfiguration.getScrollBarSize() >> 8), "\f\uffff\nￌ\uffff\u0014\uffff\b\u000b\u0003\u0012\u0011\u0017\ufff1ￌ\u0005", 143 - ((Process.getThreadPriority(0) + 20) >> 6), TextUtils.getTrimmedLength("") + 8, objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                n(true, 16777224 + Color.rgb(0, 0, 0), "\u0006\u0002￭\b\u0007\ufffa\u0007\ufffe", 148 - (ViewConfiguration.getKeyRepeatDelay() >> 16), 8 - (SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), objArr2);
                if (j - ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() <= 0) {
                    throw new InterruptedIOException("deadline reached");
                }
            } catch (Throwable th) {
                Throwable cause = th.getCause();
                if (cause == null) {
                    throw th;
                }
                throw cause;
            }
        }
    }
}
