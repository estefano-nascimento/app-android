package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class l0 extends FunctionReferenceImpl implements Function1<Long, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        m.b((m) this.receiver, l.longValue());
        return Unit.INSTANCE;
    }

    public l0(Object obj) {
        super(1, obj, m.class, "onUserSeek", "onUserSeek(J)V", 0);
    }
}
