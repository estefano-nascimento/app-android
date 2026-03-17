package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateSnap", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.material3.SnapFlingBehavior", IsEnabledMessage = {0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {299}, ToggleMessage = {"L$0", "L$1", "L$2", "F$0", "F$1"}, ToggleMessageCompanion = {"this", "animationState", "consumedUpToNow", "targetOffset", "initialVelocity"})
final class SnapFlingBehavior$animateSnap$1 extends ContinuationImpl {
    Object ColorUtils;
    float ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    float IsEnabledMessageCompanion;
    int Messages_gKt;
    /* synthetic */ Object ToggleMessage;
    final /* synthetic */ SnapFlingBehavior WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessage = obj;
        this.Messages_gKt |= Integer.MIN_VALUE;
        return this.WakelockPlusApi.IsEnabledMessageCompanion(null, 0.0f, 0.0f, null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SnapFlingBehavior$animateSnap$1(SnapFlingBehavior snapFlingBehavior, Continuation<? super SnapFlingBehavior$animateSnap$1> continuation) {
        super(continuation);
        this.WakelockPlusApi = snapFlingBehavior;
    }
}
