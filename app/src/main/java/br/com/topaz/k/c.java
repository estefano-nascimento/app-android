package br.com.topaz.k;

import android.content.Context;
import br.com.topaz.f1.i;
import br.com.topaz.heartbeat.crypto.MidCryptImpl;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.k.e;
import br.com.topaz.o.g0;
import br.com.topaz.o.h0;
import br.com.topaz.o.m;
import br.com.topaz.o.q;
import br.com.topaz.w.b;

/* JADX INFO: loaded from: classes2.dex */
public class c implements b.a, e.a {
    private Context a;
    private a b;
    private br.com.topaz.x.a c = br.com.topaz.x.c.a();
    private br.com.topaz.o0.c d = new br.com.topaz.o0.b();
    private g0 e;
    private br.com.topaz.w0.d f;

    interface a {
        void a();

        void onSuccess();
    }

    @Override // br.com.topaz.k.e.a
    public void onSuccess() {
        this.b.onSuccess();
    }

    public void b() {
        m mVar = new m();
        mVar.a("6", "CEHB");
        mVar.a("7", "4.31.0.1579451");
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        e eVar = new e(this.c, mVar, this.d, this.e, new h0(this.a, new MidCryptImpl(), br.com.topaz.i1.c.a(this.a), new i(), new OFDException(this.e)), this.f);
        eVar.a(this);
        eVar.a();
    }

    @Override // br.com.topaz.k.e.a
    public void a() {
        this.b.a();
    }

    public c(Context context, a aVar) {
        this.a = context;
        this.b = aVar;
        this.e = q.a(context);
        this.f = new br.com.topaz.w0.e(context, new OFDException(this.e));
    }
}
