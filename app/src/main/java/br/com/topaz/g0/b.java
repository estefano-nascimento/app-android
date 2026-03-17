package br.com.topaz.g0;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private boolean a;
    private int b;
    private int c;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public b a(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("lvt");
            this.a = jSONObject2.optBoolean("e");
            this.b = jSONObject2.optInt("lmsw", 0);
            this.c = jSONObject2.optInt("lmcr", 0);
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }

    public int a() {
        return this.c;
    }
}
