package br.com.topaz.o;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class i {
    private boolean a;

    public boolean a() {
        return this.a;
    }

    public i a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }
}
