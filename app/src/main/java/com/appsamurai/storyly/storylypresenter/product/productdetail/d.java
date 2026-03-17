package com.appsamurai.storyly.storylypresenter.product.productdetail;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class d extends Lambda implements Function0<Unit> {
    public final /* synthetic */ i a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.getMessageContainer().setVisibility(8);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(i iVar) {
        super(0);
        this.a = iVar;
    }
}
