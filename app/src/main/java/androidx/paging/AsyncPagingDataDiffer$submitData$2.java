package androidx.paging;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/CoroutineScope;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AsyncPagingDataDiffer.kt", FlutterError = "androidx.paging.AsyncPagingDataDiffer$submitData$2", IsEnabledMessage = {}, IsEnabledMessageCompanion = {169}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AsyncPagingDataDiffer$submitData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PagingData $ColorUtils;
    final /* synthetic */ int $IsEnabledMessage;
    int FlutterError;
    final /* synthetic */ AsyncPagingDataDiffer IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.FlutterError;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (this.IsEnabledMessageCompanion.IsEnabledMessage.get() == this.$IsEnabledMessage) {
                AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1 = this.IsEnabledMessageCompanion.ColorUtils;
                PagingData pagingData = this.$ColorUtils;
                this.FlutterError = 1;
                Object objIsEnabledMessage = asyncPagingDataDiffer$differBase$1.IsEnabledMessage.IsEnabledMessage(0, new PagingDataDiffer$collectFrom$2(asyncPagingDataDiffer$differBase$1, pagingData, null), this);
                if (objIsEnabledMessage != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    objIsEnabledMessage = Unit.INSTANCE;
                }
                if (objIsEnabledMessage == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AsyncPagingDataDiffer$submitData$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new AsyncPagingDataDiffer$submitData$2(this.IsEnabledMessageCompanion, this.$IsEnabledMessage, this.$ColorUtils, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private AsyncPagingDataDiffer$submitData$2(AsyncPagingDataDiffer asyncPagingDataDiffer, int i, PagingData pagingData, Continuation continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = asyncPagingDataDiffer;
        this.$IsEnabledMessage = i;
        this.$ColorUtils = pagingData;
    }
}
