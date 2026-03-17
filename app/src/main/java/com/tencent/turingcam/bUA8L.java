package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
public final class bUA8L extends FP21m {
    public static ArrayList<G2SZT> d;
    public int a = 0;
    public int b = 0;
    public ArrayList<G2SZT> c = null;

    static {
        ArrayList<G2SZT> arrayList = new ArrayList<>();
        d = arrayList;
        arrayList.add(new G2SZT());
    }

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new bUA8L();
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        int i = this.a;
        if (i != 0) {
            pzzwf.a(i, 0);
        }
        int i2 = this.b;
        if (i2 != 0) {
            pzzwf.a(i2, 1);
        }
        ArrayList<G2SZT> arrayList = this.c;
        if (arrayList != null) {
            pzzwf.a((Collection) arrayList, 2);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, false);
        this.b = tfwt8.a(this.b, 1, false);
        this.c = (ArrayList) tfwt8.a(d, 2, false);
    }
}
