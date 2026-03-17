package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.animation.AnimatorSet;

/* JADX INFO: loaded from: classes4.dex */
public final class g3 implements Animator.AnimatorListener {
    public final /* synthetic */ f3 a;

    public g3(f3 f3Var) {
        this.a = f3Var;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        AnimatorSet animatorSet = this.a.B;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        f3 f3Var = this.a;
        f3Var.C = true;
        f3Var.getActionButton().setEnabled(true);
        this.a.getPointButton().setEnabled(true);
    }
}
