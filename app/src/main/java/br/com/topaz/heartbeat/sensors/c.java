package br.com.topaz.heartbeat.sensors;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import java.util.HashMap;

/* JADX INFO: loaded from: classes6.dex */
public class c extends br.com.topaz.d1.a {
    private g0 b;
    private br.com.topaz.w0.d c;
    private g d;
    private OFDException e;
    private br.com.topaz.heartbeat.sensors.a f;
    private a g;

    interface a {
        void b(m mVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        HashMap map;
        HashMap map2;
        synchronized (this) {
            try {
                map = new HashMap(this.f.a());
                map2 = new HashMap(this.f.b());
                this.f.d();
                this.d = this.b.l().e0();
            } catch (Exception e) {
                this.e.b(e, "030");
            }
            if (!map.isEmpty() && c()) {
                m mVar = new m();
                mVar.a("6", "SN");
                mVar.a("7", map);
                mVar.a("8", map2);
                this.g.b(mVar);
            }
        }
    }

    public void a(a aVar) {
        this.g = aVar;
    }

    private boolean c() {
        return !this.d.d() || this.c.g();
    }

    public c(br.com.topaz.x.a aVar, g0 g0Var, br.com.topaz.w0.d dVar, br.com.topaz.heartbeat.sensors.a aVar2) {
        super(aVar);
        this.b = g0Var;
        this.c = dVar;
        this.e = new OFDException(g0Var);
        this.f = aVar2;
    }
}
