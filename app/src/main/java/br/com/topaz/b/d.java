package br.com.topaz.b;

import android.content.Context;
import android.view.accessibility.AccessibilityManager;
import br.com.topaz.b.f;
import br.com.topaz.f1.i;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.h0;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private final Context a;
    private final OFDException b;
    private final g0 c;

    public void a() {
        try {
            final e eVarA = this.c.l().a();
            if (eVarA.d()) {
                h0 h0Var = new h0(this.a, new MidCryptImpl(), br.com.topaz.i1.c.a(this.a), new i(), this.b);
                final br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, new m());
                f.a aVar = new f.a() { // from class: br.com.topaz.b.d$$ExternalSyntheticLambda0
                    @Override // br.com.topaz.b.f.a
                    public final void a(List list) {
                        this.f$0.a(eVarA, bVarA, list);
                    }
                };
                final f fVar = new f(br.com.topaz.x.c.a(), (AccessibilityManager) this.a.getSystemService("accessibility"), this.b, h0Var, eVarA, this.a.getPackageManager(), new v());
                fVar.a(aVar);
                c.a(new Runnable() { // from class: br.com.topaz.b.d$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        fVar.run();
                    }
                }, eVarA).d();
            }
        } catch (Exception e) {
            this.b.b(e, "213");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(List list, m mVar) {
        mVar.a("6", "APE");
        mVar.a("7", list);
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(new a());
        oVarB.run();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void a(e eVar, br.com.topaz.w.b bVar, List list) {
        if (list.isEmpty()) {
            return;
        }
        final ArrayList arrayList = new ArrayList();
        HashMap<String, String> mapR = this.c.r();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            b bVar2 = (b) it.next();
            br.com.topaz.k0.f fVarD = new br.com.topaz.l0.a(this.a, this.b).d(bVar2.a());
            br.com.topaz.l0.d dVarA = br.com.topaz.l0.d.a(fVarD, this.b);
            if (eVar.e() && this.c.w()) {
                if (mapR.isEmpty()) {
                    mapR = this.c.r();
                }
                String str = mapR.get(bVar2.a());
                if (str == null || (!str.equals(new br.com.topaz.k0.a(this.b).b(fVarD.i())) && !str.equals("*"))) {
                }
            }
            arrayList.add(new br.com.topaz.b.a(bVar2.a(), dVarA.h(), dVarA.j(), dVarA.e(), dVarA.c(), dVarA.g(), dVarA.b(), dVarA.f(), dVarA.d(), dVarA.k(), dVarA.a(), dVarA.i(), dVarA.l()));
        }
        if (arrayList.isEmpty()) {
            return;
        }
        bVar.a(new b.a() { // from class: br.com.topaz.b.d$$ExternalSyntheticLambda2
            @Override // br.com.topaz.w.b.a
            public final void a(m mVar) {
                this.f$0.a(arrayList, mVar);
            }
        });
        bVar.run();
    }

    public d(Context context, OFDException oFDException, g0 g0Var) {
        this.a = context;
        this.b = oFDException;
        this.c = g0Var;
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
}
