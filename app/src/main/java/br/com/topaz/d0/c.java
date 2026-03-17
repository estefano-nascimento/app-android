package br.com.topaz.d0;

import br.com.topaz.f1.u;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private u a;
    private List<b> b = new ArrayList();
    private b c;

    public b b(String str) {
        for (b bVar : this.b) {
            if (bVar.b().contains(str)) {
                return bVar;
            }
            if (bVar.b().contains(this.a.a(87))) {
                this.c = bVar;
            }
        }
        b bVar2 = this.c;
        return bVar2 != null ? bVar2 : new b();
    }

    public c a(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("ui");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.b.add(new b().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public c(u uVar) {
        this.a = uVar;
    }
}
