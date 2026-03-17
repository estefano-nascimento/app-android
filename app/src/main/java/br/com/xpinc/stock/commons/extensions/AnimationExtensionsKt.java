package br.com.xpinc.stock.commons.extensions;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a&\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a*\u0010\t\u001a\u00020\n*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u001a\u001e\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006¨\u0006\f"}, d2 = {"startSpringAnimation", "Landroidx/dynamicanimation/animation/SpringAnimation;", "Landroid/view/View;", "finalPosition", "", "springType", "Lbr/com/xpinc/stock/commons/extensions/SpringAnimationType;", "dynamicAnimation", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "startSlideSpringAnimation", "", "createRotationSpringAnimation", "commons_release"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnimationExtensionsKt {
    private static int ColorUtils = 1;
    private static int ColorUtilsCompanion;

    public static final SpringAnimation FlutterError(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.ColorUtilsCompanion());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.FlutterError());
        float fColorUtils = springAnimationType.ColorUtils();
        if (fColorUtils < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        springForce.IsEnabledMessage = fColorUtils;
        springForce.ColorUtils = false;
        int i2 = ColorUtilsCompanion;
        int i3 = i2 + 65;
        ColorUtils = i3 % 128;
        int i4 = i3 % 2;
        int i5 = i2 + 13;
        ColorUtils = i5 % 128;
        int i6 = i5 % 2;
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
        if (!springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(onAnimationEndListener)) {
            int i7 = ColorUtils + 11;
            ColorUtilsCompanion = i7 % 128;
            if (i7 % 2 != 0) {
                springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
                int i8 = 60 / 0;
            } else {
                springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
            }
        }
        springAnimation.FlutterError();
        return springAnimation;
    }

    public static /* synthetic */ SpringAnimation ColorUtils(View view) {
        int i = 2 % 2;
        int i2 = ColorUtils + 59;
        ColorUtilsCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            int i3 = 79 / 0;
            return IsEnabledMessageCompanion(view, 360.0f, SpringAnimationType.FlutterError);
        }
        return IsEnabledMessageCompanion(view, 360.0f, SpringAnimationType.FlutterError);
    }

    private static SpringAnimation IsEnabledMessageCompanion(View view, float f, SpringAnimationType springAnimationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.ColorUtilsCompanion());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = 360.0d;
        springForce.ColorUtils(springAnimationType.FlutterError());
        float fColorUtils = springAnimationType.ColorUtils();
        if (fColorUtils < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        springForce.IsEnabledMessage = fColorUtils;
        springForce.ColorUtils = false;
        int i2 = ColorUtilsCompanion + 33;
        int i3 = i2 % 128;
        ColorUtils = i3;
        int i4 = i2 % 2;
        int i5 = i3 + 71;
        ColorUtilsCompanion = i5 % 128;
        if (i5 % 2 == 0) {
            springAnimation.ICustomTabsService = springForce;
            springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
            return springAnimation;
        }
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
        int i6 = 39 / 0;
        return springAnimation;
    }
}
