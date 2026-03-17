package com.appsamurai.storyly.verticalfeed.layer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class r0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ h a;
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        h.a(this.a, this.b, null, null, 6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(h hVar, com.appsamurai.storyly.storylypresenter.storylylayer.storylyProductList.h hVar2) {
        super(0);
        this.a = hVar;
        this.b = hVar2;
    }
}
