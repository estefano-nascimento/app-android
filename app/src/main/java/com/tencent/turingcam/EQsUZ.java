package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class EQsUZ extends kB0t4 {
    public ArrayList<uAnWx> a = null;
    public Map<String, String> b = null;

    static {
        new ArrayList().add(new uAnWx());
        new HashMap().put("", "");
    }

    @Override // com.tencent.turingcam.kB0t4
    public final void a(fa2Ik fa2ik) {
        fa2ik.a("", 0);
        fa2ik.a((Collection) this.a, 1);
        Map<String, String> map = this.b;
        if (map != null) {
            fa2ik.a((Map) map, 2);
        }
    }
}
