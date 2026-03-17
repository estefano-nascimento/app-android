package br.com.topaz.a0;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private boolean a = false;
    private int b = 300000;
    private int c = 1;
    private int d = 30000;
    private int e = 2000;
    private int f = 10;

    public boolean f() {
        return this.a;
    }

    public void e(int i) {
        this.d = i;
    }

    public int e() {
        return this.d;
    }

    public void d(int i) {
        this.b = i;
    }

    public int d() {
        return this.b;
    }

    public void c(int i) {
        this.e = i;
    }

    public int c() {
        return this.e;
    }

    public void b(int i) {
        this.f = i;
    }

    public int b() {
        return this.f;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a(int i) {
        this.c = i;
    }

    public c a(JSONObject jSONObject) {
        try {
            a(jSONObject.getBoolean("e"));
            d(jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_IMAGE_LINK) * 1000);
            a(jSONObject.getInt("msc"));
            e(jSONObject.getInt(DynamicLink.SocialMetaTagParameters.KEY_SOCIAL_DESCRIPTION) * 1000);
            c(jSONObject.getInt("mssi") * 1000);
            b(jSONObject.getInt("mssc"));
        } catch (Exception unused) {
            a(false);
        }
        return this;
    }

    public int a() {
        return this.c;
    }
}
