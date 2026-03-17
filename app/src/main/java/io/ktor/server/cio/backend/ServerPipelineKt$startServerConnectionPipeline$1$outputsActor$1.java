package io.ktor.server.cio.backend;

import io.ktor.http.cio.internals.WeakTimeoutQueue;
import io.ktor.server.cio.backend.ServerPipelineKt;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteWriteChannelKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ActorScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lkotlinx/coroutines/channels/ActorScope;", "Lio/ktor/utils/io/ByteReadChannel;", "", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "invokeSuspend", ColorUtilsCompanion = "ServerPipeline.kt", FlutterError = "io.ktor.server.cio.backend.ServerPipelineKt$startServerConnectionPipeline$1$outputsActor$1", IsEnabledMessage = {}, IsEnabledMessageCompanion = {41}, ToggleMessage = {}, ToggleMessageCompanion = {})
final class ServerPipelineKt$startServerConnectionPipeline$1$outputsActor$1 extends SuspendLambda implements Function2<ActorScope<ByteReadChannel>, Continuation<? super Unit>, Object> {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ ServerPipelineKt.C04891 this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Channel channelColorUtilsCompanion = ((ActorScope) this.L$0).ColorUtilsCompanion();
                WeakTimeoutQueue weakTimeoutQueue = this.this$0.$timeout;
                ServerIncomingConnection serverIncomingConnection = this.this$0.$connection;
                this.label = 1;
                if (ServerPipelineKt.pipelineWriterLoop(channelColorUtilsCompanion, weakTimeoutQueue, serverIncomingConnection, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } finally {
            try {
            } catch (Throwable th) {
            }
        }
        ByteWriteChannelKt.close(this.this$0.$connection.getOutput());
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(ActorScope<ByteReadChannel> actorScope, Continuation<? super Unit> continuation) {
        return ((ServerPipelineKt$startServerConnectionPipeline$1$outputsActor$1) create(actorScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        Intrinsics.checkNotNullParameter(continuation, "");
        ServerPipelineKt$startServerConnectionPipeline$1$outputsActor$1 serverPipelineKt$startServerConnectionPipeline$1$outputsActor$1 = new ServerPipelineKt$startServerConnectionPipeline$1$outputsActor$1(this.this$0, continuation);
        serverPipelineKt$startServerConnectionPipeline$1$outputsActor$1.L$0 = obj;
        return serverPipelineKt$startServerConnectionPipeline$1$outputsActor$1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ServerPipelineKt$startServerConnectionPipeline$1$outputsActor$1(ServerPipelineKt.C04891 c04891, Continuation continuation) {
        super(2, continuation);
        this.this$0 = c04891;
    }
}
