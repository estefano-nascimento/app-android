package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
public final class m implements Animator.AnimatorListener {
    public final /* synthetic */ j a;

    public m(j jVar) {
        this.a = jVar;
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
        j.k(this.a);
        this.a.getPopupView().setVisibility(0);
        this.a.getPopupBackgroundView().setVisibility(0);
        this.a.getPopupBackgroundView().setEnabled(false);
        this.a.getCommentHandler().post(new k(this.a));
    }
}
