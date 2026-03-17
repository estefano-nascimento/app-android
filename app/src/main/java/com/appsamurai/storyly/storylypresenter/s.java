package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class s extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = (m) this.receiver;
        KProperty<Object>[] kPropertyArr = m.I;
        mVar.e();
        return Unit.INSTANCE;
    }

    public s(Object obj) {
        super(0, obj, m.class, "onPreviousClick", "onPreviousClick()V", 0);
    }
}
