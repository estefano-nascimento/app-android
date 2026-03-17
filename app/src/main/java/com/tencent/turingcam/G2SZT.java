package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class G2SZT extends FP21m {
    public static IEttU k = new IEttU();
    public int a = 0;
    public int b = 0;
    public int c = 0;
    public int d = 0;
    public int e = 0;
    public byte[] f = null;
    public IEttU g = null;
    public byte[] h = null;
    public int i = 0;
    public String j = "";

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new G2SZT();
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
        pzzwf.a(this.d, 3);
        int i3 = this.e;
        if (i3 != 0) {
            pzzwf.a(i3, 4);
        }
        byte[] bArr = this.f;
        if (bArr != null) {
            pzzwf.a(bArr, 5);
        }
        IEttU iEttU = this.g;
        if (iEttU != null) {
            pzzwf.a((FP21m) iEttU, 6);
        }
        byte[] bArr2 = this.h;
        if (bArr2 != null) {
            pzzwf.a(bArr2, 7);
        }
        int i4 = this.i;
        if (i4 != 0) {
            pzzwf.a(i4, 8);
        }
        String str = this.j;
        if (str != null) {
            pzzwf.a(str, 9);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.a(this.b, 1, false);
        this.c = tfwt8.a(this.c, 2, false);
        this.d = tfwt8.a(this.d, 3, false);
        this.e = tfwt8.a(this.e, 4, false);
        this.f = tfwt8.a(5, false);
        this.g = (IEttU) tfwt8.a((FP21m) k, 6, false);
        this.h = tfwt8.a(7, false);
        this.i = tfwt8.a(this.i, 8, false);
        this.j = tfwt8.b(9, false);
    }
}
