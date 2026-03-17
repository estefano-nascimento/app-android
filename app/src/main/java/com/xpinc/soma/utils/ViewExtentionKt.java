package com.xpinc.soma.utils;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.graphics.Rect;
import android.graphics.RectF;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.OvershootInterpolator;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0011\u0010\u0005\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\b\u001a\u0011\u0010\t\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\t\u0010\u0003\u001a\u0011\u0010\u000b\u001a\u00020\n*\u00020\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001b\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00000\u000e*\u00020\r8G¢\u0006\u0006\u001a\u0004\b\t\u0010\u000f"}, d2 = {"Landroid/view/View;", "", "FlutterError", "(Landroid/view/View;)V", "IsEnabledMessageCompanion", "ColorUtilsCompanion", "", "p0", "(Landroid/view/View;I)V", "IsEnabledMessage", "Landroid/graphics/RectF;", "ColorUtils", "(Landroid/view/View;)Landroid/graphics/RectF;", "Landroid/view/ViewGroup;", "", "(Landroid/view/ViewGroup;)Ljava/util/List;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtentionKt {
    public static final void FlutterError(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(0);
    }

    public static final void IsEnabledMessageCompanion(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }

    public static final void ColorUtilsCompanion(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(4);
    }

    public static final void IsEnabledMessageCompanion(final View view, final int i) {
        Intrinsics.checkNotNullParameter(view, "");
        Object parent = view.getParent();
        Intrinsics.checkNotNull(parent, "");
        final View view2 = (View) parent;
        view2.post(new Runnable() { // from class: com.xpinc.soma.utils.ViewExtentionKt$$ExternalSyntheticLambda0
            @Override // java.lang.Runnable
            public final void run() {
                ViewExtentionKt.ColorUtilsCompanion(view, i, view2);
            }
        });
    }

    public static final void IsEnabledMessage(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 1.0f, 0.95f), PropertyValuesHolder.ofFloat("scaleY", 1.0f, 0.95f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "");
        objectAnimatorOfPropertyValuesHolder.setDuration(100L);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder2 = ObjectAnimator.ofPropertyValuesHolder(view, PropertyValuesHolder.ofFloat("scaleX", 0.95f, 1.0f), PropertyValuesHolder.ofFloat("scaleY", 0.95f, 1.0f));
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder2, "");
        objectAnimatorOfPropertyValuesHolder2.setDuration(100L);
        objectAnimatorOfPropertyValuesHolder2.setInterpolator(new OvershootInterpolator());
        objectAnimatorOfPropertyValuesHolder2.setRepeatMode(2);
        objectAnimatorOfPropertyValuesHolder2.setStartDelay(100L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(objectAnimatorOfPropertyValuesHolder, objectAnimatorOfPropertyValuesHolder2);
        animatorSet.start();
    }

    public static final List<View> IsEnabledMessage(final ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "");
        Intrinsics.checkNotNullParameter(viewGroup, "");
        return SequencesKt.toList(new Sequence<View>() { // from class: com.xpinc.soma.utils.ViewExtentionKt$asSequence$1
            @Override // kotlin.sequences.Sequence
            public final Iterator<View> iterator() {
                return new ViewExtentionKt$asSequence$1$iterator$1(viewGroup);
            }
        });
    }

    public static final RectF ColorUtils(View view) {
        Intrinsics.checkNotNullParameter(view, "");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f = iArr[0];
        return new RectF(f, iArr[1], view.getMeasuredWidth() + f, iArr[1] + view.getMeasuredHeight());
    }

    public static /* synthetic */ void FlutterError(View view, boolean z, Function0 function0, int i) {
        if ((i & 2) != 0) {
            function0 = null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        if (z) {
            Intrinsics.checkNotNullParameter(view, "");
            view.setVisibility(0);
            if (function0 != null) {
                function0.invoke();
                return;
            }
            return;
        }
        Intrinsics.checkNotNullParameter(view, "");
        view.setVisibility(8);
    }

    public static /* synthetic */ void ColorUtilsCompanion(View view, int i, View view2) {
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(view2, "");
        Rect rect = new Rect();
        view.getHitRect(rect);
        rect.top -= i;
        rect.bottom += i;
        rect.left -= i;
        rect.right += i;
        view2.setTouchDelegate(new TouchDelegate(rect, view));
    }
}
