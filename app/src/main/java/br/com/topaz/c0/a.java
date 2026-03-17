package br.com.topaz.c0;

import br.com.topaz.c0.d;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
public class a extends br.com.topaz.d1.a {
    private static AtomicBoolean e;
    private d b;
    private b c;
    private d.c d;

    public interface b {
        void a(f fVar);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        if (e.compareAndSet(false, true)) {
            C0098a c0098a = new C0098a();
            this.d = c0098a;
            this.b.a(c0098a);
            this.b.c();
        }
    }

    /* JADX INFO: renamed from: br.com.topaz.c0.a$a, reason: collision with other inner class name */
    class C0098a implements d.c {
        @Override // br.com.topaz.c0.d.c
        public void a(f fVar) {
            a.this.a(fVar);
        }

        @Override // br.com.topaz.c0.d.c
        public void a() {
            a.e.set(false);
        }

        C0098a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(f fVar) {
        e.set(false);
        if (fVar.a().size() > 0) {
            this.c.a(fVar);
        }
    }

    public a(br.com.topaz.x.a aVar, d dVar, b bVar) {
        super(aVar);
        this.b = dVar;
        this.c = bVar;
        if (e == null) {
            e = new AtomicBoolean(false);
        }
    }
}
