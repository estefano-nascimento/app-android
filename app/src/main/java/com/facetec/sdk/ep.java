package com.facetec.sdk;

import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class ep extends es {
    private final fp<String, es> d = new fp<>((byte) 0);

    public final void b(String str, es esVar) {
        fp<String, es> fpVar = this.d;
        if (esVar == null) {
            esVar = eq.b;
        }
        fpVar.put(str, esVar);
    }

    public final void a(String str, String str2) {
        b(str, str2 == null ? eq.b : new ex(str2));
    }

    public final void d(String str, Number number) {
        b(str, number == null ? eq.b : new ex(number));
    }

    public final Set<Map.Entry<String, es>> m() {
        return this.d.entrySet();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof ep) && ((ep) obj).d.equals(this.d);
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }
}
