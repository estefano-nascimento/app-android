package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.graphics.drawable.Drawable;
import android.media.AudioTrack;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.view.ViewConfiguration;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.util.concurrent.TimeUnit;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public class pn extends qe {
    private static final byte[] $$d = null;
    private static final int $$e = 0;
    private static final long a;
    private static final long b;

    @Nullable
    static pn d;
    private static boolean h;
    private static char[] i;
    private static int j;
    private static boolean m;
    private boolean e;

    @Nullable
    private pn f;
    private long g;

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:11:0x0028). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String $$f(int r7, short r8, short r9) {
        /*
            int r9 = r9 * 4
            int r9 = 1 - r9
            byte[] r0 = com.facetec.sdk.pn.$$d
            int r8 = r8 + 4
            byte[] r1 = new byte[r9]
            r2 = 0
            if (r0 != 0) goto L11
            r7 = r8
            r3 = r9
            r4 = r2
            goto L28
        L11:
            int r7 = 122 - r7
            r3 = r2
        L14:
            int r8 = r8 + 1
            int r4 = r3 + 1
            byte r5 = (byte) r7
            r1[r3] = r5
            if (r4 != r9) goto L23
            java.lang.String r7 = new java.lang.String
            r7.<init>(r1, r2)
            return r7
        L23:
            r3 = r0[r8]
            r6 = r8
            r8 = r7
            r7 = r6
        L28:
            int r8 = r8 + r3
            r3 = r4
            r6 = r8
            r8 = r7
            r7 = r6
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pn.$$f(int, short, short):java.lang.String");
    }

    private long a(long j2) {
        return this.g - j2;
    }

    static void f() {
        i = new char[]{5809, 5816, 5765, 5837, 5775, 5773, 5810, 5798, 5760, 5766, 5767, 5812, 5772, 5770, 5799, 5808};
        j = -1919674597;
        h = true;
        m = true;
    }

    static void init$0() {
        $$d = new byte[]{36, Ascii.CR, -41, 72};
        $$e = 116;
    }

    protected void a() {
    }

    static {
        init$0();
        f();
        long millis = TimeUnit.SECONDS.toMillis(60L);
        a = millis;
        b = TimeUnit.MILLISECONDS.toNanos(millis);
    }

    public final void b() {
        if (this.e) {
            throw new IllegalStateException("Unbalanced enter/exit");
        }
        long jE_ = e_();
        boolean zA_ = a_();
        if (jE_ != 0 || zA_) {
            this.e = true;
            a(this, jE_, zA_);
        }
    }

    private static void a(pn pnVar, long j2, boolean z) {
        synchronized (pn.class) {
            if (d == null) {
                d = new pn();
                new d().start();
            }
            try {
                Object[] objArr = new Object[1];
                l(null, null, 127 - (ViewConfiguration.getMaximumFlingVelocity() >> 16), "\u008d\u008c\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0081", objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                l(null, null, 127 - (ViewConfiguration.getLongPressTimeout() >> 16), "\u008c\u008d\u0090\u008f\u008e\u0086\u0082\u0086", objArr2);
                long jLongValue = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue();
                if (j2 != 0 && z) {
                    pnVar.g = Math.min(j2, pnVar.b_() - jLongValue) + jLongValue;
                } else if (j2 != 0) {
                    pnVar.g = j2 + jLongValue;
                } else if (z) {
                    pnVar.g = pnVar.b_();
                } else {
                    throw new AssertionError();
                }
                long jA = pnVar.a(jLongValue);
                pn pnVar2 = d;
                while (true) {
                    pn pnVar3 = pnVar2.f;
                    if (pnVar3 == null || jA < pnVar3.a(jLongValue)) {
                        break;
                    } else {
                        pnVar2 = pnVar2.f;
                    }
                }
                pnVar.f = pnVar2.f;
                pnVar2.f = pnVar;
                if (pnVar2 == d) {
                    pn.class.notify();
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

    public final boolean e() {
        if (!this.e) {
            return false;
        }
        this.e = false;
        return d(this);
    }

    private static boolean d(pn pnVar) {
        synchronized (pn.class) {
            pn pnVar2 = d;
            while (pnVar2 != null) {
                pn pnVar3 = pnVar2.f;
                if (pnVar3 == pnVar) {
                    pnVar2.f = pnVar.f;
                    pnVar.f = null;
                    return false;
                }
                pnVar2 = pnVar3;
            }
            return true;
        }
    }

    private static void l(int[] iArr, String str, int i2, String str2, Object[] objArr) throws Throwable {
        String str3 = str2;
        Object bytes = str3;
        if (str3 != null) {
            bytes = str3.getBytes("ISO-8859-1");
        }
        byte[] bArr = (byte[]) bytes;
        char[] charArray = str != null ? str.toCharArray() : str;
        hn hnVar = new hn();
        char[] cArr = i;
        int i3 = -1;
        char c = '0';
        int i4 = 1;
        if (cArr != null) {
            int length = cArr.length;
            char[] cArr2 = new char[length];
            int i5 = 0;
            while (i5 < length) {
                try {
                    Object[] objArr2 = {Integer.valueOf(cArr[i5])};
                    Object objD = al.d(484843984);
                    if (objD == null) {
                        byte b2 = (byte) i3;
                        objD = al.c((char) (ViewConfiguration.getTouchSlop() >> 8), (AudioTrack.getMaxVolume() > 0.0f ? 1 : (AudioTrack.getMaxVolume() == 0.0f ? 0 : -1)) + 1810, 22 - TextUtils.indexOf("", c, 0, 0), -1157014744, false, $$f((byte) 57, b2, (byte) (b2 + 1)), new Class[]{Integer.TYPE});
                    }
                    cArr2[i5] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                    i5++;
                    i3 = -1;
                    c = '0';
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
        Object[] objArr3 = {Integer.valueOf(j)};
        Object objD2 = al.d(-1796435875);
        if (objD2 == null) {
            byte b3 = (byte) (-1);
            objD2 = al.c((char) (ImageFormat.getBitsPerPixel(0) + 1), Drawable.resolveOpacity(0, 0) + 662, 24 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)), 855894693, false, $$f((byte) 56, b3, (byte) (b3 + 1)), new Class[]{Integer.TYPE});
        }
        int iIntValue = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
        int i6 = 870267758;
        if (m) {
            hnVar.c = bArr.length;
            char[] cArr3 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                cArr3[hnVar.a] = (char) (cArr[bArr[(hnVar.c - 1) - hnVar.a] + i2] - iIntValue);
                Object[] objArr4 = {hnVar, hnVar};
                Object objD3 = al.d(i6);
                if (objD3 == null) {
                    byte b4 = (byte) 0;
                    byte b5 = (byte) (b4 - 1);
                    objD3 = al.c((char) Gravity.getAbsoluteGravity(0, 0), 1235 - ImageFormat.getBitsPerPixel(0), TextUtils.indexOf((CharSequence) "", '0') + 25, -1808776810, false, $$f(b4, b5, (byte) (b5 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
                i6 = 870267758;
            }
            objArr[0] = new String(cArr3);
            return;
        }
        if (h) {
            hnVar.c = charArray.length;
            char[] cArr4 = new char[hnVar.c];
            hnVar.a = 0;
            while (hnVar.a < hnVar.c) {
                cArr4[hnVar.a] = (char) (cArr[charArray[(hnVar.c - i4) - hnVar.a] - i2] - iIntValue);
                Object[] objArr5 = new Object[2];
                objArr5[0] = hnVar;
                objArr5[i4] = hnVar;
                Object objD4 = al.d(870267758);
                if (objD4 == null) {
                    byte b6 = (byte) 0;
                    byte b7 = (byte) (b6 - 1);
                    objD4 = al.c((char) (TextUtils.lastIndexOf("", '0', 0, 0) + i4), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 1235, 25 - (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)), -1808776810, false, $$f(b6, b7, (byte) (b7 + 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD4).invoke(null, objArr5);
                i4 = 1;
            }
            objArr[0] = new String(cArr4);
            return;
        }
        hnVar.c = iArr.length;
        char[] cArr5 = new char[hnVar.c];
        hnVar.a = 0;
        while (hnVar.a < hnVar.c) {
            cArr5[hnVar.a] = (char) (cArr[iArr[(hnVar.c - 1) - hnVar.a] - i2] - iIntValue);
            hnVar.a++;
        }
        objArr[0] = new String(cArr5);
    }

    final void e(boolean z) throws IOException {
        if (e() && z) {
            throw b(null);
        }
    }

    final IOException d(IOException iOException) throws IOException {
        return !e() ? iOException : b(iOException);
    }

    protected IOException b(@Nullable IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    static final class d extends Thread {
        d() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0015, code lost:
        
            r1.a();
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void run() {
            /*
                r3 = this;
            L0:
                java.lang.Class<com.facetec.sdk.pn> r0 = com.facetec.sdk.pn.class
                monitor-enter(r0)     // Catch: java.lang.InterruptedException -> L0
                com.facetec.sdk.pn r1 = com.facetec.sdk.pn.c()     // Catch: java.lang.Throwable -> L19
                if (r1 != 0) goto Lb
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                goto L0
            Lb:
                com.facetec.sdk.pn r2 = com.facetec.sdk.pn.d     // Catch: java.lang.Throwable -> L19
                if (r1 != r2) goto L14
                r1 = 0
                com.facetec.sdk.pn.d = r1     // Catch: java.lang.Throwable -> L19
                monitor-exit(r0)     // Catch: java.lang.Throwable -> L19
                return
            L14:
                monitor-exit(r0)     // Catch: java.lang.InterruptedException -> L0
                r1.a()     // Catch: java.lang.InterruptedException -> L0
                goto L0
            L19:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.InterruptedException -> L0
                throw r1     // Catch: java.lang.InterruptedException -> L0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.pn.d.run():void");
        }
    }

    @Nullable
    static pn c() throws Throwable {
        pn pnVar = d.f;
        try {
            if (pnVar == null) {
                Object[] objArr = new Object[1];
                l(null, null, (AudioTrack.getMinVolume() > 0.0f ? 1 : (AudioTrack.getMinVolume() == 0.0f ? 0 : -1)) + 127, "\u008d\u008c\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0081", objArr);
                Class<?> cls = Class.forName((String) objArr[0]);
                Object[] objArr2 = new Object[1];
                l(null, null, 127 - TextUtils.getCapsMode("", 0, 0), "\u008c\u008d\u0090\u008f\u008e\u0086\u0082\u0086", objArr2);
                long jLongValue = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue();
                pn.class.wait(a);
                if (d.f == null) {
                    Object[] objArr3 = new Object[1];
                    l(null, null, Color.alpha(0) + 127, "\u008d\u008c\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0081", objArr3);
                    Class<?> cls2 = Class.forName((String) objArr3[0]);
                    Object[] objArr4 = new Object[1];
                    l(null, null, 127 - TextUtils.getTrimmedLength(""), "\u008c\u008d\u0090\u008f\u008e\u0086\u0082\u0086", objArr4);
                    if (((Long) cls2.getMethod((String) objArr4[0], null).invoke(null, null)).longValue() - jLongValue >= b) {
                        return d;
                    }
                }
                return null;
            }
            Object[] objArr5 = new Object[1];
            l(null, null, Drawable.resolveOpacity(0, 0) + 127, "\u008d\u008c\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0081", objArr5);
            Class<?> cls3 = Class.forName((String) objArr5[0]);
            Object[] objArr6 = new Object[1];
            l(null, null, View.resolveSizeAndState(0, 0, 0) + 127, "\u008c\u008d\u0090\u008f\u008e\u0086\u0082\u0086", objArr6);
            long jA = pnVar.a(((Long) cls3.getMethod((String) objArr6[0], null).invoke(null, null)).longValue());
            if (jA > 0) {
                long j2 = jA / 1000000;
                pn.class.wait(j2, (int) (jA - (1000000 * j2)));
                return null;
            }
            d.f = pnVar.f;
            pnVar.f = null;
            return pnVar;
        } catch (Throwable th) {
            Throwable cause = th.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th;
        }
    }
}
