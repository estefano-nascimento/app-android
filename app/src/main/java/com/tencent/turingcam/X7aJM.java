package com.tencent.turingcam;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public class X7aJM {
    public static final Map<String, spXPg> a;

    static {
        HashMap map = new HashMap();
        a = map;
        map.put("3", new DdNBW());
        map.put("5", new NbXuL());
    }

    public static spXPg a(String str) {
        return (spXPg) ((HashMap) a).get(str);
    }
}
