package br.com.topaz.n0;

import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    @SerializedName("tcp")
    private boolean a;

    @SerializedName("mem")
    private boolean b;

    @SerializedName("trd")
    private boolean c;

    @SerializedName("i")
    private long d;

    @SerializedName("smm")
    private int e = 0;

    public boolean e() {
        return this.c;
    }

    public boolean d() {
        return this.a;
    }

    public boolean c() {
        return this.b;
    }

    public int b() {
        return this.e;
    }

    public c a(JSONObject jSONObject) {
        try {
            this.d = jSONObject.getLong("i");
            this.a = jSONObject.getBoolean("tcp");
            this.b = jSONObject.getBoolean("mem");
            this.c = jSONObject.getBoolean("trd");
            this.e = jSONObject.optInt("smm", 0);
        } catch (Exception unused) {
        }
        return this;
    }

    public long a() {
        return this.d;
    }
}
