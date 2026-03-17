package com.appsamurai.storyly.verticalfeed.group;

import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class z0 extends Lambda implements Function1<STRCartEventResult, Unit> {
    public final /* synthetic */ g a;
    public final /* synthetic */ STRCartItem b;
    public final /* synthetic */ int c;
    public final /* synthetic */ com.appsamurai.storyly.data.q0 d;
    public final /* synthetic */ Function1<STRCartEventResult, Unit> e;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRCartEventResult sTRCartEventResult) {
        STRCartEventResult sTRCartEventResult2 = sTRCartEventResult;
        Intrinsics.checkNotNullParameter(sTRCartEventResult2, "");
        g gVar = this.a;
        gVar.a.a(com.appsamurai.storyly.analytics.a.S, this.b, this.c, gVar.getStorylyGroupItem$storyly_release(), this.a.getStorylyItem(), this.d, this.a.getCart$storyly_release());
        this.e.invoke(sTRCartEventResult2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public z0(g gVar, STRCartItem sTRCartItem, int i, com.appsamurai.storyly.data.q0 q0Var, Function1<? super STRCartEventResult, Unit> function1) {
        super(1);
        this.a = gVar;
        this.b = sTRCartItem;
        this.c = i;
        this.d = q0Var;
        this.e = function1;
    }
}
