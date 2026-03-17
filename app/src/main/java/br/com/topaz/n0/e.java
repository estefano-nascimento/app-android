package br.com.topaz.n0;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.RootGiskWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class e implements br.com.topaz.n0.d {
    private static boolean d = false;
    private static boolean e = false;
    private static boolean f = false;
    private static boolean g = false;
    private static boolean h = false;
    private static boolean i = false;
    private static boolean j = false;
    private final RootGiskWrapper a;
    private final PreferenceStorage b;
    private final OFDException c;

    @Override // br.com.topaz.n0.d
    public void g() {
        if (d) {
            return;
        }
        d = true;
        new Thread(new a()).start();
    }

    @Override // br.com.topaz.n0.d
    public void f() {
        if (h) {
            return;
        }
        h = true;
        new Thread(new RunnableC0125e()).start();
    }

    @Override // br.com.topaz.n0.d
    public void e() {
        if (j) {
            return;
        }
        j = true;
        new Thread(new g()).start();
    }

    @Override // br.com.topaz.n0.d
    public void d() {
        if (e) {
            return;
        }
        e = true;
        new Thread(new b()).start();
    }

    @Override // br.com.topaz.n0.d
    public void c() {
        if (g) {
            return;
        }
        g = true;
        new Thread(new d()).start();
    }

    @Override // br.com.topaz.n0.d
    public void b() {
        if (i) {
            return;
        }
        i = true;
        new Thread(new f()).start();
    }

    @Override // br.com.topaz.n0.d
    public void a() {
        if (f) {
            return;
        }
        f = true;
        new Thread(new c()).start();
    }

    class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.a()) {
                        e.this.b.z(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "270");
                }
            } finally {
                boolean unused = e.d = false;
            }
        }

        a() {
        }
    }

    class b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.b()) {
                        e.this.b.q(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "271");
                }
            } finally {
                boolean unused = e.e = false;
            }
        }

        b() {
        }
    }

    class c implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.e()) {
                        e.this.b.n(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "272");
                }
            } finally {
                boolean unused = e.f = false;
            }
        }

        c() {
        }
    }

    class d implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.f()) {
                        e.this.b.c(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "274");
                }
            } finally {
                boolean unused = e.g = false;
            }
        }

        d() {
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.n0.e$e, reason: collision with other inner class name */
    class RunnableC0125e implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.g()) {
                        e.this.b.o(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "275");
                }
            } finally {
                boolean unused = e.h = false;
            }
        }

        RunnableC0125e() {
        }
    }

    class f implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.c()) {
                        e.this.b.F(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "276");
                }
            } finally {
                boolean unused = e.i = false;
            }
        }

        f() {
        }
    }

    class g implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (e.this.a.d()) {
                        e.this.b.m(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    e.this.c.b(e, "277");
                }
            } finally {
                boolean unused = e.j = false;
            }
        }

        g() {
        }
    }

    public e(RootGiskWrapper rootGiskWrapper, PreferenceStorage preferenceStorage, OFDException oFDException) {
        this.a = rootGiskWrapper;
        this.b = preferenceStorage;
        this.c = oFDException;
    }
}
