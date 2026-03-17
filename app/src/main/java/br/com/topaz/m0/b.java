package br.com.topaz.m0;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.q.e;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    public void a(Context context) {
        try {
            br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
            p pVarA = q.a(context);
            OFDException oFDException = new OFDException(pVarA);
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            new d(aVarA, oFDException, pVarA, new h0(context, midCryptImpl, br.com.topaz.i1.c.a(context), new i(), oFDException), new e(context, pVarA, midCryptImpl, oFDException)).a();
        } catch (Exception unused) {
        }
    }
}
