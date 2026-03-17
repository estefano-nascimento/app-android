package com.appsamurai.storyly.verticalfeed.group;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes9.dex */
public final /* synthetic */ class o0 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        ((g) this.receiver).f();
        return Unit.INSTANCE;
    }

    public o0(Object obj) {
        super(0, obj, g.class, CoreConstants.EventDataKeys.Lifecycle.LIFECYCLE_PAUSE, "pause()V", 0);
    }
}
