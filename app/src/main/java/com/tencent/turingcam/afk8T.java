package com.tencent.turingcam;

/* JADX INFO: loaded from: classes10.dex */
public final class afk8T extends FP21m {
    public String a = "";
    public int b = 0;

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new afk8T();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        String str = this.a;
        if (str != null) {
            pzzwf.a(str, 0);
        }
        int i = this.b;
        if (i != 0) {
            pzzwf.a(i, 1);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.b(0, false);
        this.b = tfwt8.a(this.b, 1, false);
    }
}
