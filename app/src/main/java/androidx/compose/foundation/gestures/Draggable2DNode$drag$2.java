package androidx.compose.foundation.gestures;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/foundation/gestures/Drag2DScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable2D.kt", FlutterError = "androidx.compose.foundation.gestures.Draggable2DNode$drag$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {288}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class Draggable2DNode$drag$2 extends SuspendLambda implements Function2<Drag2DScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Draggable2DNode ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ Function2<AbstractDragScope, Continuation<? super Unit>, Object> FlutterError;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.ColorUtils.ColorUtils = (Drag2DScope) this.IsEnabledMessageCompanion;
            Function2<AbstractDragScope, Continuation<? super Unit>, Object> function2 = this.FlutterError;
            Draggable2DNode$abstractDragScope$1 draggable2DNode$abstractDragScope$1 = this.ColorUtils.IsEnabledMessage;
            this.ColorUtilsCompanion = 1;
            if (function2.invoke(draggable2DNode$abstractDragScope$1, this) == coroutine_suspended) {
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
    public final /* synthetic */ Object invoke(Drag2DScope drag2DScope, Continuation<? super Unit> continuation) {
        return ((Draggable2DNode$drag$2) create(drag2DScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Draggable2DNode$drag$2 draggable2DNode$drag$2 = new Draggable2DNode$drag$2(this.ColorUtils, this.FlutterError, continuation);
        draggable2DNode$drag$2.IsEnabledMessageCompanion = obj;
        return draggable2DNode$drag$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    Draggable2DNode$drag$2(Draggable2DNode draggable2DNode, Function2<? super AbstractDragScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super Draggable2DNode$drag$2> continuation) {
        super(2, continuation);
        this.ColorUtils = draggable2DNode;
        this.FlutterError = function2;
    }
}
