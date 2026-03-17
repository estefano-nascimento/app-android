package br.com.xpinc.mobile.commons.extensions;

import android.graphics.RectF;
import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a+\u0010\u0006\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0006\u0010\u000b\u001a\u0011\u0010\u0006\u001a\u00020\f*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\r"}, d2 = {"Landroid/view/View;", "", "p0", "Lbr/com/xpinc/mobile/commons/extensions/SpringAnimationType;", "p1", "", "ColorUtils", "(Landroid/view/View;FLbr/com/xpinc/mobile/commons/extensions/SpringAnimationType;)V", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "p2", "Landroidx/dynamicanimation/animation/SpringAnimation;", "(Landroid/view/View;FLbr/com/xpinc/mobile/commons/extensions/SpringAnimationType;Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)Landroidx/dynamicanimation/animation/SpringAnimation;", "Landroid/graphics/RectF;", "(Landroid/view/View;)Landroid/graphics/RectF;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class ViewExtensionsKt {
    private static int FlutterError = 0;
    private static int IsEnabledMessage = 1;

    public static final void ColorUtils(View view, float f, SpringAnimationType springAnimationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.IsEnabledMessage());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.ColorUtilsCompanion());
        float fIsEnabledMessageCompanion = springAnimationType.IsEnabledMessageCompanion();
        if (fIsEnabledMessageCompanion < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        int i2 = IsEnabledMessage + 77;
        FlutterError = i2 % 128;
        if (i2 % 2 != 0) {
            springForce.IsEnabledMessage = fIsEnabledMessageCompanion;
            springForce.ColorUtils = true;
        } else {
            springForce.IsEnabledMessage = fIsEnabledMessageCompanion;
            springForce.ColorUtils = false;
        }
        int i3 = IsEnabledMessage + 27;
        FlutterError = i3 % 128;
        if (i3 % 2 != 0) {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtils());
            springAnimation.FlutterError();
            int i4 = 74 / 0;
        } else {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtils());
            springAnimation.FlutterError();
        }
        int i5 = FlutterError + 121;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 != 0) {
            return;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }

    public static final SpringAnimation ColorUtils(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.IsEnabledMessage());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.ColorUtilsCompanion());
        float fIsEnabledMessageCompanion = springAnimationType.IsEnabledMessageCompanion();
        if (fIsEnabledMessageCompanion < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        int i2 = IsEnabledMessage + 93;
        FlutterError = i2 % 128;
        int i3 = i2 % 2;
        springForce.IsEnabledMessage = fIsEnabledMessageCompanion;
        springForce.ColorUtils = false;
        int i4 = FlutterError + 125;
        IsEnabledMessage = i4 % 128;
        if (i4 % 2 == 0) {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtils());
            springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(onAnimationEndListener);
            Object obj = null;
            obj.hashCode();
            throw null;
        }
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtils());
        if (!springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(onAnimationEndListener)) {
            int i5 = IsEnabledMessage + 87;
            FlutterError = i5 % 128;
            if (i5 % 2 != 0) {
                springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
                int i6 = 31 / 0;
            } else {
                springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
            }
        }
        springAnimation.FlutterError();
        int i7 = FlutterError + 89;
        IsEnabledMessage = i7 % 128;
        int i8 = i7 % 2;
        return springAnimation;
    }

    public static final RectF ColorUtils(View view) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        float f = iArr[0];
        RectF rectF = new RectF(f, iArr[1], view.getMeasuredWidth() + f, iArr[1] + view.getMeasuredHeight());
        int i2 = IsEnabledMessage + 1;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            return rectF;
        }
        Object obj = null;
        obj.hashCode();
        throw null;
    }
}
