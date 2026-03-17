package br.com.topaz.i;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.h0;
import com.google.apphosting.datastore.testing.DatastoreTestTrace;
import java.util.AbstractMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.UByte$$ExternalSyntheticBackport0;

/* JADX INFO: loaded from: classes2.dex */
public class g0 extends br.com.topaz.d1.a {
    private static final AtomicBoolean v = new AtomicBoolean(false);
    private final OFDException b;
    private final PreferenceStorage c;
    private final br.com.topaz.q.e d;
    private final br.com.topaz.q.a e;
    private final br.com.topaz.o.g0 f;
    private final h0 g;
    private final q h;
    private final b i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final String n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final Map<String, String> f13o;
    private final Set<String> p;
    private u q;
    private l r;
    private long s;
    private br.com.topaz.i.a t;
    private int u;

    public interface b {
        void a();

        void a(String str);

        void a(String str, String str2);

        void b(String str, String str2);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            AtomicBoolean atomicBoolean = v;
            if (atomicBoolean.getAndSet(true)) {
                return;
            }
            this.q = this.f.l().h();
            this.r = d();
            br.com.topaz.i.a aVarZ = this.c.z();
            this.t = aVarZ;
            this.u = aVarZ.j();
            if (this.q.D() && f()) {
                l lVar = this.r;
                if (lVar == null) {
                    long jY = this.q.y();
                    long jX = this.q.x();
                    if (this.t.e() != 0) {
                        long jE = this.t.e();
                        Long.signum(jY);
                        if (jE + (jY * jX) < System.currentTimeMillis()) {
                            this.c.O();
                            this.t = this.c.z();
                        }
                    }
                    if (this.t.e() == 0) {
                        this.t.e(System.currentTimeMillis());
                    }
                    this.s = this.t.e();
                    b("");
                    atomicBoolean.set(false);
                    return;
                }
                this.s = lVar.a().longValue();
                String strC = this.r.c();
                if (strC != null && !strC.isEmpty()) {
                    v vVarA = this.h.a(strC, this.r.b().intValue());
                    if (vVarA == null) {
                        b(strC);
                        atomicBoolean.set(false);
                        return;
                    }
                    if (!vVarA.f()) {
                        a(vVarA, strC);
                        atomicBoolean.set(false);
                        return;
                    }
                    b0 b0VarO0 = this.c.o0();
                    if (strC.equals(b0VarO0.a()) && b0VarO0.b() == this.s) {
                        a(vVarA, this.j, strC);
                        atomicBoolean.set(false);
                        return;
                    } else {
                        b0VarO0.a(this.s);
                        b0VarO0.b(strC);
                        this.c.a(b0VarO0);
                        this.g.a(strC, new a(vVarA, strC));
                        return;
                    }
                }
                b("");
                atomicBoolean.set(false);
                return;
            }
            this.c.O();
            atomicBoolean.set(false);
        } catch (Exception e) {
            this.b.b(e, "265");
            v.set(false);
        }
    }

    private boolean g() {
        return this.u == this.e.h();
    }

    private boolean f() {
        boolean z = this.r != null || this.d.D();
        boolean zE = this.d.E();
        if (this.t.f() == 0) {
            if (z) {
                this.t.a(1);
            } else if (zE) {
                this.t.a(2);
            }
            if (this.t.f() == 0) {
                return false;
            }
        } else if ((this.t.f() != 1 || !z) && (this.t.f() != 2 || !zE)) {
            return false;
        }
        return true;
    }

    private l d() {
        l lVarD = this.c.D();
        if (m.a(lVarD, this.q)) {
            return lVarD;
        }
        return null;
    }

    private boolean c(String str) {
        String strN = this.c.n();
        Set<String> set = this.p;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(strN);
        if (set.contains(sb.toString())) {
            return true;
        }
        boolean zB = this.f.b(str, strN);
        if (zB) {
            Set<String> set2 = this.p;
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(strN);
            set2.add(sb2.toString());
        }
        return zB;
    }

    private void c(String str, String str2) {
        if (this.c.d() && this.c.e() && a(this.t.i(), this.t.h(), str2)) {
            this.i.b(str, str2);
            this.t.f(System.currentTimeMillis());
            this.t.g(this.s);
            this.t.b(str2);
            this.t.b(this.e.h());
            this.c.a(this.t);
        }
    }

    private void b(String str, String str2) {
        String str3 = this.f13o.get(str);
        if (this.c.d() && this.c.A() && this.e.j() && c(str3) && a(this.t.l(), this.t.k(), str2)) {
            this.i.a(str3);
            this.t.h(System.currentTimeMillis());
            this.t.i(this.s);
            this.t.b(str2);
            this.t.b(this.e.h());
            this.c.a(this.t);
        }
    }

    private void b(String str) {
        int iV = this.q.v();
        if ((iV & 4) == 4) {
            a(this.l, str);
        }
        if (this.e.j() && (iV & 1) == 1) {
            c(this.l, str);
        }
        if ((iV & 2) == 2) {
            b(this.l, str);
        }
    }

    private boolean a(long j, long j2, String str) {
        return (this.s == j && this.t.g().equals(str) && !((System.currentTimeMillis() > (j2 + ((long) this.q.a())) ? 1 : (System.currentTimeMillis() == (j2 + ((long) this.q.a())) ? 0 : -1)) > 0) && g()) ? false : true;
    }

    private void a(String str, String str2) {
        if (this.c.d() && this.c.m() && a(this.t.d(), this.t.c(), str2)) {
            this.i.a(str, str2);
            this.t.c(System.currentTimeMillis());
            this.t.d(this.s);
            this.t.b(str2);
            this.t.b(this.e.h());
            this.c.a(this.t);
        }
    }

    private void a(String str) {
        if (this.c.d() && this.c.j0() && a(this.t.b(), this.t.a(), str)) {
            this.i.a();
            this.t.a(System.currentTimeMillis());
            this.t.b(this.s);
            this.t.b(str);
            this.t.b(this.e.h());
            this.c.a(this.t);
        }
    }

    private void a(v vVar, String str, String str2) {
        if ((vVar.a() & 4) == 4) {
            if ((vVar.e() & 4) == 4) {
                a(str, str2);
            }
            if ((vVar.e() & 1) == 1) {
                c(str, str2);
            }
            if ((vVar.e() & 2) == 2) {
                b(str, str2);
            }
        }
    }

    private void a(v vVar, String str) {
        String strA = a(vVar);
        if ((vVar.a() & 2) == 2) {
            a(str);
        }
        a(vVar, strA, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(v vVar, f0 f0Var, String str) {
        String str2;
        if (f0Var.a()) {
            str2 = this.j;
        } else {
            if ((vVar.a() & 2) == 2) {
                a(str);
            }
            str2 = this.n;
        }
        a(vVar, str2, str);
    }

    class a implements h0.b {
        final /* synthetic */ v a;
        final /* synthetic */ String b;

        @Override // br.com.topaz.i.h0.b
        public void a(f0 f0Var) {
            g0.this.a(this.a, f0Var, this.b);
            g0.v.set(false);
        }

        @Override // br.com.topaz.i.h0.b
        public void a() {
            g0.v.set(false);
        }

        a(v vVar, String str) {
            this.a = vVar;
            this.b = str;
        }
    }

    private String a(v vVar) {
        return ((vVar.a() & 2) == 2 && this.c.j0()) ? this.k : this.m;
    }

    public g0(br.com.topaz.x.a aVar, br.com.topaz.f1.u uVar, OFDException oFDException, PreferenceStorage preferenceStorage, br.com.topaz.q.e eVar, br.com.topaz.q.a aVar2, br.com.topaz.o.g0 g0Var, h0 h0Var, q qVar, b bVar) {
        super(aVar);
        this.b = oFDException;
        this.c = preferenceStorage;
        this.d = eVar;
        this.e = aVar2;
        this.f = g0Var;
        this.g = h0Var;
        this.h = qVar;
        this.i = bVar;
        String strA = uVar.a(206);
        this.j = strA;
        String strA2 = uVar.a(DatastoreTestTrace.FirestoreV1Action.DATABASE_CONTENTS_BEFORE_ACTION_FIELD_NUMBER);
        this.k = strA2;
        String strA3 = uVar.a(205);
        this.l = strA3;
        String strA4 = uVar.a(201);
        this.m = strA4;
        String strA5 = uVar.a(207);
        this.n = strA5;
        this.p = new HashSet();
        this.f13o = UByte$$ExternalSyntheticBackport0.m(new Map.Entry[]{new AbstractMap.SimpleEntry(strA2, "bc"), new AbstractMap.SimpleEntry(strA3, "uc"), new AbstractMap.SimpleEntry(strA4, "fc"), new AbstractMap.SimpleEntry(strA5, "sa"), new AbstractMap.SimpleEntry(strA, "tc")});
    }
}
