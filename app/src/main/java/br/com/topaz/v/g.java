package br.com.topaz.v;

import br.com.topaz.heartbeat.crypto.MidCrypt;
import br.com.topaz.heartbeat.data.PreferenceStorage;
import br.com.topaz.o.g0;
import br.com.topaz.o.k;
import com.google.gson.Gson;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.TimeZone;

/* JADX INFO: loaded from: classes2.dex */
public class g extends br.com.topaz.d1.a {
    private g0 b;
    private MidCrypt c;
    private br.com.topaz.i1.b d;
    private br.com.topaz.f1.e e;
    private PreferenceStorage f;
    private br.com.topaz.o0.d g;

    @Override // br.com.topaz.d1.b
    public void run() {
        try {
            f fVarU = this.b.l().u();
            List<k> listG = this.b.g();
            if (listG.size() == 0) {
                return;
            }
            String json = new Gson().toJson(a(listG));
            String strC = this.c.c(json, fVarU.f());
            String strA = this.c.a(json.getBytes());
            HashMap<String, String> map = new HashMap<>();
            map.put("x-u-id", strA);
            StringBuilder sb = new StringBuilder("");
            sb.append(fVarU.g());
            map.put("x-k-id", sb.toString());
            map.put("Content-Type", "application/octet-stream");
            if (a(fVarU.h(), strC, map)) {
                return;
            }
            this.b.a(listG);
        } catch (Exception unused) {
        }
    }

    private boolean a(List<String> list, String str, HashMap<String, String> map) {
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            if (a(it.next(), str, map)) {
                return true;
            }
        }
        return false;
    }

    private boolean a(String str, String str2, HashMap<String, String> map) {
        return this.g.b(str, map, str2).c() == 201;
    }

    private a a(List<k> list) {
        a aVar = new a();
        aVar.c(this.d.d());
        aVar.d(this.d.c());
        aVar.b(this.e.a(new Date(), TimeZone.getDefault()));
        aVar.f("HB");
        aVar.e("4.31.0.1579451");
        aVar.a(this.f.H());
        aVar.a(list);
        return aVar;
    }

    public g(br.com.topaz.x.a aVar, g0 g0Var, MidCrypt midCrypt, br.com.topaz.i1.b bVar, br.com.topaz.f1.e eVar, PreferenceStorage preferenceStorage, br.com.topaz.o0.d dVar) {
        super(aVar);
        this.b = g0Var;
        this.c = midCrypt;
        this.d = bVar;
        this.e = eVar;
        this.f = preferenceStorage;
        this.g = dVar;
    }
}
