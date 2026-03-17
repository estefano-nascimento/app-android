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
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "Lkotlinx/coroutines/CoroutineScope;", "Landroidx/paging/NullPaddedDiffResult;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "AsyncPagingDataDiffer.kt", FlutterError = "androidx.paging.AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super NullPaddedDiffResult>, Object> {
    final /* synthetic */ NullPaddedList $ColorUtilsCompanion;
    final /* synthetic */ NullPaddedList $IsEnabledMessage;
    final /* synthetic */ AsyncPagingDataDiffer$differBase$1 ColorUtils;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.IsEnabledMessageCompanion != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return NullPaddedListDiffHelperKt.ColorUtilsCompanion(this.$ColorUtilsCompanion, this.$IsEnabledMessage, this.ColorUtils.ColorUtils.IsEnabledMessageCompanion);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super NullPaddedDiffResult> continuation) {
        return ((AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1(this.ColorUtils, this.$ColorUtilsCompanion, this.$IsEnabledMessage, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    AsyncPagingDataDiffer$differBase$1$presentNewList$diffResult$1(AsyncPagingDataDiffer$differBase$1 asyncPagingDataDiffer$differBase$1, NullPaddedList nullPaddedList, NullPaddedList nullPaddedList2, Continuation continuation) {
        super(2, continuation);
        this.ColorUtils = asyncPagingDataDiffer$differBase$1;
        this.$ColorUtilsCompanion = nullPaddedList;
        this.$IsEnabledMessage = nullPaddedList2;
    }
}
