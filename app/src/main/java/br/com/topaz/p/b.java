package br.com.topaz.p;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private boolean a;

    public boolean a() {
        return this.a;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public b a(JSONObject jSONObject) {
        try {
            a(jSONObject.getBoolean("e"));
        } catch (JSONException unused) {
            a(false);
        }
        return this;
    }
}
