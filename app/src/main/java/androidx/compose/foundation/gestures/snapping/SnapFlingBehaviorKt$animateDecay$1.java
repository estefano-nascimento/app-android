package androidx.compose.foundation.gestures.snapping;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "animateDecay", ColorUtilsCompanion = "SnapFlingBehavior.kt", FlutterError = "androidx.compose.foundation.gestures.snapping.SnapFlingBehaviorKt", IsEnabledMessage = {0, 0, 0}, IsEnabledMessageCompanion = {364}, ToggleMessage = {"L$0", "L$1", "F$0"}, ToggleMessageCompanion = {"animationState", "previousValue", "targetOffset"})
final class SnapFlingBehaviorKt$animateDecay$1 extends ContinuationImpl {
    Object ColorUtils;
    /* synthetic */ Object ColorUtilsCompanion;
    Object FlutterError;
    int IsEnabledMessage;
    float IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ColorUtilsCompanion = obj;
        this.IsEnabledMessage |= Integer.MIN_VALUE;
        return SnapFlingBehaviorKt.FlutterError(null, 0.0f, null, null, null, this);
    }

    SnapFlingBehaviorKt$animateDecay$1(Continuation<? super SnapFlingBehaviorKt$animateDecay$1> continuation) {
        super(continuation);
    }
}
