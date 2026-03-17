package com.appsamurai.storyly.verticalfeed.group;

import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.verticalfeed.group.g;
import com.appsamurai.storyly.verticalfeed.group.g.d0;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class h0 extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
        StorylyEvent storylyEvent2 = storylyEvent;
        STRProductItem sTRProductItem2 = sTRProductItem;
        Function1<? super STRProductItem, ? extends Unit> function13 = function1;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        g gVar = this.a;
        KProperty<Object>[] kPropertyArr = g.G;
        g.e0 e0Var = new g.e0(storylyEvent2, gVar, false, function13, sTRProductItem2);
        g.d0 d0Var = gVar.new d0(function12, sTRProductItem2);
        Function4<? super StorylyEvent, ? super STRProductItem, ? super Function1<? super STRProductItem, Unit>, ? super Function1<? super STRWishlistEventResult, Unit>, Unit> function4 = gVar.u;
        if (function4 != null) {
            function4.invoke(storylyEvent2, sTRProductItem2, e0Var, d0Var);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(g gVar) {
        super(4);
        this.a = gVar;
    }
}
