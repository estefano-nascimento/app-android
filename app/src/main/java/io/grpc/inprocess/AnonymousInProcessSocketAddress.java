package io.grpc.inprocess;

import java.net.SocketAddress;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public final class AnonymousInProcessSocketAddress extends SocketAddress {

    @Nullable
    private InProcessServer FlutterError;

    @Nullable
    final InProcessServer ColorUtils() {
        InProcessServer inProcessServer;
        synchronized (this) {
            inProcessServer = this.FlutterError;
        }
        return inProcessServer;
    }
}
