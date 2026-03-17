package com.appsamurai.storyly.verticalfeed.layer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class l extends Lambda implements Function0<Unit> {
    public final /* synthetic */ h a;
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.storylylayer.h b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        h.a(this.a, this.b, null, Boolean.FALSE, 2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(h hVar, com.appsamurai.storyly.storylypresenter.storylylayer.h hVar2) {
        super(0);
        this.a = hVar;
        this.b = hVar2;
    }
}
