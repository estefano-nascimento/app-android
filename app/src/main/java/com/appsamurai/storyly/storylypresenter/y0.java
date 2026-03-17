package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final class y0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = this.a;
        KProperty<Object>[] kPropertyArr = m.I;
        mVar.c();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(m mVar) {
        super(0);
        this.a = mVar;
    }
}
