package br.com.topaz.p0;

import android.content.Context;
import android.content.pm.Signature;
import br.com.topaz.e0.k;
import br.com.topaz.f1.a;
import br.com.topaz.f1.h;
import br.com.topaz.f1.m;
import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.StartCallback;
import br.com.topaz.heartbeat.WebsocketServer;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.websocket.WebSocketStructure;
import br.com.topaz.heartbeat.wrapper.SignatureWrapper;
import br.com.topaz.i.e0;
import br.com.topaz.i.p;
import br.com.topaz.l.a;
import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.o.w;
import br.com.topaz.p0.b;
import br.com.topaz.p0.d;
import br.com.topaz.q0.b;
import br.com.topaz.s.i;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes2.dex */
public class e implements d.a, o.c, b.InterfaceC0128b, b.a {
    private final br.com.topaz.w0.a A;
    private final br.com.topaz.e.b B;
    private final br.com.topaz.r0.a C;
    private final k D;
    private final br.com.topaz.a0.b E;
    private final br.com.topaz.f1.a F;
    private final WebsocketServer G;
    private final br.com.topaz.h1.b H;
    private final br.com.topaz.n0.a a;
    private final br.com.topaz.n0.d b;
    private final br.com.topaz.g.c c;
    private final br.com.topaz.j.c d;
    private final Context e;
    private final br.com.topaz.p0.d f;
    private final br.com.topaz.x.a g;
    private final br.com.topaz.p0.b h;
    private final g0 i;
    private final PreferenceStorage j;
    private final br.com.topaz.w0.d k;
    private final br.com.topaz.r.a l;
    private final OFDException m;
    private final br.com.topaz.q0.a n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final m f24o;
    private final h p;
    private final br.com.topaz.q.a q;
    private final br.com.topaz.m.c r;
    private final br.com.topaz.o0.d s;
    private final br.com.topaz.f1.e t;
    private final u u;
    private final StartCallback v;
    private final br.com.topaz.j0.e w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final br.com.topaz.x0.e f25x;
    private final br.com.topaz.l.a y;
    private final br.com.topaz.v.d z;

    public void o() {
        new br.com.topaz.b1.d(br.com.topaz.x.c.a(), this.i, this.j, this.s, this.t, this.m).a();
    }

    public void m() {
        Context context = this.e;
        br.com.topaz.s0.a.b(context, br.com.topaz.heartbeat.sensors.a.a(context)).a();
    }

    public void l() {
        new br.com.topaz.q0.b(this.g, this, this.n, this.i, this.f24o, this.p, this.q).a();
    }

    public void h() {
        this.r.a();
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
        this.f.c();
    }

