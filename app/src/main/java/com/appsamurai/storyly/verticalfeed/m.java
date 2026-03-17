package com.appsamurai.storyly.verticalfeed;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.view.ViewParent;

/* JADX INFO: loaded from: classes9.dex */
public final class m extends AnimatorListenerAdapter {
    public final /* synthetic */ StorylyVerticalFeedPresenterView a;

    public m(StorylyVerticalFeedPresenterView storylyVerticalFeedPresenterView) {
        this.a = storylyVerticalFeedPresenterView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        super.onAnimationEnd(animator);
        ViewParent parent = this.a.getReelsTutorialView().getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(this.a.getReelsTutorialView());
        }
    }
}
