package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.managers.product.STRCart;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends Lambda implements Function1<STRCart, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;
    public final /* synthetic */ Function1<STRCart, Unit> b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRCart sTRCart) {
        STRCart sTRCart2 = sTRCart;
        if (sTRCart2 != null) {
            this.a.updateCart(sTRCart2);
        }
        Function1<STRCart, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(sTRCart2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public f(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, Function1<? super STRCart, Unit> function1) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
        this.b = function1;
    }
}
