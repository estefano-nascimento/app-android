package io.ktor.network.sockets;

import io.ktor.network.sockets.SocketOptions;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.net.DatagramSocket;
import java.nio.channels.DatagramChannel;
import java.nio.channels.SelectableChannel;
import java.nio.channels.ServerSocketChannel;
import java.nio.channels.SocketChannel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0013\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\n"}, d2 = {"Ljava/nio/channels/SelectableChannel;", "Lio/ktor/network/sockets/SocketOptions;", "options", "", "assignOptions", "(Ljava/nio/channels/SelectableChannel;Lio/ktor/network/sockets/SocketOptions;)V", "nonBlocking", "(Ljava/nio/channels/SelectableChannel;)V", "", JavaSocketOptionsKt.SO_REUSEPORT, "Ljava/lang/String;"}, k = 2, mv = {1, 4, 1})
public final class JavaSocketOptionsKt {
    private static final String SO_REUSEPORT = "SO_REUSEPORT";

    public static final void nonBlocking(SelectableChannel selectableChannel) throws IOException {
        Intrinsics.checkNotNullParameter(selectableChannel, "");
        selectableChannel.configureBlocking(false);
    }

    public static final void assignOptions(SelectableChannel selectableChannel, SocketOptions socketOptions) throws IllegalAccessException, IOException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(selectableChannel, "");
        Intrinsics.checkNotNullParameter(socketOptions, "");
        if (selectableChannel instanceof SocketChannel) {
            SocketChannel socketChannel = (SocketChannel) selectableChannel;
            java.net.Socket socket = socketChannel.socket();
            Intrinsics.checkNotNull(socket);
            if (!TypeOfService.m1518equalsimpl0(socketOptions.getTypeOfService(), TypeOfService.INSTANCE.m1528getUNDEFINEDzieKYfw())) {
                socket.setTrafficClass(socketOptions.getTypeOfService() & 255);
            }
            socket.setReuseAddress(socketOptions.getReuseAddress());
            if (socketOptions.getReusePort()) {
                SocketOptionsPlatformCapabilities.INSTANCE.setReusePort(socketChannel);
            }
            if (socketOptions instanceof SocketOptions.PeerSocketOptions) {
                SocketOptions.PeerSocketOptions peerSocketOptions = (SocketOptions.PeerSocketOptions) socketOptions;
                Integer numValueOf = Integer.valueOf(peerSocketOptions.getReceiveBufferSize());
                if (numValueOf.intValue() <= 0) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    socket.setReceiveBufferSize(numValueOf.intValue());
                }
                Integer numValueOf2 = Integer.valueOf(peerSocketOptions.getSendBufferSize());
                if (numValueOf2.intValue() <= 0) {
                    numValueOf2 = null;
                }
                if (numValueOf2 != null) {
                    socket.setSendBufferSize(numValueOf2.intValue());
                }
            }
            if (socketOptions instanceof SocketOptions.TCPClientSocketOptions) {
                SocketOptions.TCPClientSocketOptions tCPClientSocketOptions = (SocketOptions.TCPClientSocketOptions) socketOptions;
                Integer numValueOf3 = Integer.valueOf(tCPClientSocketOptions.getLingerSeconds());
                if (numValueOf3.intValue() < 0) {
                    numValueOf3 = null;
                }
                if (numValueOf3 != null) {
                    socket.setSoLinger(true, numValueOf3.intValue());
                }
                Boolean keepAlive = tCPClientSocketOptions.getKeepAlive();
                if (keepAlive != null) {
                    socket.setKeepAlive(keepAlive.booleanValue());
                }
                socket.setTcpNoDelay(tCPClientSocketOptions.getNoDelay());
            }
        }
        if (selectableChannel instanceof ServerSocketChannel) {
            ServerSocketChannel serverSocketChannel = (ServerSocketChannel) selectableChannel;
            java.net.ServerSocket serverSocketSocket = serverSocketChannel.socket();
            Intrinsics.checkNotNull(serverSocketSocket);
            if (socketOptions.getReuseAddress()) {
                serverSocketSocket.setReuseAddress(true);
            }
            if (socketOptions.getReusePort()) {
                SocketOptionsPlatformCapabilities.INSTANCE.setReusePort(serverSocketChannel);
            }
        }
        if (selectableChannel instanceof DatagramChannel) {
            DatagramChannel datagramChannel = (DatagramChannel) selectableChannel;
            DatagramSocket datagramSocketSocket = datagramChannel.socket();
            Intrinsics.checkNotNull(datagramSocketSocket);
            if (!TypeOfService.m1518equalsimpl0(socketOptions.getTypeOfService(), TypeOfService.INSTANCE.m1528getUNDEFINEDzieKYfw())) {
                datagramSocketSocket.setTrafficClass(socketOptions.getTypeOfService() & 255);
            }
            if (socketOptions.getReuseAddress()) {
                datagramSocketSocket.setReuseAddress(true);
            }
            if (socketOptions.getReusePort()) {
                SocketOptionsPlatformCapabilities.INSTANCE.setReusePort(datagramChannel);
            }
            if (socketOptions instanceof SocketOptions.PeerSocketOptions) {
                SocketOptions.PeerSocketOptions peerSocketOptions2 = (SocketOptions.PeerSocketOptions) socketOptions;
                Integer numValueOf4 = Integer.valueOf(peerSocketOptions2.getReceiveBufferSize());
                if (numValueOf4.intValue() <= 0) {
                    numValueOf4 = null;
                }
                if (numValueOf4 != null) {
                    datagramSocketSocket.setReceiveBufferSize(numValueOf4.intValue());
                }
                Integer numValueOf5 = Integer.valueOf(peerSocketOptions2.getSendBufferSize());
                Integer num = numValueOf5.intValue() > 0 ? numValueOf5 : null;
                if (num != null) {
                    datagramSocketSocket.setSendBufferSize(num.intValue());
                }
            }
        }
    }
}
