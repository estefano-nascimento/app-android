package com.appsamurai.storyly.verticalfeed.group;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class k extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        g.a((g) this.receiver, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public k(Object obj) {
        super(1, obj, g.class, "onOverlayVisibilityChange", "onOverlayVisibilityChange(Z)V", 0);
    }
}
