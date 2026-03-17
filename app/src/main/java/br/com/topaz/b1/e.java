package br.com.topaz.b1;

import br.com.topaz.b1.a;
import br.com.topaz.b1.c;
import br.com.topaz.heartbeat.utils.OFDException;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private final OFDException a;
    private final f b;
    private final c c;
    private final br.com.topaz.b1.a d;

    class a implements c.b {
        @Override // br.com.topaz.b1.c.b
        public void onSuccess() {
        }

        /* JADX INFO: renamed from: br.com.topaz.b1.e$a$a, reason: collision with other inner class name */
        class C0097a implements a.b {
            @Override // br.com.topaz.b1.a.b
            public void onSuccess() {
            }

            @Override // br.com.topaz.b1.a.b
            public void onFailure(int i) {
                e.this.a.b("225");
            }

            C0097a() {
            }
        }

        @Override // br.com.topaz.b1.c.b
        public void onFailure(int i) {
            e.this.d.a(new C0097a());
            e.this.d.a();
        }

        a() {
        }
    }

    public void a() {
        try {
            if (this.b.f()) {
                this.c.a(new a());
                this.c.a();
            }
        } catch (Exception e) {
            this.a.b(e, "221");
        }
    }

    public e(OFDException oFDException, f fVar, c cVar, br.com.topaz.b1.a aVar) {
        this.a = oFDException;
        this.b = fVar;
        this.c = cVar;
        this.d = aVar;
    }
}
