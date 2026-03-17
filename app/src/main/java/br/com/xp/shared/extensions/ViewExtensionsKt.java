package br.com.xp.shared.extensions;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ProgressBar;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a!\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\r\u001a\u0011\u0010\u000e\u001a\u00020\u0007*\u00020\u0000¢\u0006\u0004\b\u000e\u0010\u000f"}, d2 = {"Landroid/view/View;", "", "p0", "", "p1", "Landroid/animation/TimeInterpolator;", "p2", "", "ColorUtilsCompanion", "(Landroid/view/View;IJLandroid/animation/TimeInterpolator;)V", "", "Lbr/com/xp/shared/extensions/SpringAnimationType;", "IsEnabledMessage", "(Landroid/view/View;FLbr/com/xp/shared/extensions/SpringAnimationType;)V", "FlutterError", "(Landroid/view/View;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessageCompanion = 1;

    public static /* synthetic */ void ColorUtilsCompanion$default(View view, int i, long j, TimeInterpolator timeInterpolator, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = IsEnabledMessageCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0 ? (i2 & 4) != 0 : (i2 & 3) != 0) {
            timeInterpolator = new AccelerateDecelerateInterpolator();
            int i5 = FlutterError + 37;
            IsEnabledMessageCompanion = i5 % 128;
            int i6 = i5 % 2;
        }
        ColorUtilsCompanion(view, i, j, timeInterpolator);
    }

    private static final void FlutterError(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 11;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        int iIntValue = ((Integer) animatedValue).intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iIntValue;
        view.setLayoutParams(layoutParams);
        int i4 = IsEnabledMessageCompanion + 89;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    private static void ColorUtilsCompanion(final View view, int i, long j, TimeInterpolator timeInterpolator) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), i);
        valueAnimatorOfInt.setInterpolator(timeInterpolator);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.shared.extensions.ViewExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 0;
            private static int FlutterError = 1;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i3 = 2 % 2;
                int i4 = FlutterError + 61;
                ColorUtils = i4 % 128;
                if (i4 % 2 != 0) {
                    ViewExtensionsKt.$r8$lambda$g56QxFkUyRUEF2Q8v3iP2XxKlVY(view, valueAnimator);
                    Object obj = null;
                    obj.hashCode();
                    throw null;
                }
                ViewExtensionsKt.$r8$lambda$g56QxFkUyRUEF2Q8v3iP2XxKlVY(view, valueAnimator);
                int i5 = ColorUtils + 63;
                FlutterError = i5 % 128;
                int i6 = i5 % 2;
            }
        });
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.start();
        int i3 = FlutterError + 121;
        IsEnabledMessageCompanion = i3 % 128;
        int i4 = i3 % 2;
    }

    public static final void IsEnabledMessage(View view, float f, SpringAnimationType springAnimationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.FlutterError());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.IsEnabledMessage());
        float fColorUtils = springAnimationType.ColorUtils();
        if (fColorUtils < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        int i2 = FlutterError + 73;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        springForce.IsEnabledMessage = fColorUtils;
        springForce.ColorUtils = false;
        int i4 = IsEnabledMessageCompanion + 119;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtilsCompanion());
            springAnimation.FlutterError();
        } else {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtilsCompanion());
            springAnimation.FlutterError();
            Object obj = null;
            obj.hashCode();
            throw null;
        }
    }

    private static final void ColorUtils(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 27;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(progressBar, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "");
        progressBar.setProgress(((Integer) animatedValue).intValue());
        int i4 = FlutterError + 3;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static final void FlutterError(View view) {
        int i = 2 % 2;
        int i2 = FlutterError + 45;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        view.performHapticFeedback(1, 2);
        int i4 = FlutterError + 19;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ void $r8$lambda$g56QxFkUyRUEF2Q8v3iP2XxKlVY(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 113;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        FlutterError(view, valueAnimator);
        if (i3 != 0) {
            throw null;
        }
        int i4 = FlutterError + 67;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 == 0) {
            int i5 = 61 / 0;
        }
    }

    public static /* synthetic */ void $r8$lambda$E63mV8k318Uu1htLrfMSbbgB2O4(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = IsEnabledMessageCompanion + 115;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        ColorUtils(progressBar, valueAnimator);
        int i4 = IsEnabledMessageCompanion + 9;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }
}
