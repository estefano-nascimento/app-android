package br.com.topaz.k0;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;
import java.io.IOException;
import org.json.JSONException;

/* JADX INFO: loaded from: classes6.dex */
public class h implements o.c, b.a {
    private Context a;
    private br.com.topaz.l0.c b;
    private br.com.topaz.l0.a c;
    private g0 d;
    private OFDException e;
    private br.com.topaz.w0.d f;
    private d g;

    @Override // br.com.topaz.w.o.c
    public void b() {
    }

    @Override // br.com.topaz.w.o.c
    public void e() {
    }

    public void e(String str) {
        try {
            br.com.topaz.o.g gVarL = this.d.l();
            if (gVarL.v0()) {
                if ((!gVarL.x0() || (gVarL.x0() && this.f.g())) && a(this.a)) {
                    if (gVarL.z0() && this.d.o() && c(str)) {
                        return;
                    }
                    b(str);
                }
            }
        } catch (IOException | JSONException e) {
            this.e.b(e, "057");
        }
    }

    public void d(String str) {
        try {
            br.com.topaz.o.g gVarL = this.d.l();
            if (gVarL.v0()) {
                if ((!gVarL.x0() || (gVarL.x0() && this.f.g())) && a(this.a)) {
                    this.b.c();
                    a(str);
                    this.b.d();
                    a("PRO_BROADCAST", str);
                }
            }
        } catch (IOException | JSONException e) {
            this.e.b(e, "057");
        }
    }

    public boolean a(Context context) {
        return Build.VERSION.SDK_INT < 30 || ContextCompat.checkSelfPermission(context, "android.permission.QUERY_ALL_PACKAGES") == 0;
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        o oVarB = br.com.topaz.w.a.b(this.a, mVar);
        oVarB.a(this);
        oVarB.a();
    }

    private void f(String str) {
        this.b.e(this.b.a(str));
    }

    private boolean c(String str) {
        return this.d.c().contains(str);
    }

    private void b(String str) {
        this.b.c();
        a("PRO_BROADCAST_REMOVE", str);
        f(str);
        this.b.d();
    }

    private void a(String str, String str2) {
        m mVar = new m();
        mVar.a(str2, this.b.c(str2));
        mVar.a("6", str);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.a, mVar);
        bVarA.a(this);
        bVarA.a();
    }

    private void a(String str) {
        f fVarD = this.c.d(str);
        if (fVarD != null) {
            fVarD.a(this.g.a(str));
            fVarD.c(this.g.c(str));
            fVarD.g(this.g.d(str));
            this.b.a(str, br.com.topaz.l0.d.a(fVarD, this.e));
        }
    }

    public h(Context context, br.com.topaz.l0.c cVar, br.com.topaz.l0.a aVar, g0 g0Var, br.com.topaz.w0.d dVar, d dVar2) {
        this.a = context;
        this.b = cVar;
        this.c = aVar;
        this.d = g0Var;
        this.e = new OFDException(g0Var);
        this.f = dVar;
        this.g = dVar2;
    }
}
