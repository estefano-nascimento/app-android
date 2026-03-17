package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.AnimatorUtils;
import androidx.transition.Transition;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes2.dex */
public abstract class Visibility extends Transition {
    public static final int MODE_IN = 1;
    public static final int MODE_OUT = 2;
    private static final String PROPNAME_SCREEN_LOCATION = "android:visibility:screenLocation";
    private int mMode;
    static final String PROPNAME_VISIBILITY = "android:visibility:visibility";
    private static final String PROPNAME_PARENT = "android:visibility:parent";
    private static final String[] sTransitionProperties = {PROPNAME_VISIBILITY, PROPNAME_PARENT};

    @Retention(RetentionPolicy.SOURCE)
    public @interface Mode {
    }

    public Animator onAppear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, TransitionValues transitionValues, TransitionValues transitionValues2) {
        return null;
    }

    static class VisibilityInfo {
        ViewGroup ColorUtils;
        boolean ColorUtilsCompanion;
        ViewGroup FlutterError;
        int IsEnabledMessage;
        int IsEnabledMessageCompanion;
        boolean Messages_gKt;

        VisibilityInfo() {
        }
    }

    public Visibility() {
        this.mMode = 3;
    }

    public Visibility(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mMode = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.WakelockPlusApiCompanioncodec2);
        int iColorUtilsCompanion = TypedArrayUtils.ColorUtilsCompanion(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (iColorUtilsCompanion != 0) {
            setMode(iColorUtilsCompanion);
        }
    }

    public void setMode(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.mMode = i;
    }

    private void captureValues(TransitionValues transitionValues) {
        transitionValues.IsEnabledMessageCompanion.put(PROPNAME_VISIBILITY, Integer.valueOf(transitionValues.ColorUtils.getVisibility()));
        transitionValues.IsEnabledMessageCompanion.put(PROPNAME_PARENT, transitionValues.ColorUtils.getParent());
        int[] iArr = new int[2];
        transitionValues.ColorUtils.getLocationOnScreen(iArr);
        transitionValues.IsEnabledMessageCompanion.put(PROPNAME_SCREEN_LOCATION, iArr);
    }

    @Override // androidx.transition.Transition
    public void captureStartValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    @Override // androidx.transition.Transition
    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    public boolean isVisible(TransitionValues transitionValues) {
        if (transitionValues == null) {
            return false;
        }
        return ((Integer) transitionValues.IsEnabledMessageCompanion.get(PROPNAME_VISIBILITY)).intValue() == 0 && ((View) transitionValues.IsEnabledMessageCompanion.get(PROPNAME_PARENT)) != null;
    }

    private VisibilityInfo getVisibilityChangeInfo(TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityInfo = new VisibilityInfo();
        visibilityInfo.Messages_gKt = false;
        visibilityInfo.ColorUtilsCompanion = false;
        if (transitionValues != null && transitionValues.IsEnabledMessageCompanion.containsKey(PROPNAME_VISIBILITY)) {
            visibilityInfo.IsEnabledMessage = ((Integer) transitionValues.IsEnabledMessageCompanion.get(PROPNAME_VISIBILITY)).intValue();
            visibilityInfo.ColorUtils = (ViewGroup) transitionValues.IsEnabledMessageCompanion.get(PROPNAME_PARENT);
        } else {
            visibilityInfo.IsEnabledMessage = -1;
            visibilityInfo.ColorUtils = null;
        }
        if (transitionValues2 != null && transitionValues2.IsEnabledMessageCompanion.containsKey(PROPNAME_VISIBILITY)) {
            visibilityInfo.IsEnabledMessageCompanion = ((Integer) transitionValues2.IsEnabledMessageCompanion.get(PROPNAME_VISIBILITY)).intValue();
            visibilityInfo.FlutterError = (ViewGroup) transitionValues2.IsEnabledMessageCompanion.get(PROPNAME_PARENT);
        } else {
            visibilityInfo.IsEnabledMessageCompanion = -1;
            visibilityInfo.FlutterError = null;
        }
        if (transitionValues != null && transitionValues2 != null) {
            if (visibilityInfo.IsEnabledMessage == visibilityInfo.IsEnabledMessageCompanion && visibilityInfo.ColorUtils == visibilityInfo.FlutterError) {
                return visibilityInfo;
            }
            if (visibilityInfo.IsEnabledMessage != visibilityInfo.IsEnabledMessageCompanion) {
                if (visibilityInfo.IsEnabledMessage == 0) {
                    visibilityInfo.ColorUtilsCompanion = false;
                    visibilityInfo.Messages_gKt = true;
                } else if (visibilityInfo.IsEnabledMessageCompanion == 0) {
                    visibilityInfo.ColorUtilsCompanion = true;
                    visibilityInfo.Messages_gKt = true;
                }
            } else if (visibilityInfo.FlutterError == null) {
                visibilityInfo.ColorUtilsCompanion = false;
                visibilityInfo.Messages_gKt = true;
            } else if (visibilityInfo.ColorUtils == null) {
                visibilityInfo.ColorUtilsCompanion = true;
                visibilityInfo.Messages_gKt = true;
            }
        } else if (transitionValues == null && visibilityInfo.IsEnabledMessageCompanion == 0) {
            visibilityInfo.ColorUtilsCompanion = true;
            visibilityInfo.Messages_gKt = true;
        } else if (transitionValues2 == null && visibilityInfo.IsEnabledMessage == 0) {
            visibilityInfo.ColorUtilsCompanion = false;
            visibilityInfo.Messages_gKt = true;
        }
        return visibilityInfo;
    }

    @Override // androidx.transition.Transition
    public Animator createAnimator(ViewGroup viewGroup, TransitionValues transitionValues, TransitionValues transitionValues2) {
        VisibilityInfo visibilityChangeInfo = getVisibilityChangeInfo(transitionValues, transitionValues2);
        if (!visibilityChangeInfo.Messages_gKt) {
            return null;
        }
        if (visibilityChangeInfo.ColorUtils == null && visibilityChangeInfo.FlutterError == null) {
            return null;
        }
        if (visibilityChangeInfo.ColorUtilsCompanion) {
            return onAppear(viewGroup, transitionValues, visibilityChangeInfo.IsEnabledMessage, transitionValues2, visibilityChangeInfo.IsEnabledMessageCompanion);
        }
        return onDisappear(viewGroup, transitionValues, visibilityChangeInfo.IsEnabledMessage, transitionValues2, visibilityChangeInfo.IsEnabledMessageCompanion);
    }

    public Animator onAppear(ViewGroup viewGroup, TransitionValues transitionValues, int i, TransitionValues transitionValues2, int i2) {
        if ((this.mMode & 1) != 1 || transitionValues2 == null) {
            return null;
        }
        if (transitionValues == null) {
            View view = (View) transitionValues2.ColorUtils.getParent();
            if (getVisibilityChangeInfo(getMatchedTransitionValues(view, false), getTransitionValues(view, false)).Messages_gKt) {
                return null;
            }
        }
        return onAppear(viewGroup, transitionValues2.ColorUtils, transitionValues, transitionValues2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x007c, code lost:
    
        if (r9.mCanRemoveViews != false) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0085 A[PHI: r2
      0x0085: PHI (r2v3 android.view.View) = (r2v2 android.view.View), (r2v9 android.view.View), (r2v16 android.view.View) binds: [B:24:0x003c, B:41:0x007f, B:31:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.animation.Animator onDisappear(final android.view.ViewGroup r10, androidx.transition.TransitionValues r11, int r12, androidx.transition.TransitionValues r13, int r14) {
        /*
            Method dump skipped, instruction units count: 254
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.Visibility.onDisappear(android.view.ViewGroup, androidx.transition.TransitionValues, int, androidx.transition.TransitionValues, int):android.animation.Animator");
    }

    @Override // androidx.transition.Transition
    public boolean isTransitionRequired(TransitionValues transitionValues, TransitionValues transitionValues2) {
        if (transitionValues == null && transitionValues2 == null) {
            return false;
        }
        if (transitionValues != null && transitionValues2 != null && transitionValues2.IsEnabledMessageCompanion.containsKey(PROPNAME_VISIBILITY) != transitionValues.IsEnabledMessageCompanion.containsKey(PROPNAME_VISIBILITY)) {
            return false;
        }
        VisibilityInfo visibilityChangeInfo = getVisibilityChangeInfo(transitionValues, transitionValues2);
        if (visibilityChangeInfo.Messages_gKt) {
            return visibilityChangeInfo.IsEnabledMessage == 0 || visibilityChangeInfo.IsEnabledMessageCompanion == 0;
        }
        return false;
    }

    static class DisappearListener extends AnimatorListenerAdapter implements Transition.TransitionListener, AnimatorUtils.AnimatorPauseListenerCompat {
        boolean ColorUtils = false;
        private final boolean ColorUtilsCompanion = true;
        private boolean FlutterError;
        private final int IsEnabledMessage;
        private final ViewGroup IsEnabledMessageCompanion;
        private final View ToggleMessage;

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionCancel(Transition transition) {
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionStart(Transition transition) {
        }

        DisappearListener(View view, int i) {
            this.ToggleMessage = view;
            this.IsEnabledMessage = i;
            this.IsEnabledMessageCompanion = (ViewGroup) view.getParent();
            ColorUtils(true);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationPause(Animator animator) {
            if (this.ColorUtils) {
                return;
            }
            ViewUtils.FlutterError(this.ToggleMessage, this.IsEnabledMessage);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener
        public void onAnimationResume(Animator animator) {
            if (this.ColorUtils) {
                return;
            }
            ViewUtils.FlutterError(this.ToggleMessage, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            IsEnabledMessage();
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionEnd(Transition transition) {
            IsEnabledMessage();
            transition.removeListener(this);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionPause(Transition transition) {
            ColorUtils(false);
        }

        @Override // androidx.transition.Transition.TransitionListener
        public void onTransitionResume(Transition transition) {
            ColorUtils(true);
        }

        private void IsEnabledMessage() {
            if (!this.ColorUtils) {
                ViewUtils.FlutterError(this.ToggleMessage, this.IsEnabledMessage);
                ViewGroup viewGroup = this.IsEnabledMessageCompanion;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            ColorUtils(false);
        }

        private void ColorUtils(boolean z) {
            ViewGroup viewGroup;
            if (!this.ColorUtilsCompanion || this.FlutterError == z || (viewGroup = this.IsEnabledMessageCompanion) == null) {
                return;
            }
            this.FlutterError = z;
            ViewGroupUtils.IsEnabledMessageCompanion(viewGroup, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.ColorUtils = true;
        }
    }

    @Override // androidx.transition.Transition
    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public int getMode() {
        return this.mMode;
    }
}
