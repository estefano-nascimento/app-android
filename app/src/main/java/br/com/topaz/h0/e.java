package br.com.topaz.h0;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.f1.n;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.m;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.w.o;
import java.util.Objects;

/* JADX INFO: loaded from: classes2.dex */
public class e extends n {
    static e g;
    b f;

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void e() {
    }

    @Override // br.com.topaz.f1.n
    public boolean d() {
        try {
            g.a(System.currentTimeMillis() + (((long) this.f.c()) * ((long) this.f.b())));
            g.a(this.f.c());
            return super.d();
        } catch (Exception unused) {
            OFDException.a("218");
            return false;
        }
    }

    public static e a(Context context) {
        try {
            if (g == null) {
                br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
                m mVar = new m();
                p pVarA = q.a(context);
                br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(context, mVar);
                o oVarB = br.com.topaz.w.a.b(context, mVar);
                b bVarN = pVarA.l().N();
                MidCryptImpl midCryptImpl = new MidCryptImpl();
                br.com.topaz.i1.b bVarA2 = br.com.topaz.i1.c.a(context);
                i iVar = new i();
                OFDException oFDException = new OFDException(pVarA);
                h0 h0Var = new h0(context, midCryptImpl, bVarA2, iVar, oFDException);
                g = new e(new c(aVarA, new br.com.topaz.q.e(context, pVarA, midCryptImpl, oFDException), oVarB, bVarA, bVarN, oFDException, new v(), h0Var, new br.com.topaz.q.a(context, oFDException)), bVarN);
            }
        } catch (Exception unused) {
            OFDException.a("217");
            g = new e(new b());
        }
        return g;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private e(final c cVar, b bVar) {
        super(new Runnable() { // from class: br.com.topaz.h0.e$$ExternalSyntheticLambda1
            @Override // java.lang.Runnable
            public final void run() {
                cVar.run();
            }
        });
        Objects.requireNonNull(cVar);
        this.f = bVar;
    }

    private e(b bVar) {
        super(new Runnable() { // from class: br.com.topaz.h0.e$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                e.e();
            }
        });
        this.f = bVar;
    }
}
