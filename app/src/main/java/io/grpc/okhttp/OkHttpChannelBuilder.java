package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.ChannelLogger;
import io.grpc.ManagedChannelBuilder;
import io.grpc.TlsChannelCredentials;
import io.grpc.internal.AbstractManagedChannelImplBuilder;
import io.grpc.internal.AtomicBackoff;
import io.grpc.internal.ClientTransportFactory;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.FixedObjectPool;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.KeepAliveManager;
import io.grpc.internal.ManagedChannelImplBuilder;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.SharedResourceHolder;
import io.grpc.internal.SharedResourcePool;
import io.grpc.internal.TransportTracer;
import io.grpc.okhttp.internal.CipherSuite;
import io.grpc.okhttp.internal.ConnectionSpec;
import io.grpc.okhttp.internal.Platform;
import io.grpc.okhttp.internal.TlsVersion;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.security.GeneralSecurityException;
import java.util.EnumSet;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;

/* JADX INFO: loaded from: classes5.dex */
public final class OkHttpChannelBuilder extends AbstractManagedChannelImplBuilder<OkHttpChannelBuilder> {
    static final ConnectionSpec ColorUtils;
    private static final long FlutterError;
    static final ObjectPool<Executor> IsEnabledMessageCompanion;
    private static final Logger Messages_gKt = Logger.getLogger(OkHttpChannelBuilder.class.getName());
    private static final SharedResourceHolder.Resource<Executor> ToggleMessage;
    private static final EnumSet<TlsChannelCredentials.Feature> WakelockPlusApi;
    private SSLSocketFactory CoroutineDebuggingKt;
    private final ManagedChannelImplBuilder ICustomTabsCallback;
    private boolean WakelockPlusApiCodec;
    private HostnameVerifier WakelockPlusApiCompanionExternalSyntheticLambda0;
    private SocketFactory _CREATION;
    private TransportTracer.Factory ICustomTabsService = TransportTracer.ColorUtils();
    private ObjectPool<Executor> ICustomTabsCallbackStubProxy = IsEnabledMessageCompanion;
    private ObjectPool<ScheduledExecutorService> _BOUNDARY = SharedResourcePool.FlutterError(GrpcUtil._BOUNDARY);
    private ConnectionSpec WakelockPlusApiCompanion = ColorUtils;
    NegotiationType ColorUtilsCompanion = NegotiationType.TLS;
    private long ArtificialStackFrames = Long.MAX_VALUE;
    private long WakelockPlusApiCompanionExternalSyntheticLambda1 = GrpcUtil.WakelockPlusApiCompanion;
    private int ToggleMessageCompanion = 65535;
    private int ICustomTabsCallbackDefault = Integer.MAX_VALUE;
    private final boolean ICustomTabsCallbackStub = false;
    private final boolean WakelockPlusApiCompanioncodec2 = false;

    enum NegotiationType {
        TLS,
        PLAINTEXT
    }

    /* JADX INFO: loaded from: classes10.dex */
    static final class SslSocketFactoryResult {
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder, io.grpc.ManagedChannelBuilder
    public final /* synthetic */ ManagedChannelBuilder ColorUtils() {
        Preconditions.checkState(!this.WakelockPlusApiCompanioncodec2, "Cannot change security when using ChannelCredentials");
        this.ColorUtilsCompanion = NegotiationType.PLAINTEXT;
        return this;
    }

