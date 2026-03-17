package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
public final class h3 implements Animator.AnimatorListener {
    public final /* synthetic */ f3 a;
    public final /* synthetic */ float b;

    public h3(f3 f3Var, float f) {
        this.a = f3Var;
        this.b = f;
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        f3 f3Var = this.a;
        f3Var.C = true;
        f3Var.getActionButton().setEnabled(true);
        this.a.getPointButton().setEnabled(true);
        this.a.getToolTip().setVisibility(8);
        this.a.getToolTip().setTranslationY(this.a.getToolTip().getTranslationY() + this.b);
        this.a.j();
    }
}
