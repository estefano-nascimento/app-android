package com.appsamurai.storyly.storylypresenter.product.productdetail;

import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
    public final /* synthetic */ i a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
        StorylyEvent storylyEvent2 = storylyEvent;
        STRProductItem sTRProductItem2 = sTRProductItem;
        Function1<? super STRProductItem, ? extends Unit> function13 = function1;
        Function1<? super STRWishlistEventResult, ? extends Unit> function14 = function12;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, Unit>, Function1<? super STRWishlistEventResult, Unit>, Unit> onWishlistUpdate$storyly_release = this.a.getOnWishlistUpdate$storyly_release();
        if (onWishlistUpdate$storyly_release != 0) {
            onWishlistUpdate$storyly_release.invoke(storylyEvent2, sTRProductItem2, function13, function14);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar) {
        super(4);
        this.a = iVar;
    }
}
