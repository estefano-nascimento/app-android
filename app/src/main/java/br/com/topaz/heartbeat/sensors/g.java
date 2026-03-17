package br.com.topaz.heartbeat.sensors;

import br.com.topaz.f1.u;
import com.google.gson.annotations.SerializedName;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static String f;
    private static String g;
    private static String h;
    private static String i;
    private static String j;
    private boolean c;
    private String d;
    private int e;
    private boolean b = true;
    private List<a> a = new ArrayList();

    public boolean equals(Object obj) {
        if (obj == null || !g.class.isAssignableFrom(obj.getClass())) {
            return false;
        }
        for (Field field : getClass().getDeclaredFields()) {
            if (!field.getName().startsWith("KEY_")) {
                try {
                    Object obj2 = field.get(this);
                    Object obj3 = field.get(obj);
                    if (obj2 != obj3 && !obj2.equals(obj3)) {
                        return false;
                    }
                } catch (IllegalAccessException e) {
                    e.printStackTrace();
                }
            }
        }
        return true;
    }

    public boolean e() {
        return this.c;
    }

    public class a {

        @SerializedName(com.appsamurai.storyly.util.ui.blur.c.c)
        private int a;

        @SerializedName("d")
        private int b;

        @SerializedName("m")
        private int c;

        public int c() {
            return this.c;
        }

        public int b() {
            return this.b;
        }

        public a a(JSONObject jSONObject) {
            this.a = jSONObject.getInt(com.appsamurai.storyly.util.ui.blur.c.c);
            this.b = jSONObject.getInt("d") * 1000;
            this.c = jSONObject.getInt("m") * 1000;
            return this;
        }

        public int a() {
            return this.a;
        }

        public a() {
        }
    }

    public boolean d() {
        return this.b;
    }

    public int c() {
        return this.e;
    }

    public List<a> b() {
        return this.a;
    }

    public String a() {
        return this.d;
    }

    public g a(JSONObject jSONObject) {
        try {
            this.c = jSONObject.getBoolean(g);
        } catch (JSONException unused) {
            this.c = false;
        }
        try {
            this.b = jSONObject.getBoolean(f);
        } catch (JSONException unused2) {
            this.b = true;
        }
        try {
            this.d = jSONObject.getString(h);
        } catch (JSONException unused3) {
            this.d = "";
        }
        try {
            this.e = jSONObject.getInt(i);
        } catch (JSONException unused4) {
            this.e = 0;
            this.c = false;
        }
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(j);
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                try {
                    this.a.add(new a().a(jSONArray.getJSONObject(i2)));
                } catch (JSONException unused5) {
                }
            }
        } catch (JSONException unused6) {
            this.a = new ArrayList();
        }
        return this;
    }

    public g(u uVar) {
        f = uVar.a(52);
        g = uVar.a(53);
        h = uVar.a(54);
        i = uVar.a(55);
        j = uVar.a(56);
    }
}