    @Override // br.com.topaz.p0.d.a
    public void c() {
        g gVarL;
        try {
            gVarL = this.i.l();
        } catch (Exception unused) {
            gVarL = null;
        }
        if (gVarL == null || e(gVarL)) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.j.e(jCurrentTimeMillis);
            try {
                this.y.a(new c(jCurrentTimeMillis, gVarL));
                this.y.j();
            } catch (Exception unused2) {
            }
        }
    }

    @Override // br.com.topaz.p0.d.a
    public void b(String str) {
        this.l.h();
        this.j.g(str);
        this.j.A(System.currentTimeMillis());
        this.y.a(new a());
        this.y.a();
    }

    public void b(br.com.topaz.o.m mVar) {
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.e, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.o.c
    public void b() {
        this.f.b();
    }

    @Override // br.com.topaz.q0.b.InterfaceC0128b
    public void a(String str) {
        br.com.topaz.o.m mVar = new br.com.topaz.o.m();
        mVar.a("6", "SC");
        mVar.a("screenshotPath", str);
        b(mVar);
    }

    @Override // br.com.topaz.w.b.a
    public void a(br.com.topaz.o.m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.e, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    @Override // br.com.topaz.p0.d.a
    public void a() {
        this.y.a(new b());
        this.y.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        try {
            new e0(this.e).b();
        } catch (Exception e) {
            this.m.b(e, "278");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k() {
        br.com.topaz.a0.b bVar = this.E;
        if (bVar != null) {
            bVar.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j(g gVar) {
        try {
            if (gVar.i0().f()) {
                new br.com.topaz.b1.b(this.e, this.m, gVar.i0()).a();
            }
        } catch (Exception e) {
            this.m.b(e, "222");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void j() {
        try {
            new br.com.topaz.b.d(this.e, this.m, this.i).a();
        } catch (Exception e) {
            this.m.b(e, "212");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean i() {
        return this.h.b() == b.EnumC0126b.WorkManager && this.h.a() == 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(g gVar) {
        try {
            if (gVar.X().h()) {
                new br.com.topaz.y0.e(this.e).a(gVar);
            }
        } catch (Exception e) {
            this.m.b(e, "097");
        }
        try {
            br.com.topaz.x.a aVar = this.g;
            g0 g0Var = this.i;
            new br.com.topaz.t0.g(aVar, g0Var, br.com.topaz.t0.c.a(this.e, g0Var), br.com.topaz.u0.b.a(this.e)).a();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h(g gVar) {
        try {
            if (gVar.p().a()) {
                new i().a(this.e, i.b);
            }
        } catch (Exception e) {
            this.m.b(e, "173");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean g(g gVar) {
        if (this.h.b() == b.EnumC0126b.NoScheduler) {
            return false;
        }
        c(gVar.m0());
        d(gVar.x());
        d(gVar);
        a((g) null, gVar);
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        this.A.a();
    }

    private boolean f(g gVar) {
        return gVar.w0() && (!gVar.x0() || this.k.g());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i) {
        if (i == 1001) {
            h();
            f();
        }
    }

    private void f() {
        if (this.i.t()) {
            g gVarL = this.i.l();
            if (!gVarL.C0() || gVarL.g0() == null || gVarL.g0().isEmpty()) {
                return;
            }
            br.com.topaz.x0.e cVar = gVarL.D0() ? new br.com.topaz.x0.c(new SignatureWrapper(), this.e, this.m) : this.f25x;
            Signature[] signatureArrA = cVar.a();
            if (signatureArrA == null || cVar.a(signatureArrA, gVarL.g0())) {
                return;
            }
            br.com.topaz.o.m mVar = new br.com.topaz.o.m();
            mVar.a("6", "SIG");
            ArrayList arrayList = new ArrayList();
            for (Signature signature : signatureArrA) {
                arrayList.add(cVar.a(signature));
            }
            if (cVar instanceof br.com.topaz.x0.c) {
                for (Signature signature2 : this.f25x.a()) {
                    arrayList.add(this.f25x.a(signature2));
                }
            }
            mVar.a("sl", arrayList);
            b(mVar);
        }
    }

    private boolean e(g gVar) {
        return !gVar.q() || this.k.g();
    }

    private void e(int i) {
        this.h.a(b.a.ScanApps, "protector-scan", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(g gVar) {
        if (f(gVar)) {
            e(gVar.P());
        } else {
            this.h.a("protector-scan");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i) {
        if (i != 0) {
            this.h.a(b.a.Event, "heartbeat-event", i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        try {
            this.C.a();
        } catch (Exception e) {
            this.m.b(e, "259");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(br.com.topaz.o.g r3) {
        /*
            r2 = this;
            int r3 = r3.l0()
            r0 = r3 & 1
            if (r0 <= 0) goto L23
            br.com.topaz.q.a r0 = r2.q
            java.lang.String r0 = r0.b()
            br.com.topaz.heartbeat.data.PreferenceStorage r1 = r2.j
            java.lang.String r1 = r1.f()
            if (r0 == 0) goto L23
            boolean r1 = r0.equals(r1)
            if (r1 != 0) goto L23
            br.com.topaz.heartbeat.data.PreferenceStorage r1 = r2.j
            r1.b(r0)
            r0 = 1
            goto L24
        L23:
            r0 = 0
        L24:
            r3 = r3 & 2
            if (r3 <= 0) goto L3c
            br.com.topaz.heartbeat.data.PreferenceStorage r3 = r2.j
            java.lang.String r3 = r3.f0()
            java.lang.String r1 = "4.31.0.1579451"
            boolean r3 = r1.equals(r3)
            if (r3 != 0) goto L3c
            br.com.topaz.heartbeat.data.PreferenceStorage r3 = r2.j
            r3.c(r1)
            goto L3e
        L3c:
            if (r0 == 0) goto L41
        L3e:
            r2.c()
        L41:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: br.com.topaz.p0.e.c(br.com.topaz.o.g):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c(int i) {
        this.h.a(b.a.Update, "ofb-hb-update-files", i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(g gVar) {
        long jA = gVar.T().a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.j.v() + (jA * 1000) > jCurrentTimeMillis) {
            return;
        }
        this.j.t(jCurrentTimeMillis);
        if (gVar.T().b()) {
            this.b.g();
        }
        if (gVar.T().c()) {
            this.b.d();
        }
        if (gVar.T().f()) {
            this.b.a();
        }
        if (gVar.T().g()) {
            this.b.c();
        }
        if (gVar.T().h()) {
            this.b.f();
        }
        if (gVar.T().d()) {
            this.b.b();
        }
        if (gVar.T().e()) {
            this.b.e();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b(int i) {
        StartCallback startCallback = this.v;
        if (startCallback != null) {
            startCallback.innerOnSuccess(i);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g gVar, g gVar2) {
        new br.com.topaz.k.d(this.g, gVar, gVar2, this.h, this.u).a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g gVar, int i) {
        long jB;
        int iA0;
        w wVarN0 = this.j.n0();
        long jM0 = gVar.m0();
        long jP = gVar.P();
        long jX = gVar.x();
        try {
            jB = gVar.k().a().get(0).b();
        } catch (Exception unused) {
            jB = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        if (jM0 > 0 && i != 1001 && jCurrentTimeMillis > wVarN0.d() + jM0) {
            br.com.topaz.v0.b.a(this.e.getApplicationContext());
            wVarN0.d(jCurrentTimeMillis);
        }
        if (jP > 0 && f(gVar) && jCurrentTimeMillis > wVarN0.c() + jP) {
            new br.com.topaz.a.d().a(this.e.getApplicationContext());
            wVarN0.c(jCurrentTimeMillis);
        }
        if (gVar.k().b() && jB > 0 && jCurrentTimeMillis > wVarN0.a() + jB) {
            new br.com.topaz.k.b().a(this.e.getApplicationContext());
            wVarN0.a(jCurrentTimeMillis);
        }
        if (jX > 0 && jCurrentTimeMillis > wVarN0.b() + jX && (iA0 = gVar.a0()) != 2 && (iA0 != 1 || i != 1001)) {
            new br.com.topaz.v0.a().a(this.e.getApplicationContext());
            wVarN0.b(jCurrentTimeMillis);
        }
        this.j.a(wVarN0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(g gVar) {
        long jA = gVar.C().a();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.j.i0() + (jA * 1000) > jCurrentTimeMillis) {
            return;
        }
        this.j.s(jCurrentTimeMillis);
        if (gVar.C().d()) {
            this.a.b();
        }
        if (gVar.C().c()) {
            this.a.a(gVar.C().b());
        }
        if (gVar.C().e()) {
            this.a.a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(WebSocketStructure webSocketStructure) {
        if (!webSocketStructure.h()) {
            this.F.e();
            return;
        }
        this.G.a();
        this.F.a(webSocketStructure.a());
        this.F.a(new d(webSocketStructure));
    }

    class a implements a.g {
        @Override // br.com.topaz.l.a.g
        public void onFailure(int i) {
            e.this.j.e(System.currentTimeMillis());
            e.this.a(i);
        }

        @Override // br.com.topaz.l.a.g
        public void a(g gVar, int i) {
            e.this.b(i);
            e.this.D.a(e.this.e);
            e.this.B.a();
            e.this.d.c();
            e.this.l();
            e.this.m();
            e.this.o();
            e.this.a(gVar.H());
            e.this.g();
            e.this.c.e();
            e.this.w.c();
            e.this.k();
            int iA0 = gVar.a0();
            if (iA0 == 2 || (iA0 == 1 && i == 1001)) {
                br.com.topaz.o.m mVar = new br.com.topaz.o.m();
                mVar.a("6", "START");
                e.this.b(mVar);
            }
            try {
                e.this.f(i);
            } catch (Exception e) {
                e.this.m.b(e, "190");
            }
            if (i == 1001) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                e.this.j.e(jCurrentTimeMillis);
                e.this.j.C(jCurrentTimeMillis);
            }
            if (i != 1001 && e.this.h.b() == b.EnumC0126b.NoScheduler) {
                e.this.a(gVar, i);
            }
            if (e.this.i()) {
                e.this.g(gVar);
            }
            if (gVar.u().i()) {
                e.this.z.start();
            }
            e.this.a(gVar);
            e.this.b(gVar);
            if (i != 1001) {
                e.this.c(gVar);
            }
            e.this.i(gVar);
            e.this.h(gVar);
            e.this.j();
            e.this.j(gVar);
            e.this.d();
            br.com.topaz.h0.e.a(e.this.e).d();
            new p().a(e.this.e);
            e.this.n();
            new br.com.topaz.m0.b().a(e.this.e);
            WebSocketStructure webSocketStructureQ0 = gVar.q0();
            e.this.a(webSocketStructureQ0);
            e.this.H.a(webSocketStructureQ0, e.this.G);
        }

        a() {
        }
    }

    class b implements a.g {
        @Override // br.com.topaz.l.a.g
        public void onFailure(int i) {
            e.this.m.b(null, "002");
        }

        @Override // br.com.topaz.l.a.g
        public void a(g gVar, int i) {
            e.this.g(gVar);
            e.this.a(gVar.H());
            try {
                e.this.f(i);
            } catch (Exception unused) {
            }
            e.this.w.b();
        }

        b() {
        }
    }

    class d implements a.InterfaceC0102a {
        final /* synthetic */ WebSocketStructure a;

        @Override // br.com.topaz.f1.a.InterfaceC0102a
        public void b() {
            if (this.a.j()) {
                return;
            }
            e.this.G.b();
        }

        @Override // br.com.topaz.f1.a.InterfaceC0102a
        public void a() {
            e.this.G.a();
        }

        d(WebSocketStructure webSocketStructure) {
            this.a = webSocketStructure;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(br.com.topaz.c0.e eVar) {
        new br.com.topaz.c0.c(this.e, eVar, this.m).a();
    }

    class c implements a.g {
        final /* synthetic */ long a;
        final /* synthetic */ g b;

        @Override // br.com.topaz.l.a.g
        public void onFailure(int i) {
        }

        @Override // br.com.topaz.l.a.g
        public void a(g gVar, int i) {
            if (i == 1001) {
                e.this.j.C(this.a);
                e.this.w.b();
                if (e.this.h.b() != b.EnumC0126b.NoScheduler) {
                    int iX = gVar.x();
                    if (iX == 0) {
                        e.this.h.a("heartbeat-event");
                    } else {
                        g gVar2 = this.b;
                        if (gVar2 == null || gVar2.b(gVar)) {
                            e.this.d(iX);
                        }
                    }
                    g gVar3 = this.b;
                    if (gVar3 == null || gVar3.a(gVar)) {
                        e.this.c(gVar.m0());
                    }
                    e.this.d(gVar);
                    e.this.a(this.b, gVar);
                }
                try {
                    e.this.f(i);
                } catch (Exception e) {
                    e.this.m.b(e, "Erro");
                }
            }
        }

        c(long j, g gVar) {
            this.a = j;
            this.b = gVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        StartCallback startCallback = this.v;
        if (startCallback != null) {
            startCallback.innerOnFailure(i);
        }
    }

    public e(Context context, br.com.topaz.p0.d dVar, br.com.topaz.x.a aVar, br.com.topaz.p0.b bVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.w0.d dVar2, br.com.topaz.r.a aVar2, br.com.topaz.q0.a aVar3, m mVar, h hVar, br.com.topaz.q.a aVar4, br.com.topaz.m.c cVar, br.com.topaz.o0.d dVar3, br.com.topaz.f1.e eVar, u uVar, StartCallback startCallback, br.com.topaz.j0.e eVar2, br.com.topaz.x0.e eVar3, br.com.topaz.l.a aVar5, br.com.topaz.n0.a aVar6, br.com.topaz.n0.d dVar4, br.com.topaz.v.d dVar5, br.com.topaz.w0.a aVar7, br.com.topaz.g.c cVar2, OFDException oFDException, br.com.topaz.j.c cVar3, br.com.topaz.e.b bVar2, br.com.topaz.r0.a aVar8, k kVar, br.com.topaz.a0.b bVar3, WebsocketServer websocketServer, br.com.topaz.f1.a aVar9, br.com.topaz.h1.b bVar4) {
        this.e = context;
        this.f = dVar;
        this.g = aVar;
        this.h = bVar;
        this.i = g0Var;
        this.j = preferenceStorage;
        this.k = dVar2;
        this.l = aVar2;
        this.m = oFDException;
        this.n = aVar3;
        this.f24o = mVar;
        this.p = hVar;
        this.q = aVar4;
        this.r = cVar;
        this.s = dVar3;
        this.t = eVar;
        this.u = uVar;
        this.v = startCallback;
        this.w = eVar2;
        this.f25x = eVar3;
        this.y = aVar5;
        this.a = aVar6;
        this.b = dVar4;
        this.z = dVar5;
        this.A = aVar7;
        this.c = cVar2;
        this.d = cVar3;
        this.B = bVar2;
        this.C = aVar8;
        this.D = kVar;
        this.E = bVar3;
        this.G = websocketServer;
        this.F = aVar9;
        this.H = bVar4;
    }
}
