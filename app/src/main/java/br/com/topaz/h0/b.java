package br.com.topaz.h0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private boolean a;
    private int b;
    private int c;
    private boolean d;
    private int e;

    public boolean e() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public void c(int i) {
        this.c = i;
    }

    public int c() {
        return this.c;
    }

    public void b(boolean z) {
        this.a = z;
    }

    public void b(int i) {
        this.b = i;
    }

    public int b() {
        return this.b;
    }

    public void a(boolean z) {
        this.d = z;
    }

    public void a(int i) {
        this.e = i;
    }

    public b a(JSONObject jSONObject) {
        try {
            b(jSONObject.getBoolean("e"));
            b(jSONObject.optInt(com.appsamurai.storyly.util.ui.blur.c.c, 60));
            c(jSONObject.optInt("i", 2) * 1000);
        } catch (JSONException unused) {
            b(false);
        }
        try {
            a(jSONObject.getBoolean("cise"));
            a(jSONObject.optInt("cito", 0) * 1000);
        } catch (JSONException unused2) {
            a(false);
        }
        return this;
    }

    public int a() {
        return this.e;
    }
}
