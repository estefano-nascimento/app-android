package androidx.compose.material3;

import androidx.compose.animation.core.MutableTransitionState;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.MutatorMutex$mutate$2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0003\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0005\u001a\u00020\t8WX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\fR\u001e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u000e8\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00118\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0012R \u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\u00138\u0017X\u0097\u0004¢\u0006\f\n\u0004\b\u000b\u0010\u0014\u001a\u0004\b\u0010\u0010\u0015"}, d2 = {"Landroidx/compose/material3/TooltipStateImpl;", "Landroidx/compose/material3/TooltipState;", "", "IsEnabledMessage", "()V", "FlutterError", "Landroidx/compose/foundation/MutatePriority;", "p0", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "Z", "ColorUtilsCompanion", "()Z", "IsEnabledMessageCompanion", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "ColorUtils", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/animation/core/MutableTransitionState;", "Landroidx/compose/animation/core/MutableTransitionState;", "()Landroidx/compose/animation/core/MutableTransitionState;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class TooltipStateImpl implements TooltipState {
    private final MutableTransitionState<Boolean> ColorUtilsCompanion;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private CancellableContinuation<? super Unit> ColorUtils;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private final MutatorMutex IsEnabledMessage;

    @Override // androidx.compose.material3.BasicTooltipState
    /* JADX INFO: renamed from: IsEnabledMessageCompanion */
    public final boolean getIsEnabledMessage() {
        return ColorUtils().ColorUtilsCompanion().booleanValue() || ColorUtils().FlutterError().booleanValue();
    }

    @Override // androidx.compose.material3.BasicTooltipState
    public final Object IsEnabledMessage(MutatePriority mutatePriority, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutate$2(mutatePriority, this.IsEnabledMessage, new TooltipStateImpl$show$2(this, new TooltipStateImpl$show$cancellableShow$1(this, null), null), null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.material3.BasicTooltipState
    public final void IsEnabledMessage() {
        ColorUtils().ColorUtilsCompanion(Boolean.FALSE);
    }

    @Override // androidx.compose.material3.BasicTooltipState
    public final void FlutterError() {
        CancellableContinuation<? super Unit> cancellableContinuation = this.ColorUtils;
        if (cancellableContinuation != null) {
            cancellableContinuation.IsEnabledMessageCompanion(null);
        }
    }

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from getter */
    public final boolean getIsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // androidx.compose.material3.TooltipState
    public final MutableTransitionState<Boolean> ColorUtils() {
        return this.ColorUtilsCompanion;
    }
}
