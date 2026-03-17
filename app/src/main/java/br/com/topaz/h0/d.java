package br.com.topaz.h0;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private transient boolean a;

    @SerializedName("bts")
    private Long b;

    @SerializedName("ets")
    private Long c;

    @SerializedName("ci")
    private String d;

    @SerializedName("cd")
    private Integer e;

    public boolean b() {
        return this.a;
    }

    public void b(long j) {
        this.c = Long.valueOf(j);
    }

    public void a(boolean z) {
        this.a = z;
    }

    public void a(String str) {
        this.d = str;
    }

    public void a(Integer num) {
        this.e = num;
    }

    public void a(long j) {
        this.b = Long.valueOf(j);
    }

    public String a() {
        return this.d;
    }

    public d(d dVar) {
        this.a = dVar.a;
        this.b = dVar.b;
        this.c = dVar.c;
        this.d = dVar.d;
        this.e = dVar.e;
    }

    public d() {
    }
}
