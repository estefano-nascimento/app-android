package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.managers.product.STRCart;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class o extends Lambda implements Function1<STRCart, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRCart sTRCart) {
        this.a.setCart(sTRCart);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
    }
}
