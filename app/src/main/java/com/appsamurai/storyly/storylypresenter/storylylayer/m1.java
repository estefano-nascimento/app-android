package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class m1 extends Lambda implements Function0<Unit> {
    public final /* synthetic */ d0 a;
    public final /* synthetic */ d3 b;

    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        d0.a(this.a, this.b, null, Boolean.FALSE, 2);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(d0 d0Var, d3 d3Var) {
        super(0);
        this.a = d0Var;
        this.b = d3Var;
    }
}
