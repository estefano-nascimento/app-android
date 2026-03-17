package br.com.topaz.d;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public class d {

    @SerializedName("content")
    private List<b> a;

    public List<b> a() {
        return this.a;
    }

    public d(List<b> list) {
        this.a = list;
    }
}
