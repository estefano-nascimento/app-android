package br.com.topaz.e;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private boolean a;
    private int b;
    private List<String> c;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public List<String> a() {
        return this.c;
    }

    public a a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt("s");
            this.c = b(jSONObject);
        } catch (Exception unused) {
        }
        return this;
    }

    private List<String> b(JSONObject jSONObject) throws JSONException {
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArray = jSONObject.getJSONArray("l");
        for (int i = 0; i < jSONArray.length(); i++) {
            arrayList.add(jSONArray.getString(i));
        }
        return arrayList;
    }
}
