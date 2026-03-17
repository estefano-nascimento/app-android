package com.facetec.sdk;

import java.io.IOException;
import java.lang.reflect.Type;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public final class fy implements fb {
    private final fl e;

    public fy(fl flVar) {
        this.e = flVar;
    }

    @Override // com.facetec.sdk.fb
    public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
        Type typeB = gwVar.b();
        Class<? super T> clsA = gwVar.a();
        if (!Collection.class.isAssignableFrom(clsA)) {
            return null;
        }
        Type typeA = fn.a(typeB, (Class<?>) clsA);
        return new a(eoVar, typeA, eoVar.a((gw) gw.d(typeA)), this.e.d(gwVar));
    }

    static final class a<E> extends fd<Collection<E>> {
        private final fs<? extends Collection<E>> c;
        private final fd<E> d;

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ void a(gu guVar, Object obj) throws IOException {
            Collection collection = (Collection) obj;
            if (collection == null) {
                guVar.g();
                return;
            }
            guVar.a();
            Iterator<E> it = collection.iterator();
            while (it.hasNext()) {
                this.d.a(guVar, it.next());
            }
            guVar.b();
        }

        public a(eo eoVar, Type type, fd<E> fdVar, fs<? extends Collection<E>> fsVar) {
            this.d = new gk(eoVar, fdVar, type);
            this.c = fsVar;
        }

        @Override // com.facetec.sdk.fd
        public final /* synthetic */ Object b(gt gtVar) throws IOException {
            if (gtVar.f() == gs.NULL) {
                gtVar.k();
                return null;
            }
            Collection<E> collectionE = this.c.e();
            gtVar.a();
            while (gtVar.d()) {
                collectionE.add(this.d.b(gtVar));
            }
            gtVar.e();
            return collectionE;
        }
    }
}
