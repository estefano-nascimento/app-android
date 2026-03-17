package br.com.topaz.y0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class g implements Serializable {
    private boolean a;
    private long b;
    private int c;
    private int d;
    private int e;
    private int f;
    private int g;
    private List<String> h;
    private List<a> i;

    public boolean h() {
        return this.a;
    }

    public int g() {
        return this.d;
    }

    public int f() {
        return this.c;
    }

    public void e(int i) {
        this.d = i;
    }

    public int e() {
        return this.e;
    }

    public void d(int i) {
        this.c = i;
    }

    public List<a> d() {
        return this.i;
    }

    public void c(int i) {
        this.e = i;
    }

    public List<String> c() {
        return this.h;
    }

    public void b(List<a> list) {
        this.i = list;
    }

    public void b(int i) {
        this.f = i;
    }

    public long b() {
        return this.b;
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a(List<String> list) {
        this.h = list;
    }

    public void a(long j) {
        this.b = j;
    }

    public void a(int i) {
        this.g = i;
    }

    public g a(JSONObject jSONObject) {
        try {
            a(jSONObject.getBoolean("e"));
            a(jSONObject.getLong("i"));
            d(jSONObject.getInt("mr"));
            e(jSONObject.getInt("mu"));
            c(jSONObject.getInt("d"));
            b(jSONObject.getInt("mc"));
            a(jSONObject.getInt("t"));
            if (a() == 2) {
                JSONArray jSONArray = jSONObject.getJSONArray("el");
                c().clear();
                for (int i = 0; i < jSONArray.length(); i++) {
                    c().add(jSONArray.getString(i));
                }
            }
            JSONArray jSONArray2 = jSONObject.getJSONArray("il");
            d().clear();
            for (int i2 = 0; i2 < jSONArray2.length(); i2++) {
                JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                a aVar = new a(jSONObject2.getString("n"));
                aVar.b(jSONObject2.getInt("t"));
                JSONArray jSONArray3 = jSONObject2.getJSONArray("l");
                for (int i3 = 0; i3 < jSONArray3.length(); i3++) {
                    aVar.c().add(jSONArray3.getString(i3));
                }
                d().add(aVar);
            }
        } catch (Exception unused) {
            a(false);
        }
        return this;
    }

    public a a(String str) {
        a aVar = new a(str);
        if (a() == 2) {
            if (c().contains(str)) {
                return aVar;
            }
            aVar.a(3);
        }
        int iIndexOf = d().indexOf(aVar);
        if (iIndexOf < 0) {
            return aVar;
        }
        a aVar2 = d().get(iIndexOf);
        aVar2.a(1);
        return aVar2;
    }

    public int a() {
        return this.g;
    }

    public g() {
        b(new ArrayList());
        a(new ArrayList());
    }
}
