package io.ktor.network.sockets;

import java.net.SocketAddress;
import kotlin.Metadata;

/* JADX INFO: loaded from: classes11.dex */
@Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0018\u0010\u0006\u001a\u00060\u0002j\u0002`\u00038'X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005"}, d2 = {"Lio/ktor/network/sockets/AConnectedSocket;", "Lio/ktor/network/sockets/AWritable;", "Ljava/net/SocketAddress;", "Lio/ktor/util/network/ColorUtilsCompanion;", "getRemoteAddress", "()Ljava/net/SocketAddress;", "remoteAddress"}, k = 1, mv = {1, 4, 1})
public interface AConnectedSocket extends AWritable {
    SocketAddress getRemoteAddress();
}
