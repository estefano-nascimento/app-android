package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes9.dex */
public final class y extends Lambda implements Function0<Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        g gVar = this.a;
        KProperty<Object>[] kPropertyArr = g.G;
        gVar.d();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(g gVar) {
        super(0);
        this.a = gVar;
    }
}
