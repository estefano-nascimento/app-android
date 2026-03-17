package br.com.topaz.s;

import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class h {

    @SerializedName("i")
    private String a;

    @SerializedName("t")
    private long b;

    @SerializedName(com.appsamurai.storyly.util.ui.blur.c.c)
    private String c;

    @SerializedName("s")
    private int d;

    @SerializedName("msi")
    private transient int e;

    public JSONObject e() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("i", this.a);
        jSONObject.put("t", this.b);
        jSONObject.put(com.appsamurai.storyly.util.ui.blur.c.c, this.c);
        jSONObject.put("s", this.d);
        jSONObject.put("msi", this.e);
        return jSONObject;
    }

    public long d() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public String b() {
        return this.a;
    }

    public void a(JSONObject jSONObject) {
        this.a = jSONObject.getString("i");
        this.b = jSONObject.getLong("t");
        this.c = jSONObject.optString(com.appsamurai.storyly.util.ui.blur.c.c);
        try {
            this.d = jSONObject.getInt("s");
        } catch (JSONException unused) {
            this.d = 2;
        }
        this.e = jSONObject.getInt("msi");
    }

    public void a(int i) {
        this.d = i;
    }

    public int a() {
        return this.e;
    }

    public h(JSONObject jSONObject) {
        a(jSONObject);
    }

    public h(String str, long j, String str2, int i, int i2) {
        this.a = str;
        this.b = j;
        this.c = str2;
        this.d = i;
        this.e = i2;
    }
}
