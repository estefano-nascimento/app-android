package androidx.paging.multicast;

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
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multicaster.kt", FlutterError = "androidx.paging.multicast.Multicaster$flow$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {100}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class Multicaster$flow$1<T> extends SuspendLambda implements Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object FlutterError;
    int IsEnabledMessage;
    final /* synthetic */ Multicaster IsEnabledMessageCompanion;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            FlowCollector<? super T> flowCollector = (FlowCollector) this.FlutterError;
            Channel channelColorUtilsCompanion = ChannelKt.ColorUtilsCompanion(Integer.MAX_VALUE, null, 6);
            Flow flowColorUtilsCompanion = FlowKt.ColorUtilsCompanion(FlowKt.FlutterError(new Multicaster$flow$1$invokeSuspend$$inlined$transform$1(FlowKt.Messages_gKt(FlowKt.IsEnabledMessage((ReceiveChannel) channelColorUtilsCompanion), (Function2) new Multicaster$flow$1$subFlow$1(this, channelColorUtilsCompanion, null)), null)), (Function3) new Multicaster$flow$1$subFlow$3(this, channelColorUtilsCompanion, null));
            this.IsEnabledMessage = 1;
            if (flowColorUtilsCompanion.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Continuation<? super Unit> continuation) {
        return ((Multicaster$flow$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        Multicaster$flow$1 multicaster$flow$1 = new Multicaster$flow$1(this.IsEnabledMessageCompanion, continuation);
        multicaster$flow$1.FlutterError = obj;
        return multicaster$flow$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Multicaster$flow$1(Multicaster multicaster, Continuation continuation) {
        super(2, continuation);
        this.IsEnabledMessageCompanion = multicaster;
    }
}
