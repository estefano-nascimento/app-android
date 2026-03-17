package androidx.compose.foundation;

import androidx.compose.runtime.MutableState;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004J\u0018\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u0006H\u0096@¢\u0006\u0004\b\u0005\u0010\bR\u001a\u0010\r\u001a\u00020\t8\u0017X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR+\u0010\n\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\t8W@WX\u0097\u008e\u0002¢\u0006\u0012\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\f\"\u0004\b\n\u0010\u0010R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00118\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00138\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0014"}, d2 = {"Landroidx/compose/foundation/BasicTooltipStateImpl;", "Landroidx/compose/foundation/BasicTooltipState;", "", "IsEnabledMessageCompanion", "()V", "ColorUtilsCompanion", "Landroidx/compose/foundation/MutatePriority;", "p0", "(Landroidx/compose/foundation/MutatePriority;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "FlutterError", "Z", "()Z", "IsEnabledMessage", "Landroidx/compose/runtime/MutableState;", "ColorUtils", "(Z)V", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/CancellableContinuation;", "Landroidx/compose/foundation/MutatorMutex;", "Landroidx/compose/foundation/MutatorMutex;"}, k = 1, mv = {1, 8, 0}, xi = 48)
final class BasicTooltipStateImpl implements BasicTooltipState {

    /* JADX INFO: renamed from: ColorUtilsCompanion, reason: from kotlin metadata */
    private final MutableState FlutterError;

    /* JADX INFO: renamed from: FlutterError, reason: from kotlin metadata */
    private final boolean IsEnabledMessage;

    /* JADX INFO: renamed from: IsEnabledMessage, reason: from kotlin metadata */
    private final MutatorMutex IsEnabledMessageCompanion;

    /* JADX INFO: renamed from: IsEnabledMessageCompanion, reason: from kotlin metadata */
    private CancellableContinuation<? super Unit> ColorUtilsCompanion;

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.foundation.BasicTooltipState
    public final boolean ColorUtils() {
        return ((Boolean) this.FlutterError.getIsEnabledMessage()).booleanValue();
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public final Object ColorUtilsCompanion(MutatePriority mutatePriority, Continuation<? super Unit> continuation) {
        Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutate$2(mutatePriority, this.IsEnabledMessageCompanion, new BasicTooltipStateImpl$show$2(this, new BasicTooltipStateImpl$show$cancellableShow$1(this, null), null), null), continuation);
        return objIsEnabledMessageCompanion == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objIsEnabledMessageCompanion : Unit.INSTANCE;
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public final void IsEnabledMessageCompanion() {
        FlutterError(false);
    }

    @Override // androidx.compose.foundation.BasicTooltipState
    public final void ColorUtilsCompanion() {
        CancellableContinuation<? super Unit> cancellableContinuation = this.ColorUtilsCompanion;
        if (cancellableContinuation != null) {
            cancellableContinuation.IsEnabledMessageCompanion(null);
        }
    }

    public final void FlutterError(boolean z) {
        this.FlutterError.IsEnabledMessage(Boolean.valueOf(z));
    }

    /* JADX INFO: renamed from: FlutterError, reason: from getter */
    public final boolean getIsEnabledMessage() {
        return this.IsEnabledMessage;
    }
}
