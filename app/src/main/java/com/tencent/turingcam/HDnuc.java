package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class HDnuc {
    public final int a;
    public final String b;
    public final long c;
    public final long d;
    public final int e;
    public final String f;

    public HDnuc(int i, String str, long j, long j2, int i2, String str2) {
        this.a = i;
        this.b = str;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = str2;
    }

    public HDnuc(int i) {
        this(i, null, System.currentTimeMillis(), 0L, 0, null);
    }
}
