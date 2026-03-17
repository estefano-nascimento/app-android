package androidx.paging;

import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/paging/MulticastedPagingData;", "p0", "p1", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CachedPagingData.kt", FlutterError = "androidx.paging.CachedPagingDataKt$cachedIn$multicastedFlow$2", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {93}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {LinkHeader.Rel.Next})
final class CachedPagingDataKt$cachedIn$multicastedFlow$2<T> extends SuspendLambda implements Function3<MulticastedPagingData<T>, MulticastedPagingData<T>, Continuation<? super MulticastedPagingData<T>>, Object> {
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    private /* synthetic */ Object IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i != 0) {
            if (i == 1) {
                MulticastedPagingData multicastedPagingData = (MulticastedPagingData) this.FlutterError;
                ResultKt.throwOnFailure(obj);
                return multicastedPagingData;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        MulticastedPagingData multicastedPagingData2 = (MulticastedPagingData) this.FlutterError;
        MulticastedPagingData multicastedPagingData3 = (MulticastedPagingData) this.IsEnabledMessageCompanion;
        this.FlutterError = multicastedPagingData3;
        this.IsEnabledMessage = 1;
        Object objIsEnabledMessageCompanion = multicastedPagingData2.IsEnabledMessage.IsEnabledMessage.IsEnabledMessageCompanion().ColorUtils.IsEnabledMessageCompanion(this);
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objIsEnabledMessageCompanion = Unit.INSTANCE;
        }
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objIsEnabledMessageCompanion = Unit.INSTANCE;
        }
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objIsEnabledMessageCompanion = Unit.INSTANCE;
        }
        if (objIsEnabledMessageCompanion != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            objIsEnabledMessageCompanion = Unit.INSTANCE;
        }
        return objIsEnabledMessageCompanion == coroutine_suspended ? coroutine_suspended : multicastedPagingData3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MulticastedPagingData multicastedPagingData = (MulticastedPagingData) obj;
        MulticastedPagingData multicastedPagingData2 = (MulticastedPagingData) obj2;
        Continuation continuation = (Continuation) obj3;
        Intrinsics.checkNotNullParameter(multicastedPagingData, "");
        Intrinsics.checkNotNullParameter(multicastedPagingData2, "");
        Intrinsics.checkNotNullParameter(continuation, "");
        CachedPagingDataKt$cachedIn$multicastedFlow$2 cachedPagingDataKt$cachedIn$multicastedFlow$2 = new CachedPagingDataKt$cachedIn$multicastedFlow$2(continuation);
        cachedPagingDataKt$cachedIn$multicastedFlow$2.FlutterError = multicastedPagingData;
        cachedPagingDataKt$cachedIn$multicastedFlow$2.IsEnabledMessageCompanion = multicastedPagingData2;
        return cachedPagingDataKt$cachedIn$multicastedFlow$2.invokeSuspend(Unit.INSTANCE);
    }

    private CachedPagingDataKt$cachedIn$multicastedFlow$2(Continuation continuation) {
        super(3, continuation);
    }
}
