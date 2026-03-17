package com.appsamurai.storyly.util;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class r<T> {
    public T a;

    public r(T t) {
        this.a = t;
    }

    public final T a() {
        T t;
        synchronized (this) {
            t = this.a;
        }
        return t;
    }

    public final void a(T t) {
        synchronized (this) {
            this.a = t;
            Unit unit = Unit.INSTANCE;
        }
    }

    public final <R> R a(Function1<? super T, ? extends R> function1) {
        R rInvoke;
        Intrinsics.checkNotNullParameter(function1, "");
        synchronized (this) {
            rInvoke = function1.invoke(this.a);
        }
        return rInvoke;
    }
}
