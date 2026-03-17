package br.com.topaz.o;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class b {

    @SerializedName("a")
    private String a;

    @SerializedName("bc")
    private String b;

    @SerializedName("bs")
    private int c;

    @SerializedName("n")
    private String d;

    @SerializedName("t")
    private int e;

    @SerializedName("u")
    private List<HashMap<String, String>> f;

    public void c(String str) {
        this.d = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void b(int i) {
        this.e = i;
    }

    public void a(List<HashMap<String, String>> list) {
        this.f = list;
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(int i) {
        this.c = i;
    }
}
