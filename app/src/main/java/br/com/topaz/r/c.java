package br.com.topaz.r;

import java.util.HashMap;

/* JADX INFO: loaded from: classes2.dex */
public class c extends HashMap<String, Object> {
    public boolean[] c() {
        try {
            boolean[] zArr = (boolean[]) get("f");
            if (zArr != null) {
                return zArr;
            }
        } catch (Exception unused) {
        }
        return new boolean[0];
    }

    public boolean[] b() {
        try {
            boolean[] zArr = (boolean[]) get("e");
            if (zArr != null) {
                return zArr;
            }
        } catch (Exception unused) {
        }
        return new boolean[0];
    }

    public void b(boolean[] zArr) {
        put("f", zArr);
    }

    public void a(boolean[] zArr) {
        put("e", zArr);
    }

    public void a(long j) {
        put("t", Long.valueOf(j));
    }

    public void a(int i) {
        put(com.appsamurai.storyly.util.ui.blur.c.c, Integer.valueOf(i));
    }

    public int a() {
        Object obj = get(com.appsamurai.storyly.util.ui.blur.c.c);
        if (obj == null) {
            return 0;
        }
        return ((Integer) obj).intValue();
    }
}
