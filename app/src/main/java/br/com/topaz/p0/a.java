package br.com.topaz.p0;

import android.content.Context;
import br.com.topaz.f1.h;
import br.com.topaz.f1.i;
import br.com.topaz.f1.m;
import br.com.topaz.f1.r;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.StartCallback;
import br.com.topaz.heartbeat.WebsocketServer;
import br.com.topaz.heartbeat.crypto.FileDecryption;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.AntiTamperWrapper;
import br.com.topaz.heartbeat.wrapper.FridaWrapper;
import br.com.topaz.heartbeat.wrapper.RootGiskWrapper;
import br.com.topaz.i.t;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.o0.k;
import br.com.topaz.p0.d;
import br.com.topaz.v.g;

/* JADX INFO: loaded from: classes2.dex */
public class a implements d {
    private final d.a a;
    private final Context b;

    @Override // br.com.topaz.p0.d
    public void b() {
    }

    @Override // br.com.topaz.p0.d
    public void c() {
    }

    public void d() {
        this.a.c();
    }

    public void a(String str) {
        this.a.b(str);
    }

    public void a() {
        this.a.a();
    }

    public a(Context context, StartCallback startCallback) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        v vVar = new v();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        i iVar = new i();
        p pVarA = q.a(context);
        c cVar = new c(context, pVarA);
        FileDecryption fileDecryption = new FileDecryption();
        OFDException oFDException = new OFDException(pVarA);
        br.com.topaz.w0.e eVar = new br.com.topaz.w0.e(context, oFDException);
        br.com.topaz.r.b bVar = new br.com.topaz.r.b(context);
        br.com.topaz.q0.a aVarA = br.com.topaz.q0.a.a();
        br.com.topaz.x.a aVarA2 = br.com.topaz.x.c.a();
        m mVar = new m(context);
        h hVar = new h();
        br.com.topaz.e1.b bVar2 = new br.com.topaz.e1.b(context, oFDException);
        br.com.topaz.q.a aVar = new br.com.topaz.q.a(context, oFDException);
        br.com.topaz.m.b bVar3 = new br.com.topaz.m.b(context);
        br.com.topaz.f1.e eVar2 = new br.com.topaz.f1.e();
        h0 h0Var = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
        br.com.topaz.j0.e eVar3 = new br.com.topaz.j0.e(context, pVarA, bVar2, oFDException, h0Var);
        k kVar = new k(new h0(context, midCryptImpl, bVarA, iVar, oFDException));
        f fVar = new f(kVar, pVarA, eVar);
        br.com.topaz.m.c cVar2 = new br.com.topaz.m.c(aVarA2, bVar3, pVarA, h0Var, oFDException, eVar2);
        br.com.topaz.o0.d dVar = new br.com.topaz.o0.d();
        br.com.topaz.x0.b bVar4 = new br.com.topaz.x0.b(context, oFDException);
        br.com.topaz.w0.a aVar2 = new br.com.topaz.w0.a(context, aVarA2, pVarA, h0Var, oFDException);
        br.com.topaz.s.b bVar5 = new br.com.topaz.s.b(pVarA, new br.com.topaz.n.b(midCryptImpl, bVarA));
        t tVar = new t(aVarA2, pVarA, oFDException, kVar, vVar);
        br.com.topaz.r0.a aVar3 = new br.com.topaz.r0.a(aVarA2, pVarA, h0Var, oFDException, kVar, vVar);
        br.com.topaz.l.a aVar4 = new br.com.topaz.l.a(aVarA2, vVar, kVar, fileDecryption, eVar, fVar, h0Var, dVar, midCryptImpl, aVar, pVarA, bVar5, tVar);
        br.com.topaz.n0.b bVar6 = new br.com.topaz.n0.b(new FridaWrapper(), h0Var, oFDException);
        br.com.topaz.n0.e eVar4 = new br.com.topaz.n0.e(new RootGiskWrapper(), h0Var, oFDException);
        br.com.topaz.j.c cVar3 = new br.com.topaz.j.c(context.getApplicationContext(), aVarA2, pVarA, br.com.topaz.j.d.a(pVarA), oFDException);
        this.a = new e(context, this, aVarA2, cVar, pVarA, h0Var, eVar, bVar, aVarA, mVar, hVar, aVar, cVar2, dVar, eVar2, vVar, startCallback, eVar3, bVar4, aVar4, bVar6, eVar4, new br.com.topaz.v.e(pVarA, new g(aVarA2, pVarA, midCryptImpl, bVarA, eVar2, h0Var, dVar), h0Var), aVar2, new br.com.topaz.g.c(pVarA, h0Var), oFDException, cVar3, new br.com.topaz.e.b(aVarA2, context, new AntiTamperWrapper(), pVarA, oFDException), aVar3, new br.com.topaz.e0.k(), new br.com.topaz.a0.a().a(context), new WebsocketServer(context), br.com.topaz.f1.a.a(context), new br.com.topaz.h1.b(context, oFDException));
        this.b = context;
        r.a(context);
    }
}
