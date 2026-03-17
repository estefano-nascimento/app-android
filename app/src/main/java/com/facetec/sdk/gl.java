package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public final class gl<T> extends gi<T> {
    private final gw<T> a;
    private final eu<T> c;
    private final er<T> d;
    private eo e;
    private final boolean g;
    private volatile fd<T> i;
    private final gl<T>.a f = new a(this, 0);
    private final fb b = null;

    public gl(eu<T> euVar, er<T> erVar, eo eoVar, gw<T> gwVar, boolean z) {
        this.c = euVar;
        this.d = erVar;
        this.e = eoVar;
        this.a = gwVar;
        this.g = z;
    }

    @Override // com.facetec.sdk.fd
    public final T b(gt gtVar) throws Throwable {
        if (this.d == null) {
            return a().b(gtVar);
        }
        es esVarB = fv.b(gtVar);
        if (this.g && esVarB.i()) {
            return null;
        }
        er<T> erVar = this.d;
        this.a.b();
        return erVar.c();
    }

    @Override // com.facetec.sdk.fd
    public final void a(gu guVar, T t) throws IOException {
        eu<T> euVar = this.c;
        if (euVar == null) {
            a().a(guVar, t);
        } else if (this.g && t == null) {
            guVar.g();
        } else {
            this.a.b();
            fv.c(euVar.c(), guVar);
        }
    }

    private fd<T> a() {
        fd<T> fdVar = this.i;
        if (fdVar != null) {
            return fdVar;
        }
        fd<T> fdVarE = this.e.e(this.b, this.a);
        this.i = fdVarE;
        return fdVarE;
    }

    @Override // com.facetec.sdk.gi
    public final fd<T> b() {
        return this.c != null ? this : a();
    }

    final class a {
        private a() {
        }

        /* synthetic */ a(gl glVar, byte b) {
            this();
        }
    }
}
