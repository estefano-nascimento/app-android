package br.com.topaz.w;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private JSONObject a;

    public static class a {
        private int a;
        private List<String> b = new ArrayList();

        public int b() {
            return this.a;
        }

        public List<String> a() {
            return this.b;
        }

        a a(JSONObject jSONObject) {
            try {
                this.a = jSONObject.getInt("rt");
                JSONArray jSONArray = jSONObject.getJSONArray("f");
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.b.add(i, jSONArray.get(i).toString());
                }
            } catch (JSONException unused) {
            }
            return this;
        }
    }

    public c a(JSONObject jSONObject) {
        this.a = jSONObject;
        return this;
    }

    public a a(String str) {
        try {
            return new a().a((JSONObject) this.a.get(str));
        } catch (Exception unused) {
            return null;
        }
    }
}
