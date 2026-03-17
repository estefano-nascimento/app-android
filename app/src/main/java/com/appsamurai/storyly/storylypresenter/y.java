package com.appsamurai.storyly.storylypresenter;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y extends FunctionReferenceImpl implements Function1<Float, Unit> {
    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(Float f) {
        float fFloatValue = f.floatValue();
        m mVar = (m) this.receiver;
        KProperty<Object>[] kPropertyArr = m.I;
        mVar.g();
        mVar.getOnSwipeDown$storyly_release().invoke(Float.valueOf(fFloatValue));
        mVar.setY(fFloatValue);
        return Unit.INSTANCE;
    }

    public y(Object obj) {
        super(1, obj, m.class, "onSwipeDownMove", "onSwipeDownMove(F)V", 0);
    }
}
