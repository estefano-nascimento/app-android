package br.com.topaz.m0;

import com.appsamurai.storyly.exoplayer2.extractor.text.ttml.TtmlNode;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class a {

    @SerializedName("t")
    private long a;

    @SerializedName(TtmlNode.TAG_P)
    private String b;

    @SerializedName("h")
    private String c;

    @SerializedName("u")
    private String d;

    @SerializedName("el")
    private List<String> e;

    public void c(String str) {
        this.d = str;
    }

    public void b(String str) {
        this.b = str;
    }

    public void a(List<String> list) {
        this.e = list;
    }

    public void a(String str) {
        this.c = str;
    }

    public void a(long j) {
        this.a = j;
    }
}
