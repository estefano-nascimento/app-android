package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class e1 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        m.a((m) this.receiver, l);
        return Unit.INSTANCE;
    }

    public e1(Object obj) {
        super(1, obj, m.class, "onItemSessionTimeUpdated", "onItemSessionTimeUpdated(Ljava/lang/Long;)V", 0);
    }
}
