package androidx.compose.animation.core;

import kotlin.Metadata;
import kotlin.jvm.internal.FloatCompanionObject;

/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\u0005\u001a\u00028\u0001\"\u0004\b\u0000\u0010\u0000\"\b\b\u0001\u0010\u0002*\u00020\u0001*\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00032\u0006\u0010\u0004\u001a\u00028\u0000¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Landroidx/compose/animation/core/AnimationVector;", "V", "Landroidx/compose/animation/core/TwoWayConverter;", "p0", "ColorUtils", "(Landroidx/compose/animation/core/TwoWayConverter;Ljava/lang/Object;)Landroidx/compose/animation/core/AnimationVector;"}, k = 2, mv = {1, 8, 0}, xi = 48)
public final class AnimationStateKt {
    public static /* synthetic */ AnimationState ColorUtilsCompanion(AnimationState animationState) {
        return new AnimationState(animationState.FlutterError(), animationState.getIsEnabledMessage(), AnimationVectorsKt.IsEnabledMessageCompanion(animationState.ToggleMessage), animationState.ColorUtils, Long.MIN_VALUE, animationState.IsEnabledMessage);
    }

    public static /* synthetic */ AnimationState ColorUtilsCompanion(AnimationState animationState, float f, float f2, long j, long j2, boolean z, int i) {
        float fFloatValue = (i & 1) != 0 ? ((Number) animationState.getIsEnabledMessage()).floatValue() : f;
        float f3 = (i & 2) != 0 ? ((AnimationVector1D) animationState.ToggleMessage).ColorUtils : f2;
        return new AnimationState(animationState.FlutterError(), Float.valueOf(fFloatValue), AnimationVectorsKt.FlutterError(f3), (i & 4) != 0 ? animationState.ColorUtils : j, (i & 8) != 0 ? animationState.FlutterError : j2, (i & 16) != 0 ? animationState.IsEnabledMessage : z);
    }

    public static final <T, V extends AnimationVector> V ColorUtils(TwoWayConverter<T, V> twoWayConverter, T t) {
        V vInvoke = twoWayConverter.ColorUtilsCompanion().invoke(t);
        vInvoke.ColorUtils();
        return vInvoke;
    }

    public static /* synthetic */ AnimationState FlutterError(float f, float f2, long j, long j2, int i) {
        float f3 = (i & 2) != 0 ? 0.0f : f2;
        long j3 = (i & 4) != 0 ? Long.MIN_VALUE : j;
        long j4 = (i & 8) != 0 ? Long.MIN_VALUE : j2;
        FloatCompanionObject floatCompanionObject = FloatCompanionObject.INSTANCE;
        return new AnimationState(VectorConvertersKt.ToggleMessageCompanion(), Float.valueOf(f), AnimationVectorsKt.FlutterError(f3), j3, j4, false);
    }

    public static /* synthetic */ AnimationState IsEnabledMessage(TwoWayConverter twoWayConverter, Object obj, Object obj2) {
        return new AnimationState(twoWayConverter, obj, (AnimationVector) twoWayConverter.ColorUtilsCompanion().invoke(obj2), Long.MIN_VALUE, Long.MIN_VALUE, false);
    }
}
