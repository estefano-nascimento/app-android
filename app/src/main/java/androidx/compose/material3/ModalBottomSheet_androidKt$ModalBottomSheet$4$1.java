package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ModalBottomSheet.android.kt", FlutterError = "androidx.compose.material3.ModalBottomSheet_androidKt$ModalBottomSheet$4$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {282}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ModalBottomSheet_androidKt$ModalBottomSheet$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int ColorUtils;
    final /* synthetic */ SheetState ColorUtilsCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SheetValue sheetValue;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SheetState sheetState = this.ColorUtilsCompanion;
            ModalBottomSheet_androidKt$ModalBottomSheet$4$1 modalBottomSheet_androidKt$ModalBottomSheet$4$1 = this;
            this.ColorUtils = 1;
            if (sheetState.IsEnabledMessageCompanion.ColorUtilsCompanion().IsEnabledMessageCompanion(SheetValue.PartiallyExpanded)) {
                sheetValue = SheetValue.PartiallyExpanded;
            } else {
                sheetValue = SheetValue.Expanded;
            }
            Object objIsEnabledMessageCompanion = SheetState.IsEnabledMessageCompanion(sheetState, sheetValue, modalBottomSheet_androidKt$ModalBottomSheet$4$1);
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
    public final /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ModalBottomSheet_androidKt$ModalBottomSheet$4$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ModalBottomSheet_androidKt$ModalBottomSheet$4$1(this.ColorUtilsCompanion, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ModalBottomSheet_androidKt$ModalBottomSheet$4$1(SheetState sheetState, Continuation<? super ModalBottomSheet_androidKt$ModalBottomSheet$4$1> continuation) {
        super(2, continuation);
        this.ColorUtilsCompanion = sheetState;
    }
}
