package br.com.topaz.f1;

import android.util.Base64;

/* JADX INFO: loaded from: classes2.dex */
public class b {
    private int a = 10;

    public byte[] a(String str, int i) {
        return Base64.decode(str, i);
    }

    public byte[] a(String str) {
        return a(str, this.a);
    }

    public String a(byte[] bArr, int i) {
        return Base64.encodeToString(bArr, i);
    }

    public String a(byte[] bArr) {
        return a(bArr, this.a);
    }
}
