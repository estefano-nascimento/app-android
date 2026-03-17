package br.com.topaz.d;

import br.com.topaz.f1.u;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class a {
    private String b;
    private u d;
    private boolean a = false;
    private boolean c = true;

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !a.class.isAssignableFrom(obj.getClass())) {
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

    public boolean c() {
        return this.a;
    }

    public boolean b() {
        return this.c;
    }

    public String a() {
        return this.b;
    }

    public a a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean(this.d.a(3));
            this.b = jSONObject.getString(this.d.a(4));
            this.c = jSONObject.getBoolean(this.d.a(5));
        } catch (JSONException unused) {
            this.a = false;
            this.b = "";
            this.c = true;
        }
        return this;
    }

    public a(u uVar) {
        this.d = uVar;
        this.b = uVar.a(2);
    }
}
