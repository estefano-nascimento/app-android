package br.com.topaz.f;

import android.content.Context;
import br.com.topaz.f.h;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class e implements o.c, b.a {
    private Context a;
    private h b;
    private c c;
    private m d;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public void a() {
        this.b.a(new a());
        this.b.a();
    }

    class a implements h.b {
        @Override // br.com.topaz.f.h.b
        public void a(List<b> list) {
            e.this.d = new m();
            e.this.d.a("6", "BGP");
            e.this.d.a("event", e.this.c.a(list));
            br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(e.this.a, e.this.d);
            bVarA.a(e.this);
            bVarA.a();
        }

        a() {
        }
    }

    public e(Context context, h hVar, c cVar) {
        this.a = context;
        this.b = hVar;
        this.c = cVar;
    }
}
