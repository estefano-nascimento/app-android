package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class r extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        m mVar = (m) this.receiver;
        KProperty<Object>[] kPropertyArr = m.I;
        mVar.a(zBooleanValue);
        return Unit.INSTANCE;
    }

    public r(Object obj) {
        super(1, obj, m.class, "onNextClick", "onNextClick(Z)V", 0);
    }
}
