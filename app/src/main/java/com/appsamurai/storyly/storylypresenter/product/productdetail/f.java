package com.appsamurai.storyly.storylypresenter.product.productdetail;

import com.appsamurai.storyly.data.managers.product.STRCart;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class f extends Lambda implements Function1<STRCart, Unit> {
    public final /* synthetic */ b a;
    public final /* synthetic */ i b;

    public final void a() {
        b bVar = this.a;
        final i iVar = this.b;
        bVar.post(new Runnable() { // from class: com.appsamurai.storyly.storylypresenter.product.productdetail.f$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                f.a(iVar);
            }
        });
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* synthetic */ Unit invoke(STRCart sTRCart) {
        a();
        return Unit.INSTANCE;
    }

    public static final void a(i iVar) {
        Intrinsics.checkNotNullParameter(iVar, "");
        iVar.getVariantStackView().setSelectionState(true);
        iVar.getBottomIndicator().setState$storyly_release(c.Default);
        iVar.a(a.WithSuccess);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(b bVar, i iVar) {
        super(1);
        this.a = bVar;
        this.b = iVar;
    }
}
