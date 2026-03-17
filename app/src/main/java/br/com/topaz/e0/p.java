package br.com.topaz.e0;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.l;

/* JADX INFO: loaded from: classes2.dex */
public class p extends br.com.topaz.d1.a {
    private final g0 b;
    private final OFDException c;
    private final br.com.topaz.o0.l d;

    class a implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            p.this.b.f(bArr);
        }

        a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            c cVarB = this.b.l().b();
            if (cVarB.c() && cVarB.d()) {
                this.d.h(this.b.l().p0(), new a());
            }
        } catch (Exception e) {
            this.c.b(e, "293");
        }
    }

    public p(br.com.topaz.x.a aVar, g0 g0Var, OFDException oFDException, br.com.topaz.o0.l lVar) {
        super(aVar);
        this.b = g0Var;
        this.c = oFDException;
        this.d = lVar;
    }
}
