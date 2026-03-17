package br.com.topaz.f0;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class c extends br.com.topaz.d1.a {
    private br.com.topaz.l0.c b;
    private br.com.topaz.l0.a c;
    private List<br.com.topaz.k0.f> d;
    private OFDException e;
    private u f;
    private a g;
    private br.com.topaz.k0.c h;
    private g0 i;

    public interface a {
        void b(m mVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        if (this.b.b() || this.h.a()) {
            return;
        }
        this.b.c();
        this.d = this.h.a(this.c.a());
        try {
            if (this.d.size() <= this.i.l().L().a()) {
                Iterator<br.com.topaz.k0.f> it = this.d.iterator();
                while (it.hasNext()) {
                    a(this.c.d(it.next().g()));
                }
                this.b.d();
            }
        } catch (IOException | JSONException e) {
            e.printStackTrace();
        }
    }

    public void a(a aVar) {
        this.g = aVar;
    }

    private void a(br.com.topaz.k0.f fVar) {
        m mVar = new m();
        String strG = fVar.g();
        br.com.topaz.l0.d dVarA = br.com.topaz.l0.d.a(fVar, this.e);
        this.b.a(strG, dVarA);
        mVar.a(strG, dVarA);
        mVar.a("6", this.f.a(122));
        this.g.b(mVar);
    }

    public c(br.com.topaz.x.a aVar, br.com.topaz.l0.c cVar, br.com.topaz.l0.a aVar2, OFDException oFDException, u uVar, br.com.topaz.k0.c cVar2, g0 g0Var) {
        super(aVar);
        this.b = cVar;
        this.c = aVar2;
        this.e = oFDException;
        this.f = uVar;
        this.h = cVar2;
        this.i = g0Var;
    }
}
