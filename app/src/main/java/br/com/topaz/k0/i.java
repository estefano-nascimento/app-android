package br.com.topaz.k0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private boolean a = true;
    private int b = 200;
    private boolean c = true;

    public boolean c() {
        return this.c;
    }

    public boolean b() {
        return this.a;
    }

    public void b(boolean z) {
        this.c = z;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a(int i) {
        this.b = i;
    }

    public i a(JSONObject jSONObject) {
        try {
            a(jSONObject.getBoolean("e"));
            a(jSONObject.optInt("ci"));
            b(jSONObject.optBoolean("ito"));
        } catch (JSONException unused) {
            a(true);
            a(200);
            b(true);
        }
        return this;
    }

    public int a() {
        return this.b;
    }
}
