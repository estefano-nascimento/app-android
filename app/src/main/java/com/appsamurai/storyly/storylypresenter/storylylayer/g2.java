package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class g2 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d0 a;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        Function0<Unit> onUserInteractionStarted$storyly_release = this.a.getOnUserInteractionStarted$storyly_release();
        if (onUserInteractionStarted$storyly_release != null) {
            onUserInteractionStarted$storyly_release.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(d0 d0Var) {
        super(0);
        this.a = d0Var;
    }
}
