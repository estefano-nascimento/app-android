package br.com.topaz.a0;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.r.d;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class d extends br.com.topaz.d1.a {
    protected static final AtomicBoolean n = new AtomicBoolean();
    protected c b;
    private final PreferenceStorage c;
    private final br.com.topaz.r.d d;
    private final CountDownLatch e;
    private final g0 f;
    private final OFDException g;
    private final br.com.topaz.r.a h;
    private final List<br.com.topaz.r.c> i;
    private a j;
    private int k;
    private long l;
    private final d.a m;

    public interface a {
        void a(int i);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        AtomicBoolean atomicBoolean;
        try {
            try {
                atomicBoolean = n;
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
                this.d.b(this.m);
                atomicBoolean = n;
            } catch (Exception e) {
                this.g.b(e, "295");
                this.d.b(this.m);
                atomicBoolean = n;
            }
            if (!atomicBoolean.getAndSet(true)) {
                g();
                boolean zBooleanValue = this.h.f().booleanValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.b.f() && !zBooleanValue && this.c.X() + ((long) this.b.d()) <= jCurrentTimeMillis && this.d.a(this.m)) {
                    this.c.x(jCurrentTimeMillis);
                    if (this.e.await(this.b.e(), TimeUnit.MILLISECONDS) || this.i.size() >= this.b.b()) {
                        d();
                    }
                    a aVar = this.j;
                    if (aVar != null) {
                        aVar.a(this.k);
                    }
                    this.d.b(this.m);
                    atomicBoolean.set(false);
                    return;
                }
            }
            this.d.b(this.m);
            atomicBoolean.set(false);
        } catch (Throwable th) {
            this.d.b(this.m);
            n.set(false);
            throw th;
        }
    }

    boolean f() {
        br.com.topaz.r.c cVar = this.i.get(0);
        for (br.com.topaz.r.c cVar2 : this.i) {
            if (!Arrays.equals(cVar.b(), cVar2.b()) || !Arrays.equals(cVar.c(), cVar2.c()) || cVar.a() != cVar2.a()) {
                return false;
            }
        }
        return true;
    }

    int b(boolean[] zArr) {
        int i = 0;
        for (boolean z : zArr) {
            if (z) {
                i++;
            }
        }
        return i;
    }

    public void a(a aVar) {
        this.j = aVar;
    }

    private int h() {
        Iterator<br.com.topaz.r.c> it = this.i.iterator();
        int iMax = 0;
        while (it.hasNext()) {
            iMax = Math.max(iMax, b(it.next().c()));
        }
        return iMax;
    }

    private void g() {
        try {
            this.b = this.f.l().A();
        } catch (Exception unused) {
            this.b = new c();
        }
    }

    private void d() {
        int iH = h();
        boolean zC = c();
        if (iH == 0) {
            this.k |= 1;
        }
        if (iH == 1) {
            this.k |= 4;
        }
        if (!zC) {
            this.k |= 8;
        }
        if (f()) {
            this.k |= 2;
        }
    }

    private boolean c() {
        Iterator<br.com.topaz.r.c> it = this.i.iterator();
        while (it.hasNext()) {
            if (a(it.next().b())) {
                return true;
            }
        }
        return false;
    }

    private boolean a(boolean[] zArr) {
        for (boolean z : zArr) {
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(br.com.topaz.r.c cVar) {
        try {
            if (cVar.a() < this.b.a()) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis > this.l + ((long) this.b.c())) {
                this.i.add(cVar);
                this.l = jCurrentTimeMillis;
            }
            if (this.i.size() >= this.b.a()) {
                this.e.countDown();
            }
        } catch (Exception unused) {
        }
    }

    public d(br.com.topaz.x.a aVar, g0 g0Var, PreferenceStorage preferenceStorage, OFDException oFDException, br.com.topaz.r.a aVar2, br.com.topaz.r.d dVar) {
        super(aVar);
        this.b = new c();
        this.e = new CountDownLatch(1);
        this.i = new ArrayList();
        this.l = 0L;
        this.m = new d.a() { // from class: br.com.topaz.a0.d$$ExternalSyntheticLambda0
            @Override // br.com.topaz.r.d.a
            public final void a(br.com.topaz.r.c cVar) {
                this.f$0.a(cVar);
            }
        };
        this.f = g0Var;
        this.d = dVar;
        this.c = preferenceStorage;
        this.g = oFDException;
        this.h = aVar2;
    }
}
