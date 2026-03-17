package br.com.xp.shared.legacy.extensions;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.ProgressBar;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t"}, d2 = {"Landroid/view/View;", "", "p0", "", "p1", "Landroid/animation/TimeInterpolator;", "p2", "", "IsEnabledMessageCompanion", "(Landroid/view/View;IJLandroid/animation/TimeInterpolator;)V"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static /* synthetic */ void IsEnabledMessageCompanion$default(View view, int i, long j, TimeInterpolator timeInterpolator, int i2, Object obj) {
        int i3 = 2 % 2;
        int i4 = FlutterError + 39;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 != 0 ? (i2 & 4) != 0 : (i2 & 4) != 0) {
            timeInterpolator = new AccelerateDecelerateInterpolator();
        }
        IsEnabledMessageCompanion(view, i, j, timeInterpolator);
        int i5 = IsEnabledMessage + 39;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
    }

    private static final void IsEnabledMessageCompanion(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 51;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            int iIntValue = ((Integer) animatedValue).intValue();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = iIntValue;
            view.setLayoutParams(layoutParams);
            return;
        }
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        int iIntValue2 = ((Integer) animatedValue2).intValue();
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        layoutParams2.height = iIntValue2;
        view.setLayoutParams(layoutParams2);
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    private static void IsEnabledMessageCompanion(final View view, int i, long j, TimeInterpolator timeInterpolator) {
        int i2 = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getMeasuredHeight(), i);
        valueAnimatorOfInt.setInterpolator(timeInterpolator);
        valueAnimatorOfInt.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: br.com.xp.shared.legacy.extensions.ViewExtensionsKt$$ExternalSyntheticLambda0
            private static int ColorUtils = 1;
            private static int IsEnabledMessage;

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                int i3 = 2 % 2;
                int i4 = ColorUtils + 91;
                IsEnabledMessage = i4 % 128;
                int i5 = i4 % 2;
                ViewExtensionsKt.$r8$lambda$t3y59qTc12hALo7seyM2rSzYOrs(view, valueAnimator);
                if (i5 != 0) {
                    throw null;
                }
            }
        });
        valueAnimatorOfInt.setDuration(j);
        valueAnimatorOfInt.start();
        int i3 = FlutterError + 27;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    private static final void ColorUtilsCompanion(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 83;
        IsEnabledMessage = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(progressBar, "");
            Intrinsics.checkNotNullParameter(valueAnimator, "");
            Object animatedValue = valueAnimator.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "");
            progressBar.setProgress(((Integer) animatedValue).intValue());
            return;
        }
        Intrinsics.checkNotNullParameter(progressBar, "");
        Intrinsics.checkNotNullParameter(valueAnimator, "");
        Object animatedValue2 = valueAnimator.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "");
        progressBar.setProgress(((Integer) animatedValue2).intValue());
        int i3 = 9 / 0;
    }

    public static /* synthetic */ void $r8$lambda$t3y59qTc12hALo7seyM2rSzYOrs(View view, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 29;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        IsEnabledMessageCompanion(view, valueAnimator);
        int i4 = IsEnabledMessage + 121;
        FlutterError = i4 % 128;
        int i5 = i4 % 2;
    }

    public static /* synthetic */ void $r8$lambda$mkxYR_Vf5OyNiNjmes2xHnOz6Bo(ProgressBar progressBar, ValueAnimator valueAnimator) {
        int i = 2 % 2;
        int i2 = FlutterError + 23;
        IsEnabledMessage = i2 % 128;
        int i3 = i2 % 2;
        ColorUtilsCompanion(progressBar, valueAnimator);
        int i4 = FlutterError + 115;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
    }
}
