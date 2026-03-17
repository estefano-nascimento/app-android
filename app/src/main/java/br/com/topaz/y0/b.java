package br.com.topaz.y0;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes6.dex */
public class b {

    @SerializedName(com.appsamurai.storyly.util.ui.blur.c.c)
    private int a;

    @SerializedName("f")
    private boolean b;

    @SerializedName("t")
    private long c;

    public boolean equals(Object obj) {
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return b() == bVar.b() && a() == bVar.a() && this.b == bVar.c();
    }

    public boolean c() {
        return this.b;
    }

    public long b() {
        return this.c;
    }

    public int a() {
        return this.a;
    }

    public b(int i, boolean z, long j) {
        this.a = i;
        this.b = z;
        this.c = j;
    }
}
