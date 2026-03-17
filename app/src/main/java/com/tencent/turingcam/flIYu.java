package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class flIYu {
    public final int a;
    public final byte[] b;
    public final String c;
    public final String d;
    public final int e;

    public flIYu(int i, byte[] bArr, String str, String str2, int i2) {
        this.a = i;
        this.b = bArr;
        this.c = str;
        this.d = str2;
        this.e = i2;
    }

    public String toString() {
        StringBuilder sbA = yMdp8.a("symmetricAlgorithm : ");
        sbA.append(this.a);
        sbA.append(" randomKey : ");
        sbA.append(this.c);
        sbA.append(" sessionId : ");
        sbA.append(this.d);
        sbA.append(" expireTime : ");
        sbA.append(this.e);
        return sbA.toString();
    }
}
