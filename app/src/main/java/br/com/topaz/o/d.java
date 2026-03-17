package br.com.topaz.o;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private boolean a = false;
    private int b;
    private String c;
    private int d;
    private boolean e;
    private int f;

    public boolean f() {
        return this.e;
    }

    public boolean e() {
        return this.a;
    }

    public int d() {
        return this.f;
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

    public d a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt("l");
            this.c = jSONObject.getString("f");
            this.d = jSONObject.getInt("o");
        } catch (JSONException unused) {
            this.a = false;
        }
        try {
            this.e = jSONObject.getBoolean("re");
            this.f = jSONObject.getInt("ri");
        } catch (JSONException unused2) {
            this.e = false;
            this.f = 0;
        }
        return this;
    }
}
