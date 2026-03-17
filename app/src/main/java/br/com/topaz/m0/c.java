package br.com.topaz.m0;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private boolean a = false;
    private int b;
    private int c;

    public boolean c() {
        return this.a;
    }

    public int b() {
        return this.b;
    }

    public c a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK) * 1000;
            this.c = jSONObject.getInt("cd") * 1000;
        } catch (Exception unused) {
            this.a = false;
            this.b = 600000;
            this.c = 86400000;
        }
        return this;
    }

    public int a() {
        return this.c;
    }
}
