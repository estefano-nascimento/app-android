package com.appsamurai.storyly.storylypresenter.cart.sheet;

import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g extends Lambda implements Function3<STRCartItem, Integer, Function0<? extends Unit>, Unit> {
    public final /* synthetic */ d a;
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.cart.list.f b;

    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(STRCartItem sTRCartItem, Integer num, Function0<? extends Unit> function0) {
        STRCartItem sTRCartItem2 = sTRCartItem;
        int iIntValue = num.intValue();
        Function0<? extends Unit> function02 = function0;
        Intrinsics.checkNotNullParameter(function02, "");
        this.a.getBottomIndicator().setState$storyly_release(a.Loading);
        f fVar = new f(this.b, this.a, function02);
        e eVar = new e(this.b, this.a, function02);
        Function4<STRCartItem, Integer, Function1<? super STRCart, Unit>, Function1<? super STRCartEventResult, Unit>, Unit> onUpdateCart$storyly_release = this.a.getOnUpdateCart$storyly_release();
        if (onUpdateCart$storyly_release != null) {
            onUpdateCart$storyly_release.invoke(sTRCartItem2, Integer.valueOf(iIntValue), fVar, eVar);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(d dVar, com.appsamurai.storyly.storylypresenter.cart.list.f fVar) {
        super(3);
        this.a = dVar;
        this.b = fVar;
    }
}
