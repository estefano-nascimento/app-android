package androidx.transition;

import android.view.View;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VisibilityPropagation extends TransitionPropagation {
    private static final String[] IsEnabledMessageCompanion = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    @Override // androidx.transition.TransitionPropagation
    public final void IsEnabledMessageCompanion(TransitionValues transitionValues) {
        View view = transitionValues.ColorUtils;
        Integer numValueOf = (Integer) transitionValues.IsEnabledMessageCompanion.get("android:visibility:visibility");
        if (numValueOf == null) {
            numValueOf = Integer.valueOf(view.getVisibility());
        }
        transitionValues.IsEnabledMessageCompanion.put("android:visibilityPropagation:visibility", numValueOf);
        int[] iArr = {iRound, 0};
        view.getLocationOnScreen(iArr);
        int iRound = iArr[0] + Math.round(view.getTranslationX());
        iArr[0] = iRound + (view.getWidth() / 2);
        int iRound2 = iArr[1] + Math.round(view.getTranslationY());
        iArr[1] = iRound2;
        iArr[1] = iRound2 + (view.getHeight() / 2);
        transitionValues.IsEnabledMessageCompanion.put("android:visibilityPropagation:center", iArr);
    }

    public static int ColorUtilsCompanion(TransitionValues transitionValues) {
        Integer num;
        if (transitionValues == null || (num = (Integer) transitionValues.IsEnabledMessageCompanion.get("android:visibilityPropagation:visibility")) == null) {
            return 8;
        }
        return num.intValue();
    }

    public static int IsEnabledMessage(TransitionValues transitionValues) {
        int[] iArr;
        if (transitionValues == null || (iArr = (int[]) transitionValues.IsEnabledMessageCompanion.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[0];
    }

    public static int ColorUtils(TransitionValues transitionValues) {
        int[] iArr;
        if (transitionValues == null || (iArr = (int[]) transitionValues.IsEnabledMessageCompanion.get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[1];
    }

    @Override // androidx.transition.TransitionPropagation
    public final String[] ColorUtils() {
        return IsEnabledMessageCompanion;
    }
}
