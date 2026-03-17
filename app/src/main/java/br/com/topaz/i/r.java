package br.com.topaz.i;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class r {

    @SerializedName("cb")
    private a a;

    @SerializedName("bc")
    private a b;

    @SerializedName("as")
    private a c;

    @SerializedName("nt")
    private a d;

    @SerializedName("ui")
    private a e;

    public void e(boolean z, long j) {
        this.e = new a(z, j);
    }

    public void d(boolean z, long j) {
        this.d = new a(z, j);
    }

    public void c(boolean z, long j) {
        this.a = new a(z, j);
    }

    public void b(boolean z, long j) {
        this.b = new a(z, j);
    }

    public boolean a() {
        return this.a == null && this.b == null && this.c == null && this.d == null && this.e == null;
    }

    public static class a {

        @SerializedName("v")
        private boolean a;

        @SerializedName("t")
        private long b;

        public a(boolean z, long j) {
            this.a = z;
            this.b = j;
        }
    }

    public void a(boolean z, long j) {
        this.c = new a(z, j);
    }
}
