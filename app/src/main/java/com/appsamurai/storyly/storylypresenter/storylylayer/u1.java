package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class u1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d0 a;
    public final /* synthetic */ f3 b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        d0.a(this.a, this.b, null, null, 6);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u1(d0 d0Var, f3 f3Var) {
        super(0);
        this.a = d0Var;
        this.b = f3Var;
    }
}
