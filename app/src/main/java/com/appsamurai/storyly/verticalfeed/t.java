package com.appsamurai.storyly.verticalfeed;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class t extends Lambda implements Function1<STRProductItem, Unit> {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;
    public final /* synthetic */ Function1<STRProductItem, Unit> b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(STRProductItem sTRProductItem) {
        STRProductItem sTRProductItem2 = sTRProductItem;
        if (sTRProductItem2 == null || !Intrinsics.areEqual(sTRProductItem2.getWishlist(), Boolean.TRUE)) {
            this.a.getReelsDataManager().b(sTRProductItem2);
        } else {
            this.a.getReelsDataManager().a(sTRProductItem2);
        }
        Function1<STRProductItem, Unit> function1 = this.b;
        if (function1 != null) {
            function1.invoke(sTRProductItem2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public t(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView, Function1<? super STRProductItem, Unit> function1) {
        super(1);
        this.a = storylyVerticalFeedPresenterView;
        this.b = function1;
    }
}
