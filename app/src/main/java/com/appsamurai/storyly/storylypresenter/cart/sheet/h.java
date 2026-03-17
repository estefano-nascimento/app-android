package com.appsamurai.storyly.storylypresenter.cart.sheet;

import com.appsamurai.storyly.data.managers.product.STRCartItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d a;
    public final /* synthetic */ List<STRCartItem> b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.getCartRecyclerView().setup(this.b);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(d dVar, List<STRCartItem> list) {
        super(0);
        this.a = dVar;
        this.b = list;
    }
}
