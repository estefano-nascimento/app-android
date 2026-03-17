package com.appsamurai.storyly.util.recyclerview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.appsamurai.storyly.util.recyclerview.a;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes4.dex */
public final class c extends AnimatorListenerAdapter {
    public final /* synthetic */ a a;
    public final /* synthetic */ a.C0205a b;
    public final /* synthetic */ ViewPropertyAnimator c;
    public final /* synthetic */ View d;

    public c(a aVar, a.C0205a c0205a, ViewPropertyAnimator viewPropertyAnimator, View view) {
        this.a = aVar;
        this.b = c0205a;
        this.c = viewPropertyAnimator;
        this.d = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "");
        try {
            this.c.setListener(null);
            this.d.setAlpha(1.0f);
            this.d.setTranslationX(0.0f);
            this.d.setTranslationY(0.0f);
            this.a.dispatchChangeFinished(this.b.a, true);
            this.a.l.remove(this.b.a);
            this.a.a();
        } catch (Exception e) {
            e.printStackTrace();
            this.a.a.a(e);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationStart(Animator animator) {
        Intrinsics.checkNotNullParameter(animator, "");
        this.a.dispatchChangeStarting(this.b.a, true);
    }
}
