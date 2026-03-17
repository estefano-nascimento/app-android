package br.com.topaz.j;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import br.com.topaz.a.b;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private final Context a;
    private final OFDException b;
    protected br.com.topaz.a.b c;
    private final g0 e;
    private final br.com.topaz.x.a f;
    private final d g;
    private final Lock d = new ReentrantLock();
    private final ServiceConnection h = new a();

    protected void finalize() throws Throwable {
        d();
        super.finalize();
    }

    public void c() {
        try {
            try {
                this.d.lock();
                if (this.e.l().j().b()) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.a != null && this.c == null && (this.g.a() == -1 || a() < jCurrentTimeMillis)) {
                        this.a.bindService(new Intent(this.a, (Class<?>) br.com.topaz.j.a.class), this.h, 1);
                    }
                }
            } catch (Exception unused) {
                this.b.b("183");
            }
        } finally {
            this.d.unlock();
        }
    }

    protected void b() {
        try {
            new b(this.f).a();
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d() {
        Context context = this.a;
        if (context == null || this.c == null) {
            return;
        }
        context.unbindService(this.h);
    }

    class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            c.this.c = null;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            c.this.c = b.a.a(iBinder);
            c.this.b();
        }

        @Override // android.content.ServiceConnection
        public void onNullBinding(ComponentName componentName) {
            c.this.c = null;
        }

        a() {
        }
    }

    class b extends br.com.topaz.d1.a {
        @Override // br.com.topaz.d1.b
        public void run() {
            try {
                try {
                    c.this.d.lock();
                    br.com.topaz.a.b bVar = c.this.c;
                    if (bVar != null && bVar.a()) {
                        c.this.g.a(System.currentTimeMillis());
                    }
                } catch (Exception unused) {
                    c.this.b.b("184");
                }
            } finally {
                c.this.d();
                c.this.d.unlock();
            }
        }

        b(br.com.topaz.x.a aVar) {
            super(aVar);
        }
    }

    private long a() {
        try {
            return this.g.a() + this.e.l().j().a();
        } catch (Exception unused) {
            return 60000L;
        }
    }

    public c(Context context, br.com.topaz.x.a aVar, g0 g0Var, d dVar, OFDException oFDException) {
        this.a = context;
        this.e = g0Var;
        this.f = aVar;
        this.g = dVar;
        this.b = oFDException;
    }
}
