package br.com.topaz.s;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private a a;
    private g0 b;
    private br.com.topaz.n.b c;
    private OFDException d;
    private Lock e = new ReentrantLock();

    public boolean b(String str) {
        try {
            if (this.e.tryLock(3L, TimeUnit.SECONDS)) {
                try {
                    a aVar = this.a;
                    if (aVar == null) {
                        return false;
                    }
                    if (aVar.containsKey(str)) {
                        this.e.unlock();
                        return true;
                    }
                    this.e.unlock();
                } finally {
                    this.e.unlock();
                }
            }
        } catch (InterruptedException e) {
            this.d.b(e, "173");
        }
        return false;
    }

    public void b() {
        this.b.c("dc");
    }

    public void a(List<h> list) {
        try {
            if (this.e.tryLock(3L, TimeUnit.SECONDS)) {
                try {
                    if (this.a == null) {
                        return;
                    }
                    for (h hVar : list) {
                        this.a.a(hVar.b(), hVar);
                    }
                    try {
                        this.b.b("dc", this.c.a(this.a.a().toString()));
                    } catch (JSONException unused) {
                    }
                } finally {
                    this.e.unlock();
                }
            }
        } catch (InterruptedException e) {
            this.d.b(e, "173");
        }
    }

    public void a() {
        a aVar;
        try {
            try {
                if (this.e.tryLock(3L, TimeUnit.SECONDS)) {
                    try {
                        byte[] bArrF = this.b.f("dc");
                        if (bArrF != null) {
                            aVar = new a().a(new JSONObject(this.c.a(bArrF)));
                        } else {
                            aVar = new a();
                        }
                        this.a = aVar;
                    } catch (IOException | JSONException unused) {
                        this.a = new a();
                    }
                }
            } finally {
                this.e.unlock();
            }
        } catch (InterruptedException e) {
            this.d.b(e, "173");
        }
    }

    public h a(String str) {
        try {
            if (this.e.tryLock(3L, TimeUnit.SECONDS)) {
                try {
                    a aVar = this.a;
                    if (aVar == null) {
                        return null;
                    }
                    return aVar.a(str);
                } finally {
                    this.e.unlock();
                }
            }
        } catch (InterruptedException e) {
            this.d.b(e, "173");
        }
        return null;
    }

    public b(g0 g0Var, br.com.topaz.n.b bVar) {
        this.b = g0Var;
        this.c = bVar;
        this.d = new OFDException(g0Var);
    }
}
