package com.appsamurai.storyly.storylypresenter.storylylayer;

import com.appsamurai.storyly.data.managers.product.STRProductItem;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class y2 extends Lambda implements Function1<Map<String, b3>, Unit> {
    public final /* synthetic */ STRProductItem a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Map<String, b3> map) {
        Object next;
        Map<String, b3> map2 = map;
        Intrinsics.checkNotNullParameter(map2, "");
        Iterator<T> it = map2.values().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((b3) next) instanceof com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h) {
                break;
            }
        }
        com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h hVar = next instanceof com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h ? (com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h) next : null;
        if (hVar != null) {
            hVar.a(this.a);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y2(STRProductItem sTRProductItem) {
        super(1);
        this.a = sTRProductItem;
    }
}
