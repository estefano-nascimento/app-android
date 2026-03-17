package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.analytics.StorylyEvent;
import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.data.managers.product.STRWishlistEventResult;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class c1 extends Lambda implements Function4<StorylyEvent, STRProductItem, Function1<? super STRProductItem, ? extends Unit>, Function1<? super STRWishlistEventResult, ? extends Unit>, Unit> {
    public final /* synthetic */ m a;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function4
    public final Unit invoke(StorylyEvent storylyEvent, STRProductItem sTRProductItem, Function1<? super STRProductItem, ? extends Unit> function1, Function1<? super STRWishlistEventResult, ? extends Unit> function12) {
        StorylyEvent storylyEvent2 = storylyEvent;
        Intrinsics.checkNotNullParameter(storylyEvent2, "");
        m mVar = this.a;
        KProperty<Object>[] kPropertyArr = m.I;
        mVar.a(storylyEvent2, sTRProductItem, function1, function12, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(m mVar) {
        super(4);
        this.a = mVar;
    }
}
