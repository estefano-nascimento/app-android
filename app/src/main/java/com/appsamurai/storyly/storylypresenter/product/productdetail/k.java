package com.appsamurai.storyly.storylypresenter.product.productdetail;

import com.appsamurai.storyly.data.managers.product.STRProductVariant;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements Function1<STRProductVariant, Unit> {
    public final /* synthetic */ i a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRProductVariant sTRProductVariant) {
        i.a(this.a, sTRProductVariant);
        this.a.getOnProductSelected$storyly_release().invoke(this.a.l);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(i iVar) {
        super(1);
        this.a = iVar;
    }
}
