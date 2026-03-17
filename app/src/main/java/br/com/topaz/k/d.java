package br.com.topaz.k;

import br.com.topaz.f1.u;
import br.com.topaz.k.a;
import br.com.topaz.o.g;
import br.com.topaz.p0.b;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends br.com.topaz.d1.a {
    private String b;
    private g c;
    private g d;
    private br.com.topaz.p0.b e;

    @Override // br.com.topaz.d1.b
    public void run() {
        List<a.b> listA = this.d.k().a();
        if (d()) {
            this.e.a(b.a.ClientEvent, this.b, listA.get(0).b());
        }
        if (c()) {
            this.e.a(this.b);
        }
    }

    private boolean d() {
        if (!this.d.k().b() || this.d.k().a().isEmpty()) {
            return false;
        }
        if (this.c != null) {
            return !r0.k().a(this.d.k().a());
        }
        return true;
    }

    private boolean c() {
        a aVarK = this.d.k();
        return !aVarK.b() || aVarK.a().isEmpty();
    }

    public d(br.com.topaz.x.a aVar, g gVar, g gVar2, br.com.topaz.p0.b bVar, u uVar) {
        super(aVar);
        this.c = gVar;
        this.d = gVar2;
        this.e = bVar;
        this.b = uVar.a(84);
    }
}
