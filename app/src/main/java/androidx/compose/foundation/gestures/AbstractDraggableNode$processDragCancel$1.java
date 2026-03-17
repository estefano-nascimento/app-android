package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@DebugMetadata(ColorUtils = "processDragCancel", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.AbstractDraggableNode", IsEnabledMessage = {0, 0}, IsEnabledMessageCompanion = {554, 557}, ToggleMessage = {"L$0", "L$1"}, ToggleMessageCompanion = {"this", "$this$processDragCancel"})
final class AbstractDraggableNode$processDragCancel$1 extends ContinuationImpl {
    Object ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ AbstractDraggableNode FlutterError;
    Object IsEnabledMessage;
    /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.IsEnabledMessageCompanion = obj;
        this.ColorUtilsCompanion |= Integer.MIN_VALUE;
        return AbstractDraggableNode.IsEnabledMessage(this.FlutterError, (CoroutineScope) null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AbstractDraggableNode$processDragCancel$1(AbstractDraggableNode abstractDraggableNode, Continuation<? super AbstractDraggableNode$processDragCancel$1> continuation) {
        super(continuation);
        this.FlutterError = abstractDraggableNode;
    }
}
