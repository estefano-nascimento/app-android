package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class q extends FunctionReferenceImpl implements Function1<Long, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        g.a((g) this.receiver, l.longValue());
        return Unit.INSTANCE;
    }

    public q(Object obj) {
        super(1, obj, g.class, "onUserSeek", "onUserSeek(J)V", 0);
    }
}
