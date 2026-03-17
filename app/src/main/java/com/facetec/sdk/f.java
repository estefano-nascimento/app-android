package com.facetec.sdk;

/* JADX INFO: loaded from: classes4.dex */
final class f<T> {
    private T a = null;

    @FunctionalInterface
    interface d {
        Object create();
    }

    f() {
    }

    final T d(d dVar) {
        T t;
        synchronized (this) {
            if (this.a == null) {
                this.a = (T) dVar.create();
            }
            t = this.a;
        }
        return t;
    }

    final T a() {
        T t;
        synchronized (this) {
            t = this.a;
        }
        return t;
    }

    final void c() {
        synchronized (this) {
            this.a = null;
        }
    }
}
