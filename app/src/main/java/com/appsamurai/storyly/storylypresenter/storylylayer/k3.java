package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
public final class k3 implements Animator.AnimatorListener {
    public final /* synthetic */ f3 a;

    public k3(f3 f3Var) {
        this.a = f3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        this.a.getActionButton().setEnabled(false);
    }
}
