package br.com.topaz.o;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class b0 {
    private final String a;
    private List<a0> b = new ArrayList();

    public List<a0> a(String str) throws JSONException {
        JSONArray jSONArray = new JSONObject(str).getJSONArray("cl");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.b.add(new a0(this.a).a(jSONArray.getJSONObject(i)));
        }
        return this.b;
    }

    public b0(String str) {
        this.a = str;
    }
}
