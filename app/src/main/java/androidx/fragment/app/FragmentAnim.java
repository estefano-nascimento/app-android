package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.Transformation;
import androidx.core.view.OneShotPreDrawListener;

/* JADX INFO: loaded from: classes2.dex */
class FragmentAnim {
    private FragmentAnim() {
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x010a A[Catch: RuntimeException -> 0x0110, TRY_LEAVE, TryCatch #1 {RuntimeException -> 0x0110, blocks: (B:67:0x0104, B:69:0x010a), top: B:80:0x0104 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    static androidx.fragment.app.FragmentAnim.AnimationOrAnimator IsEnabledMessage(android.content.Context r5, androidx.fragment.app.Fragment r6, boolean r7, boolean r8) {
        /*
            Method dump skipped, instruction units count: 289
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.FragmentAnim.IsEnabledMessage(android.content.Context, androidx.fragment.app.Fragment, boolean, boolean):androidx.fragment.app.FragmentAnim$AnimationOrAnimator");
    }

    static class AnimationOrAnimator {
        public final Animation ColorUtilsCompanion;
        public final AnimatorSet FlutterError;

        AnimationOrAnimator(Animation animation) {
            this.ColorUtilsCompanion = animation;
            this.FlutterError = null;
            if (animation == null) {
                throw new IllegalStateException("Animation cannot be null");
            }
        }

        AnimationOrAnimator(Animator animator) {
            this.ColorUtilsCompanion = null;
            AnimatorSet animatorSet = new AnimatorSet();
            this.FlutterError = animatorSet;
            animatorSet.play(animator);
            if (animator == null) {
                throw new IllegalStateException("Animator cannot be null");
            }
        }
    }

    static class EndViewTransitionAnimation extends AnimationSet implements Runnable {
        private boolean ColorUtils;
        private final View ColorUtilsCompanion;
        private final ViewGroup FlutterError;
        private boolean IsEnabledMessage;
        private boolean IsEnabledMessageCompanion;

        EndViewTransitionAnimation(Animation animation, ViewGroup viewGroup, View view) {
            super(false);
            this.IsEnabledMessageCompanion = true;
            this.FlutterError = viewGroup;
            this.ColorUtilsCompanion = view;
            addAnimation(animation);
            viewGroup.post(this);
        }

        @Override // android.view.animation.AnimationSet, android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation) {
            this.IsEnabledMessageCompanion = true;
            if (this.ColorUtils) {
                return !this.IsEnabledMessage;
            }
            if (!super.getTransformation(j, transformation)) {
                this.ColorUtils = true;
                OneShotPreDrawListener.ColorUtils(this.FlutterError, this);
            }
            return true;
        }

        @Override // android.view.animation.Animation
        public boolean getTransformation(long j, Transformation transformation, float f) {
            this.IsEnabledMessageCompanion = true;
            if (this.ColorUtils) {
                return !this.IsEnabledMessage;
            }
            if (!super.getTransformation(j, transformation, f)) {
                this.ColorUtils = true;
                OneShotPreDrawListener.ColorUtils(this.FlutterError, this);
            }
            return true;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!this.ColorUtils && this.IsEnabledMessageCompanion) {
                this.IsEnabledMessageCompanion = false;
                this.FlutterError.post(this);
            } else {
                this.FlutterError.endViewTransition(this.ColorUtilsCompanion);
                this.IsEnabledMessage = true;
            }
        }
    }
}
