package br.com.topaz.a;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.q;
import br.com.topaz.t.f;
import br.com.topaz.w0.e;

/* JADX INFO: loaded from: classes2.dex */
public class a implements br.com.topaz.t.a {
    private Context a;
    private g0 b;
    private br.com.topaz.w0.d c;
    private f d;

    @Override // br.com.topaz.t.a
    public void b() {
    }

    @Override // br.com.topaz.t.a
    public void c() {
    }

    public void a() {
        new br.com.topaz.t.b(this.a, this, this.b, this.c, this.d).a();
    }

    public a(Context context) {
        this.a = context;
        this.b = q.a(context);
        this.c = new e(context, new OFDException(this.b));
        this.d = new f(this.b, new OFDException(this.b));
    }
}
