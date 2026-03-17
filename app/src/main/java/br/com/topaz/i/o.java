package br.com.topaz.i;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class o extends br.com.topaz.d1.a {
    private final OFDException b;
    private final br.com.topaz.o.g0 c;
    private final br.com.topaz.w.b d;
    private final br.com.topaz.w.o e;
    private final br.com.topaz.f1.i f;
    private final br.com.topaz.f1.u g;
    private final br.com.topaz.n.b h;
    private final k i;
    protected List<j> j;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            u uVarH = this.c.l().h();
            if (uVarH.D()) {
                n nVarA = this.i.a();
                List<v> listA = this.c.k().a();
                i iVarC = c();
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (l lVar : nVarA) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(lVar.c());
                    sb.append("|");
                    sb.append(lVar.a());
                    String strD = this.f.d(sb.toString().getBytes(StandardCharsets.UTF_8));
                    if (a(iVarC, strD, lVar, jCurrentTimeMillis - ((long) uVarH.c()), uVarH)) {
                        a(listA, lVar, iVarC, strD, uVarH);
                    }
                }
                if (this.j.isEmpty()) {
                    return;
                }
                int iF = uVarH.f();
                int size = this.j.size();
                if (size > iF) {
                    this.j = this.j.subList(size - iF, size);
                }
                a(iVarC);
                d();
            }
        } catch (Exception e) {
            this.b.b(e, "251");
        }
    }

    void d() {
        this.e.a(new a());
        this.d.a(new b.a() { // from class: br.com.topaz.i.o$$ExternalSyntheticLambda0
            @Override // br.com.topaz.w.b.a
            public final void a(br.com.topaz.o.m mVar) {
                this.f$0.b(mVar);
            }
        });
        this.d.a();
    }

    protected i c() {
        try {
            byte[] bArrF = this.c.f("ofd_ch_cache");
            if (bArrF != null) {
                return (i) br.com.topaz.f1.l.a(this.h.a(bArrF), i.class);
            }
        } catch (Exception e) {
            this.b.b(e, "254");
        }
        return new i();
    }

    void a(List<v> list, l lVar, i iVar, String str, u uVar) {
        for (v vVar : list) {
            if (a(vVar, lVar)) {
                j jVarA = a(lVar, vVar, uVar);
                iVar.a(str, uVar.b());
                this.j.add(jVarA);
                return;
            }
        }
    }

    protected void a(i iVar) {
        try {
            this.c.b("ofd_ch_cache", this.h.a(br.com.topaz.f1.l.a(iVar)));
        } catch (Exception e) {
            this.b.b(e, "255");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(br.com.topaz.o.m mVar) {
        try {
            mVar.a("6", this.g.a(199));
            mVar.a("7", this.j);
            this.e.a();
        } catch (Exception e) {
            this.b.b(e, "253");
        }
    }

    private boolean a(v vVar, l lVar) {
        return !vVar.f() && (vVar.a() & 1) == 1 && (lVar.b().intValue() == vVar.c() || vVar.c() == 0) && this.g.a(vVar.b(), lVar.c());
    }

    private boolean a(i iVar, String str, l lVar, long j, u uVar) {
        return !iVar.contains(str) && lVar.a().longValue() > j && lVar.d().longValue() != 0 && lVar.d().longValue() - lVar.a().longValue() >= ((long) uVar.g());
    }

    private j a(l lVar, v vVar, u uVar) {
        j jVar = new j();
        jVar.c(vVar.d());
        if (uVar.H()) {
            jVar.b(lVar.c());
        }
        jVar.a(this.f.d(lVar.c().getBytes(StandardCharsets.UTF_8)));
        jVar.a(lVar.b());
        jVar.a(lVar.a());
        jVar.b(lVar.d());
        return jVar;
    }

    class a implements o.c {
        @Override // br.com.topaz.w.o.c
        public void b() {
        }

        @Override // br.com.topaz.w.o.c
        public void e() {
        }

        a() {
        }
    }

    public o(br.com.topaz.x.a aVar, OFDException oFDException, br.com.topaz.o.g0 g0Var, br.com.topaz.w.b bVar, br.com.topaz.w.o oVar, br.com.topaz.f1.i iVar, br.com.topaz.f1.u uVar, br.com.topaz.n.b bVar2, k kVar) {
        super(aVar);
        this.j = new ArrayList();
        this.b = oFDException;
        this.c = g0Var;
        this.d = bVar;
        this.e = oVar;
        this.f = iVar;
        this.g = uVar;
        this.h = bVar2;
        this.i = kVar;
    }
}
