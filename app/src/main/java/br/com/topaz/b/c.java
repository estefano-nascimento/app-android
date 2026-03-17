package br.com.topaz.b;

import br.com.topaz.f1.n;

/* JADX INFO: loaded from: classes2.dex */
public class c extends n {
    private static c g;
    private final e f;

    @Override // br.com.topaz.f1.n
    public boolean d() {
        g.a(System.currentTimeMillis() + (((long) this.f.c()) * ((long) this.f.b())));
        g.a(this.f.c());
        return super.d();
    }

    public static c a(Runnable runnable, e eVar) {
        if (g == null) {
            g = new c(runnable, eVar);
        }
        return g;
    }

    private c(Runnable runnable, e eVar) {
        super(runnable);
        this.f = eVar;
    }
}
