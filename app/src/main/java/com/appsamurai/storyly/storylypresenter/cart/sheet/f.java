package com.appsamurai.storyly.storylypresenter.cart.sheet;

import com.appsamurai.storyly.data.managers.product.STRCart;
import com.appsamurai.storyly.data.managers.product.STRCartItem;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends Lambda implements Function1<STRCart, Unit> {
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.cart.list.f a;
    public final /* synthetic */ d b;
    public final /* synthetic */ Function0<Unit> c;

    public final void a(final STRCart sTRCart) {
        com.appsamurai.storyly.storylypresenter.cart.list.f fVar = this.a;
        final d dVar = this.b;
        final Function0<Unit> function0 = this.c;
        fVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.cart.sheet.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f.a(sTRCart, dVar, function0);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(STRCart sTRCart) {
        a(sTRCart);
        return Unit.INSTANCE;
    }

    public static final void a(STRCart sTRCart, d dVar, Function0 function0) {
        List<STRCartItem> items;
        List<STRCartItem> items2;
        Intrinsics.checkNotNullParameter(dVar, "");
        Intrinsics.checkNotNullParameter(function0, "");
        if (sTRCart != null && (items2 = sTRCart.getItems()) != null && items2.isEmpty()) {
            int i = d.w;
            dVar.a(b.Default);
        }
        dVar.getBottomIndicator().setState$storyly_release(a.Default);
        function0.invoke();
        dVar.getBottomIndicator().a(sTRCart);
        if (sTRCart == null || (items = sTRCart.getItems()) == null) {
            return;
        }
        dVar.a(new h(dVar, items));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(com.appsamurai.storyly.storylypresenter.cart.list.f fVar, d dVar, Function0<Unit> function0) {
        super(1);
        this.a = fVar;
        this.b = dVar;
        this.c = function0;
    }
}
