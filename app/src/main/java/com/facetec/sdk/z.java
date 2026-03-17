package com.facetec.sdk;

import android.content.Context;
import com.facetec.sdk.ab;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
final class z {
    private Context a;
    private int c = 50;
    private int d = 3;
    private ag e = new ag();
    private ab b = null;
    private ac h = ac.INITIALIZED;
    private q j = new q();
    private List<q> f = new ArrayList();
    private List<q> g = new ArrayList();
    private int i = -1;
    private int m = 0;
    private boolean k = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f217o = false;
    private boolean l = false;
    private int n = 0;

    z(Context context) {
        this.a = context;
    }

    final void c(boolean z) {
        synchronized (this) {
            if (this.h != ac.STARTED && !this.l) {
                this.h = ac.STARTED;
                this.k = false;
                this.f217o = false;
                this.i++;
                this.e.d(false);
                int i = this.i;
                if (i != 0) {
                    if (!z && i > 0 && this.j.e.size() > 0) {
                        this.m = 0;
                        if (this.f.size() == 50) {
                            this.f.remove(0);
                        }
                        this.j.a = new ArrayList();
                        this.f.add(this.j);
                        this.j = new q();
                    }
                    return;
                }
                if (this.b == null) {
                    this.b = d.e(this.a);
                }
                ArrayList arrayList = new ArrayList();
                for (v vVar : this.b.a) {
                    if (vVar.a.size() > 0) {
                        arrayList.add(vVar.a);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ArrayList arrayList3 = new ArrayList();
                    q qVar = new q();
                    qVar.e = (List) arrayList.get(i2);
                    for (int i3 = 0; i3 < qVar.e.size(); i3++) {
                        for (int i4 = 0; i4 < qVar.e.get(i3).size(); i4++) {
                            aa aaVar = new aa();
                            aaVar.d = i3;
                            aaVar.b = qVar.e.get(i3).get(i4).intValue();
                            arrayList3.add(aaVar);
                        }
                    }
                    qVar.b = arrayList3;
                    arrayList2.add(qVar);
                }
                this.g.addAll(arrayList2);
            }
        }
    }

    final void a(boolean z, final Runnable runnable) {
        synchronized (this) {
            if (this.h != ac.ENDED && !this.l) {
                this.h = ac.ENDED;
                if (z) {
                    this.n = 0;
                } else {
                    int i = this.n + 1;
                    this.n = i;
                    if (i > 3) {
                        this.j = new q();
                        this.e.d(true);
                        return;
                    }
                }
                dk.e(new Runnable() { // from class: com.facetec.sdk.z$$ExternalSyntheticLambda1
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f$0.a(runnable);
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public void a(Runnable runnable) {
        synchronized (this) {
            e(0);
            ArrayList arrayList = new ArrayList();
            int i = 0;
            int i2 = -1;
            while (i < this.j.b.size()) {
                aa aaVar = this.j.b.get(i);
                if (i2 == -1 || i2 != aaVar.d) {
                    ArrayList arrayList2 = new ArrayList();
                    int i3 = aaVar.d;
                    int i4 = i;
                    while (i < this.j.b.size() && this.j.b.get(i).d == i3) {
                        arrayList2.add(Integer.valueOf(this.j.b.get(i).b));
                        i4 = i;
                        i++;
                    }
                    arrayList.add(arrayList2);
                    i2 = i3;
                    i = i4;
                }
                i++;
            }
            this.j.e = arrayList;
            y yVar = new y();
            q qVar = this.j;
            List<q> list = this.f;
            List<q> list2 = this.g;
            yVar.d = qVar;
            w wVar = yVar.b;
            wVar.d = new ArrayList(list2);
            wVar.c = new ArrayList(list);
            wVar.c.add(qVar);
            wVar.b = ad.a(wVar.c);
            wVar.e = new ArrayList(qVar.e);
            wVar.a = ad.a(list).size();
            wVar.h = new ArrayList();
            wVar.h.add(wVar.b);
            for (int i5 = 0; i5 < list2.size(); i5++) {
                wVar.h.add(list2.get(i5).e);
            }
            wVar.g = new ArrayList();
            for (int i6 = 0; i6 < wVar.h.size(); i6++) {
                wVar.g.addAll(wVar.h.get(i6));
            }
            yVar.e = yVar.e(yVar.b.e, 0, u.INTRA_SESSION);
            yVar.a = yVar.e(yVar.b.b, yVar.b.a, u.INTRA_FACETEC_SESSION);
            yVar.c = yVar.e(yVar.b.g, yVar.b.b.size(), u.INTER_FACETEC_SESSION);
            yVar.d.i = yVar.e ? x.DETECTED : x.NOT_DETECTED;
            yVar.d.j = yVar.a ? x.DETECTED : x.NOT_DETECTED;
            yVar.d.f = yVar.c ? x.DETECTED : x.NOT_DETECTED;
            yVar.b = new w();
            this.j = yVar.d;
            if (runnable != null) {
                runnable.run();
            }
            this.e.d(true);
            dk.e(new Runnable() { // from class: com.facetec.sdk.z$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    this.f$0.i();
                }
            });
        }
    }

    final void c() {
        synchronized (this) {
            this.f = null;
            this.g = null;
            this.b = null;
            this.l = true;
            this.e.d(true);
        }
    }

    final q a() {
        q qVar;
        synchronized (this) {
            qVar = this.j;
        }
        return qVar;
    }

    final boolean d() {
        ac acVar;
        ac acVar2;
        synchronized (this) {
            acVar = this.h;
            acVar2 = ac.STARTED;
        }
        return acVar == acVar2;
    }

    final boolean e() {
        ac acVar;
        ac acVar2;
        synchronized (this) {
            acVar = this.h;
            acVar2 = ac.ENDED;
        }
        return acVar == acVar2;
    }

    final boolean b() {
        synchronized (this) {
            if (this.h == ac.STARTED) {
                if (!this.l) {
                    return true;
                }
            }
            return false;
        }
    }

    final void a(byte[] bArr) {
        synchronized (this) {
            if (b() && bArr.length != 0) {
                aa aaVar = new aa();
                aaVar.e = bArr;
                aaVar.a = this.j.b.size();
                aaVar.d = this.i;
                this.j.b.add(aaVar);
                if (this.j.b.size() % 20 == 0) {
                    this.f217o = true;
                }
                if (this.f217o && !this.k) {
                    e(this.m);
                }
            }
        }
    }

    private void e(int i) {
        if (i == 0 || (!this.k && this.f217o)) {
            this.k = true;
            this.f217o = false;
            while (i < this.j.b.size()) {
                if (this.j.b.get(i).e.length != 0) {
                    this.j.b.get(i).b = Arrays.hashCode(this.j.b.get(i).e);
                    this.j.b.get(i).e = new byte[0];
                    this.m = i + 1;
                }
                i++;
            }
            this.k = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i() {
        synchronized (this) {
            if (this.l) {
                t.c(this.a, c.F2F_ERROR, "Error 4472", (Throwable) null);
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (this.f.size() > 0) {
                List<q> list = this.f;
                arrayList = new ArrayList(Arrays.asList(list.get(list.size() - 1)));
            }
            arrayList.add(this.j);
            ArrayList<q> arrayList2 = new ArrayList(Arrays.asList(ad.d(arrayList)));
            arrayList2.addAll(this.g);
            ab abVar = new ab(this.a);
            ArrayList arrayList3 = new ArrayList();
            for (q qVar : arrayList2) {
                v vVar = new v();
                vVar.a = qVar.e;
                vVar.d = qVar.e.size();
                vVar.b = qVar.i;
                vVar.e = qVar.j;
                vVar.h = qVar.f;
                vVar.c = ad.d(vVar.b().toString());
                arrayList3.add(vVar);
            }
            abVar.a = arrayList3;
            abVar.d = arrayList2.size();
            abVar.e = ad.d(abVar.e().toString());
            abVar.e = ad.d(abVar.e().toString());
            if (abVar.e > 4500) {
                abVar.a.remove(abVar.a.size() - 1);
                abVar.e = ad.d(abVar.e().toString());
                List<ab.e> listC = abVar.c();
                for (int size = listC.size() - 1; size >= 0 && abVar.e > 4500; size--) {
                    abVar.a.remove(listC.get(size).d);
                    abVar.e = ad.d(abVar.e().toString());
                }
            }
            this.b = abVar;
            d.c(this.a, abVar);
        }
    }

    final void h() {
        if (e()) {
            ag agVar = this.e;
            synchronized (agVar.a) {
                if (agVar.e) {
                    return;
                }
                try {
                    agVar.a.wait(5000L);
                    if (!ag.c && !agVar.e) {
                        throw new AssertionError();
                    }
                } catch (InterruptedException unused) {
                }
            }
        }
    }
}
