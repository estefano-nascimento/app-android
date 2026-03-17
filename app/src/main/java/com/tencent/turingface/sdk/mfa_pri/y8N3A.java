package com.tencent.turingface.sdk.mfa_pri;

/* JADX INFO: loaded from: classes10.dex */
public class y8N3A {
    public final int a;
    public final int b;
    public final int c;
    public final byte[] d;

    public static final class spXPg {
        public int a = 0;
        public int b = 0;
        public int c = 0;
        public byte[] d = new byte[0];
    }

    public y8N3A(spXPg spxpg) {
        this.a = spxpg.a;
        this.b = spxpg.b;
        this.c = spxpg.c;
        this.d = spxpg.d;
    }

    public static y8N3A a(int i) {
        spXPg spxpg = new spXPg();
        spxpg.a = i;
        return new y8N3A(spxpg);
    }

    public boolean a() {
        return this.a == 0;
    }
}
