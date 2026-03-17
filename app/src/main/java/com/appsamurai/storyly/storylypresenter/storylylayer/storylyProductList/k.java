package com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import com.appsamurai.storyly.storylypresenter.storylylayer.a;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class k extends Lambda implements Function1<List<? extends STRProductItem>, Unit> {
    public final /* synthetic */ h a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(List<? extends STRProductItem> list) {
        STRProductItem sTRProductItem;
        List<? extends STRProductItem> list2 = list;
        this.a.getOnUserReaction$storyly_release().invoke(com.appsamurai.storyly.analytics.a.H, this.a.getStorylyLayerItem$storyly_release(), null, null, null);
        h hVar = this.a;
        a.C0196a.a(hVar, hVar.getStorylyLayerItem$storyly_release(), (list2 == null || (sTRProductItem = (STRProductItem) CollectionsKt.firstOrNull((List) list2)) == null) ? null : sTRProductItem.getUrl(), list2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(h hVar) {
        super(1);
        this.a = hVar;
    }
}
