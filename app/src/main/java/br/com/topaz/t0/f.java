package br.com.topaz.t0;

import br.com.topaz.f1.u;
import com.google.firebase.remoteconfig.FirebaseRemoteConfig;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private boolean a;
    private int b;
    private double c;
    private int d;
    private int e;

    public boolean e() {
        return this.a;
    }

    public double d() {
        return this.c;
    }

    public int c() {
        return this.b;
    }

    public int b() {
        return this.e;
    }

    public f a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean(f);
            this.b = jSONObject.getInt(g);
            this.c = jSONObject.getDouble(h);
            this.d = jSONObject.getInt(i) * 1000;
            this.e = jSONObject.getInt(j) * 1000;
        } catch (JSONException unused) {
            this.a = false;
            this.b = 0;
            this.c = FirebaseRemoteConfig.DEFAULT_VALUE_FOR_DOUBLE;
            this.d = 0;
            this.e = 0;
        }
        return this;
    }

    public int a() {
        return this.d;
    }

    public f(u uVar) {
        f = uVar.a(180);
        g = uVar.a(181);
        h = uVar.a(182);
        i = uVar.a(183);
        j = uVar.a(184);
    }
}
