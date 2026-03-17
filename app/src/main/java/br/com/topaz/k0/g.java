package br.com.topaz.k0;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes6.dex */
public class g {
    private h a;

    public void b(String str) {
        this.a.e(str);
    }

    public void a(String str) {
        this.a.d(str);
    }

    public void a(Context context) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        p pVarA = q.a(context);
        OFDException oFDException = new OFDException(pVarA);
        this.a = new h(context, new br.com.topaz.l0.c(pVarA, new br.com.topaz.n.b(midCryptImpl, br.com.topaz.i1.c.a(context))), new br.com.topaz.l0.a(context, oFDException), pVarA, new br.com.topaz.w0.e(context, oFDException), new d(context));
    }
}
