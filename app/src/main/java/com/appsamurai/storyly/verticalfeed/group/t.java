package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class t extends FunctionReferenceImpl implements Function1<Long, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Long l) {
        g.b((g) this.receiver, l);
        return Unit.INSTANCE;
    }

    public t(Object obj) {
        super(1, obj, g.class, "onSeekProgressChanged", "onSeekProgressChanged(Ljava/lang/Long;)V", 0);
    }
}
