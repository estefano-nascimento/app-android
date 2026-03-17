package com.appsamurai.storyly.storylypresenter.cart.sheet;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        d dVar = this.a;
        b bVar = b.WithGoToCheckout;
        int i = d.w;
        dVar.a(bVar);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar) {
        super(0);
        this.a = dVar;
    }
}
