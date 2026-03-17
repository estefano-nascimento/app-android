package br.com.topaz.n0;

import com.google.gson.annotations.SerializedName;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    @SerializedName("1")
    private boolean a;

    @SerializedName("2")
    private boolean b;

    @SerializedName("3")
    private boolean c;

    @SerializedName("4")
    private boolean d;

    @SerializedName("5")
    private boolean e;

    @SerializedName("6")
    private boolean f;

    @SerializedName("7")
    private boolean g;

    @SerializedName("i")
    private long h;

    public boolean h() {
        return this.e;
    }

    public boolean g() {
        return this.d;
    }

    public boolean f() {
        return this.c;
    }

    public boolean e() {
        return this.g;
    }

    public boolean d() {
        return this.f;
    }

    public boolean c() {
        return this.b;
    }

    public boolean b() {
        return this.a;
    }

    public f a(JSONObject jSONObject) {
        try {
            this.h = jSONObject.getLong("i");
            try {
                this.a = jSONObject.getBoolean("1");
            } catch (Exception unused) {
            }
            try {
                this.b = jSONObject.getBoolean("2");
            } catch (Exception unused2) {
            }
            try {
                this.c = jSONObject.getBoolean("3");
            } catch (Exception unused3) {
            }
            try {
                this.d = jSONObject.getBoolean("4");
            } catch (Exception unused4) {
            }
            try {
                this.e = jSONObject.getBoolean("5");
            } catch (Exception unused5) {
            }
            try {
                this.f = jSONObject.getBoolean("6");
            } catch (Exception unused6) {
            }
            this.g = jSONObject.getBoolean("7");
        } catch (Exception unused7) {
        }
        return this;
    }

    public long a() {
        return this.h;
    }
}
