package br.com.topaz.o;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: loaded from: classes2.dex */
public class s {

    @SerializedName("tcp")
    private long a;

    @SerializedName("mem")
    private long b;

    @SerializedName("trd")
    private long c;

    public s(long j, long j2, long j3) {
        this.a = j;
        this.b = j2;
        this.c = j3;
    }
}
