package com.facetec.sdk;

import java.io.IOException;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Type;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes4.dex */
public final class fx<E> extends fd<Object> {
    public static final fb d = new fb() { // from class: com.facetec.sdk.fx.2
        @Override // com.facetec.sdk.fb
        public final <T> fd<T> d(eo eoVar, gw<T> gwVar) {
            Type typeB = gwVar.b();
            if (!(typeB instanceof GenericArrayType) && (!(typeB instanceof Class) || !((Class) typeB).isArray())) {
                return null;
            }
            Type typeA = fn.a(typeB);
            return new fx(eoVar, eoVar.a((gw) gw.d(typeA)), fn.e(typeA));
        }
    };
    private final Class<E> a;
    private final fd<E> e;

    public fx(eo eoVar, fd<E> fdVar, Class<E> cls) {
        this.e = new gk(eoVar, fdVar, cls);
        this.a = cls;
    }

    @Override // com.facetec.sdk.fd
    public final Object b(gt gtVar) throws IOException {
        if (gtVar.f() == gs.NULL) {
            gtVar.k();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        gtVar.a();
        while (gtVar.d()) {
            arrayList.add(this.e.b(gtVar));
        }
        gtVar.e();
        int size = arrayList.size();
        if (this.a.isPrimitive()) {
            Object objNewInstance = Array.newInstance((Class<?>) this.a, size);
            for (int i = 0; i < size; i++) {
                Array.set(objNewInstance, i, arrayList.get(i));
            }
            return objNewInstance;
        }
        return arrayList.toArray((Object[]) Array.newInstance((Class<?>) this.a, size));
    }

    @Override // com.facetec.sdk.fd
    public final void a(gu guVar, Object obj) throws IOException {
        if (obj == null) {
            guVar.g();
            return;
        }
        guVar.a();
        int length = Array.getLength(obj);
        for (int i = 0; i < length; i++) {
            this.e.a(guVar, (E) Array.get(obj, i));
        }
        guVar.b();
    }
}
