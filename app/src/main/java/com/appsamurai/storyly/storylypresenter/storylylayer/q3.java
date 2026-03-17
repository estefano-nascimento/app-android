package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.graphics.drawable.TransitionDrawable;

/* JADX INFO: loaded from: classes4.dex */
public final class q3 extends AnimatorListenerAdapter {
    public final /* synthetic */ TransitionDrawable a;
    public final /* synthetic */ o3 b;

    public q3(TransitionDrawable transitionDrawable, o3 o3Var) {
        this.a = transitionDrawable;
        this.b = o3Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.startTransition(600);
        this.b.getImageView().setVisibility(0);
    }
}
