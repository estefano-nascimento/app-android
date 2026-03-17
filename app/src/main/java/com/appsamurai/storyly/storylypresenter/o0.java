package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class o0 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ m a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = this.a;
        com.appsamurai.storyly.analytics.f.a(mVar.a, com.appsamurai.storyly.analytics.a.j, mVar.getStorylyGroupItem$storyly_release(), this.a.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
        this.a.getOnClosed$storyly_release().invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(m mVar) {
        super(0);
        this.a = mVar;
    }
}
