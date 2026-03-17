package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class CvowV extends kB0t4 {
    public String a = "";
    public ArrayList<uAnWx> b = null;
    public byte[] c = null;
    public Map<String, String> d = null;
    public VV8k1 e = null;
    public String f = "";
    public int g = 0;

    static {
        new ArrayList().add(new uAnWx());
        new HashMap().put("", "");
    }

    @Override // com.tencent.turingcam.kB0t4
    public final void a(fa2Ik fa2ik) {
        fa2ik.a(this.a, 0);
        fa2ik.a((Collection) this.b, 1);
        fa2ik.a(this.c, 2);
        Map<String, String> map = this.d;
        if (map != null) {
            fa2ik.a((Map) map, 3);
        }
        VV8k1 vV8k1 = this.e;
        if (vV8k1 != null) {
            fa2ik.a((kB0t4) vV8k1, 4);
        }
        String str = this.f;
        if (str != null) {
            fa2ik.a(str, 5);
        }
        fa2ik.a(0, 6);
        fa2ik.a(this.g, 7);
    }
}
