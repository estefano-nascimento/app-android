package br.com.topaz.s;

import android.content.Context;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.DollyScannerWrapper;
import br.com.topaz.o.m;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.s.j;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class i implements j.b {
    public static int b = 0;
    public static int c = 1;
    private Context a;

    @Override // br.com.topaz.s.j.b
    public void a(List<h> list) {
        m mVar = new m();
        mVar.a("6", "DLS");
        mVar.a("7", list);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(new a());
        bVarA.a();
    }

    public void a(Context context, int i) {
        this.a = context;
        p pVarA = q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        try {
            br.com.topaz.o.g gVarL = pVarA.l();
            br.com.topaz.n.b bVar = new br.com.topaz.n.b(new MidCryptImpl(), br.com.topaz.i1.c.a(context));
            if (!gVarL.p().a()) {
                new b(pVarA, bVar).b();
                return;
            }
            j jVar = new j(br.com.topaz.x.c.a(), pVarA, oFDException, new b(pVarA, bVar), new f(new DollyScannerWrapper(), oFDException, new v()), i);
            jVar.a(this);
            jVar.a();
        } catch (Exception e) {
            oFDException.b(e, "178");
        }
    }

    class a implements b.a {

        /* JADX INFO: renamed from: br.com.topaz.s.i$a$a, reason: collision with other inner class name */
        class C0132a implements o.c {
            @Override // br.com.topaz.w.o.c
            public void b() {
            }

            @Override // br.com.topaz.w.o.c
            public void e() {
            }

            C0132a() {
            }
        }

        @Override // br.com.topaz.w.b.a
        public void a(m mVar) {
            o oVarB = br.com.topaz.w.a.b(i.this.a, mVar);
            oVarB.a(new C0132a());
            oVarB.a();
        }

        a() {
        }
    }
}
