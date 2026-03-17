package br.com.topaz.t0;

import com.google.firebase.dynamiclinks.DynamicLink;
import com.google.gson.annotations.SerializedName;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes6.dex */
public class a implements br.com.topaz.u0.d {

    @SerializedName(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_TITLE)
    private long a;

    @SerializedName("ac")
    private int b;

    @SerializedName("i")
    private int c;

    @Override // br.com.topaz.u0.d
    public void a(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            this.a = jSONObject.getLong(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_TITLE);
            this.b = jSONObject.getInt("mc");
            this.c = jSONObject.getInt("ic");
        } catch (JSONException unused) {
        }
    }
}
