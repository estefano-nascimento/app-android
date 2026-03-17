package br.com.topaz.i;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o0.l;

/* JADX INFO: loaded from: classes2.dex */
public class t extends br.com.topaz.d1.a {
    private final br.com.topaz.o.g0 b;
    private final OFDException c;
    private final br.com.topaz.o0.l d;
    private final br.com.topaz.f1.u e;

    class a implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            if (bArr.length > 0) {
                t.this.b.n(bArr);
            }
        }

        a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.o.g gVarL = this.b.l();
            if (gVarL.h().D()) {
                StringBuilder sb = new StringBuilder();
                sb.append(gVarL.p0());
                sb.append(this.e.a(198));
                this.d.a(sb.toString(), new a());
            }
        } catch (Exception e) {
            this.c.b(e, "252");
        }
    }

    public t(br.com.topaz.x.a aVar, br.com.topaz.o.g0 g0Var, OFDException oFDException, br.com.topaz.o0.l lVar, br.com.topaz.f1.u uVar) {
        super(aVar);
        this.b = g0Var;
        this.c = oFDException;
        this.d = lVar;
        this.e = uVar;
    }
}
