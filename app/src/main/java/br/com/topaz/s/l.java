package br.com.topaz.s;

import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class l {
    private boolean a = false;

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !l.class.isAssignableFrom(obj.getClass())) {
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

    public boolean a() {
        return this.a;
    }

    public l a(JSONObject jSONObject) {
        try {
            this.a = jSONObject.getBoolean("e");
        } catch (JSONException unused) {
            this.a = false;
        }
        return this;
    }
}
