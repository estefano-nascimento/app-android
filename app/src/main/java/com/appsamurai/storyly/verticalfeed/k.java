package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartEventResult;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class k extends FunctionReferenceImpl implements Function5<StorylyEvent, Function1<? super STRCart, ? extends Unit>, Function1<? super STRCartEventResult, ? extends Unit>, STRCart, STRCartItem, Unit> {
    @Override // kotlin.jvm.functions.Function5
    public final Unit invoke(StorylyEvent storylyEvent, Function1<? super STRCart, ? extends Unit> function1, Function1<? super STRCartEventResult, ? extends Unit> function12, STRCart sTRCart, STRCartItem sTRCartItem) {
        StorylyEvent storylyEvent2 = storylyEvent;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        StorylyVerticalFeedPresenterView.access$onVerticalFeedProductEvent((StorylyVerticalFeedPresenterView) this.receiver, storylyEvent2, function1, function12, sTRCart, sTRCartItem);
        return Unit.INSTANCE;
    }

    public k(Object obj) {
        super(5, obj, StorylyVerticalFeedPresenterView.class, "onVerticalFeedProductEvent", "onVerticalFeedProductEvent(Lcom/appsamurai/storyly/analytics/StorylyEvent;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lcom/appsamurai/storyly/data/managers/product/STRCart;Lcom/appsamurai/storyly/data/managers/product/STRCartItem;)V", 0);
    }
}
