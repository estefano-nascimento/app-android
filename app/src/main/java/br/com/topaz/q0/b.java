package br.com.topaz.q0;

import br.com.topaz.f1.h;
import br.com.topaz.f1.m;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.q0.a;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class b extends br.com.topaz.d1.a {
    private InterfaceC0128b b;
    private br.com.topaz.q0.a c;
    private g0 d;
    private m e;
    private h f;
    private br.com.topaz.q.a g;
    private OFDException h;

    /* JADX INFO: renamed from: br.com.topaz.q0.b$b, reason: collision with other inner class name */
    public interface InterfaceC0128b {
        void a(String str);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            if (!this.d.l().A0()) {
                this.c.b();
                return;
            }
            if (this.e.c()) {
                for (String str : this.d.l().Y()) {
                    if (this.f.a(str)) {
                        this.c.a(str, new a());
                    }
                }
            }
        } catch (IOException | JSONException e) {
            this.h.b(e, "012");
        }
    }

    class a implements a.b {
        @Override // br.com.topaz.q0.a.b
        public void a(String str) {
            if (b.this.g.j()) {
                b.this.b.a(str);
            }
        }

        a() {
        }
    }

    public b(br.com.topaz.x.a aVar, InterfaceC0128b interfaceC0128b, br.com.topaz.q0.a aVar2, g0 g0Var, m mVar, h hVar, br.com.topaz.q.a aVar3) {
        super(aVar);
        this.b = interfaceC0128b;
        this.c = aVar2;
        this.d = g0Var;
        this.e = mVar;
        this.f = hVar;
        this.g = aVar3;
        this.h = new OFDException(this.d);
    }
}
