package br.com.topaz.v;

import br.com.topaz.o.k;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @SerializedName("1")
    private String a;

    @SerializedName("2")
    private String b;

    @SerializedName("3")
    private String c;

    @SerializedName("6")
    private String d;

    @SerializedName("7")
    private String e;

    @SerializedName("28")
    private String f;

    @SerializedName("errors")
    private List<k> g;

    public void f(String str) {
        this.d = str;
    }

    public void e(String str) {
        this.e = str;
    }

    public void d(String str) {
        this.b = str;
    }

    public void c(String str) {
        this.a = str;
    }

    public void b(String str) {
        this.c = str;
    }

    public void a(List<k> list) {
        this.g = list;
    }

    public void a(String str) {
        this.f = str;
    }
}
