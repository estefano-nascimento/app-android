package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "processDragStart", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode", IsEnabledMessage = {0, 0, 0, 1, 1, 1, 1}, IsEnabledMessageCompanion = {536, 539, 541}, ToggleMessage = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"}, ToggleMessageCompanion = {"this", "$this$processDragStart", "event", "this", "$this$processDragStart", "event", "interaction"})
final class AbstractDraggableNode$processDragStart$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    Object FlutterError;
    Object IsEnabledMessage;
    Object IsEnabledMessageCompanion;
    final /* synthetic */ AbstractDraggableNode ToggleMessageCompanion;
    /* synthetic */ Object WakelockPlusApi;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.WakelockPlusApi = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return AbstractDraggableNode.ColorUtilsCompanion(this.ToggleMessageCompanion, null, null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractDraggableNode$processDragStart$1(AbstractDraggableNode abstractDraggableNode, Continuation<? super AbstractDraggableNode$processDragStart$1> continuation) {
        super(continuation);
        this.ToggleMessageCompanion = abstractDraggableNode;
    }
}
