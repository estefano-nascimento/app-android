package io.grpc.inprocess;

import java.net.SocketAddress;

/* JADX INFO: loaded from: classes10.dex */
public final class InProcessSocketAddress extends SocketAddress {
    final String FlutterError;

    public final int hashCode() {
        return this.FlutterError.hashCode();
    }

    public final boolean equals(Object obj) {
        if (obj instanceof InProcessSocketAddress) {
            return this.FlutterError.equals(((InProcessSocketAddress) obj).FlutterError);
        }
        return false;
    }

    public final String toString() {
        return this.FlutterError;
    }
}
