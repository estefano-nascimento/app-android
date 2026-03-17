package br.com.topaz.a0;

import br.com.topaz.a0.d;
import br.com.topaz.f1.m;
import br.com.topaz.o.g0;
import br.com.topaz.w.i;

/* JADX INFO: loaded from: classes2.dex */
public class b implements d.a {
    private final g0 a;
    private final d b;
    private final br.com.topaz.c.b c;
    private final m d;
    private final i e;
    private c f;
    private long g;

    public void b() {
        try {
            a();
            if (this.c.a(24) && this.d.a() && this.f.f()) {
                this.b.a(this);
                this.g = System.currentTimeMillis();
                this.b.a();
            }
        } catch (Exception unused) {
        }
    }

    @Override // br.com.topaz.a0.d.a
    public void a(int i) {
        if (i == 0) {
            return;
        }
        try {
            br.com.topaz.o.m mVar = new br.com.topaz.o.m();
            mVar.a("6", "FG");
            mVar.a("1", Long.valueOf(this.g));
            mVar.a("2", Integer.valueOf(i));
            this.e.b(mVar);
        } catch (Exception unused) {
        }
    }

    private void a() {
        try {
            this.f = this.a.l().A();
        } catch (Exception unused) {
            this.f = new c();
        }
    }

    public b(g0 g0Var, br.com.topaz.c.b bVar, m mVar, i iVar, d dVar) {
        this.a = g0Var;
        this.c = bVar;
        this.d = mVar;
        this.e = iVar;
        this.b = dVar;
    }
}
