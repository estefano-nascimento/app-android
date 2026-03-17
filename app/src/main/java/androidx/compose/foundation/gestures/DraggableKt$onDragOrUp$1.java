package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "onDragOrUp-Axegvzg", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.DraggableKt", IsEnabledMessage = {0, 0, 0, 0, 0}, IsEnabledMessageCompanion = {689}, ToggleMessage = {"L$0", "L$1", "L$2", "L$3", "L$4"}, ToggleMessageCompanion = {"hasDragged", "onDrag", "$this$drag_u2dVnAYq1g$iv", "$this$awaitDragOrUp_u2djO51t88$iv$iv", "pointer$iv$iv"})
final class DraggableKt$onDragOrUp$1 extends ContinuationImpl {
    Object ColorUtils;
    Object ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    /* synthetic */ Object ToggleMessage;
    int ToggleMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.ToggleMessage = obj;
        this.ToggleMessageCompanion |= Integer.MIN_VALUE;
        return DraggableKt.IsEnabledMessageCompanion(null, null, 0L, null, this);
    }

    DraggableKt$onDragOrUp$1(Continuation<? super DraggableKt$onDragOrUp$1> continuation) {
        super(continuation);
    }
}
