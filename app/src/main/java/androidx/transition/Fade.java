package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes2.dex */
public class Fade extends Visibility {
    public Fade(int i) {
        setMode(i);
    }

    public Fade() {
    }

    public Fade(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.ColorUtilsCompanion);
        setMode(TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "fadingMode", 0, getMode()));
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // androidx.transition.Visibility, androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        super.captureStartValues(transitionValues);
        transitionValues.IsEnabledMessageCompanion.put("android:fade:transitionAlpha", Float.valueOf(ViewUtils.ColorUtilsCompanion(transitionValues.ColorUtils)));
    }

    private Animator ColorUtilsCompanion(final View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        ViewUtils.ColorUtilsCompanion(view, f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, ViewUtils.IsEnabledMessageCompanion, f2);
        objectAnimatorOfFloat.addListener(new FadeAnimatorListener(view));
        addListener(new TransitionListenerAdapter() { // from class: androidx.transition.Fade.1
            @Override // androidx.transition.TransitionListenerAdapter, androidx.transition.Transition.TransitionListener
            public void onTransitionEnd(Transition transition) {
                ViewUtils.ColorUtilsCompanion(view, 1.0f);
                ViewUtils.IsEnabledMessageCompanion(view);
                transition.removeListener(this);
            }
        });
        return objectAnimatorOfFloat;
    }

    @Override // androidx.transition.Visibility
    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        float fIsEnabledMessageCompanion = IsEnabledMessageCompanion(transitionValues, 0.0f);
        return ColorUtilsCompanion(view, fIsEnabledMessageCompanion != 1.0f ? fIsEnabledMessageCompanion : 0.0f, 1.0f);
    }

    @Override // androidx.transition.Visibility
    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ViewUtils.FlutterError(view);
        return ColorUtilsCompanion(view, IsEnabledMessageCompanion(transitionValues, 1.0f), 0.0f);
    }

    private static float IsEnabledMessageCompanion(TransitionValues transitionValues, float f) {
        Float f2;
        return (transitionValues == null || (f2 = (Float) transitionValues.IsEnabledMessageCompanion.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    static class FadeAnimatorListener extends AnimatorListenerAdapter {
        private boolean ColorUtils = false;
        private final View ColorUtilsCompanion;

        FadeAnimatorListener(View view) {
            this.ColorUtilsCompanion = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            if (ViewCompat.ICustomTabsServiceStubProxy(this.ColorUtilsCompanion) && this.ColorUtilsCompanion.getLayerType() == 0) {
                this.ColorUtils = true;
                this.ColorUtilsCompanion.setLayerType(2, null);
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            ViewUtils.ColorUtilsCompanion(this.ColorUtilsCompanion, 1.0f);
            if (this.ColorUtils) {
                this.ColorUtilsCompanion.setLayerType(0, null);
            }
        }
    }
}
