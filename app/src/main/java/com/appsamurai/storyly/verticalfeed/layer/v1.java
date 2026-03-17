package com.appsamurai.storyly.verticalfeed.layer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class v1 extends Lambda implements Function1<Long, Unit> {
    public final /* synthetic */ h a;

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
    public v1(h hVar) {
        super(1);
        this.a = hVar;
    }
}
