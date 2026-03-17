package br.com.topaz.o;

import com.google.firebase.dynamiclinks.DynamicLink;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f0 {
    private boolean a = false;
    private boolean b;
    private boolean c;
    private int d;
    private long e;

    public boolean e() {
        return this.a;
    }

    public boolean d() {
        return this.b;
    }

    public boolean c() {
        return this.c;
    }

    public long b() {
        return this.e;
    }

    public f0 a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getBoolean("cpn");
            this.c = jSONObject.getBoolean(DynamicLink.AndroidParameters.KEY_ANDROID_PACKAGE_NAME);
            this.d = jSONObject.getInt("apnmls");
            this.e = jSONObject.getLong("cd") * 1000;
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }

    public int a() {
        return this.d;
    }
}
