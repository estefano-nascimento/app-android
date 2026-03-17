package androidx.compose.foundation.gestures.snapping;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.AnimationStateKt;
import androidx.compose.animation.core.AnimationVector1D;
import androidx.compose.foundation.gestures.ScrollScope;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001a\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t"}, d2 = {"Landroidx/compose/foundation/gestures/snapping/LowVelocityApproachAnimation;", "Landroidx/compose/foundation/gestures/snapping/ApproachAnimation;", "", "Landroidx/compose/animation/core/AnimationVector1D;", "Landroidx/compose/animation/core/AnimationSpec;", "p0", "<init>", "(Landroidx/compose/animation/core/AnimationSpec;)V", "IsEnabledMessageCompanion", "Landroidx/compose/animation/core/AnimationSpec;", "ColorUtils"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class LowVelocityApproachAnimation implements ApproachAnimation<Float, AnimationVector1D> {

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final AnimationSpec<Float> ColorUtils;

    public LowVelocityApproachAnimation(AnimationSpec<Float> animationSpec) {
        this.ColorUtils = animationSpec;
    }

    @Override // androidx.compose.foundation.gestures.snapping.ApproachAnimation
    public final /* synthetic */ Object IsEnabledMessage(ScrollScope scrollScope, Float f, Float f2, Function1<? super Float, Unit> function1, Continuation continuation) {
        float fFloatValue = f.floatValue();
        float fFloatValue2 = f2.floatValue();
        Object objColorUtils = SnapFlingBehaviorKt.ColorUtils(scrollScope, Math.abs(fFloatValue) * Math.signum(fFloatValue2), fFloatValue, AnimationStateKt.FlutterError(0.0f, fFloatValue2, 0L, 0L, 28), this.ColorUtils, function1, continuation);
        return objColorUtils == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objColorUtils : (AnimationResult) objColorUtils;
    }
}
