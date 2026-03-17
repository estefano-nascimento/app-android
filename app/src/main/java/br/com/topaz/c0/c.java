package br.com.topaz.c0;

import android.content.Context;
import br.com.topaz.c0.a;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.m;
import br.com.topaz.w.b;
import br.com.topaz.w.o;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private Context a;
    private e b;
    private OFDException c;

    class a implements a.b {
        final /* synthetic */ br.com.topaz.w.b a;

        /* JADX INFO: renamed from: br.com.topaz.c0.c$a$a, reason: collision with other inner class name */
        class C0099a implements b.a {
            final /* synthetic */ f a;

            /* JADX INFO: renamed from: br.com.topaz.c0.c$a$a$a, reason: collision with other inner class name */
            class C0100a implements o.c {
                @Override // br.com.topaz.w.o.c
                public void b() {
                }

                @Override // br.com.topaz.w.o.c
                public void e() {
                }

                C0100a() {
                }
            }

            @Override // br.com.topaz.w.b.a
            public void a(m mVar) {
                mVar.a("6", "HB_L");
                mVar.a("7", this.a);
                o oVarB = br.com.topaz.w.a.b(c.this.a, mVar);
                oVarB.a(new C0100a());
                oVarB.run();
            }

            C0099a(f fVar) {
                this.a = fVar;
            }
        }

        @Override // br.com.topaz.c0.a.b
        public void a(f fVar) {
            this.a.a(new C0099a(fVar));
            this.a.run();
        }

        a(br.com.topaz.w.b bVar) {
            this.a = bVar;
        }
    }

    public void a() {
        try {
            new br.com.topaz.c0.a(br.com.topaz.x.c.a(), new d(this.a, this.b, this.c), new a(br.com.topaz.w.a.a(this.a, new m()))).a();
        } catch (Exception unused) {
        }
    }

    public c(Context context, e eVar, OFDException oFDException) {
        this.a = context;
        this.b = eVar;
        this.c = oFDException;
    }
}
