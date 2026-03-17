package br.com.topaz.i;

import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c0 {
    private String a;
    private String b;
    private long c;
    private String d;
    private String e;
    private String f;

    public void e(String str) {
        this.d = str;
    }

    public void d(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.e = str;
    }

    public void a(String str) {
        this.f = str;
    }

    public void a(long j) {
        this.c = j;
    }

    public String a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("1", this.a);
        jSONObject.put("2", this.b);
        jSONObject.put("3", this.c);
        jSONObject.put("4", this.d);
        jSONObject.put("5", this.e);
        jSONObject.put("6", this.f);
        return jSONObject.toString();
    }
}
