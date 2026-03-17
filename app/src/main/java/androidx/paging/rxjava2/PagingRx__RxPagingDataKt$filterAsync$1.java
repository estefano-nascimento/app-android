package androidx.paging.rxjava2;

import io.reactivex.SingleSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001a\u00028\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"", "T", "p0", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "RxPagingData.kt", FlutterError = "androidx.paging.rxjava2.PagingRx__RxPagingDataKt$filterAsync$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {59}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PagingRx__RxPagingDataKt$filterAsync$1<T> extends SuspendLambda implements Function2<T, Continuation<? super Boolean>, Object> {
    final /* synthetic */ Function1 $ColorUtilsCompanion;
    private /* synthetic */ Object ColorUtils;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            SingleSource singleSource = (SingleSource) this.$ColorUtilsCompanion.invoke(this.ColorUtils);
            this.IsEnabledMessageCompanion = 1;
            obj = RxAwaitKt.ColorUtilsCompanion(singleSource, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Intrinsics.checkNotNullExpressionValue(obj, "");
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Boolean> continuation) {
        return ((PagingRx__RxPagingDataKt$filterAsync$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        PagingRx__RxPagingDataKt$filterAsync$1 pagingRx__RxPagingDataKt$filterAsync$1 = new PagingRx__RxPagingDataKt$filterAsync$1(this.$ColorUtilsCompanion, continuation);
        pagingRx__RxPagingDataKt$filterAsync$1.ColorUtils = obj;
        return pagingRx__RxPagingDataKt$filterAsync$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PagingRx__RxPagingDataKt$filterAsync$1(Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$ColorUtilsCompanion = function1;
    }
}
