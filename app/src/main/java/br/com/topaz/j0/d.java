package br.com.topaz.j0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.lang.reflect.Field;
import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class d implements Serializable {

    @SerializedName("1")
    private HashMap<String, Long> a = new HashMap<>();

    @SerializedName("2")
    private HashMap<String, a> b = new HashMap<>();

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
            } catch (IllegalAccessException unused) {
            }
            if (obj2 != obj3 && (obj2 == null || !obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    public void b(HashMap<String, a> map) {
        this.b = map;
    }

    public HashMap<String, a> b() {
        try {
            return this.b;
        } catch (Exception unused) {
            return new HashMap<>();
        }
    }

    public void a(HashMap<String, Long> map) {
        this.a = map;
    }

    public void a(br.com.topaz.e1.a aVar) {
        if (aVar.g()) {
            String strSubstring = aVar.a().substring(0, 1);
            a aVar2 = this.b.get(strSubstring);
            if (aVar2 == null) {
                aVar2 = new a();
            }
            aVar2.b();
            aVar2.a(aVar.b());
            aVar2.b(aVar.c());
            this.b.put(strSubstring, aVar2);
        }
    }

    public HashMap<String, Long> a() {
        return this.a;
    }
}
