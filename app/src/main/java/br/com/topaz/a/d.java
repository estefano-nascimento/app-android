package br.com.topaz.a;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.w0.e;

/* JADX INFO: loaded from: classes2.dex */
public class d implements br.com.topaz.k0.b {
    @Override // br.com.topaz.k0.b
    public void b() {
    }

    @Override // br.com.topaz.k0.b
    public void c() {
    }

    public void a(Context context) {
        br.com.topaz.n.b bVar = new br.com.topaz.n.b(new MidCryptImpl(), br.com.topaz.i1.c.a(context));
        p pVarA = q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        new br.com.topaz.k0.c(context, this, new br.com.topaz.l0.a(context, oFDException), new br.com.topaz.l0.c(pVarA, bVar), pVarA, new e(context, oFDException), new br.com.topaz.k0.d(context), new br.com.topaz.k0.a(new OFDException(pVarA))).c();
    }
}
