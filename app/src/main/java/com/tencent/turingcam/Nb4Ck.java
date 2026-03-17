package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class Nb4Ck extends FP21m {
    public int a = 0;
    public float b = 0.0f;
    public float c = 0.0f;
    public float d = 0.0f;
    public float e = 0.0f;

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        pzzwf.a(this.b, 1);
        pzzwf.a(this.c, 2);
        float f = this.d;
        if (f != 0.0f) {
            pzzwf.a(f, 3);
        }
        float f2 = this.e;
        if (f2 != 0.0f) {
            pzzwf.a(f2, 4);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.a(this.b, 1, true);
        this.c = tfwt8.a(this.c, 2, true);
        this.d = tfwt8.a(this.d, 3, false);
        this.e = tfwt8.a(this.e, 4, false);
    }
}
