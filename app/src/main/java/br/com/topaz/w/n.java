package br.com.topaz.w;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.c;
import java.io.IOException;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class n extends br.com.topaz.d1.a {
    private br.com.topaz.o.h b;
    private b c;
    private br.com.topaz.i1.b d;
    private br.com.topaz.o0.c e;
    private g0 f;
    private Map<String, br.com.topaz.q.d> g;
    private br.com.topaz.q.e h;
    private br.com.topaz.r.a i;
    private br.com.topaz.w0.d j;
    private MidCrypt k;

    interface b {
        void c();

        void d();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.o.g gVarL = this.f.l();
            if (gVarL.t0() && c()) {
                this.b.b(this.d.d());
                this.b.c(this.d.c());
                this.b.i("M4.31.0.1579451");
                this.b.d("30");
                br.com.topaz.o.h hVar = this.b;
                StringBuilder sb = new StringBuilder("A");
                sb.append(this.h.j());
                hVar.h(sb.toString());
                this.b.b(this.h.I());
                this.b.a(Boolean.valueOf(a("root_path")).booleanValue());
                this.b.e(this.i.b());
                this.b.g(this.i.e());
                this.e.a(gVarL.D(), this.k.b(this.b.a()), gVarL.s0(), new a());
            }
        } catch (IOException | JSONException e) {
            new OFDException(this.f).b(e, "017");
        }
    }

    public void a(b bVar) {
        this.c = bVar;
    }

    class a implements c.a {
        @Override // br.com.topaz.o0.c.a
        public void onSuccess() {
            n.this.c.c();
        }

        @Override // br.com.topaz.o0.c.a
        public void a() {
            n.this.c.d();
        }

        a() {
        }
    }

    private boolean c() {
        return !this.f.l().b0() || this.j.g();
    }

    private String a(String str) {
        try {
            return this.g.get(str).a();
        } catch (NullPointerException e) {
            new OFDException(this.f).b(e, "017");
            return "";
        }
    }

    public n(br.com.topaz.x.a aVar, br.com.topaz.o.h hVar, br.com.topaz.i1.b bVar, br.com.topaz.o0.c cVar, g0 g0Var, Map<String, br.com.topaz.q.d> map, br.com.topaz.q.e eVar, br.com.topaz.r.a aVar2, br.com.topaz.w0.d dVar, MidCrypt midCrypt) {
        super(aVar);
        this.b = hVar;
        this.d = bVar;
        this.e = cVar;
        this.f = g0Var;
        this.g = map;
        this.h = eVar;
        this.i = aVar2;
        this.j = dVar;
        this.k = midCrypt;
    }
}
