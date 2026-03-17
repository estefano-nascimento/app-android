package com.facetec.sdk;

import android.media.AudioTrack;
import android.os.SystemClock;
import android.support.v4.media.session.PlaybackStateCompat;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.adobe.marketing.mobile.signal.internal.SignalConstants;
import com.appsamurai.storyly.exoplayer2.common.C;
import com.facetec.sdk.of;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.reflect.Method;
import java.net.SocketTimeoutException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.concurrent.RejectedExecutionException;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes4.dex */
public final class os {
    static final /* synthetic */ boolean k = true;
    final int a;
    final ol b;
    final Deque<mm> c;
    long d = 0;
    long e;
    boolean f;
    final c g;
    final e h;
    final a i;
    final e j;
    og n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private of.c f210o;

    public final int a() {
        return this.a;
    }

    final class e extends pn {
        private static final byte[] $$a = null;
        private static final int $$b = 0;
        private static long b;

        /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
        /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0022 -> B:11:0x0024). Please report as a decompilation issue!!! */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        private static java.lang.String $$c(int r5, byte r6, byte r7) {
            /*
                int r6 = r6 * 2
                byte[] r0 = com.facetec.sdk.os.e.$$a
                int r5 = 120 - r5
                int r7 = r7 + 4
                int r1 = r6 + 1
                byte[] r1 = new byte[r1]
                r2 = 0
                if (r0 != 0) goto L12
                r3 = r6
                r4 = r2
                goto L24
            L12:
                r3 = r2
            L13:
                byte r4 = (byte) r5
                r1[r3] = r4
                int r7 = r7 + 1
                int r4 = r3 + 1
                if (r3 != r6) goto L22
                java.lang.String r5 = new java.lang.String
                r5.<init>(r1, r2)
                return r5
            L22:
                r3 = r0[r7]
            L24:
                int r5 = r5 + r3
                r3 = r4
                goto L13
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.os.e.$$c(int, byte, byte):java.lang.String");
        }

        static {
            init$0();
            b = 3304794655472309620L;
        }

        static void init$0() {
            $$a = new byte[]{5, 99, 10, 46};
            $$b = 7;
        }

        private static void k(String str, int i, Object[] objArr) throws Throwable {
            char[] charArray = str != null ? str.toCharArray() : str;
            hv hvVar = new hv();
            hvVar.d = i;
            int length = charArray.length;
            long[] jArr = new long[length];
            hvVar.c = 0;
            while (hvVar.c < charArray.length) {
                int i2 = hvVar.c;
                try {
                    Object[] objArr2 = {Integer.valueOf(charArray[hvVar.c]), hvVar, hvVar};
                    Object objD = al.d(-1009843105);
                    if (objD == null) {
                        byte b2 = (byte) 0;
                        byte b3 = b2;
                        objD = al.c((char) (33463 - (ViewConfiguration.getKeyRepeatDelay() >> 16)), 478 - (ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), KeyEvent.normalizeMetaState(0) + 24, 1679851175, false, $$c(b2, b3, (byte) (b3 - 1)), new Class[]{Integer.TYPE, Object.class, Object.class});
                    }
                    jArr[i2] = ((Long) ((Method) objD).invoke(null, objArr2)).longValue() ^ (b ^ 2966223176042272838L);
                    Object[] objArr3 = {hvVar, hvVar};
                    Object objD2 = al.d(95517984);
                    if (objD2 == null) {
                        char cMakeMeasureSpec = (char) View.MeasureSpec.makeMeasureSpec(0, 0);
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        int absoluteGravity = Gravity.getAbsoluteGravity(0, 0);
                        byte b4 = (byte) ($$b >>> 2);
                        byte b5 = (byte) (b4 - 1);
                        objD2 = al.c(cMakeMeasureSpec, (jElapsedRealtime > 0L ? 1 : (jElapsedRealtime == 0L ? 0 : -1)) + 590, 24 - absoluteGravity, -1570895912, false, $$c(b4, b5, (byte) (b5 - 1)), new Class[]{Object.class, Object.class});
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
            char[] cArr = new char[length];
            hvVar.c = 0;
            while (hvVar.c < charArray.length) {
                cArr[hvVar.c] = (char) jArr[hvVar.c];
                Object[] objArr4 = {hvVar, hvVar};
                Object objD3 = al.d(95517984);
                if (objD3 == null) {
                    char maximumFlingVelocity = (char) (ViewConfiguration.getMaximumFlingVelocity() >> 16);
                    int doubleTapTimeout = ViewConfiguration.getDoubleTapTimeout();
                    float minVolume = AudioTrack.getMinVolume();
                    byte b6 = (byte) ($$b >>> 2);
                    byte b7 = (byte) (b6 - 1);
                    objD3 = al.c(maximumFlingVelocity, (doubleTapTimeout >> 16) + 591, (minVolume > 0.0f ? 1 : (minVolume == 0.0f ? 0 : -1)) + 24, -1570895912, false, $$c(b6, b7, (byte) (b7 - 1)), new Class[]{Object.class, Object.class});
                }
                ((Method) objD3).invoke(null, objArr4);
            }
            objArr[0] = new String(cArr);
        }

        e() {
        }

        @Override // com.facetec.sdk.pn
        public final void a() {
            os.this.b(og.CANCEL);
            final ol olVar = os.this.b;
            synchronized (olVar) {
                if (olVar.i < olVar.j) {
                    return;
                }
                olVar.j++;
                try {
                    Object[] objArr = new Object[1];
                    k("赘淆䱮ⳬ\u0f48\uefb7츭ꥏ觽校䢳⬬\u0bbd\uead7앱ꗤ", 57492 - ExpandableListView.getPackedPositionChild(0L), objArr);
                    Class<?> cls = Class.forName((String) objArr[0]);
                    Object[] objArr2 = new Object[1];
                    k("赜㊜\uf2c2눰牚㉐\uf385돾", ((byte) KeyEvent.getModifierMetaStateMask()) + 49104, objArr2);
                    olVar.m = ((Long) cls.getMethod((String) objArr2[0], null).invoke(null, null)).longValue() + C.NANOS_PER_SECOND;
                    try {
                        olVar.h.execute(new ne("OkHttp %s ping", olVar.b) { // from class: com.facetec.sdk.ol.5
                            AnonymousClass5(String str, Object... objArr3) {
                                super(str, objArr3);
                            }

                            @Override // com.facetec.sdk.ne
                            public final void c() {
                                ol.this.e(false, 2, 0);
                            }
                        });
                    } catch (RejectedExecutionException unused) {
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

        @Override // com.facetec.sdk.pn
        public final IOException b(IOException iOException) {
            SocketTimeoutException socketTimeoutException = new SocketTimeoutException(SignalConstants.EventDataKeys.RuleEngine.TIMEOUT);
            if (iOException != null) {
                socketTimeoutException.initCause(iOException);
            }
            return socketTimeoutException;
        }

        public final void d() throws IOException {
            if (e()) {
                throw b(null);
            }
        }
    }

    os(int i, ol olVar, boolean z, boolean z2, @Nullable mm mmVar) {
        ArrayDeque arrayDeque = new ArrayDeque();
        this.c = arrayDeque;
        this.j = new e();
        this.h = new e();
        this.n = null;
        if (olVar == null) {
            throw new NullPointerException("connection == null");
        }
        this.a = i;
        this.b = olVar;
        this.e = olVar.k.e();
        c cVar = new c(olVar.l.e());
        this.g = cVar;
        a aVar = new a();
        this.i = aVar;
        cVar.d = z2;
        aVar.b = z;
        if (mmVar != null) {
            arrayDeque.add(mmVar);
        }
        if (c() && mmVar != null) {
            throw new IllegalStateException("locally-initiated streams shouldn't have headers yet");
        }
        if (!c() && mmVar == null) {
            throw new IllegalStateException("remotely-initiated streams should have headers");
        }
    }

    public final boolean d() {
        synchronized (this) {
            if (this.n != null) {
                return false;
            }
            if ((this.g.d || this.g.a) && (this.i.b || this.i.c)) {
                if (this.f) {
                    return false;
                }
            }
            return true;
        }
    }

    public final boolean c() {
        return this.b.c == ((this.a & 1) == 1);
    }

    public final mm e() throws IOException {
        mm mmVarRemoveFirst;
        synchronized (this) {
            this.j.b();
            while (this.c.isEmpty() && this.n == null) {
                try {
                    f();
                } catch (Throwable th) {
                    this.j.d();
                    throw th;
                }
            }
            this.j.d();
            if (!this.c.isEmpty()) {
                mmVarRemoveFirst = this.c.removeFirst();
            } else {
                throw new ou(this.n);
            }
        }
        return mmVarRemoveFirst;
    }

    public final qa b() {
        synchronized (this) {
            if (!this.f && !c()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.i;
    }

    public final void c(og ogVar) throws IOException {
        if (d(ogVar)) {
            this.b.c(this.a, ogVar);
        }
    }

    public final void b(og ogVar) {
        if (d(ogVar)) {
            this.b.d(this.a, ogVar);
        }
    }

    private boolean d(og ogVar) {
        if (!k && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            if (this.n != null) {
                return false;
            }
            if (this.g.d && this.i.b) {
                return false;
            }
            this.n = ogVar;
            notifyAll();
            this.b.a(this.a);
            return true;
        }
    }

    final void j() {
        boolean zD;
        if (!k && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            this.g.d = true;
            zD = d();
            notifyAll();
        }
        if (zD) {
            return;
        }
        this.b.a(this.a);
    }

    final void a(og ogVar) {
        synchronized (this) {
            if (this.n == null) {
                this.n = ogVar;
                notifyAll();
            }
        }
    }

    final class c implements pz {
        static /* synthetic */ boolean g = true;
        boolean a;
        final long b;
        boolean d;
        final pk e = new pk();
        final pk c = new pk();

        c(long j) {
            this.b = j;
        }

        @Override // com.facetec.sdk.pz
        public final long b(pk pkVar, long j) throws IOException {
            og ogVar;
            long jB;
            mm mmVar;
            of.c cVar;
            if (j < 0) {
                throw new IllegalArgumentException("byteCount < 0: ".concat(String.valueOf(j)));
            }
            while (true) {
                synchronized (os.this) {
                    os.this.j.b();
                    try {
                        ogVar = os.this.n != null ? os.this.n : null;
                        if (!this.a) {
                            if (os.this.c.isEmpty() || os.this.f210o == null) {
                                if (this.c.e() > 0) {
                                    pk pkVar2 = this.c;
                                    jB = pkVar2.b(pkVar, Math.min(j, pkVar2.e()));
                                    os.this.d += jB;
                                    if (ogVar == null && os.this.d >= os.this.b.l.e() / 2) {
                                        os.this.b.d(os.this.a, os.this.d);
                                        os.this.d = 0L;
                                    }
                                } else if (this.d || ogVar != null) {
                                    jB = -1;
                                } else {
                                    os.this.f();
                                }
                                mmVar = null;
                                cVar = null;
                            } else {
                                mmVar = (mm) os.this.c.removeFirst();
                                cVar = os.this.f210o;
                                jB = -1;
                            }
                            if (mmVar == null || cVar == null) {
                                break;
                            }
                        } else {
                            throw new IOException("stream closed");
                        }
                    } finally {
                        os.this.j.d();
                    }
                }
            }
            if (jB != -1) {
                d(jB);
                return jB;
            }
            if (ogVar == null) {
                return -1L;
            }
            throw new ou(ogVar);
        }

        final void d(long j) {
            if (!g && Thread.holdsLock(os.this)) {
                throw new AssertionError();
            }
            os.this.b.c(j);
        }

        @Override // com.facetec.sdk.pz
        public final qe d() {
            return os.this.j;
        }

        @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            long jE;
            ArrayList<mm> arrayList;
            of.c cVar;
            synchronized (os.this) {
                this.a = true;
                jE = this.c.e();
                this.c.q();
                if (os.this.c.isEmpty() || os.this.f210o == null) {
                    arrayList = null;
                    cVar = null;
                } else {
                    arrayList = new ArrayList(os.this.c);
                    os.this.c.clear();
                    cVar = os.this.f210o;
                }
                os.this.notifyAll();
            }
            if (jE > 0) {
                d(jE);
            }
            os.this.i();
            if (cVar != null) {
                for (mm mmVar : arrayList) {
                }
            }
        }
    }

    final void i() throws IOException {
        boolean z;
        boolean zD;
        if (!k && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        synchronized (this) {
            z = !this.g.d && this.g.a && (this.i.b || this.i.c);
            zD = d();
        }
        if (z) {
            c(og.CANCEL);
        } else {
            if (zD) {
                return;
            }
            this.b.a(this.a);
        }
    }

    final class a implements qa {
        private static /* synthetic */ boolean e = true;
        private final pk a = new pk();
        boolean b;
        boolean c;

        a() {
        }

        @Override // com.facetec.sdk.qa
        public final void c(pk pkVar, long j) throws Throwable {
            if (!e && Thread.holdsLock(os.this)) {
                throw new AssertionError();
            }
            this.a.c(pkVar, j);
            while (this.a.e() >= PlaybackStateCompat.ACTION_PREPARE) {
                b(false);
            }
        }

        private void b(boolean z) throws IOException {
            long jMin;
            synchronized (os.this) {
                os.this.h.b();
                while (os.this.e <= 0 && !this.b && !this.c && os.this.n == null) {
                    try {
                        os.this.f();
                    } finally {
                    }
                }
                os.this.h.d();
                os.this.g();
                jMin = Math.min(os.this.e, this.a.e());
                os.this.e -= jMin;
            }
            os.this.h.b();
            try {
                os.this.b.d(os.this.a, z && jMin == this.a.e(), this.a, jMin);
            } finally {
            }
        }

        @Override // com.facetec.sdk.qa, java.io.Flushable
        public final void flush() throws IOException {
            if (!e && Thread.holdsLock(os.this)) {
                throw new AssertionError();
            }
            synchronized (os.this) {
                os.this.g();
            }
            while (this.a.e() > 0) {
                b(false);
                os.this.b.c();
            }
        }

        @Override // com.facetec.sdk.qa
        public final qe d() {
            return os.this.h;
        }

        @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
        public final void close() throws IOException {
            if (!e && Thread.holdsLock(os.this)) {
                throw new AssertionError();
            }
            synchronized (os.this) {
                if (this.c) {
                    return;
                }
                if (!os.this.i.b) {
                    if (this.a.e() > 0) {
                        while (this.a.e() > 0) {
                            b(true);
                        }
                    } else {
                        os.this.b.d(os.this.a, true, null, 0L);
                    }
                }
                synchronized (os.this) {
                    this.c = true;
                }
                os.this.b.c();
                os.this.i();
            }
        }
    }

    final void a(long j) {
        this.e += j;
        if (j > 0) {
            notifyAll();
        }
    }

    final void g() throws IOException {
        if (this.i.c) {
            throw new IOException("stream closed");
        }
        if (this.i.b) {
            throw new IOException("stream finished");
        }
        if (this.n != null) {
            throw new ou(this.n);
        }
    }

    final void f() throws InterruptedIOException {
        try {
            wait();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            throw new InterruptedIOException();
        }
    }
}
