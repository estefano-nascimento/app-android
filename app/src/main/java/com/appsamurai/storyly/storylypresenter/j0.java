package com.appsamurai.storyly.storylypresenter;

import com.adobe.marketing.mobile.internal.CoreConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j0 extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        ((m) this.receiver).g();
        return Unit.INSTANCE;
    }

    public j0(Object obj) {
        super(0, obj, m.class, CoreConstants.EventDataKeys.Lifecycle.LIFECYCLE_PAUSE, "pause()V", 0);
    }
}
