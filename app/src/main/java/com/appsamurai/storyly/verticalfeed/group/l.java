package com.appsamurai.storyly.verticalfeed.group;

import com.appsamurai.storyly.verticalfeed.group.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class l extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        g gVar = (g) this.receiver;
        if (gVar.e == g.a.Started) {
            gVar.f();
        }
        return Unit.INSTANCE;
    }

    public l(Object obj) {
        super(0, obj, g.class, "onPause", "onPause()V", 0);
    }
}
