package br.com.topaz.d;

import br.com.topaz.f1.l;
import br.com.topaz.f1.u;
import br.com.topaz.g1.c;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.o.y;
import java.io.IOException;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class g extends br.com.topaz.d1.a {
    private static LinkedList<y> h = new LinkedList<>();
    private g0 b;
    private y c;
    private br.com.topaz.g1.c d;
    private OFDException e;
    private b f;
    private u g;

    public interface b {
        void b(m mVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (this.b.l().d().c() && a(this.c)) {
                h.addLast(this.c);
                this.d.a(this.c, new a());
            }
            c();
        } catch (IOException | JSONException e) {
            this.e.b(e, "015");
        }
    }

    public void a(b bVar) {
        this.f = bVar;
    }

    private void c() {
        while (h.size() > 10) {
            h.removeFirst();
        }
    }

    private boolean a(y yVar) {
        return h.isEmpty() || !h.contains(yVar);
    }

    class a implements c.a {
        @Override // br.com.topaz.g1.c.a
        public void a(List<String> list) {
            String strA = l.a(list);
            m mVar = new m();
            mVar.a(g.this.g.a(6), strA);
            mVar.a(g.this.g.a(7), g.this.c.d());
            mVar.a(g.this.g.a(8), g.this.c.b());
            mVar.a("6", "ASMS");
            g.this.f.b(mVar);
        }

        a() {
        }
    }

    public g(br.com.topaz.x.a aVar, g0 g0Var, y yVar, br.com.topaz.g1.c cVar, OFDException oFDException, u uVar) {
        super(aVar);
        this.b = g0Var;
        this.c = yVar;
        this.d = cVar;
        this.e = oFDException;
        this.g = uVar;
    }
}
