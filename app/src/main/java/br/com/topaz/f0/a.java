package br.com.topaz.f0;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import br.com.topaz.f1.i;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.o.y;

/* JADX INFO: loaded from: classes6.dex */
public class a implements br.com.topaz.d.e, br.com.topaz.k0.b {
    private Bundle a;
    private String b;

    @Override // br.com.topaz.d.e, br.com.topaz.k0.b
    public void b() {
    }

    @Override // br.com.topaz.d.e, br.com.topaz.k0.b
    public void c() {
    }

    public void b(Context context) {
        try {
            p pVarA = q.a(context);
            v vVar = new v();
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
            br.com.topaz.l0.c cVar = new br.com.topaz.l0.c(pVarA, new br.com.topaz.n.b(midCryptImpl, bVarA));
            OFDException oFDException = new OFDException(pVarA);
            br.com.topaz.q.e eVar = new br.com.topaz.q.e(context, pVarA, new MidCryptImpl(), new OFDException(pVarA));
            try {
                d dVarL = pVarA.l().L();
                y yVar = new y(a(vVar.a(120)), a(vVar.a(121)), this.b);
                if (a(yVar, eVar)) {
                    br.com.topaz.d.d dVarB = pVarA.b();
                    br.com.topaz.d.d dVarY = pVarA.y();
                    new br.com.topaz.d.f(context, this, pVarA, new br.com.topaz.g1.b(dVarB.a(), pVarA.u().a(), dVarY.a(), pVarA.A().a()), oFDException, vVar).a(yVar);
                    return;
                }
                if (dVarL.f()) {
                    i iVar = new i();
                    br.com.topaz.k0.a aVar = new br.com.topaz.k0.a(oFDException);
                    br.com.topaz.w0.e eVar2 = new br.com.topaz.w0.e(context.getApplicationContext(), oFDException);
                    br.com.topaz.k0.d dVar = new br.com.topaz.k0.d(context.getApplicationContext());
                    h0 h0Var = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
                    br.com.topaz.l0.a aVar2 = new br.com.topaz.l0.a(context, oFDException);
                    cVar.c();
                    new b(context, br.com.topaz.x.c.a(), pVarA, new e(), this, new c(br.com.topaz.x.c.a(), cVar, aVar2, oFDException, vVar, new br.com.topaz.k0.c(context, this, aVar2, cVar, pVarA, eVar2, dVar, aVar), pVarA), h0Var).a(yVar);
                }
            } catch (Exception e) {
                oFDException.b(e, "029");
            }
        } catch (Exception unused) {
            System.err.println("OFDHB:199");
        }
    }

    public void a(Context context) {
        synchronized (this) {
            new C0101a(context).start();
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.f0.a$a, reason: collision with other inner class name */
    class C0101a extends Thread {
        final /* synthetic */ Context a;

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            a.this.b(this.a);
        }

        C0101a(Context context) {
            this.a = context;
        }
    }

    private boolean a(y yVar, br.com.topaz.q.e eVar) {
        return eVar.k().equals(yVar.a());
    }

    private String a(String str) {
        Object obj = this.a.get(str);
        return obj != null ? obj instanceof SpannableString ? ((SpannableString) obj).toString() : (String) obj : "";
    }

    public a(Bundle bundle, String str) {
        this.a = bundle;
        this.b = str;
    }
}
