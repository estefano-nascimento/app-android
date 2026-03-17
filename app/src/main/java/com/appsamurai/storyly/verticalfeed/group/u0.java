package com.appsamurai.storyly.verticalfeed.group;

import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class u0 extends Lambda implements Function1<STRCartEventResult, Unit> {
    public final /* synthetic */ com.appsamurai.storyly.analytics.a a;
    public final /* synthetic */ STRCartItem b;
    public final /* synthetic */ Function1<STRCartEventResult, Unit> c;
    public final /* synthetic */ g d;
    public final /* synthetic */ int e;
    public final /* synthetic */ com.appsamurai.storyly.data.q0 f;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRCartEventResult sTRCartEventResult) {
        STRCartItem sTRCartItem;
        STRCartEventResult sTRCartEventResult2 = sTRCartEventResult;
        Intrinsics.checkNotNullParameter(sTRCartEventResult2, "");
        if (this.a == com.appsamurai.storyly.analytics.a.V && (sTRCartItem = this.b) != null) {
            g gVar = this.d;
            gVar.a.a(com.appsamurai.storyly.analytics.a.S, sTRCartItem, this.e, gVar.getStorylyGroupItem$storyly_release(), gVar.getStorylyItem(), this.f, gVar.getCart$storyly_release());
        }
        this.c.invoke(sTRCartEventResult2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public u0(com.appsamurai.storyly.analytics.a aVar, STRCartItem sTRCartItem, Function1<? super STRCartEventResult, Unit> function1, g gVar, int i, com.appsamurai.storyly.data.q0 q0Var) {
        super(1);
        this.a = aVar;
        this.b = sTRCartItem;
        this.c = function1;
        this.d = gVar;
        this.e = i;
        this.f = q0Var;
    }
}
