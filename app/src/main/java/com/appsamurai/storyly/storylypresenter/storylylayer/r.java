package com.appsamurai.storyly.storylypresenter.storylylayer;

import android.animation.Animator;
import android.view.View;

/* JADX INFO: loaded from: classes4.dex */
public final class r implements Animator.AnimatorListener {
    public final /* synthetic */ q a;
    public final /* synthetic */ View b;

    public r(q qVar, View view) {
        this.a = qVar;
        this.b = view;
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
        this.a.a(this.b).start();
    }
}
