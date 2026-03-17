package br.com.topaz.w;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.r;
import br.com.topaz.o.d0;
import br.com.topaz.o.e0;
import br.com.topaz.o.g0;
import br.com.topaz.o.i0;
import br.com.topaz.o.s;
import com.dynatrace.android.agent.events.eventsapi.EventMetricsAggregator;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class b extends br.com.topaz.d1.a {
    private final br.com.topaz.o.m b;
    private final br.com.topaz.i1.b c;
    private final g0 d;
    private final PreferenceStorage e;
    private final br.com.topaz.w0.d f;
    private final Map<String, br.com.topaz.q.d> g;
    private final br.com.topaz.q.e h;
    private final String i;
    private final br.com.topaz.r.a j;
    private final OFDException k;
    private final br.com.topaz.f1.e l;
    private final br.com.topaz.e1.b m;
    private final br.com.topaz.q.a n;

    /* JADX INFO: renamed from: o */
    private final br.com.topaz.f1.o f27o;
    private final br.com.topaz.u.b p;
    private final br.com.topaz.p.c q;
    private final d0 r;
    private final e0 s;
    private a t;
    private br.com.topaz.o.g u;

    public interface a {
        void a(br.com.topaz.o.m mVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            this.u = this.d.l();
        } catch (IOException | JSONException e) {
            this.k.b(e, "042");
        }
        try {
            this.b.o(i());
            this.b.p(j());
            this.b.k(g());
            this.b.c(this.h.i());
            this.b.n(h());
            this.b.z(this.i);
            this.b.y(EventMetricsAggregator.OS_NAME);
            this.b.a(this.n.g());
            this.b.E(this.f.h());
            this.b.j(this.f.q());
            this.b.i(this.f.d());
            this.b.w(this.f.j());
            this.b.A(this.f.e());
            this.b.l(this.f.l());
            this.b.g(this.f.n());
            this.b.x(this.f.c());
            this.b.D(this.f.m());
            this.b.F(this.f.f());
            this.b.s("4.31.0.1579451");
            this.b.r(a("hardwareSerial"));
            this.b.c(Boolean.parseBoolean(a("root_path")));
            this.b.e(Boolean.parseBoolean(a("su_command")));
            this.b.h(f());
            this.b.m(this.j.g());
            this.b.q(a("galaxyHardwareSerial"));
            this.b.G(this.f.i());
            this.b.d(this.h.F());
            this.b.B(this.f27o.a());
            this.b.e(this.h.h());
            this.b.d(this.h.g());
            this.b.g(this.h.x());
            this.b.d(this.h.l());
            this.b.h(this.h.y());
            this.b.e(this.h.m());
            this.b.a(this.m.b());
            this.b.f(this.f.k());
            this.b.u(this.h.o());
            this.b.f(this.h.B());
            this.b.a(this.n.a());
            this.b.a(this.n.c());
            this.b.b(this.n.d());
            this.b.c(d());
            this.b.t(this.h.n());
            this.b.C(this.h.w());
            this.b.v(this.h.p());
            if (this.u.B().d()) {
                this.b.f(k());
            }
            if (this.u.B().e()) {
                this.b.g(l());
            }
            this.b.a(new s(this.e.u(), this.e.a0(), this.e.x()));
            if (!this.r.a()) {
                this.b.a(this.r);
            }
            if (this.u.i().e()) {
                this.b.c(this.f.b());
                this.b.d(this.f.p());
            }
            if (this.u.g().d()) {
                this.b.c(this.f.a(this.u.g()));
            }
            if (this.u.W().d()) {
                this.b.h(this.f.a());
            }
            if (this.u.f().c()) {
                this.b.b(this.e.k0().c());
            }
            if (this.u.t() && (this.b.c().equals("PI") || this.b.c().equals("START") || this.b.c().equals("AC") || this.b.e())) {
                this.b.b(Integer.valueOf(this.j.c() ? 2 : 1));
            }
            this.b.a(new i0(this.e.Y(), this.e.b0(), this.n.b()));
            if (this.b.e() || this.b.c().equals("METRICS") || this.b.c().equals("AC")) {
                this.b.f(this.e.i());
            }
            if (this.u.o().a() && (this.b.e() || this.b.c().equals("START") || this.b.c().equals("PI"))) {
                this.b.g(this.h.H());
                this.b.b(this.h.A());
            }
            if (this.u.s().c()) {
                this.b.e(this.p.a());
            }
            if (this.u.m().a()) {
                Boolean boolValueOf = Boolean.valueOf(this.q.b());
                Boolean boolValueOf2 = Boolean.valueOf(this.q.a());
                if (boolValueOf.booleanValue() || boolValueOf2.booleanValue()) {
                    this.b.a(new br.com.topaz.p.a(boolValueOf.booleanValue() ? Boolean.TRUE : null, boolValueOf2.booleanValue() ? Boolean.TRUE : null));
                }
            }
            this.b.a(this.j.f().booleanValue() ? Boolean.TRUE : null);
            if ((this.b.e() || this.b.c().equals("HB")) && this.e.r0() != 0) {
                this.b.c(Long.valueOf(this.e.r0()));
            }
            m();
            if (this.b.e() || this.b.c().equals("START") || this.b.c().equals("APE")) {
                this.b.a(this.h.C());
            }
            if (this.b.e() || this.b.c().equals("HB") || this.b.c().equals("START")) {
                this.b.a(this.e.K());
                this.b.a(c());
            }
            this.b.b(this.s.a());
            this.b.a(this.s.b());
        } catch (Exception e2) {
            this.k.b(e2, "088");
        }
        a aVar = this.t;
        if (aVar != null) {
            aVar.a(this.b);
        }
    }

    public void m() {
        br.com.topaz.e0.l lVarA;
        br.com.topaz.e0.g gVarA;
        br.com.topaz.e0.a aVarA;
        try {
            if (this.b.e() || this.b.c().equals("START") || this.b.c().equals("HB")) {
                this.b.a(this.e.s0().a(this.u.r()));
                if (this.u.b().c() && (aVarA = new br.com.topaz.e0.b(this.e, this.u.b()).a()) != null && aVarA.b() != 0) {
                    this.b.a(aVarA.a());
                }
                if (this.u.E().c() && (gVarA = new br.com.topaz.e0.h(this.e, this.u.E()).a()) != null && gVarA.b()) {
                    this.b.b(Long.valueOf(gVarA.a()));
                }
                if (!this.u.k0().f() || (lVarA = new br.com.topaz.e0.m(this.e, this.u.k0()).a()) == null || lVarA.b() == 0) {
                    return;
                }
                this.b.a(lVarA);
            }
        } catch (Exception unused) {
        }
    }

    public List<Map<String, String>> l() {
        try {
            return this.d.v();
        } catch (Exception e) {
            this.k.b(e, "157");
            return null;
        }
    }

    public void a(a aVar) {
        this.t = aVar;
    }

    private List<Map<String, String>> k() {
        try {
            List<Map<String, String>> listB = this.c.b();
            int iB = this.u.B().b();
            return listB.size() > iB ? listB.subList(listB.size() - iB, listB.size()) : listB;
        } catch (Exception e) {
            this.k.b(e, "137");
            return new ArrayList();
        }
    }

    private String j() {
        try {
            return this.c.c();
        } catch (Exception e) {
            this.k.b(e, "139");
            return "";
        }
    }

    private String i() {
        try {
            return this.c.d();
        } catch (Exception e) {
            this.k.b(e, "138");
            return "";
        }
    }

    private String h() {
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(this.h.q());
            sb.append(" ");
            sb.append(this.h.r());
            return sb.toString().toUpperCase();
        } catch (Exception e) {
            this.k.b(e, "122");
            return "";
        }
    }

    private String g() {
        try {
            return this.l.a(new Date(), TimeZone.getDefault());
        } catch (Exception e) {
            this.k.b(e, "141");
            return "";
        }
    }

    private String f() {
        try {
            return this.e.H();
        } catch (Exception e) {
            this.k.b(e, "140");
            return "";
        }
    }

    private long d() {
        try {
            return this.c.a();
        } catch (Exception e) {
            this.k.b(e, "156");
            return 0L;
        }
    }

    private r c() {
        r rVar = new r();
        if (this.e.p0() != 0 && this.e.p0() != this.e.l0()) {
            rVar.c(this.e.j0(), this.e.p0());
            PreferenceStorage preferenceStorage = this.e;
            preferenceStorage.G(preferenceStorage.p0());
        }
        if (this.e.V() != 0 && this.e.V() != this.e.W()) {
            rVar.b(this.e.m(), this.e.V());
            PreferenceStorage preferenceStorage2 = this.e;
            preferenceStorage2.E(preferenceStorage2.V());
        }
        if (this.e.m0() != 0 && this.e.m0() != this.e.M()) {
            rVar.a(this.e.A(), this.e.m0());
            PreferenceStorage preferenceStorage3 = this.e;
            preferenceStorage3.h(preferenceStorage3.m0());
        }
        if (this.e.d0() != 0 && this.e.d0() != this.e.t()) {
            rVar.d(this.e.e(), this.e.d0());
            PreferenceStorage preferenceStorage4 = this.e;
            preferenceStorage4.l(preferenceStorage4.d0());
        }
        if (this.e.a() != 0 && this.e.a() != this.e.L()) {
            rVar.e(this.e.d(), this.e.a());
            PreferenceStorage preferenceStorage5 = this.e;
            preferenceStorage5.D(preferenceStorage5.a());
        }
        if (rVar.a()) {
            return null;
        }
        return rVar;
    }

    private String a(String str) {
        try {
            return this.g.get(str).a();
        } catch (NullPointerException e) {
            this.k.b(e, "008");
            return "";
        }
    }

    public b(br.com.topaz.x.a aVar, br.com.topaz.o.m mVar, br.com.topaz.i1.b bVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.w0.d dVar, Map<String, br.com.topaz.q.d> map, br.com.topaz.q.e eVar, String str, br.com.topaz.r.a aVar2, OFDException oFDException, br.com.topaz.f1.e eVar2, br.com.topaz.e1.b bVar2, br.com.topaz.q.a aVar3, br.com.topaz.f1.o oVar, br.com.topaz.u.b bVar3, br.com.topaz.p.c cVar, d0 d0Var, e0 e0Var) {
        super(aVar);
        this.b = mVar;
        this.c = bVar;
        this.d = g0Var;
        this.e = preferenceStorage;
        this.f = dVar;
        this.g = map;
        this.h = eVar;
        this.i = str;
        this.j = aVar2;
        this.k = oFDException;
        this.l = eVar2;
        this.m = bVar2;
        this.n = aVar3;
        this.f27o = oVar;
        this.p = bVar3;
        this.q = cVar;
        this.r = d0Var;
        this.s = e0Var;
    }
}
