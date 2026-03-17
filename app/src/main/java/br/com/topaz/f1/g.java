package br.com.topaz.f1;

import br.com.topaz.heartbeat.crypto.MidCrypt;

/* JADX INFO: loaded from: classes2.dex */
public class g extends d {
    private br.com.topaz.i1.b c;

    public String a(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.c.d());
        sb.append(this.c.c());
        return super.a(bArr, sb.toString());
    }

    public g(MidCrypt midCrypt, b bVar, br.com.topaz.i1.b bVar2) {
        super(midCrypt, bVar);
        this.c = bVar2;
    }
}
