package androidx.paging.rxjava2;

import com.adobe.marketing.mobile.internal.CoreConstants;
import io.reactivex.MaybeSource;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.rx2.RxAwaitKt;

/* JADX INFO: Add missing generic type declarations: [R, T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0005\u0010\u0005\u001a\u0004\u0018\u00018\u0001\"\b\b\u0000\u0010\u0000*\u00028\u0001\"\b\b\u0001\u0010\u0002*\u00020\u00012\b\u0010\u0003\u001a\u0004\u0018\u00018\u00002\b\u0010\u0004\u001a\u0004\u0018\u00018\u0000H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "", CoreConstants.Wrapper.Type.REACT_NATIVE, "p0", "p1", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "RxPagingData.kt", FlutterError = "androidx.paging.rxjava2.PagingRx__RxPagingDataKt$insertSeparatorsAsync$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {75}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class PagingRx__RxPagingDataKt$insertSeparatorsAsync$1<R, T> extends SuspendLambda implements Function3<T, T, Continuation<? super R>, Object> {
    final /* synthetic */ Function2 $ColorUtilsCompanion;
    private /* synthetic */ Object ColorUtils;
    private /* synthetic */ Object IsEnabledMessage;
    int IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessageCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MaybeSource maybeSource = (MaybeSource) this.$ColorUtilsCompanion.invoke(this.IsEnabledMessage, this.ColorUtils);
            this.IsEnabledMessage = null;
            this.IsEnabledMessageCompanion = 1;
            obj = RxAwaitKt.ColorUtils(maybeSource, (Continuation) this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Continuation continuation = (Continuation) obj3;
        Intrinsics.checkNotNullParameter(continuation, "");
        PagingRx__RxPagingDataKt$insertSeparatorsAsync$1 pagingRx__RxPagingDataKt$insertSeparatorsAsync$1 = new PagingRx__RxPagingDataKt$insertSeparatorsAsync$1(this.$ColorUtilsCompanion, continuation);
        pagingRx__RxPagingDataKt$insertSeparatorsAsync$1.IsEnabledMessage = obj;
        pagingRx__RxPagingDataKt$insertSeparatorsAsync$1.ColorUtils = obj2;
        return pagingRx__RxPagingDataKt$insertSeparatorsAsync$1.invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    private PagingRx__RxPagingDataKt$insertSeparatorsAsync$1(Function2 function2, Continuation continuation) {
        super(3, continuation);
        this.$ColorUtilsCompanion = function2;
    }
}
