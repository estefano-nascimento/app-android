package io.grpc.inprocess;

import com.google.common.base.MoreObjects;
import io.grpc.ServerStreamTracer;
import io.grpc.internal.InternalServer;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerListener;
import io.grpc.internal.ServerTransportListener;
import java.net.SocketAddress;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: loaded from: classes10.dex */
final class InProcessServer implements InternalServer {
    private static final ConcurrentMap<String, InProcessServer> ColorUtils = new ConcurrentHashMap();
    private final SocketAddress ColorUtilsCompanion;
    final ObjectPool<ScheduledExecutorService> FlutterError;
    final int IsEnabledMessage;
    final List<ServerStreamTracer.Factory> IsEnabledMessageCompanion;
    private boolean ToggleMessage;
    private ServerListener ToggleMessageCompanion;

    static InProcessServer ColorUtilsCompanion(SocketAddress socketAddress) {
        if (socketAddress instanceof AnonymousInProcessSocketAddress) {
            return ((AnonymousInProcessSocketAddress) socketAddress).ColorUtils();
        }
        if (socketAddress instanceof InProcessSocketAddress) {
            return ColorUtils.get(((InProcessSocketAddress) socketAddress).FlutterError);
        }
        return null;
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("listenAddress", this.ColorUtilsCompanion).toString();
    }

    final ServerTransportListener IsEnabledMessageCompanion(InProcessTransport inProcessTransport) {
        synchronized (this) {
            if (this.ToggleMessage) {
                return null;
            }
            return this.ToggleMessageCompanion.IsEnabledMessageCompanion(inProcessTransport);
        }
    }
}
