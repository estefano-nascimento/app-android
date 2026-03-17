package br.com.topaz.b0;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class j {
    private String a;
    private String b;

    public void b(String str) {
        this.a = str;
    }

    public void a(String str) {
        this.b = str;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("ssid", this.a);
        jSONObject.put("bssid", this.b);
        return jSONObject;
    }
}
