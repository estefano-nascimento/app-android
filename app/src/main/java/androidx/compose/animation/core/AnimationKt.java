package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\u001a1\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00060\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\b\u001ac\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0010\"\u0004\b\u0000\u0010\t\"\b\b\u0001\u0010\u000b*\u00020\n2\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00028\u00000\f2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\r2\u0006\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u000e\u001a\u00028\u00002\u0006\u0010\u000f\u001a\u00028\u0000¢\u0006\u0004\b\u0011\u0010\u0012\" \u0010\u0007\u001a\u00020\u0014*\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u00138AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0015"}, d2 = {"Landroidx/compose/animation/core/FloatDecayAnimationSpec;", "p0", "", "p1", "p2", "Landroidx/compose/animation/core/DecayAnimation;", "Landroidx/compose/animation/core/AnimationVector1D;", "ColorUtils", "(Landroidx/compose/animation/core/FloatDecayAnimationSpec;FF)Landroidx/compose/animation/core/DecayAnimation;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/AnimationSpec;", "Landroidx/compose/animation/core/TwoWayConverter;", "p3", "p4", "Landroidx/compose/animation/core/TargetBasedAnimation;", "ColorUtilsCompanion", "(Landroidx/compose/animation/core/AnimationSpec;Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Landroidx/compose/animation/core/TargetBasedAnimation;", "Landroidx/compose/animation/core/Animation;", "", "(Landroidx/compose/animation/core/Animation;)J"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnimationKt {
    public static final long ColorUtilsCompanion(Animation<?, ?> animation) {
        return animation.getColorUtilsCompanion() / 1000000;
    }

    public static final <T, V extends AnimationVector> TargetBasedAnimation<T, V> ColorUtilsCompanion(AnimationSpec<T> animationSpec, TwoWayConverter<T, V> twoWayConverter, T t, T t2, T t3) {
        return new TargetBasedAnimation<>(animationSpec, twoWayConverter, t, t2, twoWayConverter.ColorUtilsCompanion().invoke(t3));
    }

    public static final DecayAnimation<Float, AnimationVector1D> ColorUtils(FloatDecayAnimationSpec floatDecayAnimationSpec, float f, float f2) {
        DecayAnimationSpec decayAnimationSpecIsEnabledMessage = DecayAnimationSpecKt.IsEnabledMessage(floatDecayAnimationSpec);
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return new DecayAnimation<>((DecayAnimationSpec<Float>) decayAnimationSpecIsEnabledMessage, VectorConvertersKt.ToggleMessageCompanion(), Float.valueOf(f), AnimationVectorsKt.FlutterError(f2));
    }
}
