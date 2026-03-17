package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.Configurable;
import io.ktor.network.sockets.SocketOptions;
import java.net.SocketAddress;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u001c2\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u001cB\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J:\u0010\u0010\u001a\u00020\u000f2\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u0010\u0010\u0011JF\u0010\u0014\u001a\u00020\u00132\n\u0010\u0012\u001a\u00060\bj\u0002`\t2\u0010\b\u0002\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u0019\b\u0002\u0010\u000e\u001a\u0013\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0002\b\r¢\u0006\u0004\b\u0014\u0010\u0015R\"\u0010\u0005\u001a\u00020\u00028\u0017@\u0017X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0083\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u001b"}, d2 = {"Lio/ktor/network/sockets/UDPSocketBuilder;", "Lio/ktor/network/sockets/Configurable;", "Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "Lio/ktor/network/selector/SelectorManager;", "selector", "options", "<init>", "(Lio/ktor/network/selector/SelectorManager;Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;)V", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "localAddress", "Lkotlin/Function1;", "", "Lkotlin/ExtensionFunctionType;", "configure", "Lio/ktor/network/sockets/BoundDatagramSocket;", "bind", "(Ljava/net/SocketAddress;Lkotlin/jvm/functions/Function1;)Lio/ktor/network/sockets/BoundDatagramSocket;", "remoteAddress", "Lio/ktor/network/sockets/ConnectedDatagramSocket;", "connect", "(Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lkotlin/jvm/functions/Function1;)Lio/ktor/network/sockets/ConnectedDatagramSocket;", "Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "getOptions", "()Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "setOptions", "(Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;)V", "Lio/ktor/network/selector/SelectorManager;", "Companion"}, k = 1, mv = {1, 4, 1})
public final class UDPSocketBuilder implements Configurable<UDPSocketBuilder, SocketOptions.UDPSocketOptions> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private SocketOptions.UDPSocketOptions options;
    private final SelectorManager selector;

    public UDPSocketBuilder(SelectorManager selectorManager, SocketOptions.UDPSocketOptions uDPSocketOptions) {
        Intrinsics.checkNotNullParameter(selectorManager, "");
        Intrinsics.checkNotNullParameter(uDPSocketOptions, "");
        this.selector = selectorManager;
        this.options = uDPSocketOptions;
    }

    @Override // io.ktor.network.sockets.Configurable
    public final /* bridge */ /* synthetic */ Configurable configure(Function1 function1) {
        return configure((Function1<? super SocketOptions.UDPSocketOptions, Unit>) function1);
    }

    @Override // io.ktor.network.sockets.Configurable
    public final UDPSocketBuilder configure(Function1<? super SocketOptions.UDPSocketOptions, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "");
        return (UDPSocketBuilder) Configurable.DefaultImpls.configure(this, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BoundDatagramSocket bind$default(UDPSocketBuilder uDPSocketBuilder, SocketAddress socketAddress, Function1 function1, int i, Object obj) {
        if ((i & 1) != 0) {
            socketAddress = null;
        }
        if ((i & 2) != 0) {
            function1 = new Function1<SocketOptions.UDPSocketOptions, Unit>() { // from class: io.ktor.network.sockets.UDPSocketBuilder.bind.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(SocketOptions.UDPSocketOptions uDPSocketOptions) {
                    invoke2(uDPSocketOptions);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SocketOptions.UDPSocketOptions uDPSocketOptions) {
                    Intrinsics.checkNotNullParameter(uDPSocketOptions, "");
                }
            };
        }
        return uDPSocketBuilder.bind(socketAddress, function1);
    }

    public final BoundDatagramSocket bind(SocketAddress localAddress, Function1<? super SocketOptions.UDPSocketOptions, Unit> configure) {
        Intrinsics.checkNotNullParameter(configure, "");
        Companion companion = INSTANCE;
        SelectorManager selectorManager = this.selector;
        SocketOptions.UDPSocketOptions uDPSocketOptionsUdp$ktor_network = getOptions().udp$ktor_network();
        configure.invoke(uDPSocketOptionsUdp$ktor_network);
        return UDPSocketBuilderJvmKt.bindUDP(companion, selectorManager, localAddress, uDPSocketOptionsUdp$ktor_network);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ConnectedDatagramSocket connect$default(UDPSocketBuilder uDPSocketBuilder, SocketAddress socketAddress, SocketAddress socketAddress2, Function1 function1, int i, Object obj) {
        if ((i & 2) != 0) {
            socketAddress2 = null;
        }
        if ((i & 4) != 0) {
            function1 = new Function1<SocketOptions.UDPSocketOptions, Unit>() { // from class: io.ktor.network.sockets.UDPSocketBuilder.connect.1
                @Override // kotlin.jvm.functions.Function1
                public final /* bridge */ /* synthetic */ Unit invoke(SocketOptions.UDPSocketOptions uDPSocketOptions) {
                    invoke2(uDPSocketOptions);
                    return Unit.INSTANCE;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2(SocketOptions.UDPSocketOptions uDPSocketOptions) {
                    Intrinsics.checkNotNullParameter(uDPSocketOptions, "");
                }
            };
        }
        return uDPSocketBuilder.connect(socketAddress, socketAddress2, function1);
    }

    public final ConnectedDatagramSocket connect(SocketAddress remoteAddress, SocketAddress localAddress, Function1<? super SocketOptions.UDPSocketOptions, Unit> configure) {
        Intrinsics.checkNotNullParameter(remoteAddress, "");
        Intrinsics.checkNotNullParameter(configure, "");
        Companion companion = INSTANCE;
        SelectorManager selectorManager = this.selector;
        SocketOptions.UDPSocketOptions uDPSocketOptionsUdp$ktor_network = getOptions().udp$ktor_network();
        configure.invoke(uDPSocketOptionsUdp$ktor_network);
        return UDPSocketBuilderJvmKt.connectUDP(companion, selectorManager, remoteAddress, localAddress, uDPSocketOptionsUdp$ktor_network);
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lio/ktor/network/sockets/UDPSocketBuilder$Companion;", "", "<init>", "()V"}, k = 1, mv = {1, 4, 1})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    @Override // io.ktor.network.sockets.Configurable
    public final void setOptions(SocketOptions.UDPSocketOptions uDPSocketOptions) {
        Intrinsics.checkNotNullParameter(uDPSocketOptions, "");
        this.options = uDPSocketOptions;
    }

    @Override // io.ktor.network.sockets.Configurable
    public final SocketOptions.UDPSocketOptions getOptions() {
        return this.options;
    }
}
