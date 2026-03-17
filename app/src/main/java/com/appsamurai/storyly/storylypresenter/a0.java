package com.appsamurai.storyly.storylypresenter;

import android.view.animation.Animation;

/* JADX INFO: loaded from: classes4.dex */
public final class a0 extends com.appsamurai.storyly.util.c {
    public final /* synthetic */ m a;

    public a0(m mVar) {
        this.a = mVar;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public final void onAnimationEnd(Animation animation) {
        this.a.getOnDismissed$storyly_release().invoke();
    }
}
