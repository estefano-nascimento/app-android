package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationState;
import androidx.compose.animation.core.AnimationVector;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u0001*\b\b\u0001\u0010\u0003*\u00020\u00022\u00020\u0004B#\u0012\u0006\u0010\u0005\u001a\u00028\u0000\u0012\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0006¢\u0006\u0004\b\b\u0010\tR#\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00068\u0007¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u0011\u001a\u00028\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/AnimationResult;", "T", "Landroidx/compose/animation/core/AnimationVector;", "V", "", "p0", "Landroidx/compose/animation/core/AnimationState;", "p1", "<init>", "(Ljava/lang/Object;Landroidx/compose/animation/core/AnimationState;)V", "ColorUtilsCompanion", "Landroidx/compose/animation/core/AnimationState;", "FlutterError", "()Landroidx/compose/animation/core/AnimationState;", "ColorUtils", "IsEnabledMessage", "Ljava/lang/Object;", "IsEnabledMessageCompanion"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class AnimationResult<T, V extends AnimationVector> {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    final AnimationState<T, V> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    final T IsEnabledMessageCompanion;

    public AnimationResult(T t, AnimationState<T, V> animationState) {
        this.IsEnabledMessageCompanion = t;
        this.ColorUtils = animationState;
    }

    public final AnimationState<T, V> FlutterError() {
        return this.ColorUtils;
    }
}
