package br.com.topaz.h0;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class c extends br.com.topaz.d1.a {
    private final br.com.topaz.q.e b;
    private final o c;
    private final br.com.topaz.w.b d;
    private final br.com.topaz.h0.b e;
    private final OFDException f;
    private final ReentrantLock g;
    private final u h;
    private final PreferenceStorage i;
    private final br.com.topaz.q.a j;
    protected long k;
    protected d l;
    protected br.com.topaz.h0.a m;
    private final o.c n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    protected final b.a f8o;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (this.e.e() && this.j.j()) {
                this.d.a(this.f8o);
                this.c.a(this.n);
                c();
                if (g()) {
                    this.d.a();
                }
            }
        } catch (Exception e) {
            this.f.b(e, "210");
        }
    }

    protected String d() {
        if (this.m.c() != null && this.e.d()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            long jLongValue = this.m.a().longValue();
            if (this.e.a() == 0 || this.e.a() > jCurrentTimeMillis - jLongValue) {
                return this.m.c();
            }
        }
        return "";
    }

    protected void c() {
        try {
            br.com.topaz.h0.a aVarR = this.i.R();
            if (aVarR == null) {
                aVarR = new br.com.topaz.h0.a();
            }
            this.m = aVarR;
        } catch (Exception e) {
            this.m = new br.com.topaz.h0.a();
            this.f.b(e, "234");
        }
    }

    private boolean g() {
        boolean zF = f();
        String strD = d();
        try {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            this.g.lock();
            a(jCurrentTimeMillis);
            a(strD);
            boolean z = false;
            if (this.l.b() ^ zF) {
                if (zF) {
                    d dVar = new d();
                    this.l = dVar;
                    dVar.a(true);
                    this.l.a(jCurrentTimeMillis);
                    this.l.a(this.m.b());
                    if (!strD.isEmpty()) {
                        this.l.a(strD);
                    }
                } else {
                    this.l.a(false);
                    this.l.b(jCurrentTimeMillis);
                }
                z = true;
            }
            return z;
        } finally {
            this.g.unlock();
        }
    }

    private boolean f() {
        return this.b.D() || this.b.E();
    }

    private void a(String str) {
        if (str.isEmpty() || this.l.a() == null || this.l.a().equals(str)) {
            return;
        }
        this.l.a(false);
    }

    class b implements b.a {
        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            try {
                try {
                    c.this.g.lock();
                    d dVar = new d(c.this.l);
                    mVar.a("6", c.this.h.a(196));
                    mVar.a("7", dVar);
                    c.this.g.unlock();
                    c.this.c.a();
                } catch (Throwable th) {
                    c.this.g.unlock();
                    throw th;
                }
            } catch (Exception e) {
                c.this.f.b(e, "211");
            }
        }

        b() {
        }
    }

    private void a(long j) {
        long j2 = this.k;
        if (j2 != 0) {
            br.com.topaz.h0.b bVar = this.e;
            if (j >= (j2 + (((long) bVar.b()) * ((long) bVar.c()))) / 1000) {
                this.l.a(false);
            }
        }
        this.k = j * 1000;
    }

    class a implements o.c {
        @Override // br.com.topaz.w.o.c
        public void b() {
        }

        @Override // br.com.topaz.w.o.c
        public void e() {
        }

        a() {
        }
    }

    public c(br.com.topaz.x.a aVar, br.com.topaz.q.e eVar, o oVar, br.com.topaz.w.b bVar, br.com.topaz.h0.b bVar2, OFDException oFDException, u uVar, PreferenceStorage preferenceStorage, br.com.topaz.q.a aVar2) {
        super(aVar);
        this.g = new ReentrantLock();
        this.k = 0L;
        this.l = new d();
        this.n = new a();
        this.f8o = new b();
        this.b = eVar;
        this.c = oVar;
        this.d = bVar;
        this.e = bVar2;
        this.f = oFDException;
        this.h = uVar;
        this.i = preferenceStorage;
        this.j = aVar2;
    }
}
