package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class po implements qa {
    private final qa d;

    public po(qa qaVar) {
        if (qaVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.d = qaVar;
    }

    @Override // com.facetec.sdk.qa
    public void c(pk pkVar, long j) throws IOException {
        this.d.c(pkVar, j);
    }

    @Override // com.facetec.sdk.qa, java.io.Flushable
    public void flush() throws IOException {
        this.d.flush();
    }

    @Override // com.facetec.sdk.qa
    public final qe d() {
        return this.d.d();
    }

    @Override // com.facetec.sdk.qa, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d.close();
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append("(");
        sb.append(this.d.toString());
        sb.append(")");
        return sb.toString();
    }
}
