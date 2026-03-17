package com.facetec.sdk;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class en extends es implements Iterable<es> {
    private final ArrayList<es> d = new ArrayList<>();

    public final void c(String str) {
        this.d.add(str == null ? eq.b : new ex(str));
    }

    public final void c(es esVar) {
        if (esVar == null) {
            esVar = eq.b;
        }
        this.d.add(esVar);
    }

    @Override // java.lang.Iterable
    public final Iterator<es> iterator() {
        return this.d.iterator();
    }

    private es k() {
        int size = this.d.size();
        if (size == 1) {
            return this.d.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size ".concat(String.valueOf(size)));
    }

    @Override // com.facetec.sdk.es
    public final Number b() {
        return k().b();
    }

    @Override // com.facetec.sdk.es
    public final String c() {
        return k().c();
    }

    @Override // com.facetec.sdk.es
    public final double d() {
        return k().d();
    }

    @Override // com.facetec.sdk.es
    public final long a() {
        return k().a();
    }

    @Override // com.facetec.sdk.es
    public final int e() {
        return k().e();
    }

    @Override // com.facetec.sdk.es
    public final boolean h() {
        return k().h();
    }

    public final boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof en) && ((en) obj).d.equals(this.d);
        }
        return true;
    }

    public final int hashCode() {
        return this.d.hashCode();
    }
}
