package br.com.topaz.d0;

import br.com.topaz.f1.u;
import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.heartbeat.utils.OFDException;
import br.com.topaz.o.g;
import br.com.topaz.o.g0;
import br.com.topaz.o.v;
import br.com.topaz.o0.m;
import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class d extends br.com.topaz.d1.a {
    private a b;
    private g0 c;
    private PreferenceStorage d;
    private br.com.topaz.o0.d e;
    private br.com.topaz.n.d f;
    private MidCrypt g;
    private br.com.topaz.q.a h;
    private u i;
    private OFDException j;

    public interface a {
        void a(String str);

        void onFinish(int i);
    }

    @Override // br.com.topaz.d1.b
    public void run() {
        List<String> arrayList;
        try {
            if (this.c.t()) {
                arrayList = this.c.l().J();
            } else {
                arrayList = new ArrayList<>();
                arrayList.add(new g(this.i).b(this.d.H()));
            }
            for (String str : arrayList) {
                HashMap<String, String> map = new HashMap<>();
                map.put("If-None-Match", this.d.e(FirebaseAnalytics.Param.INDEX));
                m mVarA = this.e.a(str, map, null);
                if (mVarA.c() == 200 || mVarA.c() < 300) {
                    this.d.a(FirebaseAnalytics.Param.INDEX, mVarA.a());
                    List<br.com.topaz.d0.a> listA = new c(this.i).a(new String(this.f.a(mVarA.b()))).b(this.h.f()).a();
                    for (br.com.topaz.d0.a aVar : listA) {
                        if (v.a().contains(aVar.a()) || a(aVar)) {
                            if (!(this.c.d(aVar.a()) ? this.g.a(this.c.f(aVar.a())) : "").equals(aVar.b())) {
                                m mVarA2 = this.e.a(aVar.a(this.c.l().p0()), null, null);
                                if (mVarA2.c() >= 200 && mVarA2.c() < 300) {
                                    this.c.b(aVar.a(), mVarA2.b());
                                    a aVar2 = this.b;
                                    if (aVar2 != null) {
                                        aVar2.a(aVar.a());
                                    }
                                }
                            }
                        }
                    }
                    this.b.onFinish(listA.size());
                    return;
                }
            }
            this.b.onFinish(0);
        } catch (Exception e) {
            this.j.b(e, "063");
            a aVar3 = this.b;
            if (aVar3 != null) {
                aVar3.onFinish(-1);
            }
        }
    }

    public void a(a aVar) {
        this.b = aVar;
    }

    private boolean a(br.com.topaz.d0.a aVar) {
        Iterator<String> it = v.b().iterator();
        while (it.hasNext()) {
            if (aVar.a().startsWith(it.next())) {
                return true;
            }
        }
        return false;
    }

    public d(br.com.topaz.x.a aVar, g0 g0Var, PreferenceStorage preferenceStorage, br.com.topaz.o0.d dVar, br.com.topaz.n.d dVar2, MidCrypt midCrypt, br.com.topaz.q.a aVar2, u uVar, OFDException oFDException) {
        super(aVar);
        this.c = g0Var;
        this.d = preferenceStorage;
        this.e = dVar;
        this.f = dVar2;
        this.g = midCrypt;
        this.h = aVar2;
        this.i = uVar;
        this.j = oFDException;
    }
}
