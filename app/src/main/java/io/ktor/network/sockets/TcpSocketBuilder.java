package io.ktor.network.sockets;

import com.pichillilorenzo.flutter_inappwebview_android.credential_database.URLProtectionSpaceContract;
import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.Configurable;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.util.network.NetworkAddressJvmKt;
import java.net.SocketAddress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u0011\u001a\u00020\u00102\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0019\b\u0002\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0011\u0010\u0012J<\u0010\u0011\u001a\u00020\u00102\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00152\u0019\b\u0002\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000e¢\u0006\u0004\b\u0011\u0010\u0017J:\u0010\u001b\u001a\u00020\u001a2\n\u0010\u0018\u001a\u00060\bj\u0002`\t2\u0019\b\u0002\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001cJ>\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0019\b\u0002\u0010\u000f\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\r0\u000b¢\u0006\u0002\b\u000eH\u0086@ø\u0001\u0000¢\u0006\u0004\b\u001b\u0010\u001dR\"\u0010\u0005\u001a\u00020\u00028\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010#\u0082\u0002\u0004\n\u0002\b\u0019"}, d2 = {"Lio/ktor/network/sockets/TcpSocketBuilder;", "Lio/ktor/network/sockets/Configurable;", "Lio/ktor/network/sockets/SocketOptions;", "Lio/ktor/network/selector/SelectorManager;", "selector", "options", "<init>", "(Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions;)V", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "localAddress", "Lkotlin/Function1;", "Lio/ktor/network/sockets/SocketOptions$AcceptorOptions;", "", "Lkotlin/ExtensionFunctionType;", "configure", "Lio/ktor/network/sockets/ServerSocket;", "bind", "(Ljava/net/SocketAddress;Lkotlin/jvm/functions/Function1;)Lio/ktor/network/sockets/ServerSocket;", "", "hostname", "", URLProtectionSpaceContract.FeedEntry.COLUMN_NAME_PORT, "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)Lio/ktor/network/sockets/ServerSocket;", "remoteAddress", "Lio/ktor/network/sockets/SocketOptions$TCPClientSocketOptions;", "Lio/ktor/network/sockets/Socket;", "connect", "(Ljava/net/SocketAddress;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lio/ktor/network/sockets/SocketOptions;", "getOptions", "()Lio/ktor/network/sockets/SocketOptions;", "setOptions", "(Lio/ktor/network/sockets/SocketOptions;)V", "Lio/ktor/network/selector/SelectorManager;"}, k = 1, mv = {1, 4, 1})
public final class TcpSocketBuilder implements Configurable<TcpSocketBuilder, SocketOptions> {
    private SocketOptions options;
    private final SelectorManager selector;

    public TcpSocketBuilder(SelectorManager selectorManager, SocketOptions socketOptions) {
        Intrinsics.checkNotNullParameter(selectorManager, "");
        Intrinsics.checkNotNullParameter(socketOptions, "");
        this.selector = selectorManager;
        this.options = socketOptions;
    }

    @Override // io.ktor.network.sockets.Configurable
    public final /* bridge */ /* synthetic */ Configurable configure(Function1 function1) {
        return configure((Function1<? super SocketOptions, Unit>) function1);
    }

    @Override // io.ktor.network.sockets.Configurable
    public final TcpSocketBuilder configure(Function1<? super SocketOptions, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        return (TcpSocketBuilder) Configurable.DefaultImpls.configure(this, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object connect$default(TcpSocketBuilder tcpSocketBuilder, String str, int i, Function1 function1, Continuation continuation, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            function1 = new Function1<SocketOptions.TCPClientSocketOptions, Unit>() { // from class: io.ktor.network.sockets.TcpSocketBuilder.connect.2
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
                    invoke2(tCPClientSocketOptions);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
                    Intrinsics.checkNotNullParameter(tCPClientSocketOptions, "");
                }
            };
        }
        return tcpSocketBuilder.connect(str, i, function1, continuation);
    }

    public final Object connect(String str, int i, Function1<? super SocketOptions.TCPClientSocketOptions, Unit> function1, Continuation<? super Socket> continuation) {
        return connect(NetworkAddressJvmKt.NetworkAddress(str, i), function1, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServerSocket bind$default(TcpSocketBuilder tcpSocketBuilder, String str, int i, Function1 function1, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = "0.0.0.0";
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            function1 = new Function1<SocketOptions.AcceptorOptions, Unit>() { // from class: io.ktor.network.sockets.TcpSocketBuilder.bind.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(SocketOptions.AcceptorOptions acceptorOptions) {
                    invoke2(acceptorOptions);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SocketOptions.AcceptorOptions acceptorOptions) {
                    Intrinsics.checkNotNullParameter(acceptorOptions, "");
                }
            };
        }
        return tcpSocketBuilder.bind(str, i, function1);
    }

    public final ServerSocket bind(String hostname, int port, Function1<? super SocketOptions.AcceptorOptions, Unit> configure) {
        Intrinsics.checkNotNullParameter(hostname, "");
        Intrinsics.checkNotNullParameter(configure, "");
        return bind(NetworkAddressJvmKt.NetworkAddress(hostname, port), configure);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Object connect$default(TcpSocketBuilder tcpSocketBuilder, SocketAddress socketAddress, Function1 function1, Continuation continuation, int i, Object obj) {
        if ((i & 2) != 0) {
            function1 = new Function1<SocketOptions.TCPClientSocketOptions, Unit>() { // from class: io.ktor.network.sockets.TcpSocketBuilder.connect.4
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
                    invoke2(tCPClientSocketOptions);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SocketOptions.TCPClientSocketOptions tCPClientSocketOptions) {
                    Intrinsics.checkNotNullParameter(tCPClientSocketOptions, "");
                }
            };
        }
        return tcpSocketBuilder.connect(socketAddress, function1, continuation);
    }

    public final Object connect(SocketAddress socketAddress, Function1<? super SocketOptions.TCPClientSocketOptions, Unit> function1, Continuation<? super Socket> continuation) {
        SelectorManager selectorManager = this.selector;
        SocketOptions.TCPClientSocketOptions tCPClientSocketOptionsTcp$ktor_network = getOptions().peer$ktor_network().tcp$ktor_network();
        function1.invoke(tCPClientSocketOptionsTcp$ktor_network);
        return ConnectUtilsJvmKt.connect(selectorManager, socketAddress, tCPClientSocketOptionsTcp$ktor_network, continuation);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServerSocket bind$default(TcpSocketBuilder tcpSocketBuilder, SocketAddress socketAddress, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            socketAddress = null;
        }
        if ((i & 2) != 0) {
            function1 = new Function1<SocketOptions.AcceptorOptions, Unit>() { // from class: io.ktor.network.sockets.TcpSocketBuilder.bind.2
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(SocketOptions.AcceptorOptions acceptorOptions) {
                    invoke2(acceptorOptions);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SocketOptions.AcceptorOptions acceptorOptions) {
                    Intrinsics.checkNotNullParameter(acceptorOptions, "");
                }
            };
        }
        return tcpSocketBuilder.bind(socketAddress, function1);
    }

    public final ServerSocket bind(SocketAddress localAddress, Function1<? super SocketOptions.AcceptorOptions, Unit> configure) {
        Intrinsics.checkNotNullParameter(configure, "");
        SelectorManager selectorManager = this.selector;
        SocketOptions.AcceptorOptions acceptorOptionsAcceptor$ktor_network = getOptions().peer$ktor_network().acceptor$ktor_network();
        configure.invoke(acceptorOptionsAcceptor$ktor_network);
        return ConnectUtilsJvmKt.bind(selectorManager, localAddress, acceptorOptionsAcceptor$ktor_network);
    }

    @Override // io.ktor.network.sockets.Configurable
    public final void setOptions(SocketOptions socketOptions) {
        Intrinsics.checkNotNullParameter(socketOptions, "");
        this.options = socketOptions;
    }

    @Override // io.ktor.network.sockets.Configurable
    public final SocketOptions getOptions() {
        return this.options;
    }
}
