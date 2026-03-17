package br.com.topaz.v;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes2.dex */
public class e implements d {
    private g0 a;
    private g b;
    private PreferenceStorage c;

    @Override // br.com.topaz.v.d
    public void start() {
        try {
            f fVarU = this.a.l().u();
            if (fVarU.i()) {
                long jQ = this.c.Q();
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                if (jCurrentTimeMillis - jQ > fVarU.c()) {
                    this.b.a();
                    this.c.B(jCurrentTimeMillis);
                }
            }
        } catch (Exception unused) {
        }
    }

    public e(g0 g0Var, g gVar, PreferenceStorage preferenceStorage) {
        this.a = g0Var;
        this.b = gVar;
        this.c = preferenceStorage;
    }
}
