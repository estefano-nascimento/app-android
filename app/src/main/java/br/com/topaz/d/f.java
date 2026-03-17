package br.com.topaz.d;

import android.content.Context;
import br.com.topaz.d.e;
import br.com.topaz.d.g;
import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.o.y;
import br.com.topaz.w.b;
import br.com.topaz.w.o;

/* JADX INFO: loaded from: classes6.dex */
public class f implements e.a, o.c, b.a, g.b {
    private final Context a;
    private final e b;
    private final g0 c;
    private final br.com.topaz.g1.c d;
    private final OFDException e;
    private final u f;

    @Override // br.com.topaz.w.o.c
    public void e() {
        this.b.c();
    }

    @Override // br.com.topaz.d.g.b
    public void b(m mVar) {
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.o.c
    public void b() {
        this.b.b();
    }

    @Override // br.com.topaz.d.e.a
    public void a(y yVar) {
        synchronized (this) {
            g gVar = new g(br.com.topaz.x.c.a(), this.c, yVar, this.d, this.e, this.f);
            gVar.a(this);
            gVar.a();
        }
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public f(Context context, e eVar, g0 g0Var, br.com.topaz.g1.c cVar, OFDException oFDException, u uVar) {
        this.a = context;
        this.b = eVar;
        this.c = g0Var;
        this.d = cVar;
        this.e = oFDException;
        this.f = uVar;
    }
}
