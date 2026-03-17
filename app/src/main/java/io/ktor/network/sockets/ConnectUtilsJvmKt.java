package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.SocketOptions;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.ServerSocketChannel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\b\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\u0004\u001a\n\u0018\u00010\u0002j\u0004\u0018\u0001`\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a/\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\n\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u000bH\u0080@ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000e\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/network/selector/SelectorManager;", "selector", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "localAddress", "Lio/ktor/network/sockets/SocketOptions$AcceptorOptions;", "socketOptions", "Lio/ktor/network/sockets/ServerSocket;", "bind", "(Lio/ktor/network/selector/SelectorManager;Ljava/net/SocketAddress;Lio/ktor/network/sockets/SocketOptions$AcceptorOptions;)Lio/ktor/network/sockets/ServerSocket;", "networkAddress", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "Lio/ktor/network/sockets/Socket;", "connect", "(Lio/ktor/network/selector/SelectorManager;Ljava/net/SocketAddress;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 2, mv = {1, 4, 1})
public final class ConnectUtilsJvmKt {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object connect(io.ktor.network.selector.SelectorManager r6, java.net.SocketAddress r7, io.ktor.network.sockets.SocketOptions.TCPClientSocketOptions r8, kotlin.coroutines.Continuation<? super io.ktor.network.sockets.Socket> r9) throws java.lang.Throwable {
        /*
            boolean r0 = r9 instanceof io.ktor.network.sockets.ConnectUtilsJvmKt.AnonymousClass1
            if (r0 == 0) goto L14
            r0 = r9
            io.ktor.network.sockets.ConnectUtilsJvmKt$connect$1 r0 = (io.ktor.network.sockets.ConnectUtilsJvmKt.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r1 = r1 & r2
            if (r1 == 0) goto L14
            int r9 = r0.label
            int r9 = r9 + r2
            r0.label = r9
            goto L19
        L14:
            io.ktor.network.sockets.ConnectUtilsJvmKt$connect$1 r0 = new io.ktor.network.sockets.ConnectUtilsJvmKt$connect$1
            r0.<init>(r9)
        L19:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3c
            if (r2 != r3) goto L34
            java.lang.Object r6 = r0.L$1
            io.ktor.network.sockets.SocketImpl r6 = (io.ktor.network.sockets.SocketImpl) r6
            java.lang.Object r7 = r0.L$0
            java.io.Closeable r7 = (java.io.Closeable) r7
            kotlin.ResultKt.throwOnFailure(r9)     // Catch: java.lang.Throwable -> L32
            goto L75
        L32:
            r6 = move-exception
            goto L78
        L34:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3c:
            kotlin.ResultKt.throwOnFailure(r9)
            java.nio.channels.spi.SelectorProvider r9 = r6.getProvider()
            java.nio.channels.SocketChannel r9 = r9.openSocketChannel()
            java.io.Closeable r9 = (java.io.Closeable) r9
            r2 = r9
            java.nio.channels.SocketChannel r2 = (java.nio.channels.SocketChannel) r2     // Catch: java.lang.Throwable -> L76
            r4 = r2
            java.nio.channels.SelectableChannel r4 = (java.nio.channels.SelectableChannel) r4     // Catch: java.lang.Throwable -> L76
            r5 = r8
            io.ktor.network.sockets.SocketOptions r5 = (io.ktor.network.sockets.SocketOptions) r5     // Catch: java.lang.Throwable -> L76
            io.ktor.network.sockets.JavaSocketOptionsKt.assignOptions(r4, r5)     // Catch: java.lang.Throwable -> L76
            r4 = r2
            java.nio.channels.SelectableChannel r4 = (java.nio.channels.SelectableChannel) r4     // Catch: java.lang.Throwable -> L76
            io.ktor.network.sockets.JavaSocketOptionsKt.nonBlocking(r4)     // Catch: java.lang.Throwable -> L76
            io.ktor.network.sockets.SocketImpl r4 = new io.ktor.network.sockets.SocketImpl     // Catch: java.lang.Throwable -> L76
            java.net.Socket r5 = r2.socket()     // Catch: java.lang.Throwable -> L76
            kotlin.jvm.internal.Intrinsics.checkNotNull(r5)     // Catch: java.lang.Throwable -> L76
            r4.<init>(r2, r5, r6, r8)     // Catch: java.lang.Throwable -> L76
            r0.L$0 = r9     // Catch: java.lang.Throwable -> L76
            r0.L$1 = r4     // Catch: java.lang.Throwable -> L76
            r0.label = r3     // Catch: java.lang.Throwable -> L76
            java.lang.Object r6 = r4.connect$ktor_network(r7, r0)     // Catch: java.lang.Throwable -> L76
            if (r6 != r1) goto L74
            return r1
        L74:
            r6 = r4
        L75:
            return r6
        L76:
            r6 = move-exception
            r7 = r9
        L78:
            r7.close()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.network.sockets.ConnectUtilsJvmKt.connect(io.ktor.network.selector.SelectorManager, java.net.SocketAddress, io.ktor.network.sockets.SocketOptions$TCPClientSocketOptions, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final ServerSocket bind(SelectorManager selectorManager, SocketAddress socketAddress, SocketOptions.AcceptorOptions acceptorOptions) throws IOException {
        Intrinsics.checkNotNullParameter(selectorManager, "");
        Intrinsics.checkNotNullParameter(acceptorOptions, "");
        ServerSocketChannel serverSocketChannelOpenServerSocketChannel = selectorManager.getProvider().openServerSocketChannel();
        try {
            ServerSocketChannel serverSocketChannel = serverSocketChannelOpenServerSocketChannel;
            JavaSocketOptionsKt.assignOptions(serverSocketChannel, acceptorOptions);
            JavaSocketOptionsKt.nonBlocking(serverSocketChannel);
            Intrinsics.checkNotNullExpressionValue(serverSocketChannel, "");
            ServerSocketImpl serverSocketImpl = new ServerSocketImpl(serverSocketChannel, selectorManager);
            serverSocketImpl.getChannel().socket().bind(socketAddress);
            return serverSocketImpl;
        } catch (Throwable th) {
            serverSocketChannelOpenServerSocketChannel.close();
            throw th;
        }
    }

    /* JADX INFO: renamed from: io.ktor.network.sockets.ConnectUtilsJvmKt$connect$1, reason: invalid class name */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0001\u001a\u00020\u00002\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0080@¢\u0006\u0004\b\u000b\u0010\f"}, d2 = {"Lio/ktor/network/selector/SelectorManager;", "selector", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "networkAddress", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "socketOptions", "Lkotlin/coroutines/Continuation;", "Lio/ktor/network/sockets/Socket;", "continuation", "", "connect", "(Lio/ktor/network/selector/SelectorManager;Ljava/net/SocketAddress;Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;"}, k = 3, mv = {1, 4, 1})
    @DebugMetadata(ColorUtils = "connect", ColorUtilsCompanion = "ConnectUtilsJvm.kt", FlutterError = "io.ktor.network.sockets.ConnectUtilsJvmKt", IsEnabledMessage = {0}, IsEnabledMessageCompanion = {19}, ToggleMessage = {"L$0"}, ToggleMessageCompanion = {"result$iv"})
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ConnectUtilsJvmKt.connect(null, null, null, this);
        }

        AnonymousClass1(Continuation continuation) {
            super(continuation);
        }
    }
}
