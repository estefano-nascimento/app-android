package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class b1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ g a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        g gVar = this.a;
        com.appsamurai.storyly.analytics.f.a(gVar.a, com.appsamurai.storyly.analytics.a.j, gVar.getStorylyGroupItem$storyly_release(), this.a.getStorylyItem(), null, null, null, null, null, null, null, null, 2040);
        this.a.getOnClosed$storyly_release().invoke();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(g gVar) {
        super(0);
        this.a = gVar;
    }
}
