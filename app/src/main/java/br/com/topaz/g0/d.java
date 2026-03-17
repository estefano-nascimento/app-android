package br.com.topaz.g0;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String a;
    private List<String> b = new ArrayList();
    private int c = 0;

    public String c() {
        return this.a;
    }

    public List<String> b() {
        return this.b;
    }

    public d a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getString("kwt");
            int i = jSONObject.getInt("kwc");
            this.c = i;
            if (i != 0) {
                JSONArray jSONArray = jSONObject.getJSONArray("kwl");
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    this.b.add(jSONArray.getString(i2));
                }
            }
        } catch (JSONException unused) {
        }
        return this;
    }

    public int a() {
        return this.c;
    }
}
