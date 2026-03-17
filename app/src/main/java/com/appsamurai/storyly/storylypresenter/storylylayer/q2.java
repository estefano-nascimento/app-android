package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class q2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        Function0<Unit> onBufferStart$storyly_release = this.a.getOnBufferStart$storyly_release();
        if (onBufferStart$storyly_release != null) {
            onBufferStart$storyly_release.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q2(d0 d0Var) {
        super(0);
        this.a = d0Var;
    }
}
