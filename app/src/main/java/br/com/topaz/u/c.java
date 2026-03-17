package br.com.topaz.u;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private long b = 86400;
    private int c = 3;
    private boolean a = false;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public c a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.optLong("i", this.b) * 1000;
            this.c = b(jSONObject);
        } catch (Exception unused) {
        }
        return this;
    }

    public long a() {
        return this.b;
    }

    private int b(JSONObject jSONObject) {
        int iOptInt = jSONObject.optInt("m", this.c);
        return iOptInt <= 0 ? this.c : iOptInt;
    }
}
