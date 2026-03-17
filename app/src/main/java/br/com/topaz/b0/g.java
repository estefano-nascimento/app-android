package br.com.topaz.b0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private boolean a = false;
    private String b;
    private int c;
    private int d;

    public boolean d() {
        return this.a;
    }

    public int c() {
        return this.c;
    }

    public String b() {
        return this.b;
    }

    public g a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getString("pk");
            this.c = jSONObject.getInt("pki");
            this.d = jSONObject.getInt("mt");
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }

    public int a() {
        return this.d;
    }
}
