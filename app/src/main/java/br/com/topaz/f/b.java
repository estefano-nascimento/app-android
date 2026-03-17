package br.com.topaz.f;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private String a;
    private int c = -1;
    private List<String> b = new ArrayList();

    public boolean e() {
        return !this.b.isEmpty();
    }

    public boolean d() {
        return this.c != -1;
    }

    public String c() {
        return this.a;
    }

    public void b(String str) {
        this.a = str;
    }

    public List<String> b() {
        return this.b;
    }

    public void a(String str) {
        this.b.add(str);
    }

    public void a(int i) {
        this.c = i;
    }

    public int a() {
        return this.c;
    }
}
