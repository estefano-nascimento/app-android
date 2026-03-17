package br.com.topaz.d0;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private List<String> a = new ArrayList();
    private List<a> b = new ArrayList();

    public List<String> b() {
        return this.a;
    }

    public List<a> a() {
        return this.b;
    }

    public b a(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("pnl");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.a.add(jSONArray.getString(i));
        }
        JSONArray jSONArray2 = jSONObject.getJSONArray("fl");
        for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
            this.b.add(new a().a(jSONArray2.getJSONObject(i2)));
        }
        return this;
    }
}
