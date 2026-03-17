package br.com.topaz.l;

import br.com.topaz.b.h;
import br.com.topaz.d0.d;
import br.com.topaz.e0.p;
import br.com.topaz.f1.u;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.t;
import br.com.topaz.o.g0;
import br.com.topaz.o0.l;
import com.appsamurai.storyly.exoplayer2.common.PlaybackException;

/* JADX INFO: loaded from: classes2.dex */
public class a extends br.com.topaz.d1.a {
    private final g0 b;
    private final OFDException c;
    private final u d;
    private String e;
    private final l f;
    private final br.com.topaz.n.d g;
    private final br.com.topaz.w0.d h;
    private final br.com.topaz.p0.f i;
    private final br.com.topaz.x.a j;
    private final PreferenceStorage k;
    private final br.com.topaz.q.a l;
    private final br.com.topaz.o0.d m;
    private final MidCrypt n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final br.com.topaz.s.b f17o;
    private g p;
    private boolean q;
    private final t r;

    public interface g {
        void a(br.com.topaz.o.g gVar, int i);

        void onFailure(int i);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        if (this.b.t()) {
            i();
        } else {
            c();
        }
    }

    public void j() {
        if (a(this.b.l())) {
            return;
        }
        c();
    }

    public void a(g gVar) {
        this.q = false;
        this.p = gVar;
    }

    private void i() {
        if (this.p != null) {
            try {
                a(this.b.l(), 1003);
            } catch (Exception e2) {
                this.b.z();
                this.c.b(e2, "001");
                a(PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS);
            }
        }
    }

    private void h() {
        new br.com.topaz.f0.f(br.com.topaz.x.c.a(), this.b, this.c, this.f, this.h).a();
    }

    private void g() {
        this.r.a();
    }

    private void f() {
        try {
            new p(br.com.topaz.x.c.a(), this.b, this.c, this.f).a();
        } catch (Exception e2) {
            this.c.b(e2, "294");
        }
    }

    private void d(String str) {
        l lVar = this.f;
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append("pwl.json");
        lVar.a(sb.toString(), new f());
    }

    private void d() {
        new h(br.com.topaz.x.c.a(), this.b, this.c, this.f).a();
    }

    private void c(String str) {
        this.f.b(str, new c());
    }

    private void c() {
        this.e = this.k.H();
        String strC = new br.com.topaz.o.g(this.d).c(this.e);
        boolean zT = this.b.t();
        if (zT) {
            try {
                strC = this.b.l().p0();
            } catch (Exception unused) {
            }
        }
        if (br.com.topaz.o.g.n() != null) {
            strC = br.com.topaz.o.g.n();
        }
        this.f.f(strC, new b(zT));
    }

    private void b(String str) {
        this.f.d(str, new e());
    }

