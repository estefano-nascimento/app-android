package br.com.topaz.g0;

import android.graphics.Bitmap;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public class c {
    private String a;
    private Bitmap b;
    private String c;
    private long h;
    private int k;
    private Map<String, Integer> d = new HashMap();
    private boolean e = false;
    private int f = 0;
    private int g = 0;
    private boolean i = false;
    private boolean j = false;

    public boolean j() {
        return this.e;
    }

    public boolean i() {
        return this.i;
    }

    public int h() {
        return this.k;
    }

    public String g() {
        return this.a;
    }

    public String f() {
        return this.c;
    }

    public Bitmap e() {
        return this.b;
    }

    public Map<String, Integer> d() {
        return this.d;
    }

    public void c(boolean z) {
        this.j = z;
    }

    public void c(int i) {
        this.k = i;
    }

    public int c() {
        return this.f;
    }

    public void b(boolean z) {
        this.e = z;
    }

    public void b(String str) {
        this.a = str;
    }

    public void b(int i) {
        this.f = i;
    }

    public int b() {
        return this.g;
    }

    public void a(boolean z) {
        this.i = z;
    }

    public void a(String str) {
        this.c = str;
    }

    public void a(Bitmap bitmap) {
        this.b = bitmap;
    }

    public void a(long j) {
        this.h = j;
    }

    public void a(int i) {
        this.g = i;
    }

    public long a() {
        return this.h;
    }
}
