package br.com.topaz.j0;

import br.com.topaz.o.g0;
import br.com.topaz.w.o;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes2.dex */
public class f extends br.com.topaz.d1.a {
    private g0 b;
    private o c;
    private CountDownLatch d;
    private o.c e;

    class a implements o.c {
        @Override // br.com.topaz.w.o.c
        public void e() {
            f.this.d.countDown();
        }

        @Override // br.com.topaz.w.o.c
        public void b() {
            f.this.d.countDown();
        }

        a() {
        }
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            c cVarO = this.b.l().O();
            if (cVarO.e()) {
                int iB = cVarO.b();
                this.d = new CountDownLatch(1);
                this.c.run();
                this.d.await(iB, TimeUnit.MILLISECONDS);
            }
        } catch (Exception unused) {
        }
    }

    public f(br.com.topaz.x.a aVar, g0 g0Var, o oVar) {
        super(aVar);
        a aVar2 = new a();
        this.e = aVar2;
        this.b = g0Var;
        this.c = oVar;
        oVar.a(aVar2);
    }
}
