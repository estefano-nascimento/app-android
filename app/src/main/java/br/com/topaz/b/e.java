package br.com.topaz.b;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class e {
    private int b;
    private int c;
    private long d;
    private boolean a = false;
    private boolean e = false;

    public boolean e() {
        return this.e;
    }

    public boolean d() {
        return this.a;
    }

    public int c() {
        return this.b;
    }

    public int b() {
        return this.c;
    }

    public e a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK) * 1000;
            this.c = jSONObject.getInt("sc");
            this.d = jSONObject.getLong("pnmi");
        } catch (Exception unused) {
            this.a = false;
        }
        try {
            this.e = jSONObject.getBoolean("wle");
        } catch (Exception unused2) {
            this.e = false;
        }
        return this;
    }

    public long a() {
        return this.d;
    }
}
