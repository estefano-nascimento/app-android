package androidx.paging.multicast;

import androidx.paging.multicast.ChannelManager;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Add missing generic type declarations: [T] */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/flow/FlowCollector;", "", "p0", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 2})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "Multicaster.kt", FlutterError = "androidx.paging.multicast.Multicaster$flow$1$subFlow$3", IsEnabledMessage = {}, IsEnabledMessageCompanion = {84}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class Multicaster$flow$1$subFlow$3<T> extends SuspendLambda implements Function3<FlowCollector<? super T>, Throwable, Continuation<? super Unit>, Object> {
    final /* synthetic */ Channel $ColorUtils;
    int ColorUtilsCompanion;
    final /* synthetic */ Multicaster$flow$1 FlutterError;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.ColorUtilsCompanion;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ChannelManager channelManagerIsEnabledMessageCompanion = this.FlutterError.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            Channel channel = this.$ColorUtils;
            this.ColorUtilsCompanion = 1;
            ChannelManager<T>.Actor actor = channelManagerIsEnabledMessageCompanion.ColorUtils;
            Object objIsEnabledMessage = actor.IsEnabledMessage.IsEnabledMessage(new ChannelManager.Message.RemoveChannel(channel), this);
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

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Throwable th, Continuation<? super Unit> continuation) {
        Continuation<? super Unit> continuation2 = continuation;
        Intrinsics.checkNotNullParameter((FlowCollector) obj, "");
        Intrinsics.checkNotNullParameter(continuation2, "");
        return new Multicaster$flow$1$subFlow$3(this.FlutterError, this.$ColorUtils, continuation2).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    Multicaster$flow$1$subFlow$3(Multicaster$flow$1 multicaster$flow$1, Channel channel, Continuation continuation) {
        super(3, continuation);
        this.FlutterError = multicaster$flow$1;
        this.$ColorUtils = channel;
    }
}
