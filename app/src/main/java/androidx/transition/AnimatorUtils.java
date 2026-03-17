package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* JADX INFO: loaded from: classes2.dex */
class AnimatorUtils {

    interface AnimatorPauseListenerCompat {
    }

    static void IsEnabledMessageCompanion(Animator animator, AnimatorListenerAdapter animatorListenerAdapter) {
        animator.addPauseListener(animatorListenerAdapter);
    }

    static void FlutterError(Animator animator) {
        animator.pause();
    }

    static void ColorUtils(Animator animator) {
        animator.resume();
    }

    private AnimatorUtils() {
    }
}
