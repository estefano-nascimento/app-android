package br.com.topaz.i0;

import br.com.topaz.q.e;
import br.com.topaz.q.f;

/* JADX INFO: loaded from: classes6.dex */
public class b implements a {
    private br.com.topaz.i1.b a;
    private br.com.topaz.r.a b;
    private e c;
    private f d;
    private br.com.topaz.q.b e;

    @Override // br.com.topaz.i0.a
    public String a(int i) {
        return b(i);
    }

    private String c() {
        return (Boolean.parseBoolean(this.d.a()) || Boolean.parseBoolean(this.e.a())) ? "true" : String.valueOf(this.c.F());
    }

    private String b(int i) {
        switch (i) {
            case 8001:
                return a();
            case 8002:
                return b();
            case 8003:
                return Boolean.toString(this.c.I());
            case 8004:
                return c();
            case 8005:
                return "4.31.0.1579451";
            default:
                return "";
        }
    }

    private String b() {
        if (this.b.b().isEmpty() || this.b.e().isEmpty() || this.b.i().isEmpty() || this.b.a().isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.b());
        sb.append(",");
        sb.append(this.b.e());
        sb.append(",");
        sb.append(this.b.i());
        sb.append(",");
        sb.append(this.b.a());
        return sb.toString();
    }

    private String a() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.d());
        sb.append("|");
        sb.append(this.a.c());
        return sb.toString();
    }

    public b(br.com.topaz.i1.b bVar, br.com.topaz.r.a aVar, e eVar, f fVar, br.com.topaz.q.b bVar2) {
        this.a = bVar;
        this.b = aVar;
        this.c = eVar;
        this.d = fVar;
        this.e = bVar2;
    }
}