    private void b(br.com.topaz.o.g gVar, boolean z) {
        String strP0 = gVar.p0();
        if (gVar.h().D() && (z || !this.b.i())) {
            g();
        }
        if (gVar.r0() && (z || !this.b.n())) {
            c(strP0);
        }
        if (gVar.e().c() && (z || !this.b.h())) {
            a(strP0);
        }
        if (gVar.p().a() && (z || !this.b.q())) {
            b(strP0);
        }
        if (gVar.w0() && gVar.z0() && (z || !this.b.o())) {
            d(gVar.p0());
        }
        this.i.a();
        h();
        d();
        f();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(byte[] bArr) {
        try {
            new br.com.topaz.o.g(this.d).a(new String(this.g.a(bArr)));
            return true;
        } catch (Exception e2) {
            this.c.b(e2, "020");
            return false;
        }
    }

    private boolean a(br.com.topaz.o.g gVar) {
        if (!gVar.u0() || gVar.J().isEmpty()) {
            return false;
        }
        a(new C0123a());
        return true;
    }

    private void a(String str) {
        this.f.c(str, new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(br.com.topaz.o.g gVar, boolean z) {
        if (gVar == null || a(gVar)) {
            return;
        }
        b(gVar, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(br.com.topaz.o.g gVar, int i) {
        synchronized (this) {
            g gVar2 = this.p;
            if (gVar2 != null && !this.q) {
                this.q = true;
                gVar2.a(gVar, i);
            }
        }
    }

    class b implements l.a {
        final /* synthetic */ boolean a;

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            a aVar;
            int i;
            if (a.this.a(bArr)) {
                a.this.b.l(bArr);
                try {
                    br.com.topaz.o.g gVarL = a.this.b.l();
                    a.this.a(gVarL, this.a);
                    a.this.a(gVarL, 1001);
                    return;
                } catch (Exception e) {
                    a.this.c.b(e, "001");
                    aVar = a.this;
                    i = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT;
                }
            } else {
                aVar = a.this;
                i = PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED;
            }
            aVar.a(i);
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
            try {
                if (a.this.a(bArr)) {
                    a aVar = a.this;
                    aVar.a(aVar.b.l(), 1002);
                }
                a.this.a(a.this.b.l(), this.a);
            } catch (Exception unused) {
            }
            a.this.a(PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_FAILED);
        }

        @Override // br.com.topaz.o0.l.a
        public void a() {
            a.this.a(PlaybackException.ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE);
            try {
                a.this.a(a.this.b.l(), this.a);
            } catch (Exception unused) {
            }
        }

        b(boolean z) {
            this.a = z;
        }
    }

    class c implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            a.this.b.i(bArr);
        }

        c() {
        }
    }

    class d implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            a.this.b.h(bArr);
        }

        d() {
        }
    }

    class e implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            a.this.b.m(bArr);
        }

        e() {
        }
    }

    class f implements l.a {
        @Override // br.com.topaz.o0.l.a
        public void a() {
        }

        @Override // br.com.topaz.o0.l.a
        public void a(byte[] bArr) {
        }

        @Override // br.com.topaz.o0.l.a
        public void b(byte[] bArr) {
            a.this.b.c(bArr);
        }

        f() {
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.l.a$a, reason: collision with other inner class name */
    class C0123a implements d.a {
        @Override // br.com.topaz.d0.d.a
        public void onFinish(int i) {
            if (i >= 0) {
                try {
                    a aVar = a.this;
                    aVar.a(aVar.b.l(), 1003);
                } catch (Exception unused) {
                    a.this.a(PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT);
                }
            }
        }

        @Override // br.com.topaz.d0.d.a
        public void a(String str) {
            if (str.equals("ofd_hb_configuration")) {
                try {
                    a aVar = a.this;
                    aVar.a(aVar.b.l(), 1001);
                } catch (Exception e) {
                    a.this.c.b(e, "001");
                    a.this.a(PlaybackException.ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT);
                }
            }
        }

        C0123a() {
        }
    }

    private void a(d.a aVar) {
        br.com.topaz.d0.d dVar = new br.com.topaz.d0.d(this.j, this.b, this.k, this.m, this.g, this.n, this.l, new v(), this.c);
        if (aVar != null) {
            dVar.a(aVar);
        }
        dVar.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i) {
        synchronized (this) {
            g gVar = this.p;
            if (gVar != null && !this.q) {
                this.q = true;
                gVar.onFailure(i);
            }
        }
    }

    public a(br.com.topaz.x.a aVar, u uVar, l lVar, br.com.topaz.n.d dVar, br.com.topaz.w0.d dVar2, br.com.topaz.p0.f fVar, PreferenceStorage preferenceStorage, br.com.topaz.o0.d dVar3, MidCrypt midCrypt, br.com.topaz.q.a aVar2, g0 g0Var, br.com.topaz.s.b bVar, t tVar) {
        super(aVar);
        this.j = aVar;
        this.d = uVar;
        this.b = g0Var;
        this.f = lVar;
        this.g = dVar;
        this.h = dVar2;
        this.i = fVar;
        this.k = preferenceStorage;
        this.l = aVar2;
        this.m = dVar3;
        this.n = midCrypt;
        this.f17o = bVar;
        this.c = new OFDException(g0Var);
        this.r = tVar;
    }
}
