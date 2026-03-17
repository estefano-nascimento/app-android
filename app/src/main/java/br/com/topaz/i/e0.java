package br.com.topaz.i;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.i.g0;
import java.security.SecureRandom;
import java.util.HashMap;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class e0 {
    private final Context a;

    class a implements g0.b {
        final /* synthetic */ b a;
        final /* synthetic */ z b;
        final /* synthetic */ d c;
        final /* synthetic */ c d;

        @Override // br.com.topaz.i.g0.b
        public void b(String str, String str2) {
            this.c.a(str, str2);
        }

        @Override // br.com.topaz.i.g0.b
        public void a(String str, String str2) {
            this.b.a(str, str2);
        }

        @Override // br.com.topaz.i.g0.b
        public void a(String str) {
            this.a.b(str);
        }

        @Override // br.com.topaz.i.g0.b
        public void a() {
            this.d.a();
        }

        a(b bVar, z zVar, d dVar, c cVar) {
            this.a = bVar;
            this.b = zVar;
            this.c = dVar;
            this.d = cVar;
        }
    }

    protected g0 c() {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.f1.i iVar = new br.com.topaz.f1.i();
        br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(this.a);
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(this.a);
        OFDException oFDException = new OFDException(pVarA);
        br.com.topaz.q.e eVar = new br.com.topaz.q.e(this.a, pVarA, midCryptImpl, oFDException);
        br.com.topaz.o.h0 h0Var = new br.com.topaz.o.h0(this.a, midCryptImpl, bVarA, iVar, oFDException);
        br.com.topaz.f1.v vVar = new br.com.topaz.f1.v();
        d dVar = new d(this.a, new SecureRandom(), pVarA, h0Var, oFDException, new e(this.a));
        br.com.topaz.f1.b bVar = new br.com.topaz.f1.b();
        h0 h0Var2 = new h0(bVar, midCryptImpl, new br.com.topaz.f1.d(midCryptImpl, bVar), new br.com.topaz.n.c(), new br.com.topaz.o0.j(120000), oFDException, vVar, iVar, bVarA, h0Var, new br.com.topaz.w.k(vVar), pVarA, new c0(), new HashMap());
        q qVar = new q(vVar, pVarA.k());
        br.com.topaz.f1.w wVar = new br.com.topaz.f1.w(this.a);
        br.com.topaz.f1.k kVar = new br.com.topaz.f1.k();
        br.com.topaz.q.a aVar = new br.com.topaz.q.a(this.a, oFDException);
        a0 a0Var = new a0(new br.com.topaz.w.j(this.a), new br.com.topaz.o.m(), oFDException, vVar, pVarA);
        c cVar = new c(this.a, oFDException, wVar);
        z zVar = new z(this.a, kVar, vVar, pVarA);
        return new g0(br.com.topaz.x.c.a(), vVar, oFDException, h0Var, eVar, aVar, pVarA, h0Var2, qVar, new a(new b(this.a, pVarA, h0Var, a0Var), zVar, dVar, cVar));
    }

    public void b() {
        try {
            br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(this.a);
            if (pVarA.l().h().D()) {
                final g0 g0VarC = c();
                Objects.requireNonNull(g0VarC);
                d0.a(new Runnable() { // from class: br.com.topaz.i.e0$$ExternalSyntheticLambda0
                    @Override // java.lang.Runnable
                    public final void run() {
                        g0VarC.run();
                    }
                }, pVarA).d();
            }
        } catch (Exception unused) {
            OFDException.a("264");
        }
    }

    public void a() {
        try {
            if (br.com.topaz.o.q.a(this.a).l().h().D()) {
                c().a();
            }
        } catch (Exception unused) {
            OFDException.a("267");
        }
    }

    public e0(Context context) {
        this.a = context;
    }
}
