package br.com.topaz.w;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.e0;

/* JADX INFO: loaded from: classes6.dex */
public class g extends br.com.topaz.d1.a {
    private final Context b;
    private final br.com.topaz.o.m c;
    private final br.com.topaz.o.h d;
    private final d e;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            new h(this.b, this.e, a.a(this.b, this.c), a.a(this.b, this.d)).a();
            new br.com.topaz.heartbeat.sensors.e(this.b).a();
            if (this.c.e()) {
                a.c(this.b, this.c).a();
                br.com.topaz.j.b.a(this.b.getApplicationContext());
                br.com.topaz.h0.e.a(this.b).d();
                new br.com.topaz.a.d().a(this.b.getApplicationContext());
                new br.com.topaz.s.i().a(this.b, br.com.topaz.s.i.c);
                br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(this.b);
                OFDException oFDException = new OFDException(pVarA);
                new br.com.topaz.b.d(this.b.getApplicationContext(), oFDException, pVarA).a();
                a(oFDException);
                c();
            }
            new br.com.topaz.i.p().a(this.b);
            new br.com.topaz.m0.b().a(this.b);
        } catch (Error | Exception unused) {
            OFDException.a("298");
        }
    }

    private void c() {
        br.com.topaz.a0.b bVarA = new br.com.topaz.a0.a().a(this.b);
        if (bVarA != null) {
            bVarA.b();
        }
    }

    private void a(OFDException oFDException) {
        try {
            new e0(this.b).b();
        } catch (Exception e) {
            oFDException.b(e, "280");
        }
    }

    public g(br.com.topaz.x.a aVar, Context context, br.com.topaz.o.m mVar, br.com.topaz.o.h hVar, d dVar) {
        super(aVar);
        this.b = context;
        this.c = mVar;
        this.d = hVar;
        this.e = dVar;
    }
}
