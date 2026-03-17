package br.com.topaz.y0;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a implements Serializable {
    private final String a;
    private transient int d = 2;
    private int b = 1;
    private List<String> c = new ArrayList();

    public boolean equals(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (aVar.b() == null) {
            return false;
        }
        return aVar.b().equals(b());
    }

    public int d() {
        return this.b;
    }

    public List<String> c() {
        return this.c;
    }

    public void b(int i) {
        this.b = i;
    }

    public String b() {
        return this.a;
    }

    public boolean a(String str) {
        if (a() == 3) {
            return true;
        }
        boolean zContains = this.c.contains(str);
        return d() == 2 ? !zContains : zContains;
    }

    public void a(int i) {
        this.d = i;
    }

    public int a() {
        return this.d;
    }

    public a(String str) {
        this.a = str;
    }
}
