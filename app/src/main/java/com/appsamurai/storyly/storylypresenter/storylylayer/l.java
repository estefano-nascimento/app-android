package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
public final class l implements Animator.AnimatorListener {
    public final /* synthetic */ j a;

    public l(j jVar) {
        this.a = jVar;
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
        j jVar = this.a;
        jVar.L = false;
        jVar.getPopupBackgroundView().setEnabled(true);
        this.a.getPopupSendButton().setEnabled(true);
    }
}