    static {
        ConnectionSpec.Builder builderColorUtilsCompanion = new ConnectionSpec.Builder(ConnectionSpec.IsEnabledMessageCompanion).IsEnabledMessageCompanion(CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256, CipherSuite.TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384, CipherSuite.TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256, CipherSuite.TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256).ColorUtilsCompanion(TlsVersion.TLS_1_2);
        if (builderColorUtilsCompanion.IsEnabledMessage) {
            builderColorUtilsCompanion.IsEnabledMessageCompanion = true;
            ColorUtils = new ConnectionSpec(builderColorUtilsCompanion, (byte) 0);
            FlutterError = TimeUnit.DAYS.toNanos(1000L);
            SharedResourceHolder.Resource<Executor> resource = new SharedResourceHolder.Resource<Executor>() { // from class: io.grpc.okhttp.OkHttpChannelBuilder.1
                @Override // io.grpc.internal.SharedResourceHolder.Resource
                public final /* synthetic */ void FlutterError(Executor executor) {
                    ((ExecutorService) executor).shutdown();
                }

                @Override // io.grpc.internal.SharedResourceHolder.Resource
                public final /* synthetic */ Executor ColorUtils() {
                    return Executors.newCachedThreadPool(GrpcUtil.FlutterError("grpc-okhttp-%d"));
                }
            };
            ToggleMessage = resource;
            IsEnabledMessageCompanion = SharedResourcePool.FlutterError(resource);
            WakelockPlusApi = EnumSet.of(TlsChannelCredentials.Feature.MTLS, TlsChannelCredentials.Feature.CUSTOM_MANAGERS);
            return;
        }
        throw new IllegalStateException("no TLS extensions for cleartext connections");
    }

    public static OkHttpChannelBuilder forTarget(String str) {
        return new OkHttpChannelBuilder(str);
    }

    private OkHttpChannelBuilder(String str) {
        byte b = 0;
        this.ICustomTabsCallback = new ManagedChannelImplBuilder(str, new OkHttpChannelTransportFactoryBuilder(this, b), new OkHttpChannelDefaultPortProvider(this, b));
    }

    final class OkHttpChannelTransportFactoryBuilder implements ManagedChannelImplBuilder.ClientTransportFactoryBuilder {
        private OkHttpChannelTransportFactoryBuilder() {
        }

        /* synthetic */ OkHttpChannelTransportFactoryBuilder(OkHttpChannelBuilder okHttpChannelBuilder, byte b) {
            this();
        }

        @Override // io.grpc.internal.ManagedChannelImplBuilder.ClientTransportFactoryBuilder
        public final ClientTransportFactory IsEnabledMessage() {
            return OkHttpChannelBuilder.this.IsEnabledMessageCompanion();
        }
    }

    final class OkHttpChannelDefaultPortProvider implements ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider {
        private OkHttpChannelDefaultPortProvider() {
        }

        /* synthetic */ OkHttpChannelDefaultPortProvider(OkHttpChannelBuilder okHttpChannelBuilder, byte b) {
            this();
        }

        @Override // io.grpc.internal.ManagedChannelImplBuilder.ChannelBuilderDefaultPortProvider
        public final int ColorUtilsCompanion() {
            OkHttpChannelBuilder okHttpChannelBuilder = OkHttpChannelBuilder.this;
            int i = AnonymousClass2.IsEnabledMessage[okHttpChannelBuilder.ColorUtilsCompanion.ordinal()];
            if (i == 1) {
                return 80;
            }
            if (i == 2) {
                return 443;
            }
            StringBuilder sb = new StringBuilder();
            sb.append(okHttpChannelBuilder.ColorUtilsCompanion);
            sb.append(" not handled");
            throw new AssertionError(sb.toString());
        }
    }

    public final OkHttpChannelBuilder transportExecutor(@Nullable Executor executor) {
        if (executor == null) {
            this.ICustomTabsCallbackStubProxy = IsEnabledMessageCompanion;
        } else {
            this.ICustomTabsCallbackStubProxy = new FixedObjectPool(executor);
        }
        return this;
    }

    public final OkHttpChannelBuilder sslSocketFactory(SSLSocketFactory sSLSocketFactory) {
        Preconditions.checkState(!this.WakelockPlusApiCompanioncodec2, "Cannot change security when using ChannelCredentials");
        this.CoroutineDebuggingKt = sSLSocketFactory;
        this.ColorUtilsCompanion = NegotiationType.TLS;
        return this;
    }

    public final OkHttpChannelBuilder scheduledExecutorService(ScheduledExecutorService scheduledExecutorService) {
        this._BOUNDARY = new FixedObjectPool((ScheduledExecutorService) Preconditions.checkNotNull(scheduledExecutorService, "scheduledExecutorService"));
        return this;
    }

