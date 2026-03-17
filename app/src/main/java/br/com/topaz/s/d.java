package br.com.topaz.s;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    public List<c> a(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            JSONArray jSONArray = new JSONObject(str).getJSONArray("rl");
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                c cVar = new c();
                cVar.a(jSONObject.getString("i"));
                cVar.a(e.a(jSONObject.getInt("mt")));
                cVar.b(jSONObject.getString("r"));
                cVar.a(a(jSONObject, "bi", 0));
                cVar.b(a(jSONObject, com.appsamurai.storyly.util.ui.blur.c.c, 0));
                cVar.a(g.a(jSONObject.getInt("rt")));
                cVar.c(a(jSONObject, "msi", 0));
                arrayList.add(cVar);
            }
            return arrayList;
        } catch (JSONException unused) {
            return new ArrayList();
        }
    }

    private int a(JSONObject jSONObject, String str, int i) {
        try {
            return jSONObject.getInt(str);
        } catch (JSONException unused) {
            return i;
        }
    }
}
