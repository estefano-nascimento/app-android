package com.appsamurai.storyly.storylypresenter;

import android.view.animation.ScaleAnimation;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.reflect.KProperty;

/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class w extends FunctionReferenceImpl implements Function0<Unit> {
    @Override // kotlin.jvm.functions.Function0
    public final Unit invoke() {
        m mVar = (m) this.receiver;
        KProperty<Object>[] kPropertyArr = m.I;
        mVar.getOnPullDown$storyly_release().invoke(Boolean.TRUE);
        ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.0f, 1.0f, 0.0f, 0, mVar.getWidth() / 2, 0, mVar.getHeight());
        scaleAnimation.setAnimationListener(new a0(mVar));
        scaleAnimation.setDuration(200L);
        Unit unit = Unit.INSTANCE;
        mVar.startAnimation(scaleAnimation);
        return Unit.INSTANCE;
    }

    public w(Object obj) {
        super(0, obj, m.class, "onSwipeDownComplete", "onSwipeDownComplete()V", 0);
    }
}
