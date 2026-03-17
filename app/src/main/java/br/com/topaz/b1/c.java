package br.com.topaz.b1;

import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o0.i;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class c extends br.com.topaz.d1.a {
    private final f b;
    private final PreferenceStorage c;
    private final i d;
    private final OFDException e;
    int f;
    private b g;

    public interface b {
        void onFailure(int i);

        void onSuccess();
    }

    @Override // br.com.topaz.d1.b
    public void run() throws Throwable {
        try {
            if (this.b.e() != 2 && (this.b.e() != 3 || this.b.b().isEmpty())) {
                this.g.onFailure(1);
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - this.c.p() < 0 || jCurrentTimeMillis > this.c.p() + ((long) this.b.d())) {
                this.c.v(jCurrentTimeMillis);
                a(this.b.b());
            }
        } catch (Exception e) {
            this.e.b(e, "224");
        }
    }

    public void a(b bVar) {
        this.g = bVar;
    }

    class a implements i.a {
        final /* synthetic */ List a;

        @Override // br.com.topaz.o0.i.a
        public void onFailure(int i) throws Throwable {
            int size = this.a.size();
            c cVar = c.this;
            int i2 = cVar.f + 1;
            cVar.f = i2;
            if (size - 1 >= i2) {
                cVar.g.onFailure(i);
            } else {
                cVar.a((List<String>) this.a);
            }
        }

        @Override // br.com.topaz.o0.i.a
        public void a(long j) {
            c.this.c.d(j);
            c.this.c.k(System.currentTimeMillis());
            c.this.g.onSuccess();
        }

        a(List list) {
            this.a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(List<String> list) throws Throwable {
        if (list.isEmpty()) {
            return;
        }
        this.d.a(list.get(this.f), this.b.c(), new a(list));
    }

    public c(br.com.topaz.x.a aVar, f fVar, PreferenceStorage preferenceStorage, i iVar, OFDException oFDException) {
        super(aVar);
        this.f = 0;
        this.b = fVar;
        this.c = preferenceStorage;
        this.d = iVar;
        this.e = oFDException;
    }
}
