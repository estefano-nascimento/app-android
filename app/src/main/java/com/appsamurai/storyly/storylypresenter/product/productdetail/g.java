package com.appsamurai.storyly.storylypresenter.product.productdetail;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements Function0<Unit> {
    public final /* synthetic */ i a;
    public final /* synthetic */ b b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.getVariantStackView().setSelectionState(false);
        f fVar = new f(this.b, this.a);
        e eVar = new e(this.b, this.a);
        i iVar = this.a;
        STRProductItem sTRProductItem = iVar.l;
        if (sTRProductItem != null) {
            iVar.getOnBuyNowClick$storyly_release().invoke(sTRProductItem, Integer.valueOf(iVar.getBottomIndicator().getQuantity$storyly_release()), fVar, eVar);
        }
        if (this.a.getMessageContainer().getVisibility() == 0) {
            i iVar2 = this.a;
            i.a(iVar2, new d(iVar2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(i iVar, b bVar) {
        super(0);
        this.a = iVar;
        this.b = bVar;
    }
}
