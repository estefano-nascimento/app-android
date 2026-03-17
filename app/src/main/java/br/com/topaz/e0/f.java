package br.com.topaz.e0;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private boolean a = false;
    private int b = 0;
    private int c = 1000;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public f a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK) * 1000;
            this.c = jSONObject.getInt("cd") * 1000;
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }

    public int a() {
        return this.c;
    }
}
