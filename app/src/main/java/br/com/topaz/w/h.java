package br.com.topaz.w;

import android.content.Context;
import br.com.topaz.w.b;
import br.com.topaz.w.d;
import br.com.topaz.w.n;
import br.com.topaz.w.o;

/* JADX INFO: loaded from: classes6.dex */
public class h implements d.a, o.c, n.b, b.a {
    private Context a;
    private d b;
    private b c;
    private n d;

    @Override // br.com.topaz.w.o.c
    public void e() {
        this.b.a();
    }

    @Override // br.com.topaz.w.n.b
    public void d() {
        this.b.d();
    }

    @Override // br.com.topaz.w.n.b
    public void c() {
        this.b.c();
    }

    @Override // br.com.topaz.w.o.c
    public void b() {
        this.b.b();
    }

    @Override // br.com.topaz.w.b.a
    public void a(br.com.topaz.o.m mVar) {
        o oVarB = a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    @Override // br.com.topaz.w.d.a
    public void a() {
        this.c.a();
        this.d.a();
    }

    public h(Context context, d dVar, b bVar, n nVar) {
        this.a = context;
        this.b = dVar;
        this.c = bVar;
        this.d = nVar;
        bVar.a(this);
        this.d.a(this);
    }
}
