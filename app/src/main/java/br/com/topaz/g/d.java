package br.com.topaz.g;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private boolean a;
    private int b;
    private String c;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public String a() {
        return this.c;
    }

    public d a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt("m");
            this.c = jSONObject.getString("k");
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }
}
