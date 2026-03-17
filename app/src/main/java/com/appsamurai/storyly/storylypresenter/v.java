package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        m.a((m) this.receiver, bool.booleanValue());
        return Unit.INSTANCE;
    }

    public v(Object obj) {
        super(1, obj, m.class, "onOverlayVisibilityChange", "onOverlayVisibilityChange(Z)V", 0);
    }
}
