package br.com.xp.shared.legacy.extensions;

import android.view.View;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\t\u001a1\u0010\u000b\u001a\u00020\n*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u000b\u001a\u00020\u0007*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u000b\u0010\r"}, d2 = {"Landroid/view/View;", "", "p0", "Lbr/com/xp/shared/legacy/extensions/SpringAnimationType;", "p1", "Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;", "p2", "Landroidx/dynamicanimation/animation/SpringAnimation;", "IsEnabledMessageCompanion", "(Landroid/view/View;FLbr/com/xp/shared/legacy/extensions/SpringAnimationType;Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)Landroidx/dynamicanimation/animation/SpringAnimation;", "", "IsEnabledMessage", "(Landroid/view/View;FLbr/com/xp/shared/legacy/extensions/SpringAnimationType;Landroidx/dynamicanimation/animation/DynamicAnimation$OnAnimationEndListener;)V", "(Landroid/view/View;FLbr/com/xp/shared/legacy/extensions/SpringAnimationType;)Landroidx/dynamicanimation/animation/SpringAnimation;"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class AnimationExtensionsKt {
    private static int IsEnabledMessage = 1;
    private static int IsEnabledMessageCompanion;

    public static /* synthetic */ SpringAnimation IsEnabledMessageCompanion$default(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 4) != 0) {
            int i3 = IsEnabledMessage + 37;
            IsEnabledMessageCompanion = i3 % 128;
            int i4 = i3 % 2;
            onAnimationEndListener = null;
        }
        SpringAnimation springAnimationIsEnabledMessageCompanion = IsEnabledMessageCompanion(view, f, springAnimationType, onAnimationEndListener);
        int i5 = IsEnabledMessageCompanion + 33;
        IsEnabledMessage = i5 % 128;
        if (i5 % 2 == 0) {
            int i6 = 50 / 0;
        }
        return springAnimationIsEnabledMessageCompanion;
    }

    private static SpringAnimation IsEnabledMessageCompanion(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.ColorUtils());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.IsEnabledMessage());
        float fFlutterError = springAnimationType.FlutterError();
        if (fFlutterError < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        int i2 = IsEnabledMessage + 99;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        springForce.IsEnabledMessage = fFlutterError;
        springForce.ColorUtils = false;
        int i4 = IsEnabledMessage + 119;
        IsEnabledMessageCompanion = i4 % 128;
        if (i4 % 2 != 0) {
            int i5 = 2 / 3;
        }
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
        if (!springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.contains(onAnimationEndListener)) {
            springAnimation.WakelockPlusApiCompanionExternalSyntheticLambda1.add(onAnimationEndListener);
        }
        springAnimation.FlutterError();
        return springAnimation;
    }

    public static /* synthetic */ void IsEnabledMessage$default(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener, int i, Object obj) {
        int i2 = 2 % 2;
        if ((i & 1) != 0) {
            int i3 = IsEnabledMessage + 9;
            IsEnabledMessageCompanion = i3 % 128;
            f = i3 % 2 != 0 ? 1.0f : 0.0f;
        }
        if ((i & 2) != 0) {
            int i4 = IsEnabledMessage + 13;
            IsEnabledMessageCompanion = i4 % 128;
            int i5 = i4 % 2;
            springAnimationType = SpringAnimationType.ToggleMessageCompanion;
            int i6 = IsEnabledMessageCompanion + 103;
            IsEnabledMessage = i6 % 128;
            int i7 = i6 % 2;
        }
        if ((i & 4) != 0) {
            onAnimationEndListener = null;
        }
        IsEnabledMessage(view, f, springAnimationType, onAnimationEndListener);
    }

    private static void IsEnabledMessage(View view, float f, SpringAnimationType springAnimationType, DynamicAnimation.OnAnimationEndListener onAnimationEndListener) {
        int i = 2 % 2;
        int i2 = IsEnabledMessage + 65;
        IsEnabledMessageCompanion = i2 % 128;
        if (i2 % 2 != 0) {
            Intrinsics.checkNotNullParameter(view, "");
            Intrinsics.checkNotNullParameter(springAnimationType, "");
            IsEnabledMessageCompanion(view, f, springAnimationType, onAnimationEndListener);
            throw null;
        }
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        IsEnabledMessageCompanion(view, f, springAnimationType, onAnimationEndListener);
        int i3 = IsEnabledMessageCompanion + 75;
        IsEnabledMessage = i3 % 128;
        int i4 = i3 % 2;
    }

    public static /* synthetic */ SpringAnimation IsEnabledMessage$default(View view, float f, SpringAnimationType springAnimationType, int i, Object obj) {
        int i2 = 2 % 2;
        int i3 = IsEnabledMessageCompanion;
        int i4 = i3 + 103;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        if ((i & 1) != 0) {
            f = 360.0f;
        }
        if ((i & 2) != 0) {
            int i6 = i3 + 77;
            IsEnabledMessage = i6 % 128;
            if (i6 % 2 == 0) {
                SpringAnimationType springAnimationType2 = SpringAnimationType.IsEnabledMessageCompanion;
                throw null;
            }
            springAnimationType = SpringAnimationType.IsEnabledMessageCompanion;
        }
        return IsEnabledMessage(view, f, springAnimationType);
    }

    private static SpringAnimation IsEnabledMessage(View view, float f, SpringAnimationType springAnimationType) {
        int i = 2 % 2;
        Intrinsics.checkNotNullParameter(view, "");
        Intrinsics.checkNotNullParameter(springAnimationType, "");
        SpringAnimation springAnimation = new SpringAnimation(view, springAnimationType.ColorUtils());
        SpringForce springForce = new SpringForce();
        springForce.IsEnabledMessageCompanion = f;
        springForce.ColorUtils(springAnimationType.IsEnabledMessage());
        float fFlutterError = springAnimationType.FlutterError();
        if (fFlutterError < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        int i2 = IsEnabledMessage + 101;
        IsEnabledMessageCompanion = i2 % 128;
        int i3 = i2 % 2;
        springForce.IsEnabledMessage = fFlutterError;
        springForce.ColorUtils = false;
        springAnimation.ICustomTabsService = springForce;
        springAnimation.ColorUtilsCompanion(springAnimationType.IsEnabledMessageCompanion());
        int i4 = IsEnabledMessageCompanion + 27;
        IsEnabledMessage = i4 % 128;
        int i5 = i4 % 2;
        return springAnimation;
    }
}
