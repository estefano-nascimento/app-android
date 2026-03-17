package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "awaitDragOrCancellation-rnUCldI", ColorUtilsCompanion = "DragGestureDetector.kt", FlutterError = "androidx.compose.foundation.gestures.DragGestureDetectorKt", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {878}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"$this$awaitDragOrUp_u2djO51t88$iv", "pointer$iv"})
final class DragGestureDetectorKt$awaitDragOrCancellation$1 extends ContinuationImpl {
    Object ColorUtils;
    int FlutterError;
    /* synthetic */ Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessage = obj;
        this.FlutterError |= Integer.MIN_VALUE;
        return DragGestureDetectorKt.IsEnabledMessageCompanion(null, 0L, this);
    }

    DragGestureDetectorKt$awaitDragOrCancellation$1(Continuation<? super DragGestureDetectorKt$awaitDragOrCancellation$1> continuation) {
        super(continuation);
    }
}
