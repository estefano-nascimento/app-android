package br.com.topaz.t0;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: loaded from: classes2.dex */
public class g extends br.com.topaz.d1.a {
    private g0 b;
    private c c;
    private br.com.topaz.u0.a d;
    private int[] e;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            f fVarD0 = this.b.l().d0();
            if (fVarD0.e()) {
                for (int i : this.e) {
                    this.c.a(FirebaseAnalytics.Event.LOGIN, new d(this.b.l(), this.c, this.d), i, fVarD0.a(), fVarD0.b());
                }
            }
        } catch (Exception e) {
            new OFDException(this.b).b(e, "100");
        }
    }

    public g(br.com.topaz.x.a aVar, g0 g0Var, c cVar, br.com.topaz.u0.a aVar2) {
        super(aVar);
        this.e = new int[]{1, 2, 10};
        this.b = g0Var;
        this.c = cVar;
        this.d = aVar2;
    }
}
