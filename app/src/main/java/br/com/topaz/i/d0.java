package br.com.topaz.i;

import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes2.dex */
public class d0 extends br.com.topaz.f1.n {
    private static d0 g;
    protected br.com.topaz.o.g0 f;

    @Override // br.com.topaz.f1.n
    public boolean d() {
        try {
            u uVarH = this.f.l().h();
            g.a(System.currentTimeMillis() + (((long) uVarH.y()) * ((long) uVarH.x())));
            g.a(uVarH.y());
            return super.d();
        } catch (Exception unused) {
            OFDException.a("263");
            return false;
        }
    }

    public static d0 a(Runnable runnable, br.com.topaz.o.g0 g0Var) {
        try {
            if (g == null) {
                g = new d0(runnable, g0Var);
            }
        } catch (Exception unused) {
            OFDException.a("269");
        }
        return g;
    }

    private d0(Runnable runnable, br.com.topaz.o.g0 g0Var) {
        super(runnable);
        this.f = g0Var;
    }
}
