package br.com.topaz.heartbeat.token;

import br.com.topaz.b1.g;
import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.token.c;
import br.com.topaz.heartbeat.token.e;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class b extends br.com.topaz.d1.a {
    private c b;
    private g0 c;
    private m d;
    private MidCryptImpl e;
    private e f;
    private br.com.topaz.b1.g g;
    private br.com.topaz.heartbeat.token.c h;
    private OFDException i;
    private u j;

    public interface c {
        void onFailure(int i);

        void onSuccess();
    }

    class a implements g.b {

        /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.b$a$a, reason: collision with other inner class name */
        class C0109a implements c.b {
            @Override // br.com.topaz.heartbeat.token.c.b
            public void onSuccess() {
                b.this.b.onSuccess();
            }

            @Override // br.com.topaz.heartbeat.token.c.b
            public void onFailure(int i) {
                b.this.b.onFailure(i);
            }

            C0109a() {
            }
        }

        @Override // br.com.topaz.b1.g.b
        public void onSuccess() {
            b.this.h.a(new C0109a());
            b.this.h.a();
        }

        @Override // br.com.topaz.b1.g.b
        public void onFailure(int i) {
            b.this.b.onFailure(i);
        }

        a() {
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.b$b, reason: collision with other inner class name */
    class C0110b implements e.b {

        /* JADX INFO: renamed from: br.com.topaz.heartbeat.token.b$b$a */
        class a implements c.b {
            @Override // br.com.topaz.heartbeat.token.c.b
            public void onSuccess() {
                b.this.b.onSuccess();
            }

            @Override // br.com.topaz.heartbeat.token.c.b
            public void onFailure(int i) {
                b.this.b.onFailure(i);
            }

            a() {
            }
        }

        @Override // br.com.topaz.heartbeat.token.e.b
        public void onSuccess() {
            b.this.h.a(new a());
            b.this.h.a();
        }

        @Override // br.com.topaz.heartbeat.token.e.b
        public void onFailure(int i) {
            b.this.b.onFailure(i);
        }

        C0110b() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.c1.c cVarJ0 = this.c.l().j0();
            if (cVarJ0.l()) {
                if (new br.com.topaz.c1.b(this.j).a(this.e.b(new String(this.c.e(this.e.a(this.d.a().getBytes()))), cVarJ0.f())).e().isEmpty()) {
                    throw new NoSuchMethodException();
                }
                this.g.a(new a());
                this.g.a();
            }
        } catch (IOException | NoSuchMethodException | JSONException unused) {
            this.f.a(new C0110b());
            this.f.a();
        } catch (NullPointerException e) {
            this.i.b(e, "048");
            this.b.onFailure(103);
        }
    }

    public void a(c cVar) {
        this.b = cVar;
    }

    public b(br.com.topaz.x.a aVar, m mVar, g0 g0Var, MidCryptImpl midCryptImpl, e eVar, br.com.topaz.b1.g gVar, br.com.topaz.heartbeat.token.c cVar, OFDException oFDException, u uVar) {
        super(aVar);
        this.d = mVar;
        this.c = g0Var;
        this.e = midCryptImpl;
        this.f = eVar;
        this.g = gVar;
        this.h = cVar;
        this.i = oFDException;
        this.j = uVar;
    }
}
