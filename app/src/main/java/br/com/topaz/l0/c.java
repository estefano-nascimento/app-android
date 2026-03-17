package br.com.topaz.l0;

import br.com.topaz.o.g0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private b a;
    private g0 b;
    private br.com.topaz.n.b c;

    public void e(String str) {
        this.a.remove(str);
    }

    public boolean d(String str) {
        b bVar = this.a;
        return bVar != null && bVar.containsKey(str);
    }

    public void d() {
        b bVar = this.a;
        if (bVar == null) {
            return;
        }
        this.b.b("protector_app_cache_v2", this.c.a(bVar.a().toString()));
    }

    public void c() {
        try {
            this.a = new b().a(new JSONObject(this.c.a(this.b.f("protector_app_cache_v2"))));
        } catch (IOException | JSONException unused) {
            this.a = new b();
        }
    }

    public d c(String str) {
        for (String str2 : this.a.keySet()) {
            if (str2.substring(0, str2.lastIndexOf(".")).equals(str)) {
                return this.a.get(str2);
            }
        }
        return null;
    }

    public boolean b() {
        return this.a.isEmpty();
    }

    public d b(String str) {
        return this.a.get(str);
    }

    public boolean a(String str, String str2, String str3, String str4) {
        d dVarA;
        b bVar = this.a;
        return bVar != null && (dVarA = bVar.a(str)) != null && str2.equals(dVarA.a()) && str3.equals(dVarA.i()) && str4.equals(dVarA.l());
    }

    public void a(String str, d dVar) {
        this.a.a(str, dVar);
    }

    public List<String> a() {
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public String a(String str) {
        for (String str2 : this.a.keySet()) {
            if (str2.substring(0, str2.lastIndexOf(".")).equals(str)) {
                return str2;
            }
        }
        return null;
    }

    public c(g0 g0Var, br.com.topaz.n.b bVar) {
        this.b = g0Var;
        this.c = bVar;
    }
}
