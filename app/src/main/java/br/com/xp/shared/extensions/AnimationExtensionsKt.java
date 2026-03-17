package br.com.xp.shared.extensions;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\r\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Landroid/view/View;", "", "p0", "Lbr/com/xp/shared/extensions/SpringAnimationType;", "p1", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "p2", "Landroidx/dynamicanimation/animation/SpringAnimation;", "IsEnabledMessage", "(Landroid/view/View;FLbr/com/xp/shared/extensions/SpringAnimationType;Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)Landroidx/dynamicanimation/animation/SpringAnimation;", "", "ColorUtilsCompanion", "(Landroid/view/View;FLbr/com/xp/shared/extensions/SpringAnimationType;Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)V", "FlutterError", "(Landroid/view/View;FLbr/com/xp/shared/extensions/SpringAnimationType;)Landroidx/dynamicanimation/animation/SpringAnimation;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnimationExtensionsKt {
    private static int ColorUtilsCompanion = 0;
    private static int FlutterError = 1;

    public static /* synthetic */ SpringAnimation IsEnabledMessage$default(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 4) != 0) {
            int i3 = ColorUtilsCompanion + 81;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                int i4 = 14 / 0;
            }
            onAnimationEndListener = null;
        }
        SpringAnimation springAnimationIsEnabledMessage = IsEnabledMessage(view, f, springAnimationType, onAnimationEndListener);
        int i5 = ColorUtilsCompanion + 51;
        FlutterError = i5 % 128;
        int i6 = i5 % 2;
        return springAnimationIsEnabledMessage;
    }

    public static final SpringAnimation IsEnabledMessage(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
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
        int i2 = FlutterError + 25;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            springForce.IsEnabledMessage = fColorUtils;
            springForce.ColorUtils = true;
        } else {
            springForce.IsEnabledMessage = fColorUtils;
            springForce.ColorUtils = false;
        }
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtilsCompanion());
        if (!springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(onAnimationEndListener)) {
            int i3 = ColorUtilsCompanion + 25;
            FlutterError = i3 % 128;
            if (i3 % 2 == 0) {
                springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
                int i4 = 98 / 0;
            } else {
                springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
            }
        }
        springAnimation.FlutterError();
        return springAnimation;
    }

    public static /* synthetic */ void ColorUtilsCompanion$default(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = ColorUtilsCompanion + 89;
            FlutterError = i3 % 128;
            int i4 = i3 % 2;
            f = 0.0f;
        }
        if ((i & 2) != 0) {
            int i5 = FlutterError + 87;
            ColorUtilsCompanion = i5 % 128;
            int i6 = i5 % 2;
            springAnimationType = SpringAnimationType.WakelockPlusApiCompanion;
        }
        if ((i & 4) != 0) {
            int i7 = FlutterError + 11;
            int i8 = i7 % 128;
            ColorUtilsCompanion = i8;
            Object obj2 = null;
            if (i7 % 2 != 0) {
                obj2.hashCode();
                throw null;
            }
            int i9 = i8 + 9;
            FlutterError = i9 % 128;
            int i10 = i9 % 2;
            onAnimationEndListener = null;
        }
        ColorUtilsCompanion(view, f, springAnimationType, onAnimationEndListener);
    }

    private static void ColorUtilsCompanion(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        int i = 2 % 2;
        int i2 = FlutterError + 107;
        ColorUtilsCompanion = i2 % 128;
        int i3 = i2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        IsEnabledMessage(view, f, springAnimationType, onAnimationEndListener);
        int i4 = ColorUtilsCompanion + 5;
        FlutterError = i4 % 128;
        if (i4 % 2 == 0) {
            throw null;
        }
    }

    public static /* synthetic */ SpringAnimation FlutterError$default(View view, float f, SpringAnimationType springAnimationType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = ColorUtilsCompanion + 65;
        int i4 = i3 % 128;
        FlutterError = i4;
        int i5 = i3 % 2;
        if ((i & 1) != 0) {
            f = 360.0f;
        }
        if ((i & 2) != 0) {
            int i6 = i4 + 51;
            ColorUtilsCompanion = i6 % 128;
            if (i6 % 2 != 0) {
                springAnimationType = SpringAnimationType.FlutterError;
                int i7 = 4 / 0;
            } else {
                springAnimationType = SpringAnimationType.FlutterError;
            }
        }
        return FlutterError(view, f, springAnimationType);
    }

    private static SpringAnimation FlutterError(View view, float f, SpringAnimationType springAnimationType) {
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
        int i2 = ColorUtilsCompanion + 33;
        FlutterError = i2 % 128;
        if (i2 % 2 == 0) {
            springForce.IsEnabledMessage = fColorUtils;
            springForce.ColorUtils = false;
        } else {
            springForce.IsEnabledMessage = fColorUtils;
            springForce.ColorUtils = false;
        }
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.ColorUtilsCompanion());
        int i3 = FlutterError + 41;
        ColorUtilsCompanion = i3 % 128;
        int i4 = i3 % 2;
        return springAnimation;
    }
}
