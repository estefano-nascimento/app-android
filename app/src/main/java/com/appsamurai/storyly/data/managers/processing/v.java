package com.appsamurai.storyly.data.managers.processing;

import com.appsamurai.storyly.data.i0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class v extends Lambda implements Function1<i0, Comparable<?>> {
    public static final v a = new v();

    @Override // kotlin.jvm.functions.Function1
    public final Comparable<?> invoke(i0 i0Var) {
        i0 i0Var2 = i0Var;
        Intrinsics.checkNotNullParameter(i0Var2, "");
        return Integer.valueOf(i0Var2.A);
    }

    public v() {
        super(1);
    }
}
