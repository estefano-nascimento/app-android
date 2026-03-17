package com.tencent.could.huiyansdk.utils;

/* JADX INFO: loaded from: classes10.dex */
public class b {
    public i<byte[]> a;

    public static final class a {
        public static final b a = new b();
    }

    public boolean a(byte[] bArr) {
        synchronized (b.class) {
            i<byte[]> iVar = this.a;
            if (iVar == null) {
                return false;
            }
            return iVar.release(bArr);
        }
    }
}
