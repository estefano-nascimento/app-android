package br.com.topaz.heartbeat.qrcode;

import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class QRCodeStructure {

    @SerializedName("e")
    private boolean a = false;

    @SerializedName("u")
    private String b;

    @SerializedName("pki")
    private int c;

    @SerializedName("pk")
    private String d;

    @SerializedName("pvk")
    private String e;

    public boolean e() {
        return this.a;
    }

    public String d() {
        return this.b;
    }

    public int c() {
        return this.c;
    }

    public String b() {
        return this.d;
    }

    public String a() {
        return this.e;
    }

    public QRCodeStructure a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getString("u");
            this.c = jSONObject.getInt("pki");
            this.d = jSONObject.getString("pk");
            this.e = jSONObject.getString("pvk");
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }
}
