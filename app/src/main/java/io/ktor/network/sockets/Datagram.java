package io.ktor.network.sockets;

import io.ktor.utils.io.core.ByteReadPacket;
import java.net.SocketAddress;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001b\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0007¢\u0006\f\n\u0004\b\u0006\u0010\t\u001a\u0004\b\n\u0010\u000bR\u001a\u0010\u0003\u001a\u00020\u00028\u0007X\u0087\u0004¢\u0006\f\n\u0004\b\u0003\u0010\f\u001a\u0004\b\r\u0010\u000e"}, d2 = {"Lio/ktor/network/sockets/Datagram;", "", "Lio/ktor/utils/io/core/ByteReadPacket;", "packet", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "address", "<init>", "(Lio/ktor/utils/io/core/ByteReadPacket;Ljava/net/SocketAddress;)V", "Ljava/net/SocketAddress;", "getAddress", "()Ljava/net/SocketAddress;", "Lio/ktor/utils/io/core/ByteReadPacket;", "getPacket", "()Lio/ktor/utils/io/core/ByteReadPacket;"}, k = 1, mv = {1, 4, 1})
public final class Datagram {
    private final SocketAddress address;
    private final ByteReadPacket packet;

    public Datagram(ByteReadPacket byteReadPacket, SocketAddress socketAddress) {
        Intrinsics.checkNotNullParameter(byteReadPacket, "");
        Intrinsics.checkNotNullParameter(socketAddress, "");
        this.packet = byteReadPacket;
        this.address = socketAddress;
        if (byteReadPacket.getRemaining() <= 65535) {
            return;
        }
        StringBuilder sb = new StringBuilder("Datagram size limit exceeded: ");
        sb.append(byteReadPacket.getRemaining());
        sb.append(" of possible 65535");
        throw new IllegalArgumentException(sb.toString().toString());
    }

    public final ByteReadPacket getPacket() {
        return this.packet;
    }

    public final SocketAddress getAddress() {
        return this.address;
    }
}
