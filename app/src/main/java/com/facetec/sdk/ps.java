package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class ps implements pz {
    private final pz a;

    public final pz a() {
        return this.a;
    }

    public ps(pz pzVar) {
        if (pzVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.a = pzVar;
    }

    @Override // com.facetec.sdk.pz
    public long b(pk pkVar, long j) throws IOException {
        return this.a.b(pkVar, j);
    }

    @Override // com.facetec.sdk.pz
    public final qe d() {
        return this.a.d();
    }

    @Override // com.facetec.sdk.pz, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append(this.a.toString());
        sb.append(")");
        return sb.toString();
    }
}
