package br.com.topaz.i;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class b0 {
    private String a = "";
    private long b;

    public String c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("lvn", this.a);
        jSONObject.put("t", this.b);
        return jSONObject.toString();
    }

    public void b(String str) {
        this.a = str;
    }

    public long b() {
        return this.b;
    }

    public void a(long j) {
        this.b = j;
    }

    public String a() {
        return this.a;
    }

    public b0 a(String str) {
        b0 b0Var = new b0();
        try {
            JSONObject jSONObject = new JSONObject(str);
            b0Var.b(jSONObject.getString("lvn"));
            b0Var.a(jSONObject.getLong("t"));
        } catch (Exception unused) {
        }
        return b0Var;
    }
}
