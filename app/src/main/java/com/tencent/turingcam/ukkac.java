package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class ukkac extends FP21m {
    public static ck9wY h = new ck9wY();
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public byte[] d = null;
    public ck9wY e = null;
    public byte[] f = null;
    public int g = 0;

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new ukkac();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        int i = this.b;
        if (i != 0) {
            pzzwf.a(i, 1);
        }
        int i2 = this.c;
        if (i2 != 0) {
            pzzwf.a(i2, 2);
        }
        byte[] bArr = this.d;
        if (bArr != null) {
            pzzwf.a(bArr, 3);
        }
        ck9wY ck9wy = this.e;
        if (ck9wy != null) {
            pzzwf.a((FP21m) ck9wy, 4);
        }
        byte[] bArr2 = this.f;
        if (bArr2 != null) {
            pzzwf.a(bArr2, 5);
        }
        int i3 = this.g;
        if (i3 != 0) {
            pzzwf.a(i3, 6);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.a(this.b, 1, false);
        this.c = tfwt8.a(this.c, 2, false);
        this.d = tfwt8.a(3, false);
        this.e = (ck9wY) tfwt8.a((FP21m) h, 4, false);
        this.f = tfwt8.a(5, false);
        this.g = tfwt8.a(this.g, 6, false);
    }
}
