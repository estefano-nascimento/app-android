package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "Landroidx/paging/multicast/ChannelManager$Message$Dispatch$Value;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multicaster.kt", FlutterError = "androidx.paging.multicast.Multicaster$flow$1$subFlow$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {78}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class Multicaster$flow$1$subFlow$1<T> extends SuspendLambda implements Function2<FlowCollector<? super ChannelManager.Message.Dispatch.Value<T>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ Channel $FlutterError;
    final /* synthetic */ Multicaster$flow$1 ColorUtils;
    int IsEnabledMessage;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.IsEnabledMessage;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChannelManager channelManagerIsEnabledMessageCompanion = this.ColorUtils.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            Channel channel = this.$FlutterError;
            this.IsEnabledMessage = 1;
            ChannelManager<T>.Actor actor = channelManagerIsEnabledMessageCompanion.ColorUtils;
            Object objIsEnabledMessage = actor.IsEnabledMessage.IsEnabledMessage(new ChannelManager.Message.AddChannel(channel), this);
            if (objIsEnabledMessage != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objIsEnabledMessage = Unit.INSTANCE;
            }
            if (objIsEnabledMessage != IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objIsEnabledMessage = Unit.INSTANCE;
            }
            if (objIsEnabledMessage == coroutine_suspended) {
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
        return ((Multicaster$flow$1$subFlow$1) create(obj, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new Multicaster$flow$1$subFlow$1(this.ColorUtils, this.$FlutterError, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Multicaster$flow$1$subFlow$1(Multicaster$flow$1 multicaster$flow$1, Channel channel, Continuation continuation) {
        super(2, continuation);
        this.ColorUtils = multicaster$flow$1;
        this.$FlutterError = channel;
    }
}
