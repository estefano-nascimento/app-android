package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class h extends Lambda implements Function0<Unit> {
    public final /* synthetic */ c a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        this.a.q = false;
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(c cVar) {
        super(0);
        this.a = cVar;
    }
}
