package br.com.topaz.h1;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.h0;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes6.dex */
public class a implements c {
    @Override // br.com.topaz.h1.c
    public String a(Context context, g0 g0Var) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
        OFDException oFDException = new OFDException(g0Var);
        return new br.com.topaz.z0.b(midCryptImpl, new br.com.topaz.f1.b(), g0Var, bVarA, oFDException, new h0(context, midCryptImpl, bVarA, new i(), oFDException)).b();
    }

    @Override // br.com.topaz.h1.c
    public g0 a(Context context) {
        return q.a(context);
    }
}
