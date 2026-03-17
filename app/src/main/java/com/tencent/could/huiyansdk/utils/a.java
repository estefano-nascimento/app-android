package com.tencent.could.huiyansdk.utils;

/* JADX INFO: loaded from: classes10.dex */
public class a {
    public i<byte[]> a;

    /* JADX INFO: renamed from: com.tencent.could.huiyansdk.utils.a$a, reason: collision with other inner class name */
    public static final class C0261a {
        public static final a a = new a();
    }

    public byte[] a() {
        i<byte[]> iVar = this.a;
        if (iVar == null) {
            return null;
        }
        return iVar.acquire();
    }
}
