package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateToZero", ColorUtilsCompanion = "UpdatableAnimationState.kt", FlutterError = "androidx.compose.foundation.gestures.UpdatableAnimationState", IsEnabledMessage = {0, 0, 0, 0, 1, 1}, IsEnabledMessageCompanion = {101, 147}, ToggleMessage = {"L$0", "L$1", "L$2", "F$0", "L$0", "L$1"}, ToggleMessageCompanion = {"this", "beforeFrame", "afterFrame", "durationScale", "this", "afterFrame"})
final class UpdatableAnimationState$animateToZero$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    float FlutterError;
    int IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessage;
    final /* synthetic */ UpdatableAnimationState ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessage = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return this.ToggleMessageCompanion.IsEnabledMessageCompanion(null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    UpdatableAnimationState$animateToZero$1(UpdatableAnimationState updatableAnimationState, Continuation<? super UpdatableAnimationState$animateToZero$1> continuation) {
        super(continuation);
        this.ToggleMessageCompanion = updatableAnimationState;
    }
}
