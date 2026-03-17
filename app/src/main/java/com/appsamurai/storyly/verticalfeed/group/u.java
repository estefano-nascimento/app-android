package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class u extends FunctionReferenceImpl implements Function2<Long, Long, Unit> {
    @Override // kotlin.jvm.functions.Function2
    public final Unit invoke(Long l, Long l2) {
        g.a((g) this.receiver, l.longValue(), l2.longValue());
        return Unit.INSTANCE;
    }

    public u(Object obj) {
        super(2, obj, g.class, "onTimeUpdated", "onTimeUpdated(JJ)V", 0);
    }
}
