package com.facetec.sdk;

import com.facetec.sdk.mu;
import java.io.IOException;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public final class oc implements mu.e {
    private final List<mu> a;
    final nx b;
    private final int c;
    final nl d;
    private final nu e;
    private final int f;
    private final md g;
    private final int h;
    private final mx i;
    private final mo j;
    private int l;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f206o;

    @Override // com.facetec.sdk.mu.e
    public final mx a() {
        return this.i;
    }

    @Override // com.facetec.sdk.mu.e
    public final int b() {
        return this.f206o;
    }

    @Override // com.facetec.sdk.mu.e
    public final int c() {
        return this.f;
    }

    public final nu d() {
        return this.e;
    }

    @Override // com.facetec.sdk.mu.e
    public final int e() {
        return this.h;
    }

    public final md i() {
        return this.g;
    }

    public final mo j() {
        return this.j;
    }

    public oc(List<mu> list, nu nuVar, nx nxVar, nl nlVar, int i, mx mxVar, md mdVar, mo moVar, int i2, int i3, int i4) {
        this.a = list;
        this.d = nlVar;
        this.e = nuVar;
        this.b = nxVar;
        this.c = i;
        this.i = mxVar;
        this.g = mdVar;
        this.j = moVar;
        this.h = i2;
        this.f = i3;
        this.f206o = i4;
    }

    @Override // com.facetec.sdk.mu.e
    public final mw e(mx mxVar) throws IOException {
        return c(mxVar, this.e, this.b, this.d);
    }

    public final mw c(mx mxVar, nu nuVar, nx nxVar, nl nlVar) throws IOException {
        if (this.c >= this.a.size()) {
            throw new AssertionError();
        }
        this.l++;
        if (this.b != null && !this.d.b(mxVar.c())) {
            StringBuilder sb = new StringBuilder("network interceptor ");
            sb.append(this.a.get(this.c - 1));
            sb.append(" must retain the same host and port");
            throw new IllegalStateException(sb.toString());
        }
        if (this.b != null && this.l > 1) {
            StringBuilder sb2 = new StringBuilder("network interceptor ");
            sb2.append(this.a.get(this.c - 1));
            sb2.append(" must call proceed() exactly once");
            throw new IllegalStateException(sb2.toString());
        }
        oc ocVar = new oc(this.a, nuVar, nxVar, nlVar, this.c + 1, mxVar, this.g, this.j, this.h, this.f, this.f206o);
        mu muVar = this.a.get(this.c);
        mw mwVarE = muVar.e(ocVar);
        if (nxVar != null) {
            if (this.c + 1 < this.a.size() && ocVar.l != 1) {
                StringBuilder sb3 = new StringBuilder("network interceptor ");
                sb3.append(muVar);
                sb3.append(" must call proceed() exactly once");
                throw new IllegalStateException(sb3.toString());
            }
        }
        if (mwVarE == null) {
            StringBuilder sb4 = new StringBuilder("interceptor ");
            sb4.append(muVar);
            sb4.append(" returned null");
            throw new NullPointerException(sb4.toString());
        }
        if (mwVarE.b() != null) {
            return mwVarE;
        }
        StringBuilder sb5 = new StringBuilder("interceptor ");
        sb5.append(muVar);
        sb5.append(" returned a response with no body");
        throw new IllegalStateException(sb5.toString());
    }
}
