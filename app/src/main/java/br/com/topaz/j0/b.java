package br.com.topaz.j0;

import br.com.topaz.f1.s;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class b extends br.com.topaz.d1.a {
    static AtomicBoolean k;
    private a b;
    private final d c;
    private final br.com.topaz.l0.a d;
    private final g0 e;
    private final br.com.topaz.e1.b f;
    private final s g;
    private final PreferenceStorage h;
    private final OFDException i;
    private final String j;

    public interface a {
        void a(d dVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            try {
                if (!k.getAndSet(true)) {
                    c cVarO = this.e.l().O();
                    if (cVarO.e()) {
                        for (String str : cVarO.c()) {
                            this.c.a().put(str, Long.valueOf(this.d.c(str)));
                        }
                        if (cVarO.d()) {
                            HashMap<String, br.com.topaz.j0.a> mapB = this.h.b();
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            long jA = ((long) cVarO.a()) * 1000;
                            if (jA >= 0 && jCurrentTimeMillis > this.h.c() + jA) {
                                mapB = this.f.a();
                                if (mapB.size() > 0) {
                                    this.h.a(mapB);
                                    this.h.j(jCurrentTimeMillis);
                                }
                            }
                            if (mapB.size() > 0) {
                                this.c.b(mapB);
                            }
                        }
                        if (!d().equals(this.c)) {
                            c();
                            a(this.c);
                            this.b.a(this.c);
                        }
                    }
                }
            } catch (Exception e) {
                this.i.b(e, "187");
            }
        } finally {
            k.set(false);
        }
    }

    public void a(a aVar) {
        this.b = aVar;
    }

    private d d() {
        try {
            return (d) this.g.b(new String(this.e.f("cGlfZF9j")), d.class);
        } catch (Exception unused) {
            return new d();
        }
    }

    private void c() {
        this.e.b("cGlfZF9j", this.g.c(this.c).getBytes());
    }

    private d a(d dVar) {
        if (dVar.b().size() == 0) {
            dVar.b(null);
        }
        if (dVar.a().size() == 0) {
            dVar.a((HashMap<String, Long>) null);
        }
        return dVar;
    }

    public b(br.com.topaz.x.a aVar, d dVar, br.com.topaz.l0.a aVar2, g0 g0Var, br.com.topaz.e1.b bVar, s sVar, PreferenceStorage preferenceStorage, OFDException oFDException) {
        super(aVar);
        this.j = "cGlfZF9j";
        this.c = dVar;
        this.d = aVar2;
        this.e = g0Var;
        this.f = bVar;
        this.g = sVar;
        this.h = preferenceStorage;
        this.i = oFDException;
        if (k == null) {
            AtomicBoolean atomicBoolean = new AtomicBoolean();
            k = atomicBoolean;
            atomicBoolean.set(false);
        }
    }
}
