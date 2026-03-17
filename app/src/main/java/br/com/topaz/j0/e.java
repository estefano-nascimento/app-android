package br.com.topaz.j0;

import android.content.Context;
import br.com.topaz.f1.s;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.j0.b;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class e implements b.a, b.a {
    private g0 a;
    private Context b;
    private HashMap<String, String> c;
    private br.com.topaz.e1.b d;
    private OFDException e;
    private final PreferenceStorage f;
    private b g;

    public void c() {
        try {
            if (this.a.l().O().e()) {
                this.g.run();
            }
        } catch (Exception e) {
            this.e.b(e, "072");
        }
    }

    public void b() {
        try {
            if (this.a.l().O().e()) {
                this.g.a();
            }
        } catch (Exception e) {
            this.e.b(e, "072");
        }
    }

    @Override // br.com.topaz.w.b.a
    public void a(m mVar) {
        new f(br.com.topaz.x.c.a(), this.a, br.com.topaz.w.a.a(this.b, mVar, this.c)).run();
    }

    @Override // br.com.topaz.j0.b.a
    public void a(d dVar) {
        m mVar = new m();
        mVar.a("6", "PI");
        mVar.a("7", dVar);
        br.com.topaz.w.b bVarA = br.com.topaz.w.a.a(this.b, mVar);
        bVarA.a(this);
        bVarA.run();
    }

    class a extends HashMap<String, String> {
        a() {
            put("x-idn-io", "1");
        }
    }

    private void a() {
        b bVar = new b(br.com.topaz.x.c.a(), new d(), new br.com.topaz.l0.a(this.b, this.e), this.a, this.d, new s(this.e), this.f, this.e);
        this.g = bVar;
        bVar.a(this);
    }

    public e(Context context, g0 g0Var, br.com.topaz.e1.b bVar, OFDException oFDException, PreferenceStorage preferenceStorage) {
        this.b = context;
        this.a = g0Var;
        this.d = bVar;
        this.e = oFDException;
        this.f = preferenceStorage;
        a();
        this.c = new a();
    }
}
