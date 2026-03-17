package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class t extends FunctionReferenceImpl implements Function1<Long, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        m.a((m) this.receiver, l.longValue());
        return Unit.INSTANCE;
    }

    public t(Object obj) {
        super(1, obj, m.class, "onSeek", "onSeek(J)V", 0);
    }
}
