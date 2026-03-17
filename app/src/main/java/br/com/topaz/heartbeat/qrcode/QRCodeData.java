package br.com.topaz.heartbeat.qrcode;

import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class QRCodeData {

    @SerializedName("i")
    private String a = "";

    @SerializedName("m")
    private String b = "";

    public String b() {
        return this.b;
    }

    public String a() {
        return this.a;
    }

    public QRCodeData a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.getString("i");
            this.b = jSONObject.getString("m");
        } catch (JSONException unused) {
            this.a = "";
            this.b = "";
        }
        return this;
    }
}
