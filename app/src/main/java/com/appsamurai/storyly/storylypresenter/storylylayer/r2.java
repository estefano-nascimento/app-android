package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class r2 extends Lambda implements Function1<Long, Unit> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        Long l2 = l;
        Function1<Long, Unit> onSessionTimeUpdated$storyly_release = this.a.getOnSessionTimeUpdated$storyly_release();
        if (onSessionTimeUpdated$storyly_release != null) {
            onSessionTimeUpdated$storyly_release.invoke(l2);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r2(d0 d0Var) {
        super(1);
        this.a = d0Var;
    }
}
