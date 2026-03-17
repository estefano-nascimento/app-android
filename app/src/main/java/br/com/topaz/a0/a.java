package br.com.topaz.a0;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.f1.m;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.r.e;
import br.com.topaz.w.j;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    public b a(Context context) {
        try {
            p pVarA = q.a(context);
            br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
            i iVar = new i();
            OFDException oFDException = new OFDException(pVarA);
            h0 h0Var = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
            return new b(pVarA, new br.com.topaz.c.b(context, pVarA), new m(context), new j(context), new d(aVarA, pVarA, h0Var, oFDException, new br.com.topaz.r.b(context), new e(context)));
        } catch (Exception | NoClassDefFoundError unused) {
            return null;
        }
    }
}
