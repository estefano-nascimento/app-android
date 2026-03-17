package com.tencent.turingcam;

import java.util.HashMap;

/* JADX INFO: loaded from: classes10.dex */
public final /* synthetic */ class tmnyR {
    public static void a(HashMap map, String str, String str2, long j, Bp8QH bp8QH, int i) {
        map.put(str, str2);
        bp8QH.a.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis() - j));
    }
}
