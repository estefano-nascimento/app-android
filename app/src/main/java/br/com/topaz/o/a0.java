package br.com.topaz.o;

import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a0 {
    private final String a;
    private String b;
    private List<c0> c = new ArrayList();

    public String b() {
        return this.b;
    }

    public List<c0> a() {
        return this.c;
    }

    public a0 a(JSONObject jSONObject) throws JSONException {
        String string = jSONObject.getString("pn");
        this.b = string;
        if (string.equals("#SELF#") && !this.a.equals("")) {
            this.b = this.a;
        }
        JSONArray jSONArray = jSONObject.getJSONArray("fl");
        for (int i = 0; i < jSONArray.length(); i++) {
            this.c.add(new c0().a(jSONArray.getJSONObject(i)));
        }
        return this;
    }

    public a0(String str) {
        this.a = str;
    }
}
