package br.com.topaz.a1;

import android.content.Context;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.l;
import br.com.topaz.w.o;

/* JADX INFO: loaded from: classes6.dex */
public class f implements o.c, b.a {
    private Context a;
    private l b;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    public void a(Object obj) {
        m mVar = new m();
        mVar.a("6", "METRICS");
        mVar.a("7", obj);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a(this.b);
        oVarB.a();
    }

    public f(Context context, l lVar) {
        this.a = context;
        this.b = lVar;
    }
}
