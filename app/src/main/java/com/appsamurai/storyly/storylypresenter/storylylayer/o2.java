package com.appsamurai.storyly.storylypresenter.storylylayer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes4.dex */
public final class o2 extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ d0 a;
    public final /* synthetic */ s b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        this.a.a(this.b, num, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o2(d0 d0Var, s sVar) {
        super(1);
        this.a = d0Var;
        this.b = sVar;
    }
}
