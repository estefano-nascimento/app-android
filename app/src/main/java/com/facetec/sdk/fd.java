package com.facetec.sdk;

import java.io.IOException;

/* JADX INFO: loaded from: classes4.dex */
public abstract class fd<T> {
    public abstract void a(gu guVar, T t) throws IOException;

    public abstract T b(gt gtVar) throws IOException;

    public final fd<T> e() {
        return new fd<T>() { // from class: com.facetec.sdk.fd.3
            @Override // com.facetec.sdk.fd
            public final void a(gu guVar, T t) throws IOException {
                if (t == null) {
                    guVar.g();
                } else {
                    fd.this.a(guVar, t);
                }
            }

            @Override // com.facetec.sdk.fd
            public final T b(gt gtVar) throws IOException {
                if (gtVar.f() == gs.NULL) {
                    gtVar.k();
                    return null;
                }
                return (T) fd.this.b(gtVar);
            }
        };
    }

    public final es a(T t) {
        try {
            gf gfVar = new gf();
            a(gfVar, t);
            return gfVar.c();
        } catch (IOException e) {
            throw new et(e);
        }
    }
}
