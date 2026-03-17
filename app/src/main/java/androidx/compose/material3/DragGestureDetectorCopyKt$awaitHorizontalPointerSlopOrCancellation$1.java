package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitHorizontalPointerSlopOrCancellation-gDDlDlE", ColorUtilsCompanion = "DragGestureDetectorCopy.kt", FlutterError = "androidx.compose.material3.DragGestureDetectorCopyKt", IsEnabledMessage = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1}, IsEnabledMessageCompanion = {145, 183}, ToggleMessage = {"L$0", "L$1", "L$2", "F$0", "F$1", "L$0", "L$1", "L$2", "L$3", "F$0", "F$1"}, ToggleMessageCompanion = {"onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "touchSlop$iv", "totalPositionChange$iv", "onPointerSlopReached", "$this$awaitPointerSlopOrCancellation_u2dpn7EDYM$iv", "pointer$iv", "dragEvent$iv", "touchSlop$iv", "totalPositionChange$iv"})
final class DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1 extends ContinuationImpl {
    float ColorUtils;
    float ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessage;
    Object ToggleMessageCompanion;
    int WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessage = obj;
        this.WakelockPlusApi |= Integer.MIN_VALUE;
        return DragGestureDetectorCopyKt.IsEnabledMessageCompanion(null, 0L, 0, null, this);
    }

    DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1(Continuation<? super DragGestureDetectorCopyKt$awaitHorizontalPointerSlopOrCancellation$1> continuation) {
        super(continuation);
    }
}
