package io.grpc;

import java.io.IOException;
import java.net.SocketAddress;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface ProxyDetector {
    @Nullable
    ProxiedSocketAddress ColorUtils(SocketAddress socketAddress) throws IOException;
}
