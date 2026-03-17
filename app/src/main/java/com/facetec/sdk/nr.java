package com.facetec.sdk;

import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: loaded from: classes4.dex */
public final class nr {
    private final Set<nc> c = new LinkedHashSet();

    public final void b(nc ncVar) {
        synchronized (this) {
            this.c.add(ncVar);
        }
    }

    public final void d(nc ncVar) {
        synchronized (this) {
            this.c.remove(ncVar);
        }
    }

    public final boolean e(nc ncVar) {
        boolean zContains;
        synchronized (this) {
            zContains = this.c.contains(ncVar);
        }
        return zContains;
    }
}
