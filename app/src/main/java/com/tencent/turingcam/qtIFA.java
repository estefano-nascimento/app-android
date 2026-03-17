package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
public final class qtIFA extends FP21m {
    public static LJPko e = new LJPko();
    public static ArrayList<ukkac> f;
    public int a = 0;
    public int b = 0;
    public LJPko c = null;
    public ArrayList<ukkac> d = null;

    static {
        ArrayList<ukkac> arrayList = new ArrayList<>();
        f = arrayList;
        arrayList.add(new ukkac());
    }

    @Override // com.tencent.turingcam.FP21m
    public final FP21m a() {
        return new qtIFA();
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
        LJPko lJPko = this.c;
        if (lJPko != null) {
            pzzwf.a((FP21m) lJPko, 2);
        }
        ArrayList<ukkac> arrayList = this.d;
        if (arrayList != null) {
            pzzwf.a((Collection) arrayList, 3);
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, false);
        this.b = tfwt8.a(this.b, 1, false);
        this.c = (LJPko) tfwt8.a((FP21m) e, 2, false);
        this.d = (ArrayList) tfwt8.a(f, 3, false);
    }
}
