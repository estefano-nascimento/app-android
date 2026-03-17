package androidx.compose.foundation.text2;

import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState;
import androidx.compose.foundation.text2.input.internal.selection.TextFieldSelectionState$selectionHandleGestures$2;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScopeKt;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Landroidx/compose/ui/input/pointer/PointerInputScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "BasicTextField2.kt", FlutterError = "androidx.compose.foundation.text2.BasicTextField2Kt$TextFieldSelectionHandles$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {522}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class BasicTextField2Kt$TextFieldSelectionHandles$2 extends SuspendLambda implements Function2<PointerInputScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ TextFieldSelectionState ColorUtils;
    int FlutterError;
    private /* synthetic */ Object IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            PointerInputScope pointerInputScope = (PointerInputScope) this.IsEnabledMessage;
            TextFieldSelectionState textFieldSelectionState = this.ColorUtils;
            this.FlutterError = 1;
            Object objIsEnabledMessageCompanion = CoroutineScopeKt.IsEnabledMessageCompanion(new TextFieldSelectionState$selectionHandleGestures$2(textFieldSelectionState, pointerInputScope, true, null), this);
            if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objIsEnabledMessageCompanion = Unit.INSTANCE;
            }
            if (objIsEnabledMessageCompanion == coroutine_suspended) {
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
    public final /* synthetic */ Object invoke(PointerInputScope pointerInputScope, Continuation<? super Unit> continuation) {
        return ((BasicTextField2Kt$TextFieldSelectionHandles$2) create(pointerInputScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BasicTextField2Kt$TextFieldSelectionHandles$2 basicTextField2Kt$TextFieldSelectionHandles$2 = new BasicTextField2Kt$TextFieldSelectionHandles$2(this.ColorUtils, continuation);
        basicTextField2Kt$TextFieldSelectionHandles$2.IsEnabledMessage = obj;
        return basicTextField2Kt$TextFieldSelectionHandles$2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    BasicTextField2Kt$TextFieldSelectionHandles$2(TextFieldSelectionState textFieldSelectionState, Continuation<? super BasicTextField2Kt$TextFieldSelectionHandles$2> continuation) {
        super(2, continuation);
        this.ColorUtils = textFieldSelectionState;
    }
}
