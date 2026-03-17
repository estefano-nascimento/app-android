package com.appsamurai.storyly;

import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
    public final /* synthetic */ StorylyView a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
        StorylyEvent storylyEvent2 = storylyEvent;
        STRProductItem sTRProductItem2 = sTRProductItem;
        Function1<? super STRWishlistEventResult, ? extends Unit> function13 = function12;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        j jVar = new j(this.a, function1);
        StorylyProductListener storylyProductListener = this.a.getStorylyProductListener();
        if (storylyProductListener != 0) {
            storylyProductListener.storylyUpdateWishlistEvent(this.a, sTRProductItem2, storylyEvent2, jVar, function13);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(StorylyView storylyView) {
        super(4);
        this.a = storylyView;
    }
}
