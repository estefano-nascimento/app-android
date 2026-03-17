package com.tencent.turingcam;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class RbRz0 extends kB0t4 {
    public static ArrayList<Integer> e;
    public String a = "";
    public ArrayList<String> b = null;
    public Map<String, String> c = null;
    public String d = "";

    static {
        new ArrayList().add("");
        new HashMap().put("", "");
        ArrayList<Integer> arrayList = new ArrayList<>();
        e = arrayList;
        arrayList.add(0);
    }

    @Override // com.tencent.turingcam.kB0t4
    public final void a(fa2Ik fa2ik) {
        fa2ik.a(this.a, 0);
        fa2ik.a((Collection) this.b, 1);
        fa2ik.a((Map) this.c, 2);
        String str = this.d;
        if (str != null) {
            fa2ik.a(str, 4);
        }
    }
}
