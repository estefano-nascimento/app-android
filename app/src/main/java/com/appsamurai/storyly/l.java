package com.appsamurai.storyly;

import com.appsamurai.storyly.data.managers.product.STRCart;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class l extends Lambda implements Function1<STRCart, Unit> {
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.b a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRCart sTRCart) {
        com.appsamurai.storyly.storylypresenter.b bVar = this.a;
        bVar.d.setValue(bVar, com.appsamurai.storyly.storylypresenter.b.i[1], sTRCart);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(com.appsamurai.storyly.storylypresenter.b bVar) {
        super(1);
        this.a = bVar;
    }
}
