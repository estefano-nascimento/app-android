package br.com.topaz.y0;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class i {

    @SerializedName("vn")
    private String a;

    @SerializedName("cdl")
    private List<c> b = new ArrayList();

    public boolean equals(Object obj) {
        String str;
        if (!(obj instanceof i) || (str = this.a) == null) {
            return false;
        }
        return str.equals(((i) obj).b());
    }

    public String b() {
        return this.a;
    }

    public List<c> a() {
        return this.b;
    }

    public i(String str) {
        this.a = str;
    }
}
