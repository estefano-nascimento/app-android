package br.com.topaz.b0;

import io.flutter.plugins.firebase.crashlytics.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class i {
    private String a;
    private String b;
    private String c;
    private String d;

    public void d(String str) {
        this.d = str;
    }

    public void c(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.a = str;
    }

    public void a(String str) {
        this.c = str;
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("latitude", this.a);
        jSONObject.put("longitude", this.b);
        jSONObject.put("accuracy", this.c);
        jSONObject.put(Constants.TIMESTAMP, this.d);
        return jSONObject;
    }
}
