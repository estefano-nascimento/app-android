package br.com.topaz.c0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private boolean a;
    private int b;
    private int c;
    private int d;
    private String e;

    public boolean e() {
        return this.a;
    }

    public int d() {
        return this.d;
    }

    public int c() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public String a() {
        return this.e;
    }

    public e a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("gee");
            this.b = jSONObject.getInt("get");
            this.c = jSONObject.getInt("gei");
            this.d = jSONObject.getInt("gmls");
            this.e = jSONObject.getString("geu");
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }
}
