package br.com.topaz.e0;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private boolean a = false;
    private int b = 0;
    private int c = 1000;
    private boolean d = false;

    public boolean d() {
        return this.d;
    }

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
        }
        try {
            this.d = jSONObject.getBoolean("wle");
        } catch (Exception unused2) {
            this.d = false;
        }
        return this;
    }

    public int a() {
        return this.c;
    }
}
