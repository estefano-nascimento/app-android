package br.com.topaz.o;

import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class c0 {
    private String a;
    private String b;
    private int c;
    private String d;
    private long e;

    public String e() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public String c() {
        return this.d;
    }

    public long b() {
        return this.e * 1000;
    }

    public c0 a(JSONObject jSONObject) {
        this.a = jSONObject.getString("ttr");
        this.b = jSONObject.getString("txr");
        this.c = jSONObject.getInt("a");
        this.d = jSONObject.getString("i");
        this.e = jSONObject.has("d") ? jSONObject.getLong("d") : 0L;
        return this;
    }

    public int a() {
        return this.c;
    }
}
