package br.com.topaz.j0;

import br.com.topaz.o.g;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private boolean a = false;
    private int b = 0;
    private List<String> c = new ArrayList();
    private boolean d = false;
    private int e = 0;

    public boolean equals(Object obj) {
        Object obj2;
        Object obj3;
        if (obj == null || !c.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            try {
                obj2 = field.get(this);
                obj3 = field.get(obj);
            } catch (IllegalAccessException unused) {
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public boolean e() {
        return this.a;
    }

    public boolean d() {
        return this.d;
    }

    public List<String> c() {
        return this.c;
    }

    public int b() {
        return this.b;
    }

    public c a(JSONObject jSONObject) {
        try {
            this.b = jSONObject.getInt("t");
            this.a = jSONObject.getBoolean("e");
            this.d = g.a(jSONObject, "cl", false);
            JSONArray jSONArray = jSONObject.getJSONArray("pl");
            this.e = a(jSONObject, "csi", 0);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.c.add(jSONArray.getString(i));
            }
        } catch (Exception unused) {
            this.a = false;
        }
        return this;
    }

    public int a() {
        return this.e;
    }

    private int a(JSONObject jSONObject, String str, int i) {
        try {
            return jSONObject.getInt(str);
        } catch (JSONException unused) {
            return i;
        }
    }
}
