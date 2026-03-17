package com.facetec.sdk;

import android.graphics.Color;
import android.graphics.ImageFormat;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.facetec.sdk.nu;
import java.lang.ref.Reference;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class mk {
    static final Executor e = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), nh.c("OkHttp ConnectionPool", true));
    static final /* synthetic */ boolean i = true;
    final Deque<nl> a;
    final Runnable b;
    final nr c;
    final int d;
    private final long f;
    boolean h;

    public mk() {
        this(TimeUnit.MINUTES);
    }

    private mk(TimeUnit timeUnit) {
        this.b = new Runnable() { // from class: com.facetec.sdk.mk.3
            private static final byte[] $$a = null;
            private static final int $$b = 0;
            private static char[] a;
            private static boolean c;
            private static boolean d;
            private static int e;

            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0027). Please report as a decompilation issue!!! */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            private static java.lang.String $$c(byte r7, byte r8, int r9) {
                /*
                    int r7 = r7 + 65
                    int r8 = r8 * 2
                    int r8 = 1 - r8
                    int r9 = r9 * 3
                    int r9 = r9 + 4
                    byte[] r0 = com.facetec.sdk.mk.AnonymousClass3.$$a
                    byte[] r1 = new byte[r8]
                    r2 = 0
                    if (r0 != 0) goto L14
                    r3 = r9
                    r4 = r2
                    goto L27
                L14:
                    r3 = r2
                L15:
                    int r4 = r3 + 1
                    byte r5 = (byte) r7
                    r1[r3] = r5
                    if (r4 != r8) goto L22
                    java.lang.String r7 = new java.lang.String
                    r7.<init>(r1, r2)
                    return r7
                L22:
                    r3 = r0[r9]
                    r6 = r3
                    r3 = r9
                    r9 = r6
                L27:
                    int r7 = r7 + r9
                    int r9 = r3 + 1
                    r3 = r4
                    goto L15
                */
                throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.mk.AnonymousClass3.$$c(byte, byte, int):java.lang.String");
            }

            static {
                init$0();
                a = new char[]{5849, 5824, 5805, 5909, 5847, 5845, 5850, 5838, 5800, 5806, 5807, 5852, 5844, 5842, 5839, 5848};
                e = -1919674589;
                d = true;
                c = true;
            }

            static void init$0() {
                $$a = new byte[]{120, -93, 60, 33};
                $$b = 59;
            }

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                while (true) {
                    mk mkVar = mk.this;
                    try {
                        Object[] objArr = new Object[1];
                        f(null, null, (SystemClock.elapsedRealtime() > 0L ? 1 : (SystemClock.elapsedRealtime() == 0L ? 0 : -1)) + 126, "\u008d\u008c\u008b\u008a\u0089\u0088\u0084\u0087\u0086\u0082\u0085\u0084\u0082\u0083\u0082\u0081", objArr);
                        Class<?> cls = Class.forName((String) objArr[0]);
                        Object[] objArr2 = new Object[1];
                        f(null, null, 127 - KeyEvent.keyCodeFromString(""), "\u008c\u008d\u0090\u008f\u008e\u0086\u0082\u0086", objArr2);
                        long jC = mkVar.c(((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue());
                        if (jC == -1) {
                            return;
                        }
                        if (jC > 0) {
                            long j = jC / 1000000;
                            synchronized (mk.this) {
                                try {
                                    mk mkVar2 = mk.this;
                                    Long.signum(j);
                                    mkVar2.wait(j, (int) (jC - (1000000 * j)));
                                } catch (InterruptedException unused) {
                                }
                            }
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

            private static void f(int[] iArr, String str, int i2, String str2, Object[] objArr) throws Throwable {
                String str3 = str2;
                Object bytes = str3;
                if (str3 != null) {
                    bytes = str3.getBytes("ISO-8859-1");
                }
                byte[] bArr = (byte[]) bytes;
                char[] charArray = str != null ? str.toCharArray() : str;
                hn hnVar = new hn();
                char[] cArr = a;
                long j = 0;
                if (cArr != null) {
                    int length = cArr.length;
                    char[] cArr2 = new char[length];
                    int i3 = 0;
                    while (i3 < length) {
                        try {
                            Object[] objArr2 = {Integer.valueOf(cArr[i3])};
                            Object objD = al.d(484843984);
                            if (objD == null) {
                                byte b = (byte) 0;
                                objD = al.c((char) ExpandableListView.getPackedPositionType(j), 1810 - MotionEvent.axisFromString(""), (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 22, -1157014744, false, $$c(b, b, b), new Class[]{Integer.TYPE});
                            }
                            cArr2[i3] = ((Character) ((Method) objD).invoke(null, objArr2)).charValue();
                            i3++;
                            j = 0;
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
                Object[] objArr3 = {Integer.valueOf(e)};
                Object objD2 = al.d(-1796435875);
                if (objD2 == null) {
                    char cLastIndexOf = (char) ((-1) - TextUtils.lastIndexOf("", '0'));
                    float fComplexToFloat = TypedValue.complexToFloat(0);
                    int offsetBefore = TextUtils.getOffsetBefore("", 0);
                    byte b2 = (byte) ($$b & 5);
                    byte b3 = (byte) (b2 - 1);
                    objD2 = al.c(cLastIndexOf, 662 - (fComplexToFloat > 0.0f ? 1 : (fComplexToFloat == 0.0f ? 0 : -1)), 23 - offsetBefore, 855894693, false, $$c(b2, b3, b3), new Class[]{Integer.TYPE});
                }
                int iIntValue = ((Integer) ((Method) objD2).invoke(null, objArr3)).intValue();
                if (c) {
                    hnVar.c = bArr.length;
                    char[] cArr3 = new char[hnVar.c];
                    hnVar.a = 0;
                    while (hnVar.a < hnVar.c) {
                        cArr3[hnVar.a] = (char) (cArr[bArr[(hnVar.c - 1) - hnVar.a] + i2] - iIntValue);
                        Object[] objArr4 = {hnVar, hnVar};
                        Object objD3 = al.d(870267758);
                        if (objD3 == null) {
                            byte b4 = (byte) 0;
                            objD3 = al.c((char) (KeyEvent.getMaxKeyCode() >> 16), (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 1235, (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)) + 24, -1808776810, false, $$c((byte) ($$b - 2), b4, b4), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD3).invoke(null, objArr4);
                    }
                    objArr[0] = new String(cArr3);
                    return;
                }
                if (d) {
                    hnVar.c = charArray.length;
                    char[] cArr4 = new char[hnVar.c];
                    hnVar.a = 0;
                    while (hnVar.a < hnVar.c) {
                        cArr4[hnVar.a] = (char) (cArr[charArray[(hnVar.c - 1) - hnVar.a] - i2] - iIntValue);
                        Object[] objArr5 = {hnVar, hnVar};
                        Object objD4 = al.d(870267758);
                        if (objD4 == null) {
                            byte b5 = (byte) 0;
                            objD4 = al.c((char) (Process.myTid() >> 22), 1235 - ImageFormat.getBitsPerPixel(0), Color.alpha(0) + 24, -1808776810, false, $$c((byte) ($$b - 2), b5, b5), new Class[]{Object.class, Object.class});
                        }
                        ((Method) objD4).invoke(null, objArr5);
                    }
                    objArr[0] = new String(cArr4);
                    return;
                }
                hnVar.c = iArr.length;
                char[] cArr5 = new char[hnVar.c];
                int i4 = 0;
                while (true) {
                    hnVar.a = i4;
                    if (hnVar.a < hnVar.c) {
                        cArr5[hnVar.a] = (char) (cArr[iArr[(hnVar.c - 1) - hnVar.a] - i2] - iIntValue);
                        i4 = hnVar.a + 1;
                    } else {
                        objArr[0] = new String(cArr5);
                        return;
                    }
                }
            }
        };
        this.a = new ArrayDeque();
        this.c = new nr();
        this.d = 5;
        this.f = timeUnit.toNanos(5L);
    }

    final long c(long j) {
        synchronized (this) {
            nl nlVar = null;
            long j2 = Long.MIN_VALUE;
            int i2 = 0;
            int i3 = 0;
            for (nl nlVar2 : this.a) {
                List<Reference<nu>> list = nlVar2.f204o;
                int i4 = 0;
                while (true) {
                    if (i4 < list.size()) {
                        Reference<nu> reference = list.get(i4);
                        if (reference.get() == null) {
                            StringBuilder sb = new StringBuilder("A connection to ");
                            sb.append(nlVar2.e().d().b());
                            sb.append(" was leaked. Did you forget to close a response body?");
                            pa.d().a(sb.toString(), ((nu.b) reference).d);
                            list.remove(i4);
                            nlVar2.g = true;
                            if (list.isEmpty()) {
                                nlVar2.m = j - this.f;
                                break;
                            }
                        } else {
                            i4++;
                        }
                    } else if (list.size() > 0) {
                        i3++;
                    }
                }
                i2++;
                long j3 = j - nlVar2.m;
                if (j3 > j2) {
                    nlVar = nlVar2;
                    j2 = j3;
                }
            }
            long j4 = this.f;
            if (j2 < j4 && i2 <= this.d) {
                if (i2 > 0) {
                    return j4 - j2;
                }
                if (i3 > 0) {
                    return j4;
                }
                this.h = false;
                return -1L;
            }
            this.a.remove(nlVar);
            nh.c(nlVar.a());
            return 0L;
        }
    }
}
