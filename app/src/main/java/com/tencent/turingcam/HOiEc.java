package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class HOiEc extends FP21m implements Cloneable {
    public int a = 0;
    public String b = "";
    public int c = 0;
    public int d = 0;
    public String e = "";
    public long f = 0;

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        pzzwf.a(this.b, 1);
        int i = this.c;
        if (i != 0) {
            pzzwf.a(i, 3);
        }
        int i2 = this.d;
        if (i2 != 0) {
            pzzwf.a(i2, 4);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.b(1, true);
        this.c = tfwt8.a(this.c, 3, false);
        this.d = tfwt8.a(this.d, 4, false);
        this.e = tfwt8.b(5, false);
        this.f = tfwt8.a(this.f, 6, false);
    }
}
