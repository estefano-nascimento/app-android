package com.tencent.turingcam;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes10.dex */
public final class VoByK extends FP21m implements Cloneable {
    public static Map<String, String> h = null;
    public static Map<Integer, Integer> i = null;
    public static Map<String, String> j = null;
    public static final /* synthetic */ boolean k = true;
    public long a = 0;
    public boolean b = true;
    public long c = 0;
    public Map<String, String> d = null;
    public Map<Integer, Integer> e = null;
    public long f = 0;
    public Map<String, String> g = null;

    @Override // com.tencent.turingcam.FP21m
    public final void a(pZZwF pzzwf) {
        pzzwf.a(this.a, 0);
        pzzwf.a(this.b ? (byte) 1 : (byte) 0, 1);
        pzzwf.a(this.c, 2);
        pzzwf.a((Map) this.d, 3);
        pzzwf.a((Map) this.e, 4);
        pzzwf.a(this.f, 5);
        Map<String, String> map = this.g;
        if (map != null) {
            pzzwf.a((Map) map, 6);
        }
    }

    public final Object clone() {
        try {
            return super.clone();
        } catch (CloneNotSupportedException unused) {
            if (k) {
                return null;
            }
            throw new AssertionError();
        }
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        VoByK voByK = (VoByK) obj;
        return BfUKf.a(this.a, voByK.a) && this.b == voByK.b && BfUKf.a(this.c, voByK.c) && this.d.equals(voByK.d) && this.e.equals(voByK.e) && BfUKf.a(this.f, voByK.f) && this.g.equals(voByK.g);
    }

    public final int hashCode() {
        try {
            throw new Exception("");
        } catch (Exception e) {
            e.printStackTrace();
            return 0;
        }
    }

    @Override // com.tencent.turingcam.FP21m
    public final void a(tfWT8 tfwt8) {
        this.a = tfwt8.a(this.a, 0, true);
        this.b = tfwt8.a(this.b, 1, true);
        this.c = tfwt8.a(this.c, 2, true);
        this.d = (Map) tfwt8.a(h, 3, true);
        this.e = (Map) tfwt8.a(i, 4, true);
        this.f = tfwt8.a(this.f, 5, true);
        this.g = (Map) tfwt8.a(j, 6, false);
    }

    static {
        HashMap map = new HashMap();
        h = map;
        map.put("", "");
        i = new HashMap();
        i.put(0, 0);
        HashMap map2 = new HashMap();
        j = map2;
        map2.put("", "");
    }
}
