package com.facetec.sdk;

import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public final class pp extends qe {
    public qe b;

    public pp(qe qeVar) {
        if (qeVar == null) {
            throw new IllegalArgumentException("delegate == null");
        }
        this.b = qeVar;
    }

    @Override // com.facetec.sdk.qe
    public final qe a(long j, TimeUnit timeUnit) {
        return this.b.a(j, timeUnit);
    }

    @Override // com.facetec.sdk.qe
    public final long e_() {
        return this.b.e_();
    }

    @Override // com.facetec.sdk.qe
    public final boolean a_() {
        return this.b.a_();
    }

    @Override // com.facetec.sdk.qe
    public final long b_() {
        return this.b.b_();
    }

    @Override // com.facetec.sdk.qe
    public final qe c(long j) {
        return this.b.c(j);
    }

    @Override // com.facetec.sdk.qe
    public final qe c_() {
        return this.b.c_();
    }

    @Override // com.facetec.sdk.qe
    public final qe d_() {
        return this.b.d_();
    }

    @Override // com.facetec.sdk.qe
    public final void j() throws Throwable {
        this.b.j();
    }
}
