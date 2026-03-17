package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public class vzMV2 {
    public final String a;
    public final long b;
    public final int c;
    public final String d;
    public final String e;
    public final String f;
    public final String g;
    public int h;
    public int i;

    public static final class spXPg {
        public String a;
        public long b;
        public String c;
        public String d;
        public String e;
        public String f;

        public spXPg(int i) {
        }
    }

    public vzMV2(int i, int i2, int i3) {
        this.a = "";
        this.b = 0L;
        this.c = i;
        this.d = "";
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = i2;
        this.i = i3;
    }

    public static vzMV2 a(int i) {
        return new vzMV2(i, 0, 0);
    }

    public vzMV2(spXPg spxpg) {
        this.h = 0;
        this.i = 0;
        this.a = spxpg.a;
        this.b = spxpg.b;
        this.c = 0;
        this.d = spxpg.c;
        this.e = spxpg.d;
        this.f = spxpg.e;
        this.g = spxpg.f;
    }
}
