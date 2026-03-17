package com.appsamurai.storyly.verticalfeed.layer;

import android.view.MotionEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* JADX INFO: loaded from: classes9.dex */
public final class f extends Lambda implements Function1<MotionEvent, Unit> {
    public final /* synthetic */ c a;

    @Override // kotlin.jvm.functions.Function1
    public final Unit invoke(MotionEvent motionEvent) {
        this.a.setHorizontalScrollActive$storyly_release(true);
        this.a.getOnUserTouchEvent$storyly_release().invoke(motionEvent);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(c cVar) {
        super(1);
        this.a = cVar;
    }
}
