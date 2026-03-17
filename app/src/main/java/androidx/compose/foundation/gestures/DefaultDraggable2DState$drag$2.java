package androidx.compose.foundation.gestures;

import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.foundation.MutatorMutex$mutateWith$2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Draggable2D.kt", FlutterError = "androidx.compose.foundation.gestures.DefaultDraggable2DState$drag$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {355}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class DefaultDraggable2DState$drag$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtilsCompanion;
    final /* synthetic */ Function2<Drag2DScope, Continuation<? super Unit>, Object> FlutterError;
    final /* synthetic */ DefaultDraggable2DState IsEnabledMessage;
    final /* synthetic */ MutatePriority IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MutatorMutex mutatorMutex = this.IsEnabledMessage.ColorUtils;
            Drag2DScope drag2DScope = this.IsEnabledMessage.IsEnabledMessageCompanion;
            MutatePriority mutatePriority = this.IsEnabledMessageCompanion;
            Function2<Drag2DScope, Continuation<? super Unit>, Object> function2 = this.FlutterError;
            this.ColorUtilsCompanion = 1;
            if (CoroutineScopeKt.IsEnabledMessageCompanion(new MutatorMutex$mutateWith$2(mutatePriority, mutatorMutex, function2, drag2DScope, null), this) == coroutine_suspended) {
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
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((DefaultDraggable2DState$drag$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DefaultDraggable2DState$drag$2(this.IsEnabledMessage, this.IsEnabledMessageCompanion, this.FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    DefaultDraggable2DState$drag$2(DefaultDraggable2DState defaultDraggable2DState, MutatePriority mutatePriority, Function2<? super Drag2DScope, ? super Continuation<? super Unit>, ? extends Object> function2, Continuation<? super DefaultDraggable2DState$drag$2> continuation) {
        super(2, continuation);
        this.IsEnabledMessage = defaultDraggable2DState;
        this.IsEnabledMessageCompanion = mutatePriority;
        this.FlutterError = function2;
    }
}
