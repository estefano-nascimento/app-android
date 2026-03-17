package io.ktor.network.sockets;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\b\u001a\u0004\u0018\u00010\u0007\"\n\b\u0000\u0010\u0001 \u0001*\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0080@"}, d2 = {"Ljava/nio/channels/SocketChannel;", "S", "Ljava/net/SocketAddress;", "target", "Lkotlin/coroutines/Continuation;", "Lio/ktor/network/sockets/Socket;", "continuation", "", "connect"}, k = 3, mv = {1, 4, 1})
@DebugMetadata(ColorUtils = "connect$ktor_network", ColorUtilsCompanion = "SocketImpl.kt", FlutterError = "io.ktor.network.sockets.SocketImpl", IsEnabledMessage = {0, 1}, IsEnabledMessageCompanion = {34, 40}, ToggleMessage = {"L$0", "L$0"}, ToggleMessageCompanion = {"this", "this"})
final class SocketImpl$connect$1 extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ SocketImpl this$0;

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.connect$ktor_network(null, this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    SocketImpl$connect$1(SocketImpl socketImpl, Continuation continuation) {
        super(continuation);
        this.this$0 = socketImpl;
    }
}
