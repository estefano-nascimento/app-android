package br.com.topaz.z0;

import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {

    @SerializedName("e")
    private boolean a;

    @SerializedName("pk")
    private String b;

    @SerializedName("pki")
    private int c;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.c;
    }

    public String a() {
        return this.b;
    }

    public c a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getString("pk");
            this.c = jSONObject.getInt("pki");
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }
}
