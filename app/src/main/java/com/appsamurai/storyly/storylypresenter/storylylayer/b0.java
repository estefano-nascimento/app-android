package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class b0 extends Lambda implements Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> {
    public final /* synthetic */ a0 a;

    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(com.appsamurai.storyly.data.i0 i0Var, com.appsamurai.storyly.data.m0 m0Var) {
        com.appsamurai.storyly.data.i0 i0Var2 = i0Var;
        com.appsamurai.storyly.data.m0 m0Var2 = m0Var;
        Function2<com.appsamurai.storyly.data.i0, com.appsamurai.storyly.data.m0, Unit> onProductsRequested$storyly_release = this.a.getOnProductsRequested$storyly_release();
        if (onProductsRequested$storyly_release != null) {
            onProductsRequested$storyly_release.invoke(i0Var2, m0Var2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(a0 a0Var) {
        super(2);
        this.a = a0Var;
    }
}
