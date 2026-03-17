package io.grpc.okhttp;

import io.grpc.ForwardingServerBuilder;
import io.grpc.ServerBuilder;
import io.grpc.TlsServerCredentials;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerImplBuilder;
import java.io.IOException;
import java.net.InetAddress;
import java.net.Socket;
import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes10.dex */
public final class OkHttpServerBuilder extends ForwardingServerBuilder<OkHttpServerBuilder> {
    final ServerImplBuilder IsEnabledMessage;
    private static final Logger ToggleMessageCompanion = Logger.getLogger(OkHttpServerBuilder.class.getName());
    private static final long IsEnabledMessageCompanion = TimeUnit.SECONDS.toNanos(1);
    private static final long ColorUtilsCompanion = TimeUnit.SECONDS.toNanos(1);
    private static final long ColorUtils = TimeUnit.DAYS.toNanos(1000);
    private static final ObjectPool<Executor> FlutterError = OkHttpChannelBuilder.IsEnabledMessageCompanion;
    private static final EnumSet<TlsServerCredentials.Feature> ToggleMessage = EnumSet.of(TlsServerCredentials.Feature.MTLS, TlsServerCredentials.Feature.CUSTOM_MANAGERS);

    static final class HandshakerSocketFactoryResult {
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpServerBuilder$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] ColorUtils;

        static {
            int[] iArr = new int[TlsServerCredentials.ClientAuth.values().length];
            ColorUtils = iArr;
            try {
                iArr[TlsServerCredentials.ClientAuth.OPTIONAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                ColorUtils[TlsServerCredentials.ClientAuth.REQUIRE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                ColorUtils[TlsServerCredentials.ClientAuth.NONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static final class ClientCertRequestingSocketFactory extends SSLSocketFactory {
        private final SSLSocketFactory ColorUtils;
        private final boolean ColorUtilsCompanion;

        private Socket ColorUtilsCompanion(Socket socket) throws IOException {
            if (!(socket instanceof SSLSocket)) {
                StringBuilder sb = new StringBuilder("SocketFactory ");
                sb.append(this.ColorUtils);
                sb.append(" did not produce an SSLSocket: ");
                sb.append(socket.getClass());
                throw new IOException(sb.toString());
            }
            SSLSocket sSLSocket = (SSLSocket) socket;
            if (this.ColorUtilsCompanion) {
                sSLSocket.setNeedClientAuth(true);
            } else {
                sSLSocket.setWantClientAuth(true);
            }
            return sSLSocket;
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public final Socket createSocket(Socket socket, String str, int i, boolean z) throws IOException {
            return ColorUtilsCompanion(this.ColorUtils.createSocket(socket, str, i, z));
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(String str, int i) throws IOException {
            return ColorUtilsCompanion(this.ColorUtils.createSocket(str, i));
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(String str, int i, InetAddress inetAddress, int i2) throws IOException {
            return ColorUtilsCompanion(this.ColorUtils.createSocket(str, i, inetAddress, i2));
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(InetAddress inetAddress, int i) throws IOException {
            return ColorUtilsCompanion(this.ColorUtils.createSocket(inetAddress, i));
        }

        @Override // javax.net.SocketFactory
        public final Socket createSocket(InetAddress inetAddress, int i, InetAddress inetAddress2, int i2) throws IOException {
            return ColorUtilsCompanion(this.ColorUtils.createSocket(inetAddress, i, inetAddress2, i2));
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public final String[] getDefaultCipherSuites() {
            return this.ColorUtils.getDefaultCipherSuites();
        }

        @Override // javax.net.ssl.SSLSocketFactory
        public final String[] getSupportedCipherSuites() {
            return this.ColorUtils.getSupportedCipherSuites();
        }
    }

    @Override // io.grpc.ForwardingServerBuilder
    public final ServerBuilder<?> IsEnabledMessageCompanion() {
        return this.IsEnabledMessage;
    }
}
