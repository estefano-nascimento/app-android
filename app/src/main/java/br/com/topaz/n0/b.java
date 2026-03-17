package br.com.topaz.n0;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.heartbeat.wrapper.FridaWrapper;

/* JADX INFO: loaded from: classes2.dex */
public class b implements br.com.topaz.n0.a {
    private static boolean d = false;
    private static boolean e = false;
    private static boolean f;
    private final FridaWrapper a;
    private final PreferenceStorage b;
    private final OFDException c;

    @Override // br.com.topaz.n0.a
    public void b() {
        if (d) {
            return;
        }
        d = true;
        new Thread(new a()).start();
    }

    @Override // br.com.topaz.n0.a
    public void a(final int i) {
        if (e) {
            return;
        }
        e = true;
        new Thread(new Runnable() { // from class: br.com.topaz.n0.b$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                this.f$0.b(i);
            }
        }).start();
    }

    @Override // br.com.topaz.n0.a
    public void a() {
        if (f) {
            return;
        }
        f = true;
        new Thread(new RunnableC0124b()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void b(int i) {
        try {
            try {
                if (i == 0 ? this.a.b() : this.a.a()) {
                    this.b.b(System.currentTimeMillis());
                }
            } catch (Exception e2) {
                this.c.b(e2, "093");
            }
        } finally {
            e = false;
        }
    }

    class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (b.this.a.c()) {
                        b.this.b.w(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    b.this.c.b(e, "092");
                }
            } finally {
                boolean unused = b.d = false;
            }
        }

        a() {
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.n0.b$b, reason: collision with other inner class name */
    class RunnableC0124b implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    if (b.this.a.d()) {
                        b.this.b.i(System.currentTimeMillis());
                    }
                } catch (Exception e) {
                    b.this.c.b(e, "095");
                }
            } finally {
                boolean unused = b.f = false;
            }
        }

        RunnableC0124b() {
        }
    }

    public b(FridaWrapper fridaWrapper, PreferenceStorage preferenceStorage, OFDException oFDException) {
        this.a = fridaWrapper;
        this.b = preferenceStorage;
        this.c = oFDException;
    }
}
