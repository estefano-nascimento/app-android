package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class LJPko extends FP21m {
    public int a = 2;
    public int b = 0;
    public String c = "";
    public String d = "";
    public String e = "";
    public int f = 0;
    public int g = 0;
    public long h = 0;
    public int i = 0;
    public String j = "";

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new LJPko();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        pzzwf.a(this.b, 1);
        String str = this.c;
        if (str != null) {
            pzzwf.a(str, 2);
        }
        String str2 = this.d;
        if (str2 != null) {
            pzzwf.a(str2, 3);
        }
        String str3 = this.e;
        if (str3 != null) {
            pzzwf.a(str3, 4);
        }
        int i = this.f;
        if (i != 0) {
            pzzwf.a(i, 5);
        }
        int i2 = this.g;
        if (i2 != 0) {
            pzzwf.a(i2, 6);
        }
        long j = this.h;
        if (j != 0) {
            pzzwf.a(j, 7);
        }
        int i3 = this.i;
        if (i3 != 0) {
            pzzwf.a(i3, 8);
        }
        String str4 = this.j;
        if (str4 != null) {
            pzzwf.a(str4, 9);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.a(this.b, 1, true);
        this.c = tfwt8.b(2, false);
        this.d = tfwt8.b(3, false);
        this.e = tfwt8.b(4, false);
        this.f = tfwt8.a(this.f, 5, false);
        this.g = tfwt8.a(this.g, 6, false);
        this.h = tfwt8.a(this.h, 7, false);
        this.i = tfwt8.a(this.i, 8, false);
        this.j = tfwt8.b(9, false);
    }
}
