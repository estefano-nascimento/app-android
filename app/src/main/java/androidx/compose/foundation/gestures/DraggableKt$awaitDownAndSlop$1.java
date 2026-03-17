package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitDownAndSlop", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.DraggableKt", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3}, IsEnabledMessageCompanion = {575, 584, 689, 731}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3", "L$4", "F$0", "J$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "F$0", "J$0"}, ToggleMessageCompanion = {"$this$awaitDownAndSlop", "canDrag", "startDragImmediately", "velocityTracker", "pointerDirectionConfig", "$this$awaitDownAndSlop", "velocityTracker", "pointerDirectionConfig", "pointerDirectionConfig", "initialDelta", "postPointerSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlop$iv", "totalPositionChange$iv", "pointerDirectionConfig", "initialDelta", "postPointerSlop", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "dragEvent$iv", "touchSlop$iv", "totalPositionChange$iv"})
final class DraggableKt$awaitDownAndSlop$1 extends ContinuationImpl {
    Object ColorUtils;
    long ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    float IsEnabledMessageCompanion;
    Object Messages_gKt;
    Object ToggleMessage;
    int ToggleMessageCompanion;
    /* synthetic */ Object WakelockPlusApi;
    Object WakelockPlusApiCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.ToggleMessageCompanion |= Integer.MIN_VALUE;
        return DraggableKt.FlutterError(null, null, null, null, null, this);
    }

    DraggableKt$awaitDownAndSlop$1(Continuation<? super DraggableKt$awaitDownAndSlop$1> continuation) {
        super(continuation);
    }
}
