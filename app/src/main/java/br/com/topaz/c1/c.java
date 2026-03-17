package br.com.topaz.c1;

import br.com.topaz.f1.u;
import java.lang.reflect.Field;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class c {
    private String a;
    private String b;
    private String c;
    private String d;
    private String e;
    private String f;
    private String g;
    private String h;
    private String i;
    private String j;
    private String k;
    private String l;
    private String m;
    private boolean n = false;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f5o = "";
    private int p;
    private String q;
    private String r;
    private int s;
    private int t;

    public boolean l() {
        return this.n;
    }

    public String k() {
        return this.f5o.concat(this.a);
    }

    public int j() {
        return this.s;
    }

    public String i() {
        return this.f5o.concat(this.f);
    }

    public String h() {
        return this.f5o.concat(this.b);
    }

    public String g() {
        return this.q;
    }

    public String f() {
        return this.r;
    }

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
            } catch (IllegalAccessException e) {
                e.printStackTrace();
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public int e() {
        return this.p;
    }

    public String d() {
        return this.f5o.concat(this.d);
    }

    public String c() {
        return this.f5o.concat(this.e);
    }

    public int b() {
        return this.t;
    }

    public String a() {
        return this.f5o.concat(this.c);
    }

    public c a(JSONObject jSONObject) {
        try {
            this.n = jSONObject.getBoolean(this.g);
            this.f5o = jSONObject.getString(this.h);
            this.p = jSONObject.getInt(this.i);
            this.q = jSONObject.getString(this.j);
            this.r = jSONObject.getString(this.k);
            this.s = jSONObject.getInt(this.l);
            this.t = a(jSONObject, this.m, 0);
        } catch (JSONException unused) {
            this.n = false;
            this.f5o = "";
        }
        return this;
    }

    private int a(JSONObject jSONObject, String str, int i) {
        try {
            return jSONObject.getInt(str);
        } catch (JSONException unused) {
            return i;
        }
    }

    public c(u uVar) {
        this.a = uVar.a(67);
        this.b = uVar.a(68);
        this.c = uVar.a(69);
        this.d = uVar.a(70);
        this.e = uVar.a(71);
        this.f = uVar.a(72);
        this.g = uVar.a(73);
        this.h = uVar.a(74);
        this.i = uVar.a(75);
        this.j = uVar.a(76);
        this.k = uVar.a(77);
        this.l = uVar.a(78);
        this.m = uVar.a(143);
    }
}
