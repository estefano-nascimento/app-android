package br.com.topaz.f0;

import br.com.topaz.f1.u;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String e;
    private u f;
    private boolean a = false;
    private boolean b = false;
    private boolean c = false;
    private int d = 1;
    private long g = 1;

    public boolean f() {
        return this.a;
    }

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !d.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            try {
                obj2 = field.get(this);
                obj3 = field.get(obj);
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public boolean e() {
        return this.c;
    }

    public boolean d() {
        return this.b;
    }

    public String c() {
        return this.e;
    }

    public long b() {
        return this.g * 1000;
    }

    public d a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
            this.b = jSONObject.getBoolean("b");
            this.c = jSONObject.getBoolean("d");
            this.d = jSONObject.getInt("t");
            this.e = jSONObject.getString("u");
            this.g = jSONObject.has("ce") ? jSONObject.getLong("ce") : 0L;
        } catch (JSONException unused) {
            this.a = false;
            this.b = false;
            this.c = false;
            this.d = 1;
            this.e = "";
            this.g = 0L;
        }
        return this;
    }

    public int a() {
        return this.d;
    }

    public d(u uVar) {
        this.f = uVar;
        this.e = uVar.a(124);
    }
}
