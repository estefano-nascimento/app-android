package br.com.topaz.e0;

import android.content.Context;
import br.com.topaz.f1.v;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.nestedvirtualization.EmulatedCameraDetectorWrapper;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.q;

/* JADX INFO: loaded from: classes2.dex */
public class k {
    public void a(Context context) {
        try {
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            br.com.topaz.i1.b bVarA = br.com.topaz.i1.c.a(context);
            br.com.topaz.f1.i iVar = new br.com.topaz.f1.i();
            br.com.topaz.o.p pVarA = q.a(context);
            OFDException oFDException = new OFDException(pVarA);
            h0 h0Var = new h0(context, midCryptImpl, bVarA, iVar, oFDException);
            v vVar = new v();
            br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
            br.com.topaz.l0.a aVar = new br.com.topaz.l0.a(context, oFDException);
            br.com.topaz.k0.a aVar2 = new br.com.topaz.k0.a(oFDException);
            br.com.topaz.heartbeat.nestedvirtualization.b bVar = new br.com.topaz.heartbeat.nestedvirtualization.b(aVarA, pVarA, oFDException, h0Var, new EmulatedCameraDetectorWrapper());
            d dVar = new d(aVarA, context, pVarA.l().b(), pVarA, aVar, aVar2, h0Var);
            i iVar2 = new i(aVarA, context, pVarA.l().E(), h0Var, vVar);
            o oVar = new o(aVarA, pVarA.l().k0(), h0Var);
            bVar.a();
            dVar.a();
            iVar2.a();
            oVar.a();
        } catch (Exception unused) {
        }
    }
}
