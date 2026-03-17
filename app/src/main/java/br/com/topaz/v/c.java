package br.com.topaz.v;

import br.com.topaz.o.g0;

/* JADX INFO: loaded from: classes2.dex */
public class c implements b {
    private g0 a;

    @Override // br.com.topaz.v.b
    public void a(h hVar) {
        try {
            f fVarU = this.a.l().u();
            if (!fVarU.i() || fVarU.a().contains(hVar.a())) {
                return;
            }
            if (fVarU.b().size() == 0 || fVarU.b().contains(hVar.a())) {
                this.a.a(hVar);
            }
        } catch (Exception unused) {
        }
    }

    public c(g0 g0Var) {
        this.a = g0Var;
    }
}
