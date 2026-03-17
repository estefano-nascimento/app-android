package br.com.topaz.i;

import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes6.dex */
class g {
    private final OFDException a;
    private final br.com.topaz.o.g0 b;
    private br.com.topaz.o.g c;

    public boolean b() {
        if (a()) {
            return this.c.h().D() || this.c.N().e();
        }
        return false;
    }

    private boolean a() {
        try {
            this.c = this.b.l();
            return true;
        } catch (Exception e) {
            this.a.b(e, "307");
            return false;
        }
    }

    public g(br.com.topaz.o.g0 g0Var, OFDException oFDException) {
        this.a = oFDException;
        this.b = g0Var;
    }
}
