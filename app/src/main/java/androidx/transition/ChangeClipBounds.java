package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.TypeEvaluator;
import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;

/* JADX INFO: loaded from: classes6.dex */
public class ChangeClipBounds extends Transition {
    private static final String[] FlutterError = {"android:clipBounds:clip"};

    public ChangeClipBounds() {
    }

    public ChangeClipBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    private static void ColorUtilsCompanion(TransitionValues transitionValues) {
        View view = transitionValues.ColorUtils;
        if (view.getVisibility() == 8) {
            return;
        }
        Rect rectWakelockPlusApiCompanion = ViewCompat.WakelockPlusApiCompanion(view);
        transitionValues.IsEnabledMessageCompanion.put("android:clipBounds:clip", rectWakelockPlusApiCompanion);
        if (rectWakelockPlusApiCompanion == null) {
            transitionValues.IsEnabledMessageCompanion.put("android:clipBounds:bounds", new Rect(0, 0, view.getWidth(), view.getHeight()));
        }
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        ColorUtilsCompanion(transitionValues);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        ColorUtilsCompanion(transitionValues);
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ObjectAnimator objectAnimatorOfObject = null;
        if (transitionValues != null && transitionValues2 != null && transitionValues.IsEnabledMessageCompanion.containsKey("android:clipBounds:clip") && transitionValues2.IsEnabledMessageCompanion.containsKey("android:clipBounds:clip")) {
            Rect rect = (Rect) transitionValues.IsEnabledMessageCompanion.get("android:clipBounds:clip");
            Rect rect2 = (Rect) transitionValues2.IsEnabledMessageCompanion.get("android:clipBounds:clip");
            boolean z = rect2 == null;
            if (rect == null && rect2 == null) {
                return null;
            }
            if (rect == null) {
                rect = (Rect) transitionValues.IsEnabledMessageCompanion.get("android:clipBounds:bounds");
            } else if (rect2 == null) {
                rect2 = (Rect) transitionValues2.IsEnabledMessageCompanion.get("android:clipBounds:bounds");
            }
            if (rect.equals(rect2)) {
                return null;
            }
            ViewCompat.IsEnabledMessage(transitionValues2.ColorUtils, rect);
            objectAnimatorOfObject = ObjectAnimator.ofObject(transitionValues2.ColorUtils, (Property<View, V>) ViewUtils.ColorUtilsCompanion, (TypeEvaluator) new RectEvaluator(new Rect()), (Object[]) new Rect[]{rect, rect2});
            if (z) {
                final View view = transitionValues2.ColorUtils;
                objectAnimatorOfObject.addListener(new AnimatorListenerAdapter() { // from class: androidx.transition.ChangeClipBounds.1
                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public void onAnimationEnd(Animator animator) {
                        ViewCompat.IsEnabledMessage(view, (Rect) null);
                    }
                });
            }
        }
        return objectAnimatorOfObject;
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return FlutterError;
    }
}
