package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/DragScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable.kt", FlutterError = "androidx.compose.foundation.gestures.DraggableNode$drag$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {322}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DraggableNode$drag$2 extends SuspendLambda implements Function2<DragScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ DraggableNode ColorUtilsCompanion;
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ Function2<AbstractDragScope, Continuation<? super Unit>, Object> IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.ColorUtilsCompanion.IsEnabledMessage = (DragScope) this.FlutterError;
            Function2<AbstractDragScope, Continuation<? super Unit>, Object> function2 = this.IsEnabledMessageCompanion;
            DraggableNode$abstractDragScope$1 draggableNode$abstractDragScope$1 = this.ColorUtilsCompanion.IsEnabledMessageCompanion;
            this.IsEnabledMessage = 1;
            if (function2.invoke(draggableNode$abstractDragScope$1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* synthetic */ Object invoke(DragScope dragScope, Continuation<? super Unit> continuation) {
        return ((DraggableNode$drag$2) create(dragScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        DraggableNode$drag$2 draggableNode$drag$2 = new DraggableNode$drag$2(this.ColorUtilsCompanion, this.IsEnabledMessageCompanion, continuation);
        draggableNode$drag$2.FlutterError = obj;
        return draggableNode$drag$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DraggableNode$drag$2(DraggableNode draggableNode, Function2<? super AbstractDragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super DraggableNode$drag$2> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = draggableNode;
        this.IsEnabledMessageCompanion = function2;
    }
}
