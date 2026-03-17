package br.com.topaz.m0;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.q.e;

/* JADX INFO: loaded from: classes2.dex */
public class d extends br.com.topaz.d1.a {
    private final OFDException b;
    private final g0 c;
    private final PreferenceStorage d;
    private final e e;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            c cVarR = this.c.l().R();
            if (cVarR.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (this.d.e0() + ((long) cVarR.b()) > jCurrentTimeMillis) {
                    return;
                }
                a aVarU = this.e.u();
                if (aVarU == null) {
                    if (this.d.J() + ((long) cVarR.a()) > jCurrentTimeMillis) {
                        return;
                    }
                    this.d.q();
                } else {
                    this.d.r(jCurrentTimeMillis);
                    aVarU.a(jCurrentTimeMillis);
                    this.d.a(aVarU);
                }
            }
        } catch (Exception e) {
            this.b.b(e, "299");
        }
    }

    public d(br.com.topaz.x.a aVar, OFDException oFDException, g0 g0Var, PreferenceStorage preferenceStorage, e eVar) {
        super(aVar);
        this.b = oFDException;
        this.c = g0Var;
        this.d = preferenceStorage;
        this.e = eVar;
    }
}
