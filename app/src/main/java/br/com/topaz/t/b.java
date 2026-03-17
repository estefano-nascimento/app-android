package br.com.topaz.t;

import android.content.Context;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import com.google.firebase.dynamiclinks.DynamicLink;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class b implements g, o.c, b.a {
    private Context a;
    private a b;
    private g0 c;
    private br.com.topaz.w0.d d;
    private f e;
    private OFDException f;

    @Override // br.com.topaz.w.o.c
    public void e() {
        this.b.c();
    }

    @Override // br.com.topaz.w.o.c
    public void b() {
        this.b.b();
    }

    @Override // br.com.topaz.t.g
    public void a(String str, String str2) {
        m mVar = new m();
        mVar.a("6", "AP");
        mVar.a(DynamicLink.Builder.KEY_DOMAIN, str);
        mVar.a("untrustedIp", str2);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    public void a() {
        try {
            br.com.topaz.o.g gVarL = this.c.l();
            if (gVarL != null && gVarL.r0() && this.c.n() && this.d.g()) {
                this.e.execute(this);
            }
        } catch (IOException | JSONException e) {
            this.f.b(e, "010");
        }
    }

    public b(Context context, a aVar, g0 g0Var, br.com.topaz.w0.d dVar, f fVar) {
        this.a = context;
        this.b = aVar;
        this.c = g0Var;
        this.d = dVar;
        this.e = fVar;
        this.f = new OFDException(this.c);
    }
}
