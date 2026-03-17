package br.com.topaz.heartbeat.sensors;

import br.com.topaz.heartbeat.sensors.g;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class f extends br.com.topaz.d1.a {
    private g0 b;
    private a c;
    private OFDException d;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            g gVarE0 = this.b.l().e0();
            if (!gVarE0.e() || gVarE0.c() <= 0) {
                return;
            }
            this.c.c();
            for (g.a aVar : gVarE0.b()) {
                if (a(aVar)) {
                    this.c.a(aVar.a(), gVarE0.c(), aVar.b(), aVar.c());
                }
            }
        } catch (IOException | JSONException e) {
            this.d.b(e, "030");
        }
    }

    private boolean a(g.a aVar) {
        return (aVar.a() == 0 || aVar.b() == 0 || aVar.c() == 0) ? false : true;
    }

    public f(br.com.topaz.x.a aVar, g0 g0Var, a aVar2) {
        super(aVar);
        this.b = g0Var;
        this.c = aVar2;
        this.d = new OFDException(g0Var);
    }
}
