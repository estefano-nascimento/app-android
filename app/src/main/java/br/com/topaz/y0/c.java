package br.com.topaz.y0;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class c {

    @SerializedName("cid")
    private int a;

    @SerializedName("fn")
    private String b;

    @SerializedName("fh")
    private String c;

    @SerializedName("sz")
    private int d;

    @SerializedName("cl")
    private List<b> e = new ArrayList();

    public boolean equals(Object obj) {
        return (obj instanceof c) && b() == ((c) obj).b();
    }

    public void b(String str) {
        this.b = str;
    }

    public int b() {
        return this.a;
    }

    public void a(String str) {
        this.c = str;
    }

    public void a(int i) {
        this.d = i;
    }

    public List<b> a() {
        return this.e;
    }

    public c(int i) {
        this.a = i;
    }
}
