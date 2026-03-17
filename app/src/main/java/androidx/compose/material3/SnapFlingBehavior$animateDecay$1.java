package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateDecay", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.material3.SnapFlingBehavior", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {261}, ToggleMessage = {"L$0", "L$1", "F$0"}, ToggleMessageCompanion = {"animationState", "previousValue", "targetOffset"})
final class SnapFlingBehavior$animateDecay$1 extends ContinuationImpl {
    float ColorUtils;
    Object ColorUtilsCompanion;
    int FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;
    final /* synthetic */ SnapFlingBehavior ToggleMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return this.ToggleMessage.FlutterError(null, 0.0f, null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$animateDecay$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$animateDecay$1> continuation) {
        super(continuation);
        this.ToggleMessage = snapFlingBehavior;
    }
}
