package com.facetec.sdk;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class gw<T> {
    private final Type a;
    private final int c;
    private final Class<? super T> e;

    public final Class<? super T> a() {
        return this.e;
    }

    public final Type b() {
        return this.a;
    }

    public final int hashCode() {
        return this.c;
    }

    public gw() {
        Type genericSuperclass = getClass().getGenericSuperclass();
        if (genericSuperclass instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) genericSuperclass;
            if (parameterizedType.getRawType() == gw.class) {
                Type typeD = fn.d(parameterizedType.getActualTypeArguments()[0]);
                this.a = typeD;
                this.e = (Class<? super T>) fn.e(typeD);
                this.c = typeD.hashCode();
                return;
            }
        } else if (genericSuperclass == gw.class) {
            throw new IllegalStateException("TypeToken must be created with a type argument: new TypeToken<...>() {}; When using code shrinkers (ProGuard, R8, ...) make sure that generic signatures are preserved.");
        }
        throw new IllegalStateException("Must only create direct subclasses of TypeToken");
    }

    private gw(Type type) {
        Type typeD = fn.d((Type) Objects.requireNonNull(type));
        this.a = typeD;
        this.e = (Class<? super T>) fn.e(typeD);
        this.c = typeD.hashCode();
    }

    public final boolean equals(Object obj) {
        return (obj instanceof gw) && fn.a(this.a, ((gw) obj).a);
    }

    public final String toString() {
        return fn.c(this.a);
    }

    public static gw<?> d(Type type) {
        return new gw<>(type);
    }

    public static <T> gw<T> c(Class<T> cls) {
        return new gw<>(cls);
    }
}
