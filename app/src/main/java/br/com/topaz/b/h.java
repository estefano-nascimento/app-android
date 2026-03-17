package br.com.topaz.b;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o0.l;

/* JADX INFO: loaded from: classes2.dex */
public class h extends br.com.topaz.d1.a {
    private final g0 b;
    private final OFDException c;
    private final l d;

    class a implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            h.this.b.d(bArr);
        }

        a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            e eVarA = this.b.l().a();
            if (eVarA.d() && eVarA.e()) {
                this.d.e(this.b.l().p0(), new a());
            }
        } catch (Exception e) {
            this.c.b(e, "237");
        }
    }

    public h(br.com.topaz.x.a aVar, g0 g0Var, OFDException oFDException, l lVar) {
        super(aVar);
        this.b = g0Var;
        this.c = oFDException;
        this.d = lVar;
    }
}
