package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class V124r extends FP21m {
    public static DX7Nf d = new DX7Nf();
    public DX7Nf a = null;
    public byte[] b = null;
    public byte[] c = null;

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new V124r();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        DX7Nf dX7Nf = this.a;
        if (dX7Nf != null) {
            pzzwf.a((FP21m) dX7Nf, 0);
        }
        byte[] bArr = this.b;
        if (bArr != null) {
            pzzwf.a(bArr, 1);
        }
        byte[] bArr2 = this.c;
        if (bArr2 != null) {
            pzzwf.a(bArr2, 2);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = (DX7Nf) tfwt8.a((FP21m) d, 0, false);
        this.b = tfwt8.a(1, false);
        this.c = tfwt8.a(2, false);
    }
}
