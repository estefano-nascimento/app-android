package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class DX7Nf extends FP21m {
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new DX7Nf();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        int i = this.a;
        if (i != 0) {
            pzzwf.a(i, 0);
        }
        pzzwf.a(this.b, 1);
        int i2 = this.c;
        if (i2 != 0) {
            pzzwf.a(i2, 2);
        }
        int i3 = this.d;
        if (i3 != 0) {
            pzzwf.a(i3, 3);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, false);
        this.b = tfwt8.a(this.b, 1, false);
        this.c = tfwt8.a(this.c, 2, false);
        this.d = tfwt8.a(this.d, 3, false);
    }
}
