package com.appsamurai.storyly.verticalfeed.layer;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class s1 extends Lambda implements Function1<Integer, Unit> {
    public final /* synthetic */ h a;
    public final /* synthetic */ com.appsamurai.storyly.storylypresenter.storylylayer.s b;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Integer num) {
        this.a.a(this.b, num, Boolean.TRUE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(h hVar, com.appsamurai.storyly.storylypresenter.storylylayer.s sVar) {
        super(1);
        this.a = hVar;
        this.b = sVar;
    }
}
