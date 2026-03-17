package br.com.topaz.c0;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class f {

    @SerializedName("rt")
    private long a;

    @SerializedName("ll")
    private List<b> b = new ArrayList();

    public void a(long j) {
        this.a = j;
    }

    public List<b> a() {
        return this.b;
    }
}
