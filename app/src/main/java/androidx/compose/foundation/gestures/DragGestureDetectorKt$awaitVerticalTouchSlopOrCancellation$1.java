package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitVerticalTouchSlopOrCancellation-jO51t88", ColorUtilsCompanion = "DragGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.DragGestureDetectorKt", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, IsEnabledMessageCompanion = {884, 926}, ToggleMessage = {"L$0", "L$2", "L$3", "F$0", "J$0", "L$0", "L$2", "L$3", "L$4", "F$0", "J$0"}, ToggleMessageCompanion = {"onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlop$iv", "totalPositionChange$iv", "onTouchSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "dragEvent$iv", "touchSlop$iv", "totalPositionChange$iv"})
final class DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    float FlutterError;
    long IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    Object Messages_gKt;
    int ToggleMessage;
    Object ToggleMessageCompanion;
    /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.ToggleMessage |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.WakelockPlusApiCompanion(this);
    }

    DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1(Continuation<? super DragGestureDetectorKt$awaitVerticalTouchSlopOrCancellation$1> continuation) {
        super(continuation);
    }
}
