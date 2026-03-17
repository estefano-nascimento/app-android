package br.com.topaz.f;

import br.com.topaz.f.f;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;

/* JADX INFO: loaded from: classes2.dex */
public class h extends br.com.topaz.d1.a {
    private b b;
    private List<br.com.topaz.f.b> c;
    private g0 d;
    private f e;
    private d f;
    private OFDException g;

    interface b {
        void a(List<br.com.topaz.f.b> list);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            br.com.topaz.o.g gVarL = this.d.l();
            List<Integer> listB = gVarL.e().b();
            if (gVarL.e().c()) {
                for (br.com.topaz.f.a aVar : this.f.a(this.d.x())) {
                    this.e.a(aVar.b(), aVar.a(), gVarL.e().a(), new a(listB));
                }
                if (this.c.isEmpty()) {
                    return;
                }
                this.b.a(this.c);
            }
        } catch (IOException | JSONException e) {
            this.g.b(e, "020");
        }
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    class a implements f.a {
        final /* synthetic */ List a;

        @Override // br.com.topaz.f.f.a
        public void a(br.com.topaz.f.b bVar) {
            h.this.a(bVar, this.a);
        }

        a(List list) {
            this.a = list;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(br.com.topaz.f.b bVar, List<Integer> list) {
        if (bVar.d() && list.contains(Integer.valueOf(bVar.a()))) {
            return;
        }
        this.c.add(bVar);
    }

    public h(br.com.topaz.x.a aVar, g0 g0Var, f fVar, d dVar, OFDException oFDException) {
        super(aVar);
        this.d = g0Var;
        this.e = fVar;
        this.f = dVar;
        this.g = oFDException;
        this.c = new ArrayList();
    }
}
