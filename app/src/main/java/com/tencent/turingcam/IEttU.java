package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class IEttU extends FP21m {
    public long a = 0;
    public String b = "";

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new IEttU();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        long j = this.a;
        if (j != 0) {
            pzzwf.a(j, 0);
        }
        String str = this.b;
        if (str != null) {
            pzzwf.a(str, 1);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, false);
        this.b = tfwt8.b(1, false);
    }
}
