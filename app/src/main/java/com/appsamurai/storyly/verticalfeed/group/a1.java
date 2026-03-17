package com.appsamurai.storyly.verticalfeed.group;

import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class a1 extends Lambda implements Function1<STRCart, Unit> {
    public final /* synthetic */ g a;
    public final /* synthetic */ STRCartItem b;
    public final /* synthetic */ int c;
    public final /* synthetic */ com.appsamurai.storyly.data.q0 d;
    public final /* synthetic */ Function1<STRCart, Unit> e;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRCart sTRCart) {
        g gVar = this.a;
        gVar.a.a(com.appsamurai.storyly.analytics.a.R, this.b, this.c, gVar.getStorylyGroupItem$storyly_release(), this.a.getStorylyItem(), this.d, this.a.getCart$storyly_release());
        this.e.invoke(sTRCart);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public a1(g gVar, STRCartItem sTRCartItem, int i, com.appsamurai.storyly.data.q0 q0Var, Function1<? super STRCart, Unit> function1) {
        super(1);
        this.a = gVar;
        this.b = sTRCartItem;
        this.c = i;
        this.d = q0Var;
        this.e = function1;
    }
}
