package io.ktor.network.sockets;

import io.ktor.network.selector.SelectorManager;
import io.ktor.network.sockets.SocketOptions;
import io.ktor.network.sockets.UDPSocketBuilder;
import java.io.IOException;
import java.net.SocketAddress;
import java.nio.channels.DatagramChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a3\u0010\t\u001a\u00020\b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u000e\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\n\u001a?\u0010\r\u001a\u00020\f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\u0010\u000b\u001a\u00060\u0003j\u0002`\u00042\u000e\u0010\u0005\u001a\n\u0018\u00010\u0003j\u0004\u0018\u0001`\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\r\u0010\u000e"}, d2 = {"Lio/ktor/network/sockets/UDPSocketBuilder$Companion;", "Lio/ktor/network/selector/SelectorManager;", "selector", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "localAddress", "Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;", "options", "Lio/ktor/network/sockets/BoundDatagramSocket;", "bindUDP", "(Lio/ktor/network/sockets/UDPSocketBuilder$Companion;Lio/ktor/network/selector/SelectorManager;Ljava/net/SocketAddress;Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;)Lio/ktor/network/sockets/BoundDatagramSocket;", "remoteAddress", "Lio/ktor/network/sockets/ConnectedDatagramSocket;", "connectUDP", "(Lio/ktor/network/sockets/UDPSocketBuilder$Companion;Lio/ktor/network/selector/SelectorManager;Ljava/net/SocketAddress;Ljava/net/SocketAddress;Lio/ktor/network/sockets/SocketOptions$UDPSocketOptions;)Lio/ktor/network/sockets/ConnectedDatagramSocket;"}, k = 2, mv = {1, 4, 1})
public final class UDPSocketBuilderJvmKt {
    public static final ConnectedDatagramSocket connectUDP(UDPSocketBuilder.Companion companion, SelectorManager selectorManager, SocketAddress socketAddress, SocketAddress socketAddress2, SocketOptions.UDPSocketOptions uDPSocketOptions) throws IOException {
        Intrinsics.checkNotNullParameter(companion, "");
        Intrinsics.checkNotNullParameter(selectorManager, "");
        Intrinsics.checkNotNullParameter(socketAddress, "");
        Intrinsics.checkNotNullParameter(uDPSocketOptions, "");
        DatagramChannel datagramChannelOpenDatagramChannel = selectorManager.getProvider().openDatagramChannel();
        try {
            DatagramChannel datagramChannel = datagramChannelOpenDatagramChannel;
            JavaSocketOptionsKt.assignOptions(datagramChannel, uDPSocketOptions);
            JavaSocketOptionsKt.nonBlocking(datagramChannel);
            Intrinsics.checkNotNullExpressionValue(datagramChannel, "");
            DatagramSocketImpl datagramSocketImpl = new DatagramSocketImpl(datagramChannel, selectorManager);
            datagramSocketImpl.getChannel().socket().bind(socketAddress2);
            datagramSocketImpl.getChannel().connect(socketAddress);
            return datagramSocketImpl;
        } catch (Throwable th) {
            datagramChannelOpenDatagramChannel.close();
            throw th;
        }
    }

    public static final BoundDatagramSocket bindUDP(UDPSocketBuilder.Companion companion, SelectorManager selectorManager, SocketAddress socketAddress, SocketOptions.UDPSocketOptions uDPSocketOptions) throws IOException {
        Intrinsics.checkNotNullParameter(companion, "");
        Intrinsics.checkNotNullParameter(selectorManager, "");
        Intrinsics.checkNotNullParameter(uDPSocketOptions, "");
        DatagramChannel datagramChannelOpenDatagramChannel = selectorManager.getProvider().openDatagramChannel();
        try {
            DatagramChannel datagramChannel = datagramChannelOpenDatagramChannel;
            JavaSocketOptionsKt.assignOptions(datagramChannel, uDPSocketOptions);
            JavaSocketOptionsKt.nonBlocking(datagramChannel);
            Intrinsics.checkNotNullExpressionValue(datagramChannel, "");
            DatagramSocketImpl datagramSocketImpl = new DatagramSocketImpl(datagramChannel, selectorManager);
            datagramSocketImpl.getChannel().socket().bind(socketAddress);
            return datagramSocketImpl;
        } catch (Throwable th) {
            datagramChannelOpenDatagramChannel.close();
            throw th;
        }
    }
}
