package br.com.topaz.z;

import br.com.topaz.heartbeat.face.c;
import com.google.mlkit.vision.common.InputImage;
import com.google.mlkit.vision.face.Face;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    private final br.com.topaz.y.b a;
    private final List<b> b = new ArrayList();
    private final List<b> c = new ArrayList();
    private Iterator<b> d;
    private b e;
    a f;

    public interface a {
        ArrayList<c.a> a();

        void a(InputImage inputImage);
    }

    public b e() {
        b(this.d.next());
        return b();
    }

    public boolean d() {
        return this.d.hasNext();
    }

    public br.com.topaz.y.b c() {
        return this.a;
    }

    public void b(b bVar) {
        this.e = bVar;
    }

    public b b() {
        return this.e;
    }

    public void a(List<Face> list, int i, boolean z) {
        this.a.a(list, i, z);
    }

    public void a(b bVar) {
        this.b.add(bVar);
    }

    public void a(int i, boolean z) {
        if (i <= 0 || i > this.b.size()) {
            return;
        }
        if (z) {
            ArrayList arrayList = new ArrayList(this.b);
            ArrayList arrayList2 = new ArrayList();
            Random random = new Random();
            for (int i2 = 0; i2 < i; i2++) {
                b bVar = (b) arrayList.get(random.nextInt(arrayList.size()));
                arrayList2.add(bVar);
                arrayList.remove(bVar);
            }
            this.c.addAll(arrayList2);
        } else {
            this.c.addAll(this.b.subList(0, i));
        }
        this.d = this.c.iterator();
    }

    public void a(int i, long j) {
        List<b> list = this.c;
        if (list.size() > 1 && i > 2) {
            if (i > list.size() + 1) {
                i = list.size() + 1;
            }
            for (int i2 = i - 2; i2 > 0; i2--) {
                list.add(i2, new d(this, j));
            }
        }
        if (list.size() == 0 && i > 2) {
            for (int i3 = i - 2; i3 > 0; i3--) {
                list.add(new d(this, j));
            }
        }
        if (i > 1) {
            list.add(list.size(), new d(this, j));
        }
        if (i > 0) {
            list.add(0, new d(this, j));
        }
        this.d = this.c.iterator();
    }

    public c a(a aVar) {
        this.f = aVar;
        return this;
    }

    public a a() {
        return this.f;
    }

    public c(br.com.topaz.y.b bVar) {
        this.a = bVar;
    }
}
