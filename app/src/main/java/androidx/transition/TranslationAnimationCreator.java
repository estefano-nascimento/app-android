package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.animation.TimeInterpolator;
import android.util.Property;
import android.view.View;
import androidx.transition.Transition;

/* JADX INFO: loaded from: classes6.dex */
class TranslationAnimationCreator {
    static Animator ColorUtils(View view, TransitionValues transitionValues, int i, int i2, float f, float f2, float f3, float f4, TimeInterpolator timeInterpolator, Transition transition) {
        float f5;
        float f6;
        float translationX = view.getTranslationX();
        float translationY = view.getTranslationY();
        if (((int[]) transitionValues.ColorUtils.getTag(R.id.WakelockPlusApi)) != null) {
            f5 = (r4[0] - i) + translationX;
            f6 = (r4[1] - i2) + translationY;
        } else {
            f5 = f;
            f6 = f2;
        }
        int iRound = Math.round(f5 - translationX);
        int iRound2 = Math.round(f6 - translationY);
        view.setTranslationX(f5);
        view.setTranslationY(f6);
        if (f5 == f3 && f6 == f4) {
            return null;
        }
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_X, f5, f3), PropertyValuesHolder.ofFloat((Property<?, Float>) View.TRANSLATION_Y, f6, f4));
        TransitionPositionListener transitionPositionListener = new TransitionPositionListener(view, transitionValues.ColorUtils, i + iRound, i2 + iRound2, translationX, translationY);
        transition.addListener(transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.addListener(transitionPositionListener);
        AnimatorUtils.IsEnabledMessageCompanion(objectAnimatorOfPropertyValuesHolder, transitionPositionListener);
        objectAnimatorOfPropertyValuesHolder.setInterpolator(timeInterpolator);
        return objectAnimatorOfPropertyValuesHolder;
    }

    static class TransitionPositionListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
        private final int ColorUtils;
        private float ColorUtilsCompanion;
        private final int FlutterError;
        private float IsEnabledMessage;
        private final View IsEnabledMessageCompanion;
        private final float Messages_gKt;
        private final View ToggleMessage;
        private final float ToggleMessageCompanion;
        private int[] WakelockPlusApiCompanion;

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }

        TransitionPositionListener(View view, View view2, int i, int i2, float f, float f2) {
            this.IsEnabledMessageCompanion = view;
            this.ToggleMessage = view2;
            this.FlutterError = i - Math.round(view.getTranslationX());
            this.ColorUtils = i2 - Math.round(view.getTranslationY());
            this.Messages_gKt = f;
            this.ToggleMessageCompanion = f2;
            int[] iArr = (int[]) view2.getTag(R.id.WakelockPlusApi);
            this.WakelockPlusApiCompanion = iArr;
            if (iArr != null) {
                view2.setTag(R.id.WakelockPlusApi, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            if (this.WakelockPlusApiCompanion == null) {
                this.WakelockPlusApiCompanion = new int[2];
            }
            this.WakelockPlusApiCompanion[0] = Math.round(this.FlutterError + this.IsEnabledMessageCompanion.getTranslationX());
            this.WakelockPlusApiCompanion[1] = Math.round(this.ColorUtils + this.IsEnabledMessageCompanion.getTranslationY());
            this.ToggleMessage.setTag(R.id.WakelockPlusApi, this.WakelockPlusApiCompanion);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            this.IsEnabledMessage = this.IsEnabledMessageCompanion.getTranslationX();
            this.ColorUtilsCompanion = this.IsEnabledMessageCompanion.getTranslationY();
            this.IsEnabledMessageCompanion.setTranslationX(this.Messages_gKt);
            this.IsEnabledMessageCompanion.setTranslationY(this.ToggleMessageCompanion);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            this.IsEnabledMessageCompanion.setTranslationX(this.IsEnabledMessage);
            this.IsEnabledMessageCompanion.setTranslationY(this.ColorUtilsCompanion);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            this.IsEnabledMessageCompanion.setTranslationX(this.Messages_gKt);
            this.IsEnabledMessageCompanion.setTranslationY(this.ToggleMessageCompanion);
            transition.removeListener(this);
        }
    }

    private TranslationAnimationCreator() {
    }
}
