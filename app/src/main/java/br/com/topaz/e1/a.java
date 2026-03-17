package br.com.topaz.e1;

import java.io.Serializable;
import java.lang.reflect.Field;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Serializable {
    private String a;
    private String b;
    private String c;

    public boolean g() {
        return d() && e() && f();
    }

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
            } catch (IllegalAccessException unused) {
            }
            if (obj2 != obj3 && !obj2.equals(obj3)) {
                return false;
            }
        }
        return true;
    }

    public void c(String str) {
        if (str == null) {
            str = "";
        }
        this.c = str;
    }

    public String c() {
        return this.c;
    }

    public void b(String str) {
        if (str == null) {
            str = "";
        }
        this.b = str;
    }

    public String b() {
        return this.b;
    }

    public void a(String str) {
        this.a = str != null ? str.toLowerCase() : "";
    }

    public String a() {
        return this.a;
    }

    private boolean f() {
        if (this.c == null) {
            return false;
        }
        return !r0.isEmpty();
    }

    private boolean e() {
        return this.b.replaceAll("[^0-9]", "").length() >= 3;
    }

    private boolean d() {
        try {
            return this.a.matches("^[a-zA-Z].*");
        } catch (Exception unused) {
            return false;
        }
    }
}
