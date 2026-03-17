package br.com.topaz.s;

import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g0;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class j extends br.com.topaz.d1.a {
    private static Thread h;
    private b b;
    private g0 c;
    private OFDException d;
    private br.com.topaz.s.b e;
    private f f;
    private final int g;

    public interface b {
        void a(List<h> list);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            Thread thread = h;
            if (thread == null || !thread.isAlive()) {
                Thread thread2 = new Thread(new a());
                h = thread2;
                thread2.start();
            }
        } catch (Exception e) {
            this.d.b(e, "177");
        }
    }

    public void a(b bVar) {
        this.b = bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c() {
        h hVarA;
        try {
            if (this.c.q()) {
                this.e.a();
                ArrayList arrayList = new ArrayList();
                for (c cVar : this.c.f()) {
                    String strC = cVar.c();
                    long jE = cVar.e();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (this.e.b(strC)) {
                        jE += this.e.a(strC).d();
                    }
                    boolean z = true;
                    boolean z2 = this.g == i.b;
                    if (cVar.e() == 0 && (!z2 || !br.com.topaz.x.b.b())) {
                        z = false;
                    }
                    if (jCurrentTimeMillis > jE && z) {
                        hVarA = this.f.a(cVar);
                        if (hVarA != null) {
                            arrayList.add(hVarA);
                        }
                    } else if (this.e.a(strC) != null) {
                        hVarA = this.e.a(strC);
                        hVarA.a(3);
                        arrayList.add(hVarA);
                    }
                }
                this.e.a(arrayList);
                List<h> listA = a(arrayList);
                if (listA.isEmpty()) {
                    return;
                }
                this.b.a(listA);
            }
        } catch (Exception e) {
            this.d.b(e, "177");
        }
    }

    class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            j.this.c();
        }

        a() {
        }
    }

    private List<h> a(List<h> list) {
        try {
            for (int size = list.size() - 1; size >= 0; size--) {
                h hVar = list.get(size);
                if (hVar.c() == 2 || hVar.c() == 3 || (this.g == i.c && hVar.a() == 0)) {
                    list.remove(size);
                }
                boolean z = this.g == i.b;
                boolean z2 = hVar.a() == 0;
                if (z && !br.com.topaz.x.b.b() && z2 && list.size() >= size + 1) {
                    list.remove(size);
                }
            }
            return list;
        } catch (Exception e) {
            list.clear();
            this.d.b(e, "180");
            return list;
        }
    }

    public j(br.com.topaz.x.a aVar, g0 g0Var, OFDException oFDException, br.com.topaz.s.b bVar, f fVar, int i) {
        super(aVar);
        this.c = g0Var;
        this.d = oFDException;
        this.e = bVar;
        this.f = fVar;
        this.g = i;
    }
}
