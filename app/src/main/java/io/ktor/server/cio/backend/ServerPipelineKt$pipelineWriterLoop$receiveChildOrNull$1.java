package io.ktor.server.cio.backend;

import io.ktor.utils.io.ByteReadChannel;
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
import kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt;
import kotlinx.coroutines.channels.ReceiveChannel;

/* JADX INFO: loaded from: classes2.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lkotlinx/coroutines/CoroutineScope;", "Lio/ktor/utils/io/ByteReadChannel;", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ServerPipeline.kt", FlutterError = "io.ktor.server.cio.backend.ServerPipelineKt$pipelineWriterLoop$receiveChildOrNull$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {184}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ServerPipelineKt$pipelineWriterLoop$receiveChildOrNull$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super ByteReadChannel>, Object> {
    final /* synthetic */ ReceiveChannel $channel;
    int label;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ReceiveChannel receiveChannel = this.$channel;
            this.label = 1;
            obj = ChannelsKt__Channels_commonKt.Messages_gKt(receiveChannel, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else if (i == 1) {
            ResultKt.throwOnFailure(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super ByteReadChannel> continuation) {
        return ((ServerPipelineKt$pipelineWriterLoop$receiveChildOrNull$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        return new ServerPipelineKt$pipelineWriterLoop$receiveChildOrNull$1(this.$channel, continuation);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServerPipelineKt$pipelineWriterLoop$receiveChildOrNull$1(ReceiveChannel receiveChannel, Continuation continuation) {
        super(2, continuation);
        this.$channel = receiveChannel;
    }
}
