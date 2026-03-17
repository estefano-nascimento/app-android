package br.com.topaz.g1;

import br.com.topaz.f0.e;
import br.com.topaz.o.a0;
import br.com.topaz.o.c0;
import br.com.topaz.o.g0;
import br.com.topaz.o.y;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class a extends br.com.topaz.d1.a {
    private InterfaceC0103a b;
    private g0 c;
    private y d;
    private e e;

    /* JADX INFO: renamed from: br.com.topaz.g1.a$a, reason: collision with other inner class name */
    public interface InterfaceC0103a {
        void a(List<c0> list, y yVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        List<a0> listJ = this.c.j();
        List<c0> arrayList = new ArrayList<>();
        for (a0 a0Var : listJ) {
            if (a0Var.b().equals(this.d.a())) {
                arrayList = this.e.a(a0Var.a(), this.d);
            }
        }
        this.b.a(arrayList, this.d);
    }

    public void a(InterfaceC0103a interfaceC0103a) {
        this.b = interfaceC0103a;
    }

    public a(br.com.topaz.x.a aVar, g0 g0Var, y yVar, e eVar) {
        super(aVar);
        this.c = g0Var;
        this.d = yVar;
        this.e = eVar;
    }
}
