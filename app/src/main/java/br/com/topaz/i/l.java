package br.com.topaz.i;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class l {

    @SerializedName("ci")
    private String a;

    @SerializedName("rci")
    private String b;

    @SerializedName("pid")
    private int c;

    @SerializedName("cd")
    private Integer d;

    @SerializedName("bts")
    private Long e;

    @SerializedName("ets")
    private Long f;

    @SerializedName("sts")
    private Long g;

    @SerializedName("ebt")
    private Long h;

    public int f() {
        return this.c;
    }

    public Long e() {
        return this.h;
    }

    public Long d() {
        return this.f;
    }

    public void c(Long l) {
        this.h = l;
    }

    public String c() {
        return this.a;
    }

    public void b(String str) {
        this.b = str;
    }

    public void b(Long l) {
        this.f = l;
    }

    public Integer b() {
        return this.d;
    }

    public void a(String str) {
        this.a = str;
    }

    public void a(Long l) {
        this.e = l;
    }

    public void a(Integer num) {
        this.d = num;
    }

    public void a(int i) {
        this.c = i;
    }

    public Long a() {
        return this.e;
    }
}
