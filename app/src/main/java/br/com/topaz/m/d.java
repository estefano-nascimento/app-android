package br.com.topaz.m;

import br.com.topaz.f1.u;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String c;
    private String d;
    private boolean b = true;
    private List<String> a = new ArrayList();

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

    public List<String> b() {
        return this.a;
    }

    public boolean a() {
        return this.b;
    }

    public d a(JSONObject jSONObject) {
        try {
            this.b = jSONObject.getBoolean(this.c);
        } catch (JSONException unused) {
            this.b = true;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(this.d);
            for (int i = 0; i < jSONArray.length(); i++) {
                this.a.add(jSONArray.getString(i));
            }
        } catch (JSONException unused2) {
            this.a = new ArrayList();
        }
        return this;
    }

    public d(u uVar) {
        this.c = uVar.a(57);
        this.d = uVar.a(58);
    }
}
