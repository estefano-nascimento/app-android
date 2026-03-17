package br.com.topaz.w0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private boolean a = false;
    private int b;
    private String c;
    private int d;

    public boolean d() {
        return this.a;
    }

    public int c() {
        return this.d;
    }

    public int b() {
        return this.b;
    }

    public String a() {
        return this.c;
    }

    public c a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt("l");
            this.c = jSONObject.getString("f");
            this.d = jSONObject.getInt("o");
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }
}
