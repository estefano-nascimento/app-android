package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class f1 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m.f((m) this.receiver);
        return Unit.INSTANCE;
    }

    public f1(Object obj) {
        super(0, obj, m.class, "onItemCompleted", "onItemCompleted()V", 0);
    }
}
