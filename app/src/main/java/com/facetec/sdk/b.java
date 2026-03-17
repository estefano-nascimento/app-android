package com.facetec.sdk;

import android.animation.Animator;

/* JADX INFO: loaded from: classes4.dex */
@FunctionalInterface
interface b extends Animator.AnimatorListener {

    /* JADX INFO: renamed from: com.facetec.sdk.b$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static void $default$onAnimationCancel(b bVar, Animator animator) {
        }

        public static void $default$onAnimationRepeat(b bVar, Animator animator) {
        }

        public static void $default$onAnimationStart(b bVar, Animator animator) {
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationCancel(Animator animator);

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationRepeat(Animator animator);

    @Override // android.animation.Animator.AnimatorListener
    void onAnimationStart(Animator animator);
}
