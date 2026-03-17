package br.com.topaz.f1;

import br.com.topaz.heartbeat.crypto.MidCrypt;

/* JADX INFO: loaded from: classes2.dex */
public class d {
    private MidCrypt a;
    private b b;

    public byte[] b(byte[] bArr, String str) {
        return this.a.b(bArr, str);
    }

    public byte[] a(byte[] bArr, byte[] bArr2) {
        return this.a.a(bArr, bArr2);
    }

    public String a(byte[] bArr, String str) {
        return this.b.a(this.a.a(bArr, str));
    }

    public String a(String str, String str2) {
        return this.a.c(str, str2);
    }

    public Boolean a(byte[] bArr, String str, byte[] bArr2) {
        return Boolean.valueOf(this.a.a(bArr, str, bArr2) == 0);
    }

    public d(MidCrypt midCrypt, b bVar) {
        this.a = midCrypt;
        this.b = bVar;
    }
}
