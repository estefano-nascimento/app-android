package com.appsamurai.storyly.storylypresenter;

import com.appsamurai.storyly.storylypresenter.m;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class n extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = (m) this.receiver;
        if (mVar.e == m.a.Started) {
            mVar.g();
        }
        return Unit.INSTANCE;
    }

    public n(Object obj) {
        super(0, obj, m.class, "onPause", "onPause()V", 0);
    }
}
