package io.grpc.internal;

import com.google.common.base.Objects;
import io.grpc.Attributes;
import io.grpc.ChannelLogger;
import io.grpc.HttpConnectProxiedSocketAddress;
import java.io.Closeable;
import java.net.SocketAddress;
import java.util.concurrent.ScheduledExecutorService;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public interface ClientTransportFactory extends Closeable {

    /* JADX INFO: loaded from: classes10.dex */
    public static final class SwapChannelCredentialsResult {
    }

    ConnectionClientTransport IsEnabledMessage(SocketAddress socketAddress, ClientTransportOptions clientTransportOptions, ChannelLogger channelLogger);

    ScheduledExecutorService IsEnabledMessage();

    @Override // java.io.Closeable, java.lang.AutoCloseable
    void close();

    public static final class ClientTransportOptions {

        @Nullable
        public HttpConnectProxiedSocketAddress ColorUtils;

        @Nullable
        public String IsEnabledMessage;
        public String FlutterError = "unknown-authority";
        public Attributes IsEnabledMessageCompanion = Attributes.FlutterError;

        public final int hashCode() {
            return Objects.hashCode(this.FlutterError, this.IsEnabledMessageCompanion, this.IsEnabledMessage, this.ColorUtils);
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof ClientTransportOptions)) {
                return false;
            }
            ClientTransportOptions clientTransportOptions = (ClientTransportOptions) obj;
            return this.FlutterError.equals(clientTransportOptions.FlutterError) && this.IsEnabledMessageCompanion.equals(clientTransportOptions.IsEnabledMessageCompanion) && Objects.equal(this.IsEnabledMessage, clientTransportOptions.IsEnabledMessage) && Objects.equal(this.ColorUtils, clientTransportOptions.ColorUtils);
        }
    }
}
