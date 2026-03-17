package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import com.appsamurai.storyly.verticalfeed.listener.StorylyVerticalFeedPresenterProductListener;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class u extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
        StorylyEvent storylyEvent2 = storylyEvent;
        STRProductItem sTRProductItem2 = sTRProductItem;
        Function1<? super STRWishlistEventResult, ? extends Unit> function13 = function12;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        t tVar = new t(this.a, function1);
        StorylyVerticalFeedPresenterProductListener storylyVerticalFeedProductListener = this.a.getStorylyVerticalFeedProductListener();
        if (storylyVerticalFeedProductListener != 0) {
            storylyVerticalFeedProductListener.verticalFeedUpdateWishlistEvent(this.a, sTRProductItem2, com.appsamurai.storyly.analytics.b.a(storylyEvent2), tVar, function13);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(4);
        this.a = storylyVerticalFeedPresenterView;
    }
}
