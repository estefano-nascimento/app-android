package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;

/* JADX INFO: loaded from: classes10.dex */
public final class XnM3A extends kB0t4 {
    public String a = "";
    public ArrayList<uAnWx> b = null;
    public byte[] c = null;
    public VV8k1 d = null;

    static {
        new ArrayList().add(new uAnWx());
    }

    @Override // com.tencent.turingcam.kB0t4
    public final void a(fa2Ik fa2ik) {
        fa2ik.a(this.a, 0);
        fa2ik.a((Collection) this.b, 1);
        byte[] bArr = this.c;
        if (bArr != null) {
            fa2ik.a(bArr, 2);
        }
        VV8k1 vV8k1 = this.d;
        if (vV8k1 != null) {
            fa2ik.a((kB0t4) vV8k1, 3);
        }
    }
}
