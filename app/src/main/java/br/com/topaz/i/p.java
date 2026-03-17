package br.com.topaz.i;

import android.content.Context;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes2.dex */
public class p {
    public void a(Context context) {
        try {
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
            br.com.topaz.n.b bVar = new br.com.topaz.n.b(midCryptImpl, bVarA);
            br.com.topaz.o.p pVarA = br.com.topaz.o.q.a(context);
            OFDException oFDException = new OFDException(pVarA);
            br.com.topaz.f1.i iVar = new br.com.topaz.f1.i();
            br.com.topaz.o.h0 h0Var = new br.com.topaz.o.h0(context, midCryptImpl, bVarA, iVar, oFDException);
            br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
            br.com.topaz.o.m mVar = new br.com.topaz.o.m();
            new o(aVarA, oFDException, pVarA, br.com.topaz.w.a.a(context, mVar), br.com.topaz.w.a.b(context, mVar), iVar, new br.com.topaz.f1.v(), bVar, new f(pVarA, bVar, oFDException, h0Var, new w(context, oFDException))).a();
        } catch (Exception unused) {
        }
    }
}
