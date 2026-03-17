package com.appsamurai.storyly.data.managers.processing;

import com.appsamurai.storyly.data.i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class t extends Lambda implements Function1<i0, Comparable<?>> {
    public static final t a = new t();

    @Override // kotlin.jvm.functions.Function1
    public final Comparable<?> invoke(i0 i0Var) {
        Intrinsics.checkNotNullParameter(i0Var, "");
        return Boolean.valueOf(!r2.h);
    }

    public t() {
        super(1);
    }
}