    final OkHttpTransportFactory IsEnabledMessageCompanion() {
        return new OkHttpTransportFactory(this.ICustomTabsCallbackStubProxy, this._BOUNDARY, this._CREATION, WakelockPlusApiCompanion(), this.WakelockPlusApiCompanionExternalSyntheticLambda0, this.WakelockPlusApiCompanion, this.IsEnabledMessage, this.ArtificialStackFrames != Long.MAX_VALUE, this.ArtificialStackFrames, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ToggleMessageCompanion, this.WakelockPlusApiCodec, this.ICustomTabsCallbackDefault, this.ICustomTabsService);
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpChannelBuilder$2, reason: invalid class name */
    static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] ColorUtilsCompanion;
        static final /* synthetic */ int[] IsEnabledMessage;

        static {
            int[] iArr = new int[NegotiationType.values().length];
            IsEnabledMessage = iArr;
            try {
                iArr[NegotiationType.PLAINTEXT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                IsEnabledMessage[NegotiationType.TLS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[io.grpc.okhttp.NegotiationType.values().length];
            ColorUtilsCompanion = iArr2;
            try {
                iArr2[io.grpc.okhttp.NegotiationType.TLS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                ColorUtilsCompanion[io.grpc.okhttp.NegotiationType.PLAINTEXT.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Nullable
    private SSLSocketFactory WakelockPlusApiCompanion() {
        int i = AnonymousClass2.IsEnabledMessage[this.ColorUtilsCompanion.ordinal()];
        if (i == 1) {
            return null;
        }
        if (i == 2) {
            try {
                if (this.CoroutineDebuggingKt == null) {
                    this.CoroutineDebuggingKt = SSLContext.getInstance("Default", Platform.FlutterError().ColorUtilsCompanion).getSocketFactory();
                }
                return this.CoroutineDebuggingKt;
            } catch (GeneralSecurityException e) {
                throw new RuntimeException("TLS Provider failure", e);
            }
        }
        StringBuilder sb = new StringBuilder("Unknown negotiation type: ");
        sb.append(this.ColorUtilsCompanion);
        throw new RuntimeException(sb.toString());
    }

    static final class OkHttpTransportFactory implements ClientTransportFactory {
        private boolean ArtificialStackFrames;
        final int ColorUtils;
        final Executor ColorUtilsCompanion;
        private final long CoroutineDebuggingKt;

        @Nullable
        final HostnameVerifier FlutterError;
        private final long ICustomTabsCallback;
        private final boolean ICustomTabsCallbackDefault;
        final int IsEnabledMessage;
        final ConnectionSpec IsEnabledMessageCompanion;
        final ScheduledExecutorService Messages_gKt;
        final int ToggleMessage;

        @Nullable
        final SSLSocketFactory ToggleMessageCompanion;
        final SocketFactory WakelockPlusApi;
        final boolean WakelockPlusApiCodec;
        final TransportTracer.Factory WakelockPlusApiCompanion;
        private final AtomicBackoff WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final ObjectPool<Executor> WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final boolean WakelockPlusApiCompanioncodec2;
        private final ObjectPool<ScheduledExecutorService> _CREATION;

        /* synthetic */ OkHttpTransportFactory(ObjectPool objectPool, ObjectPool objectPool2, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, ConnectionSpec connectionSpec, int i, boolean z, long j, long j2, int i2, boolean z2, int i3, TransportTracer.Factory factory) {
            this(objectPool, objectPool2, socketFactory, sSLSocketFactory, hostnameVerifier, connectionSpec, i, z, j, j2, i2, z2, i3, factory, false);
        }

        private OkHttpTransportFactory(ObjectPool<Executor> objectPool, ObjectPool<ScheduledExecutorService> objectPool2, @Nullable SocketFactory socketFactory, @Nullable SSLSocketFactory sSLSocketFactory, @Nullable HostnameVerifier hostnameVerifier, ConnectionSpec connectionSpec, int i, boolean z, long j, long j2, int i2, boolean z2, int i3, TransportTracer.Factory factory, boolean z3) {
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = objectPool;
            this.ColorUtilsCompanion = objectPool.ColorUtils();
            this._CREATION = objectPool2;
            this.Messages_gKt = objectPool2.ColorUtils();
            this.WakelockPlusApi = socketFactory;
            this.ToggleMessageCompanion = sSLSocketFactory;
            this.FlutterError = hostnameVerifier;
            this.IsEnabledMessageCompanion = connectionSpec;
            this.ToggleMessage = i;
            this.WakelockPlusApiCompanioncodec2 = z;
            this.CoroutineDebuggingKt = j;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = new AtomicBackoff("keepalive time nanos", j);
            this.ICustomTabsCallback = j2;
            this.ColorUtils = i2;
            this.ICustomTabsCallbackDefault = z2;
            this.IsEnabledMessage = i3;
            this.WakelockPlusApiCodec = false;
            this.WakelockPlusApiCompanion = (TransportTracer.Factory) Preconditions.checkNotNull(factory, "transportTracerFactory");
        }

        @Override // io.grpc.internal.ClientTransportFactory, java.io.Closeable, java.lang.AutoCloseable
        public final void close() {
            if (this.ArtificialStackFrames) {
                return;
            }
            this.ArtificialStackFrames = true;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtilsCompanion(this.ColorUtilsCompanion);
            this._CREATION.ColorUtilsCompanion(this.Messages_gKt);
        }

        @Override // io.grpc.internal.ClientTransportFactory
        public final ConnectionClientTransport IsEnabledMessage(SocketAddress socketAddress, ClientTransportFactory.ClientTransportOptions clientTransportOptions, ChannelLogger channelLogger) {
            if (this.ArtificialStackFrames) {
                throw new IllegalStateException("The transport factory is closed.");
            }
            AtomicBackoff atomicBackoff = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            final AtomicBackoff.State state = new AtomicBackoff.State(atomicBackoff, atomicBackoff.IsEnabledMessageCompanion.get(), (byte) 0);
            OkHttpClientTransport okHttpClientTransport = new OkHttpClientTransport(this, (InetSocketAddress) socketAddress, clientTransportOptions.FlutterError, clientTransportOptions.IsEnabledMessage, clientTransportOptions.IsEnabledMessageCompanion, clientTransportOptions.ColorUtils, new Runnable() { // from class: io.grpc.okhttp.OkHttpChannelBuilder.OkHttpTransportFactory.1
                @Override // java.lang.Runnable
                public void run() {
                    AtomicBackoff.State state2 = state;
                    long j = state2.IsEnabledMessageCompanion;
                    long jMax = Math.max(2 * j, j);
                    if (AtomicBackoff.this.IsEnabledMessageCompanion.compareAndSet(state2.IsEnabledMessageCompanion, jMax)) {
                        AtomicBackoff.IsEnabledMessage.log(Level.WARNING, "Increased {0} to {1}", new Object[]{AtomicBackoff.this.ColorUtilsCompanion, Long.valueOf(jMax)});
                    }
                }
            });
            if (this.WakelockPlusApiCompanioncodec2) {
                long j = state.IsEnabledMessageCompanion;
                long j2 = this.ICustomTabsCallback;
                boolean z = this.ICustomTabsCallbackDefault;
                okHttpClientTransport.WakelockPlusApiCompanion = true;
                okHttpClientTransport.WakelockPlusApi = j;
                okHttpClientTransport.Messages_gKt = j2;
                okHttpClientTransport.ToggleMessage = z;
            }
            return okHttpClientTransport;
        }

        @Override // io.grpc.internal.ClientTransportFactory
        public final ScheduledExecutorService IsEnabledMessage() {
            return this.Messages_gKt;
        }
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder, io.grpc.ManagedChannelBuilder
    public final /* synthetic */ ManagedChannelBuilder ColorUtils(long j, TimeUnit timeUnit) {
        Preconditions.checkArgument(j > 0, "keepalive time must be positive");
        long nanos = timeUnit.toNanos(j);
        this.ArtificialStackFrames = nanos;
        long jColorUtilsCompanion = KeepAliveManager.ColorUtilsCompanion(nanos);
        this.ArtificialStackFrames = jColorUtilsCompanion;
        if (jColorUtilsCompanion >= FlutterError) {
            this.ArtificialStackFrames = Long.MAX_VALUE;
        }
        return this;
    }

    @Override // io.grpc.internal.AbstractManagedChannelImplBuilder
    public final ManagedChannelBuilder<?> IsEnabledMessage() {
        return this.ICustomTabsCallback;
    }
}
