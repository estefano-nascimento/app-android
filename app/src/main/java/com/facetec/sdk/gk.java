package com.facetec.sdk;

import com.facetec.sdk.ge;
import java.io.IOException;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

/* JADX INFO: loaded from: classes4.dex */
final class gk<T> extends fd<T> {
    private final fd<T> b;
    private final Type c;
    private final eo e;

    gk(eo eoVar, fd<T> fdVar, Type type) {
        this.e = eoVar;
        this.b = fdVar;
        this.c = type;
    }

    @Override // com.facetec.sdk.fd
    public final T b(gt gtVar) throws IOException {
        return this.b.b(gtVar);
    }

    @Override // com.facetec.sdk.fd
    public final void a(gu guVar, T t) throws IOException {
        fd<T> fdVarB;
        fd<T> fdVarA = this.b;
        Type type = this.c;
        if (t != null && ((type instanceof Class) || (type instanceof TypeVariable))) {
            type = t.getClass();
        }
        if (type != this.c) {
            fdVarA = this.e.a((gw) gw.d(type));
            if (fdVarA instanceof ge.a) {
                fd<T> fdVar = this.b;
                while ((fdVar instanceof gi) && (fdVarB = ((gi) fdVar).b()) != fdVar) {
                    fdVar = fdVarB;
                }
                if (!(fdVar instanceof ge.a)) {
                    fdVarA = this.b;
                }
            }
        }
        fdVarA.a(guVar, t);
    }
}
