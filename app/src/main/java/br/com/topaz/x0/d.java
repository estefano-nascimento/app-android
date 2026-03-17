package br.com.topaz.x0;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* JADX INFO: loaded from: classes2.dex */
public class d implements Serializable {

    @SerializedName("m")
    private String a;

    @SerializedName("s")
    private String b;

    @SerializedName("n")
    private String c;

    @SerializedName("o")
    private int d;

    public void c(String str) {
        this.b = str;
    }

    public void b(String str) {
        this.a = str;
    }

    public void a(String str) {
        this.c = str;
    }

    public void a(int i) {
        this.d = i;
    }
}
