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
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"", "T", "Landroidx/paging/SimpleProducerScope;", "Landroidx/paging/PageEvent;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "CachedPageEventFlow.kt", FlutterError = "androidx.paging.CachedPageEventFlow$downstreamFlow$1", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {83, 117}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"$this$simpleChannelFlow"})
final class CachedPageEventFlow$downstreamFlow$1<T> extends SuspendLambda implements Function2<SimpleProducerScope<PageEvent<T>>, Continuation<? super Unit>, Object> {
    int ColorUtils;
    private /* synthetic */ Object IsEnabledMessage;
    final /* synthetic */ CachedPageEventFlow IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        SimpleProducerScope simpleProducerScope;
        Object objColorUtilsCompanion;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtils;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            simpleProducerScope = (SimpleProducerScope) this.IsEnabledMessage;
            FlattenedPageController flattenedPageController = this.IsEnabledMessageCompanion.FlutterError;
            this.IsEnabledMessage = simpleProducerScope;
            this.ColorUtils = 1;
            objColorUtilsCompanion = flattenedPageController.ColorUtilsCompanion(this);
            if (objColorUtilsCompanion == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            simpleProducerScope = (SimpleProducerScope) this.IsEnabledMessage;
            ResultKt.throwOnFailure(obj);
            objColorUtilsCompanion = obj;
        }
        SimpleProducerScope simpleProducerScope2 = simpleProducerScope;
        TemporaryDownstream temporaryDownstream = (TemporaryDownstream) objColorUtilsCompanion;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = Integer.MIN_VALUE;
        SimpleProducerScope simpleProducerScope3 = simpleProducerScope2;
        Job jobColorUtilsCompanion$default = BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(simpleProducerScope3, null, null, new CachedPageEventFlow$downstreamFlow$1$historyCollection$1(simpleProducerScope2, temporaryDownstream, intRef, null), 3, null);
        Job[] jobArr = {BuildersKt__Builders_commonKt.ColorUtilsCompanion$default(simpleProducerScope3, null, null, new CachedPageEventFlow$downstreamFlow$1$activeStreamCollection$1(this, simpleProducerScope2, temporaryDownstream, jobColorUtilsCompanion$default, intRef, null), 3, null), jobColorUtilsCompanion$default};
        this.IsEnabledMessage = null;
        this.ColorUtils = 2;
        if (AwaitKt.FlutterError(jobArr, this) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((CachedPageEventFlow$downstreamFlow$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        CachedPageEventFlow$downstreamFlow$1 cachedPageEventFlow$downstreamFlow$1 = new CachedPageEventFlow$downstreamFlow$1(this.IsEnabledMessageCompanion, continuation);
        cachedPageEventFlow$downstreamFlow$1.IsEnabledMessage = obj;
        return cachedPageEventFlow$downstreamFlow$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    CachedPageEventFlow$downstreamFlow$1(CachedPageEventFlow cachedPageEventFlow, Continuation continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = cachedPageEventFlow;
    }
}
