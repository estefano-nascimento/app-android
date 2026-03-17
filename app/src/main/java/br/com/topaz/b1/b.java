package br.com.topaz.b1;

import android.content.Context;
import br.com.topaz.f1.o;
import br.com.topaz.f1.s;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.h0;
import br.com.topaz.o.p;
import br.com.topaz.o.q;
import br.com.topaz.o0.i;
import br.com.topaz.o0.j;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final OFDException a;
    private final f b;
    private Context c;

    public void a() {
        try {
            i iVar = new i(this.a);
            br.com.topaz.x.a aVarA = br.com.topaz.x.c.a();
            MidCryptImpl midCryptImpl = new MidCryptImpl();
            h0 h0Var = new h0(this.c, midCryptImpl, br.com.topaz.i1.c.a(this.c), new br.com.topaz.f1.i(), this.a);
            p pVarA = q.a(this.c);
            s sVar = new s(this.a);
            br.com.topaz.w.f fVar = new br.com.topaz.w.f(this.a, new br.com.topaz.q.a(this.c, this.a), new br.com.topaz.q.e(this.c, pVarA, midCryptImpl, this.a), new o(h0Var, this.a), sVar);
            j jVar = new j(this.b.c());
            new e(this.a, this.b, new c(aVarA, this.b, h0Var, iVar, this.a), new a(this.b.a(), fVar, this.b, aVarA, h0Var, jVar, midCryptImpl, this.a)).a();
        } catch (Exception e) {
            this.a.b(e, "222");
        }
    }

    public b(Context context, OFDException oFDException, f fVar) {
        this.c = context;
        this.a = oFDException;
        this.b = fVar;
    }
}
