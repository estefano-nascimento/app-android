package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
public final class e7l68 extends FP21m {
    public static ArrayList<Nb4Ck> e;
    public long a = 0;
    public int b = 0;
    public ArrayList<Nb4Ck> c = null;
    public int d = 0;

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        pzzwf.a(this.b, 1);
        pzzwf.a((Collection) this.c, 2);
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.a(this.b, 1, true);
        if (e == null) {
            ArrayList<Nb4Ck> arrayList = new ArrayList<>();
            e = arrayList;
            arrayList.add(new Nb4Ck());
        }
        this.c = (ArrayList) tfwt8.a(e, 2, true);
    }
}
