package androidx.transition;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: loaded from: classes2.dex */
public class ChangeScroll extends Transition {
    private static final String[] FlutterError = {"android:changeScroll:x", "android:changeScroll:y"};

    public ChangeScroll() {
    }

    public ChangeScroll(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        ColorUtilsCompanion(transitionValues);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        ColorUtilsCompanion(transitionValues);
    }

    private static void ColorUtilsCompanion(TransitionValues transitionValues) {
        transitionValues.IsEnabledMessageCompanion.put("android:changeScroll:x", Integer.valueOf(transitionValues.ColorUtils.getScrollX()));
        transitionValues.IsEnabledMessageCompanion.put("android:changeScroll:y", Integer.valueOf(transitionValues.ColorUtils.getScrollY()));
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        ObjectAnimator objectAnimatorOfInt;
        ObjectAnimator objectAnimatorOfInt2 = null;
        if (transitionValues == null || transitionValues2 == null) {
            return null;
        }
        View view = transitionValues2.ColorUtils;
        int iIntValue = ((Integer) transitionValues.IsEnabledMessageCompanion.get("android:changeScroll:x")).intValue();
        int iIntValue2 = ((Integer) transitionValues2.IsEnabledMessageCompanion.get("android:changeScroll:x")).intValue();
        int iIntValue3 = ((Integer) transitionValues.IsEnabledMessageCompanion.get("android:changeScroll:y")).intValue();
        int iIntValue4 = ((Integer) transitionValues2.IsEnabledMessageCompanion.get("android:changeScroll:y")).intValue();
        if (iIntValue != iIntValue2) {
            view.setScrollX(iIntValue);
            objectAnimatorOfInt = ObjectAnimator.ofInt(view, "scrollX", iIntValue, iIntValue2);
        } else {
            objectAnimatorOfInt = null;
        }
        if (iIntValue3 != iIntValue4) {
            view.setScrollY(iIntValue3);
            objectAnimatorOfInt2 = ObjectAnimator.ofInt(view, "scrollY", iIntValue3, iIntValue4);
        }
        return TransitionUtils.ColorUtils(objectAnimatorOfInt, objectAnimatorOfInt2);
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return FlutterError;
    }
}
