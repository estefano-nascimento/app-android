package br.com.topaz.i1;

import android.content.Context;
import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.p;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes6.dex */
public class e {
    public static d a(Context context, u uVar) {
        MidCryptImpl midCryptImpl = new MidCryptImpl();
        b bVarA = c.a(context);
        p pVarA = q.a(context);
        return new d(pVarA, bVarA, midCryptImpl, new OFDException(pVarA));
    }
}
