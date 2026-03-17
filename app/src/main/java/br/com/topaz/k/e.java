package br.com.topaz.k;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.k.a;
import br.com.topaz.n.c;
import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.o.m;
import com.google.gson.Gson;
import java.io.IOException;
import java.sql.Timestamp;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class e extends br.com.topaz.d1.a {
    private m b;
    private br.com.topaz.o0.c c;
    private g0 d;
    private PreferenceStorage e;
    private br.com.topaz.w0.d f;
    private a g;

    interface a {
        void a();

        void onSuccess();
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            g gVarL = this.d.l();
            br.com.topaz.n.c cVar = new br.com.topaz.n.c();
            cVar.c(gVarL.y());
            for (a.b bVar : gVarL.k().a()) {
                if (a(bVar)) {
                    int iA = this.c.a(bVar.a(), cVar.a(d()));
                    if (iA >= 200 && iA < 300) {
                        this.e.a(String.valueOf(c()));
                        this.g.onSuccess();
                        return;
                    }
                    this.g.a();
                }
            }
        } catch (c.a | IOException | JSONException unused) {
            this.g.a();
        }
    }

    public void a(a aVar) {
        this.g = aVar;
    }

    private String d() {
        return new Gson().toJson(this.b);
    }

    private long c() {
        return new Timestamp(System.currentTimeMillis()).getTime();
    }

    private boolean a(a.b bVar) {
        if (c() - Long.valueOf(this.e.q0()).longValue() <= bVar.b() * 1000) {
            return false;
        }
        if (bVar.c() == 0) {
            return this.f.g();
        }
        if (bVar.c() == 1) {
            return this.f.o();
        }
        if (bVar.c() == 2) {
            return this.f.g() || this.f.o();
        }
        return false;
    }

    public e(br.com.topaz.x.a aVar, m mVar, br.com.topaz.o0.c cVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.w0.d dVar) {
        super(aVar);
        this.b = mVar;
        this.c = cVar;
        this.d = g0Var;
        this.e = preferenceStorage;
        this.f = dVar;
    }
}
