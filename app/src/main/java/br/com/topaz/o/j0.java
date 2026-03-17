package br.com.topaz.o;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class j0 {

    @SerializedName("s")
    private String a;

    @SerializedName("b")
    private String b;

    @SerializedName(com.appsamurai.storyly.util.ui.blur.c.c)
    private String c;

    @SerializedName("l")
    private Integer d;

    @SerializedName("f")
    private Integer e;

    @SerializedName("t")
    private Long f;

    @SerializedName(TtmlNode.TAG_P)
    private Boolean g;

    @SerializedName("cb")
    private Integer h;

    @SerializedName("cf0")
    private Integer i;

    @SerializedName("cf1")
    private Integer j;

    @SerializedName("8R")
    private Boolean k;

    public void e(Integer num) {
        this.d = num;
    }

    public void d(Integer num) {
        this.e = num;
    }

    public void c(String str) {
        this.a = str;
    }

    public void c(Integer num) {
        this.h = num;
    }

    public void b(String str) {
        this.c = str;
    }

    public void b(Integer num) {
        this.j = num;
    }

    public void b(Boolean bool) {
        this.g = bool;
    }

    public void a(String str) {
        this.b = str;
    }

    public void a(Long l) {
        this.f = l;
    }

    public void a(Integer num) {
        this.i = num;
    }

    public void a(Boolean bool) {
        this.k = bool;
    }
}
