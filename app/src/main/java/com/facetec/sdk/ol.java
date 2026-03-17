package com.facetec.sdk;

import android.os.Process;
import com.facetec.sdk.oo;
import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;

/* JADX INFO: loaded from: classes4.dex */
public final class ol implements Closeable {
    private static /* synthetic */ boolean C = true;
    private static final ExecutorService s = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), nh.c("OkHttp Http2Connection", true));
    private Socket B;
    final e a;
    final String b;
    final boolean c;
    int d;
    final op f;
    int g;
    final ScheduledExecutorService h;
    final oq k;
    public final or n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    long f208o;
    private final ExecutorService p;
    final Set<Integer> q;
    public d r;
    private boolean t;
    final Map<Integer, os> e = new LinkedHashMap();
    private long w = 0;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f209x = 0;
    long j = 0;
    long i = 0;
    private long y = 0;
    private long u = 0;
    long m = 0;
    private long v = 0;
    public oq l = new oq();

    public static final class b {
        public pr a;
        public Socket b;
        public String c;
        public pj e;
        public int i;
        public e d = e.l;
        op f = op.d;
        boolean g = true;
    }

    public static abstract class e {
        public static final e l = new e() { // from class: com.facetec.sdk.ol.e.1
            @Override // com.facetec.sdk.ol.e
            public final void d(os osVar) throws IOException {
                osVar.c(og.REFUSED_STREAM);
            }
        };

        public abstract void d(os osVar) throws IOException;

        public void e(ol olVar) {
        }
    }

    static boolean d(int i) {
        return i != 0 && (i & 1) == 0;
    }

    static /* synthetic */ long e(ol olVar) {
        long j = olVar.w;
        olVar.w = 1 + j;
        return j;
    }

    static /* synthetic */ long f(ol olVar) {
        long j = olVar.f209x;
        olVar.f209x = 1 + j;
        return j;
    }

    static /* synthetic */ long g(ol olVar) {
        long j = olVar.u;
        olVar.u = 1 + j;
        return j;
    }

    static /* synthetic */ boolean h(ol olVar) {
        olVar.t = true;
        return true;
    }

    static /* synthetic */ long j(ol olVar) {
        long j = olVar.i;
        olVar.i = 1 + j;
        return j;
    }

    public ol(b bVar) {
        oq oqVar = new oq();
        this.k = oqVar;
        this.q = new LinkedHashSet();
        this.f = bVar.f;
        boolean z = bVar.g;
        this.c = z;
        this.a = bVar.d;
        this.g = bVar.g ? 1 : 2;
        if (bVar.g) {
            this.g += 2;
        }
        if (bVar.g) {
            this.l.a(7, 16777216);
        }
        String str = bVar.c;
        this.b = str;
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = new ScheduledThreadPoolExecutor(1, nh.c(nh.c("OkHttp %s Writer", str), false));
        this.h = scheduledThreadPoolExecutor;
        if (bVar.i != 0) {
            scheduledThreadPoolExecutor.scheduleAtFixedRate(new a(), bVar.i, bVar.i, TimeUnit.MILLISECONDS);
        }
        this.p = new ThreadPoolExecutor(0, 1, 60L, TimeUnit.SECONDS, new LinkedBlockingQueue(), nh.c(nh.c("OkHttp %s Push Observer", str), true));
        oqVar.a(7, 65535);
        oqVar.a(5, 16384);
        this.f208o = oqVar.e();
        this.B = bVar.b;
        this.n = new or(bVar.e, z);
        this.r = new d(new oo(bVar.a, z));
    }

    final os c(int i) {
        os osVar;
        synchronized (this) {
            osVar = this.e.get(Integer.valueOf(i));
        }
        return osVar;
    }

    final os a(int i) {
        os osVarRemove;
        synchronized (this) {
            osVarRemove = this.e.remove(Integer.valueOf(i));
            notifyAll();
        }
        return osVarRemove;
    }

    final void c(long j) {
        synchronized (this) {
            long j2 = this.v + j;
            this.v = j2;
            if (j2 >= this.l.e() / 2) {
                d(0, this.v);
                this.v = 0L;
            }
        }
    }

    final os d(List<of> list, boolean z) throws IOException {
        int i;
        os osVar;
        boolean z2;
        boolean z3 = !z;
        synchronized (this.n) {
            synchronized (this) {
                if (this.g > 1073741823) {
                    a(og.REFUSED_STREAM);
                }
                if (this.t) {
                    throw new oj();
                }
                i = this.g;
                this.g = i + 2;
                osVar = new os(i, this, z3, false, null);
                z2 = !z || this.f208o == 0 || osVar.e == 0;
                if (osVar.d()) {
                    this.e.put(Integer.valueOf(i), osVar);
                }
            }
            this.n.d(z3, i, list);
        }
        if (z2) {
            this.n.b();
        }
        return osVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0030, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r4), r8.n.c);
        r6 = r2;
        r8.f208o -= r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(int r9, boolean r10, com.facetec.sdk.pk r11, long r12) throws java.io.IOException {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            com.facetec.sdk.or r12 = r8.n
            r12.a(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L65
            monitor-enter(r8)
        L12:
            long r4 = r8.f208o     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            int r2 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r2 > 0) goto L30
            java.util.Map<java.lang.Integer, com.facetec.sdk.os> r2 = r8.e     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            if (r2 == 0) goto L28
            r8.wait()     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            goto L12
        L28:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
            throw r9     // Catch: java.lang.Throwable -> L54 java.lang.InterruptedException -> L56
        L30:
            long r4 = java.lang.Math.min(r12, r4)     // Catch: java.lang.Throwable -> L54
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L54
            com.facetec.sdk.or r4 = r8.n     // Catch: java.lang.Throwable -> L54
            int r4 = r4.c     // Catch: java.lang.Throwable -> L54
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L54
            long r4 = r8.f208o     // Catch: java.lang.Throwable -> L54
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L54
            long r4 = r4 - r6
            r8.f208o = r4     // Catch: java.lang.Throwable -> L54
            monitor-exit(r8)     // Catch: java.lang.Throwable -> L54
            long r12 = r12 - r6
            com.facetec.sdk.or r4 = r8.n
            if (r10 == 0) goto L4f
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L4f
            r5 = 1
            goto L50
        L4f:
            r5 = r3
        L50:
            r4.a(r5, r9, r11, r2)
            goto Ld
        L54:
            r9 = move-exception
            goto L63
        L56:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L54
            r9.interrupt()     // Catch: java.lang.Throwable -> L54
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L54
            r9.<init>()     // Catch: java.lang.Throwable -> L54
            throw r9     // Catch: java.lang.Throwable -> L54
        L63:
            monitor-exit(r8)
            throw r9
        L65:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ol.d(int, boolean, com.facetec.sdk.pk, long):void");
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ol$1, reason: invalid class name */
    final class AnonymousClass1 extends ne {
        public static int b;
        public static int e;
        private /* synthetic */ og c;
        private /* synthetic */ int d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(String str, Object[] objArr, int i, og ogVar) {
            super(str, objArr);
            this.d = i;
            this.c = ogVar;
        }

        @Override // com.facetec.sdk.ne
        public final void c() {
            try {
                ol.this.c(this.d, this.c);
            } catch (IOException unused) {
                ol.this.a();
            }
        }

        public static int a() {
            int i = e;
            e = i + 1;
            if (i % 7803272 != 0) {
                return b;
            }
            int iMaxMemory = (int) Runtime.getRuntime().maxMemory();
            b = iMaxMemory;
            return iMaxMemory;
        }
    }

    final void d(int i, og ogVar) {
        try {
            this.h.execute(new AnonymousClass1("OkHttp %s stream %d", new Object[]{this.b, Integer.valueOf(i)}, i, ogVar));
        } catch (RejectedExecutionException unused) {
        }
    }

    final void c(int i, og ogVar) throws IOException {
        this.n.b(i, ogVar);
    }

    final void d(final int i, final long j) {
        try {
            this.h.execute(new ne("OkHttp Window Update %s stream %d", new Object[]{this.b, Integer.valueOf(i)}) { // from class: com.facetec.sdk.ol.2
                @Override // com.facetec.sdk.ne
                public final void c() {
                    try {
                        ol.this.n.c(i, j);
                    } catch (IOException unused) {
                        ol.this.a();
                    }
                }
            });
        } catch (RejectedExecutionException unused) {
        }
    }

    final class c extends ne {
        private boolean a;
        private int b;
        private int d;

        c(int i, int i2) {
            super("OkHttp %s ping %08x%08x", ol.this.b, Integer.valueOf(i), Integer.valueOf(i2));
            this.a = true;
            this.b = i;
            this.d = i2;
        }

        @Override // com.facetec.sdk.ne
        public final void c() {
            ol.this.e(this.a, this.b, this.d);
        }
    }

    final class a extends ne {
        a() {
            super("OkHttp %s ping", ol.this.b);
        }

        @Override // com.facetec.sdk.ne
        public final void c() {
            boolean z;
            synchronized (ol.this) {
                if (ol.this.f209x < ol.this.w) {
                    z = true;
                } else {
                    ol.e(ol.this);
                    z = false;
                }
            }
            if (z) {
                ol.this.a();
            } else {
                ol.this.e(false, 1, 0);
            }
        }
    }

    final void e(boolean z, int i, int i2) {
        try {
            this.n.b(z, i, i2);
        } catch (IOException unused) {
            a();
        }
    }

    public final void c() throws IOException {
        this.n.b();
    }

    private void a(og ogVar) throws IOException {
        synchronized (this.n) {
            synchronized (this) {
                if (this.t) {
                    return;
                }
                this.t = true;
                this.n.b(this.d, ogVar, nh.e);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws IOException {
        d(og.NO_ERROR, og.CANCEL);
    }

    final void d(og ogVar, og ogVar2) throws IOException {
        if (!C && Thread.holdsLock(this)) {
            throw new AssertionError();
        }
        os[] osVarArr = null;
        try {
            a(ogVar);
            e = null;
        } catch (IOException e2) {
            e = e2;
        }
        synchronized (this) {
            if (!this.e.isEmpty()) {
                osVarArr = (os[]) this.e.values().toArray(new os[this.e.size()]);
                this.e.clear();
            }
        }
        if (osVarArr != null) {
            for (os osVar : osVarArr) {
                try {
                    osVar.c(ogVar2);
                } catch (IOException e3) {
                    if (e != null) {
                        e = e3;
                    }
                }
            }
        }
        try {
            this.n.close();
        } catch (IOException e4) {
            if (e == null) {
                e = e4;
            }
        }
        try {
            this.B.close();
        } catch (IOException e5) {
            e = e5;
        }
        this.h.shutdown();
        this.p.shutdown();
        if (e != null) {
            throw e;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a() {
        try {
            og ogVar = og.PROTOCOL_ERROR;
            d(ogVar, ogVar);
        } catch (IOException unused) {
        }
    }

    public final boolean e(long j) {
        synchronized (this) {
            if (this.t) {
                return false;
            }
            if (this.i < this.j) {
                if (j >= this.m) {
                    return false;
                }
            }
            return true;
        }
    }

    final class d extends ne implements oo.b {
        private oo c;

        d(oo ooVar) {
            super("OkHttp %s", ol.this.b);
            this.c = ooVar;
        }

        @Override // com.facetec.sdk.ne
        public final void c() {
            og ogVar;
            og ogVar2;
            ol olVar;
            og ogVar3 = og.INTERNAL_ERROR;
            og ogVar4 = og.INTERNAL_ERROR;
            try {
                try {
                    try {
                        oo ooVar = this.c;
                        if (ooVar.c) {
                            if (!ooVar.e(true, this)) {
                                throw on.a("Required SETTINGS preface not received", new Object[0]);
                            }
                        } else {
                            pq pqVarA = ooVar.e.a(on.e.j());
                            if (oo.b.isLoggable(Level.FINE)) {
                                oo.b.fine(nh.c("<< CONNECTION %s", pqVarA.a()));
                            }
                            if (!on.e.equals(pqVarA)) {
                                throw on.a("Expected a connection header but was %s", pqVarA.e());
                            }
                        }
                        while (this.c.e(false, this)) {
                        }
                        ogVar = og.NO_ERROR;
                        ogVar2 = og.CANCEL;
                        olVar = ol.this;
                    } catch (IOException unused) {
                        ogVar = og.PROTOCOL_ERROR;
                        ogVar2 = og.PROTOCOL_ERROR;
                        olVar = ol.this;
                    }
                    olVar.d(ogVar, ogVar2);
                } catch (IOException unused2) {
                }
                nh.c(this.c);
            } catch (Throwable th) {
                try {
                    ol.this.d(ogVar3, ogVar4);
                } catch (IOException unused3) {
                }
                nh.c(this.c);
                throw th;
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:68:0x0125, code lost:
        
            if (r17 == false) goto L84;
         */
        /* JADX WARN: Code restructure failed: missing block: B:69:0x0127, code lost:
        
            r3.j();
         */
        /* JADX WARN: Code restructure failed: missing block: B:70:0x012a, code lost:
        
            return;
         */
        /* JADX WARN: Code restructure failed: missing block: B:84:?, code lost:
        
            return;
         */
        @Override // com.facetec.sdk.oo.b
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void b(final boolean r17, final int r18, com.facetec.sdk.pr r19, final int r20) throws java.io.IOException {
            /*
                Method dump skipped, instruction units count: 299
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: com.facetec.sdk.ol.d.b(boolean, int, com.facetec.sdk.pr, int):void");
        }

        @Override // com.facetec.sdk.oo.b
        public final void a(final boolean z, final int i, final List<of> list) {
            boolean zD;
            if (!ol.d(i)) {
                synchronized (ol.this) {
                    os osVarC = ol.this.c(i);
                    if (osVarC == null) {
                        if (ol.this.t) {
                            return;
                        }
                        if (i <= ol.this.d) {
                            return;
                        }
                        if (i % 2 == ol.this.g % 2) {
                            return;
                        }
                        final os osVar = new os(i, ol.this, false, z, nh.a(list));
                        ol.this.d = i;
                        ol.this.e.put(Integer.valueOf(i), osVar);
                        ol.s.execute(new ne("OkHttp %s stream %d", new Object[]{ol.this.b, Integer.valueOf(i)}) { // from class: com.facetec.sdk.ol.d.3
                            @Override // com.facetec.sdk.ne
                            public final void c() {
                                try {
                                    ol.this.a.d(osVar);
                                } catch (IOException e) {
                                    pa paVarD = pa.d();
                                    StringBuilder sb = new StringBuilder("Http2Connection.Listener failure for ");
                                    sb.append(ol.this.b);
                                    paVarD.d(4, sb.toString(), e);
                                    try {
                                        osVar.c(og.PROTOCOL_ERROR);
                                    } catch (IOException unused) {
                                    }
                                }
                            }
                        });
                        return;
                    }
                    if (!os.k && Thread.holdsLock(osVarC)) {
                        throw new AssertionError();
                    }
                    synchronized (osVarC) {
                        osVarC.f = true;
                        osVarC.c.add(nh.a(list));
                        zD = osVarC.d();
                        osVarC.notifyAll();
                    }
                    if (!zD) {
                        osVarC.b.a(osVarC.a);
                    }
                    if (z) {
                        osVarC.j();
                        return;
                    }
                    return;
                }
            }
            final ol olVar = ol.this;
            try {
                olVar.c(new ne("OkHttp %s Push Headers[%s]", new Object[]{olVar.b, Integer.valueOf(i)}) { // from class: com.facetec.sdk.ol.4
                    @Override // com.facetec.sdk.ne
                    public final void c() {
                        op opVar = ol.this.f;
                        try {
                            ol.this.n.b(i, og.CANCEL);
                            synchronized (ol.this) {
                                ol.this.q.remove(Integer.valueOf(i));
                            }
                        } catch (IOException unused) {
                        }
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.facetec.sdk.oo.b
        public final void d(final int i, final og ogVar) {
            if (ol.d(i)) {
                final ol olVar = ol.this;
                olVar.c(new ne("OkHttp %s Push Reset[%s]", new Object[]{olVar.b, Integer.valueOf(i)}) { // from class: com.facetec.sdk.ol.6
                    @Override // com.facetec.sdk.ne
                    public final void c() {
                        op opVar = ol.this.f;
                        synchronized (ol.this) {
                            ol.this.q.remove(Integer.valueOf(i));
                        }
                    }
                });
            } else {
                os osVarA = ol.this.a(i);
                if (osVarA != null) {
                    osVarA.a(ogVar);
                }
            }
        }

        @Override // com.facetec.sdk.oo.b
        public final void a(oq oqVar) {
            try {
                ol.this.h.execute(new ne("OkHttp %s ACK Settings", new Object[]{ol.this.b}, false, oqVar) { // from class: com.facetec.sdk.ol.d.1
                    private /* synthetic */ oq c;
                    private /* synthetic */ boolean d = false;

                    {
                        this.c = oqVar;
                    }

                    @Override // com.facetec.sdk.ne
                    public final void c() {
                        os[] osVarArr;
                        long j;
                        final d dVar = d.this;
                        boolean z = this.d;
                        oq oqVar2 = this.c;
                        synchronized (ol.this.n) {
                            synchronized (ol.this) {
                                int iE = ol.this.k.e();
                                if (z) {
                                    oq oqVar3 = ol.this.k;
                                    oqVar3.e = 0;
                                    Arrays.fill(oqVar3.b, 0);
                                }
                                oq oqVar4 = ol.this.k;
                                for (int i = 0; i < 10; i++) {
                                    if (oqVar2.a(i)) {
                                        oqVar4.a(i, oqVar2.b(i));
                                    }
                                }
                                int iE2 = ol.this.k.e();
                                osVarArr = null;
                                if (iE2 == -1 || iE2 == iE) {
                                    j = 0;
                                } else {
                                    j = iE2 - iE;
                                    if (!ol.this.e.isEmpty()) {
                                        osVarArr = (os[]) ol.this.e.values().toArray(new os[ol.this.e.size()]);
                                    }
                                }
                            }
                            try {
                                ol.this.n.d(ol.this.k);
                            } catch (IOException unused) {
                                ol.this.a();
                            }
                        }
                        if (osVarArr != null) {
                            for (os osVar : osVarArr) {
                                synchronized (osVar) {
                                    osVar.a(j);
                                }
                            }
                        }
                        ol.s.execute(new ne("OkHttp %s settings", ol.this.b) { // from class: com.facetec.sdk.ol.d.4
                            @Override // com.facetec.sdk.ne
                            public final void c() {
                                ol.this.a.e(ol.this);
                            }
                        });
                    }
                });
            } catch (RejectedExecutionException unused) {
            }
        }

        @Override // com.facetec.sdk.oo.b
        public final void d(boolean z, int i, int i2) {
            if (!z) {
                try {
                    ol.this.h.execute(ol.this.new c(i, i2));
                    return;
                } catch (RejectedExecutionException unused) {
                    return;
                }
            }
            synchronized (ol.this) {
                try {
                    if (i == 1) {
                        ol.f(ol.this);
                    } else if (i == 2) {
                        ol.j(ol.this);
                    } else if (i == 3) {
                        ol.g(ol.this);
                        ol.this.notifyAll();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // com.facetec.sdk.oo.b
        public final void a(int i, pq pqVar) {
            os[] osVarArr;
            pqVar.j();
            synchronized (ol.this) {
                osVarArr = (os[]) ol.this.e.values().toArray(new os[ol.this.e.size()]);
                ol.h(ol.this);
            }
            for (os osVar : osVarArr) {
                if (osVar.a() > i && osVar.c()) {
                    osVar.a(og.REFUSED_STREAM);
                    ol.this.a(osVar.a());
                }
            }
        }

        @Override // com.facetec.sdk.oo.b
        public final void c(int i, long j) {
            if (i == 0) {
                synchronized (ol.this) {
                    ol.this.f208o += j;
                    ol.this.notifyAll();
                }
                return;
            }
            os osVarC = ol.this.c(i);
            if (osVarC != null) {
                synchronized (osVarC) {
                    osVarC.a(j);
                }
            }
        }

        @Override // com.facetec.sdk.oo.b
        public final void c(int i, List<of> list) {
            ol olVar = ol.this;
            synchronized (olVar) {
                if (olVar.q.contains(Integer.valueOf(i))) {
                    olVar.d(i, og.PROTOCOL_ERROR);
                    return;
                }
                olVar.q.add(Integer.valueOf(i));
                try {
                    olVar.c(olVar.new AnonymousClass3("OkHttp %s Push Request[%s]", new Object[]{olVar.b, Integer.valueOf(i)}, i, list));
                } catch (RejectedExecutionException unused) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.facetec.sdk.ol$3, reason: invalid class name */
    final class AnonymousClass3 extends ne {
        public static int a;
        public static int d;
        private /* synthetic */ List b;
        private /* synthetic */ int e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass3(String str, Object[] objArr, int i, List list) {
            super(str, objArr);
            this.e = i;
            this.b = list;
        }

        @Override // com.facetec.sdk.ne
        public final void c() {
            op opVar = ol.this.f;
            try {
                ol.this.n.b(this.e, og.CANCEL);
                synchronized (ol.this) {
                    ol.this.q.remove(Integer.valueOf(this.e));
                }
            } catch (IOException unused) {
            }
        }

        public static int a() {
            int i = a;
            a = i + 1;
            if (i % 8389510 != 0) {
                return d;
            }
            int iMyTid = Process.myTid();
            d = iMyTid;
            return iMyTid;
        }
    }

    final void c(ne neVar) {
        synchronized (this) {
            if (!this.t) {
                this.p.execute(neVar);
            }
        }
    }

    public final int d() {
        synchronized (this) {
            oq oqVar = this.k;
            if ((oqVar.e & 16) == 0) {
                return Integer.MAX_VALUE;
            }
            return oqVar.b[4];
        }
    }
}
