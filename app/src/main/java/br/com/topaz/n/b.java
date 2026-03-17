package br.com.topaz.n;

import br.com.topaz.heartbeat.crypto.MidCrypt;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private MidCrypt a;
    private br.com.topaz.i1.b b;

    public byte[] a(String str) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.d());
        sb.append(this.b.c());
        return this.a.a(str, sb.toString());
    }

    public String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.b.d());
        sb.append(this.b.c());
        return new String(this.a.c(bArr, sb.toString()));
    }

    public b(MidCrypt midCrypt, br.com.topaz.i1.b bVar) {
        this.a = midCrypt;
        this.b = bVar;
    }
}
