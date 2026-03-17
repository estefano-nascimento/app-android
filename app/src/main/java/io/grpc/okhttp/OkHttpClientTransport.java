package io.grpc.okhttp;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Stopwatch;
import com.google.common.base.Supplier;
import com.google.common.util.concurrent.SettableFuture;
import io.flutter.embedding.android.KeyboardMap;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Grpc;
import io.grpc.HttpConnectProxiedSocketAddress;
import io.grpc.InternalChannelz;
import io.grpc.InternalLogId;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.SecurityLevel;
import io.grpc.Status;
import io.grpc.StatusException;
import io.grpc.internal.ClientStream;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.GrpcAttributes;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.Http2Ping;
import io.grpc.internal.InUseStateAggregator;
import io.grpc.internal.KeepAliveManager;
import io.grpc.internal.ManagedClientTransport;
import io.grpc.internal.SerializingExecutor;
import io.grpc.internal.StatsTraceContext;
import io.grpc.internal.TransportTracer;
import io.grpc.okhttp.AsyncSink;
import io.grpc.okhttp.AsyncSink.LimitControlFramesWriter;
import io.grpc.okhttp.ExceptionHandlingFrameWriter;
import io.grpc.okhttp.OkHttpChannelBuilder;
import io.grpc.okhttp.OkHttpClientStream;
import io.grpc.okhttp.OkHttpFrameLogger;
import io.grpc.okhttp.OutboundFlowController;
import io.grpc.okhttp.internal.ConnectionSpec;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.FrameReader;
import io.grpc.okhttp.internal.framed.Header;
import io.grpc.okhttp.internal.framed.Http2;
import io.grpc.okhttp.internal.framed.Settings;
import io.grpc.okhttp.internal.framed.Variant;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.net.URI;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import okio.Buffer;
import okio.BufferedSource;
import okio.ByteString;
import okio.Okio;
import okio.Platform;
import okio.Source;
import okio.Timeout;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpClientTransport implements ConnectionClientTransport, ExceptionHandlingFrameWriter.TransportExceptionHandler, OutboundFlowController.Transport {
    private static final Logger CoroutineDebuggingKt;
    private static final Map<ErrorCode, Status> ICustomTabsCallback;
    int ArtificialStackFrames;
    SettableFuture<Void> ColorUtils;
    final InetSocketAddress ColorUtilsCompanion;
    final String FlutterError;
    final Map<Integer, OkHttpClientStream> ICustomTabsCallbackDefault;
    private boolean ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private ExceptionHandlingFrameWriter ICustomTabsCallback_Parcel;
    private final Executor ICustomTabsService;
    private int ICustomTabsServiceDefault;
    private HostnameVerifier ICustomTabsServiceStub;
    private KeepAliveManager ICustomTabsServiceStubProxy;
    private final int ICustomTabsService_Parcel;
    private ManagedClientTransport.Listener IEngagementSignalsCallback;
    private final InUseStateAggregator<OkHttpClientStream> IEngagementSignalsCallbackDefault;
    private final InternalLogId IEngagementSignalsCallbackStub;
    private final int IEngagementSignalsCallbackStubProxy;
    private int IEngagementSignalsCallback_Parcel;
    private final Runnable INotificationSideChannel;
    private final boolean INotificationSideChannelDefault;
    private final int IPostMessageService;
    private final Object IPostMessageServiceDefault;
    private OutboundFlowController IPostMessageServiceStub;
    private final Random IPostMessageServiceStubProxy;
    private InternalChannelz.Security IPostMessageService_Parcel;
    private Http2Ping ITrustedWebActivityCallback;
    private final ScheduledExecutorService ITrustedWebActivityCallbackDefault;
    private final SocketFactory ITrustedWebActivityCallbackStub;
    private final Supplier<Stopwatch> ITrustedWebActivityCallbackStubProxy;
    private final SerializingExecutor ITrustedWebActivityCallback_Parcel;
    private Socket ITrustedWebActivityService;
    private boolean ITrustedWebActivityServiceDefault;
    private final Variant ITrustedWebActivityServiceStub;
    private final TransportTracer ITrustedWebActivityServiceStubProxy;
    private final String ITrustedWebActivityService_Parcel;
    Runnable IsEnabledMessage;
    Attributes IsEnabledMessageCompanion;
    long Messages_gKt;
    boolean ToggleMessage;
    Status ToggleMessageCompanion;
    long WakelockPlusApi;
    final Deque<OkHttpClientStream> WakelockPlusApiCodec;
    boolean WakelockPlusApiCompanion;

    @Nullable
    final HttpConnectProxiedSocketAddress WakelockPlusApiCompanionExternalSyntheticLambda0;
    SSLSocketFactory WakelockPlusApiCompanionExternalSyntheticLambda1;
    int WakelockPlusApiCompanioncodec2;
    private final ConnectionSpec _BOUNDARY;
    private ClientFrameHandler _CREATION;

    static /* synthetic */ Http2Ping CoroutineDebuggingKt(OkHttpClientTransport okHttpClientTransport) {
        okHttpClientTransport.ITrustedWebActivityCallback = null;
        return null;
    }

    static /* synthetic */ int IsEnabledMessage(OkHttpClientTransport okHttpClientTransport, int i) {
        int i2 = okHttpClientTransport.ICustomTabsServiceDefault + i;
        okHttpClientTransport.ICustomTabsServiceDefault = i2;
        return i2;
    }

    static /* synthetic */ int WakelockPlusApiCompanioncodec2(OkHttpClientTransport okHttpClientTransport) {
        okHttpClientTransport.ICustomTabsServiceDefault = 0;
        return 0;
    }

    @Override // io.grpc.internal.ClientTransport
    public final /* synthetic */ ClientStream ColorUtilsCompanion(MethodDescriptor methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
        return IsEnabledMessage((MethodDescriptor<?, ?>) methodDescriptor, metadata, callOptions, clientStreamTracerArr);
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpClientTransport$1 */
    class AnonymousClass1 extends InUseStateAggregator<OkHttpClientStream> {
        AnonymousClass1() {
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public final void IsEnabledMessage() {
            OkHttpClientTransport.this.IEngagementSignalsCallback.IsEnabledMessageCompanion(true);
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public final void ColorUtils() {
            OkHttpClientTransport.this.IEngagementSignalsCallback.IsEnabledMessageCompanion(false);
        }
    }

    public OkHttpClientTransport(OkHttpChannelBuilder.OkHttpTransportFactory okHttpTransportFactory, InetSocketAddress inetSocketAddress, String str, @Nullable String str2, Attributes attributes, @Nullable HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress, Runnable runnable) {
        this(okHttpTransportFactory, inetSocketAddress, str, str2, attributes, GrpcUtil.WakelockPlusApiCodec, new Http2(), httpConnectProxiedSocketAddress, runnable);
    }

    private OkHttpClientTransport(OkHttpChannelBuilder.OkHttpTransportFactory okHttpTransportFactory, InetSocketAddress inetSocketAddress, String str, @Nullable String str2, Attributes attributes, Supplier<Stopwatch> supplier, Variant variant, @Nullable HttpConnectProxiedSocketAddress httpConnectProxiedSocketAddress, Runnable runnable) {
        this.IPostMessageServiceStubProxy = new Random();
        Object obj = new Object();
        this.IPostMessageServiceDefault = obj;
        this.ICustomTabsCallbackDefault = new HashMap();
        this.ArtificialStackFrames = 0;
        this.WakelockPlusApiCodec = new LinkedList();
        this.IEngagementSignalsCallbackDefault = new InUseStateAggregator<OkHttpClientStream>() { // from class: io.grpc.okhttp.OkHttpClientTransport.1
            AnonymousClass1() {
            }

            @Override // io.grpc.internal.InUseStateAggregator
            public final void IsEnabledMessage() {
                OkHttpClientTransport.this.IEngagementSignalsCallback.IsEnabledMessageCompanion(true);
            }

            @Override // io.grpc.internal.InUseStateAggregator
            public final void ColorUtils() {
                OkHttpClientTransport.this.IEngagementSignalsCallback.IsEnabledMessageCompanion(false);
            }
        };
        this.WakelockPlusApiCompanioncodec2 = 30000;
        this.ColorUtilsCompanion = (InetSocketAddress) Preconditions.checkNotNull(inetSocketAddress, "address");
        this.FlutterError = str;
        this.IPostMessageService = okHttpTransportFactory.ToggleMessage;
        this.ICustomTabsService_Parcel = okHttpTransportFactory.ColorUtils;
        this.ICustomTabsService = (Executor) Preconditions.checkNotNull(okHttpTransportFactory.ColorUtilsCompanion, "executor");
        this.ITrustedWebActivityCallback_Parcel = new SerializingExecutor(okHttpTransportFactory.ColorUtilsCompanion);
        this.ITrustedWebActivityCallbackDefault = (ScheduledExecutorService) Preconditions.checkNotNull(okHttpTransportFactory.Messages_gKt, "scheduledExecutorService");
        this.IEngagementSignalsCallback_Parcel = 3;
        this.ITrustedWebActivityCallbackStub = okHttpTransportFactory.WakelockPlusApi == null ? SocketFactory.getDefault() : okHttpTransportFactory.WakelockPlusApi;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = okHttpTransportFactory.ToggleMessageCompanion;
        this.ICustomTabsServiceStub = okHttpTransportFactory.FlutterError;
        this._BOUNDARY = (ConnectionSpec) Preconditions.checkNotNull(okHttpTransportFactory.IsEnabledMessageCompanion, "connectionSpec");
        this.ITrustedWebActivityCallbackStubProxy = (Supplier) Preconditions.checkNotNull(supplier, "stopwatchFactory");
        this.ITrustedWebActivityServiceStub = (Variant) Preconditions.checkNotNull(variant, "variant");
        this.ITrustedWebActivityService_Parcel = GrpcUtil.FlutterError("okhttp", str2);
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = httpConnectProxiedSocketAddress;
        this.INotificationSideChannel = (Runnable) Preconditions.checkNotNull(runnable, "tooManyPingsRunnable");
        this.IEngagementSignalsCallbackStubProxy = okHttpTransportFactory.IsEnabledMessage;
        TransportTracer transportTracer = new TransportTracer(okHttpTransportFactory.WakelockPlusApiCompanion.FlutterError, (byte) 0);
        this.ITrustedWebActivityServiceStubProxy = transportTracer;
        this.IEngagementSignalsCallbackStub = InternalLogId.ColorUtils(getClass(), inetSocketAddress.toString());
        this.IsEnabledMessageCompanion = Attributes.ColorUtils().ColorUtilsCompanion(GrpcAttributes.IsEnabledMessage, attributes).IsEnabledMessage();
        this.INotificationSideChannelDefault = okHttpTransportFactory.WakelockPlusApiCodec;
        synchronized (obj) {
            transportTracer.IsEnabledMessage = (TransportTracer.FlowControlReader) Preconditions.checkNotNull(new TransportTracer.FlowControlReader() { // from class: io.grpc.okhttp.OkHttpClientTransport.2
                AnonymousClass2() {
                }
            });
        }
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpClientTransport$2 */
    class AnonymousClass2 implements TransportTracer.FlowControlReader {
        AnonymousClass2() {
        }
    }

    @Override // io.grpc.internal.ClientTransport
    public final void ColorUtils(ClientTransport.PingCallback pingCallback, Executor executor) {
        long jNextLong;
        Runnable runnableIsEnabledMessage;
        synchronized (this.IPostMessageServiceDefault) {
            boolean z = true;
            Preconditions.checkState(this.ICustomTabsCallback_Parcel != null);
            if (this.ITrustedWebActivityServiceDefault) {
                Http2Ping.FlutterError(pingCallback, executor, IsEnabledMessage());
                return;
            }
            Http2Ping http2Ping = this.ITrustedWebActivityCallback;
            if (http2Ping != null) {
                jNextLong = 0;
                z = false;
            } else {
                jNextLong = this.IPostMessageServiceStubProxy.nextLong();
                Stopwatch stopwatch = this.ITrustedWebActivityCallbackStubProxy.get();
                stopwatch.start();
                Http2Ping http2Ping2 = new Http2Ping(jNextLong, stopwatch);
                this.ITrustedWebActivityCallback = http2Ping2;
                this.ITrustedWebActivityServiceStubProxy.IsEnabledMessageCompanion++;
                http2Ping = http2Ping2;
            }
            if (z) {
                this.ICustomTabsCallback_Parcel.IsEnabledMessage(false, (int) (jNextLong >>> 32), (int) jNextLong);
            }
            synchronized (http2Ping) {
                if (!http2Ping.ColorUtils) {
                    http2Ping.IsEnabledMessageCompanion.put(pingCallback, executor);
                    return;
                }
                Throwable th = http2Ping.ColorUtilsCompanion;
                if (th != null) {
                    runnableIsEnabledMessage = Http2Ping.FlutterError(pingCallback, th);
                } else {
                    runnableIsEnabledMessage = Http2Ping.IsEnabledMessage(pingCallback, http2Ping.IsEnabledMessage);
                }
                Http2Ping.ColorUtilsCompanion(executor, runnableIsEnabledMessage);
            }
        }
    }

    private OkHttpClientStream IsEnabledMessage(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) throws Throwable {
        Object obj;
        Preconditions.checkNotNull(methodDescriptor, "method");
        Preconditions.checkNotNull(metadata, "headers");
        StatsTraceContext statsTraceContextColorUtilsCompanion = StatsTraceContext.ColorUtilsCompanion(clientStreamTracerArr);
        Object obj2 = this.IPostMessageServiceDefault;
        synchronized (obj2) {
            try {
                obj = obj2;
                try {
                    OkHttpClientStream okHttpClientStream = new OkHttpClientStream(methodDescriptor, metadata, this.ICustomTabsCallback_Parcel, this, this.IPostMessageServiceStub, this.IPostMessageServiceDefault, this.IPostMessageService, this.ICustomTabsService_Parcel, this.FlutterError, this.ITrustedWebActivityService_Parcel, statsTraceContextColorUtilsCompanion, this.ITrustedWebActivityServiceStubProxy, callOptions, this.INotificationSideChannelDefault);
                    return okHttpClientStream;
                } catch (Throwable th) {
                    th = th;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                obj = obj2;
            }
        }
    }

    public boolean FlutterError() {
        boolean z = false;
        while (!this.WakelockPlusApiCodec.isEmpty() && this.ICustomTabsCallbackDefault.size() < this.ArtificialStackFrames) {
            FlutterError(this.WakelockPlusApiCodec.poll());
            z = true;
        }
        return z;
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final Runnable IsEnabledMessageCompanion(ManagedClientTransport.Listener listener) {
        this.IEngagementSignalsCallback = (ManagedClientTransport.Listener) Preconditions.checkNotNull(listener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.WakelockPlusApiCompanion) {
            KeepAliveManager keepAliveManager = new KeepAliveManager(new KeepAliveManager.ClientKeepAlivePinger(this), this.ITrustedWebActivityCallbackDefault, this.WakelockPlusApi, this.Messages_gKt, this.ToggleMessage);
            this.ICustomTabsServiceStubProxy = keepAliveManager;
            synchronized (keepAliveManager) {
                if (keepAliveManager.ColorUtilsCompanion) {
                    keepAliveManager.ColorUtilsCompanion();
                }
            }
        }
        AsyncSink asyncSinkFlutterError = AsyncSink.FlutterError(this.ITrustedWebActivityCallback_Parcel, this);
        AsyncSink.LimitControlFramesWriter limitControlFramesWriter = asyncSinkFlutterError.new LimitControlFramesWriter(this.ITrustedWebActivityServiceStub.ColorUtilsCompanion(Okio.FlutterError(asyncSinkFlutterError), true));
        synchronized (this.IPostMessageServiceDefault) {
            ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = new ExceptionHandlingFrameWriter(this, limitControlFramesWriter);
            this.ICustomTabsCallback_Parcel = exceptionHandlingFrameWriter;
            this.IPostMessageServiceStub = new OutboundFlowController(this, exceptionHandlingFrameWriter);
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        this.ITrustedWebActivityCallback_Parcel.execute(new Runnable() { // from class: io.grpc.okhttp.OkHttpClientTransport.3
            final /* synthetic */ AsyncSink IsEnabledMessage;
            final /* synthetic */ CountDownLatch IsEnabledMessageCompanion;

            AnonymousClass3(CountDownLatch countDownLatch2, AsyncSink asyncSinkFlutterError2) {
                countDownLatch = countDownLatch2;
                asyncSink = asyncSinkFlutterError2;
            }

            /* JADX WARN: Type inference fix 'apply assigned field type' failed
            java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
            	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
            	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
            	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
            	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
             */
            @Override // java.lang.Runnable
            public void run() {
                OkHttpClientTransport okHttpClientTransport;
                ClientFrameHandler clientFrameHandler;
                Socket socketIsEnabledMessage;
                SSLSession session;
                Socket socket;
                int port;
                try {
                    countDownLatch.await();
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                }
                BufferedSource bufferedSourceIsEnabledMessage = Okio.IsEnabledMessage(new Source() { // from class: io.grpc.okhttp.OkHttpClientTransport.3.1
                    @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                    public void close() {
                    }

                    @Override // okio.Source
                    public long read(Buffer buffer, long j) {
                        return -1L;
                    }

                    AnonymousClass1() {
                    }

                    @Override // okio.Source
                    /* JADX INFO: renamed from: timeout */
                    public Timeout getIsEnabledMessageCompanion() {
                        return Timeout.NONE;
                    }
                });
                try {
                    try {
                        if (OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                            socketIsEnabledMessage = OkHttpClientTransport.this.ITrustedWebActivityCallbackStub.createSocket(OkHttpClientTransport.this.ColorUtilsCompanion.getAddress(), OkHttpClientTransport.this.ColorUtilsCompanion.getPort());
                        } else if (OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils instanceof InetSocketAddress) {
                            OkHttpClientTransport okHttpClientTransport2 = OkHttpClientTransport.this;
                            socketIsEnabledMessage = okHttpClientTransport2.IsEnabledMessage(okHttpClientTransport2.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError, (InetSocketAddress) OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils, OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage, OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion);
                        } else {
                            Status status = Status.WakelockPlusApi;
                            StringBuilder sb = new StringBuilder("Unsupported SocketAddress implementation ");
                            sb.append(OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.getClass());
                            String string = sb.toString();
                            if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                                status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
                            }
                            throw new StatusException(status);
                        }
                        Socket socket2 = socketIsEnabledMessage;
                        if (OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                            SSLSocketFactory sSLSocketFactory = OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                            HostnameVerifier hostnameVerifier = OkHttpClientTransport.this.ICustomTabsServiceStub;
                            OkHttpClientTransport okHttpClientTransport3 = OkHttpClientTransport.this;
                            URI uriColorUtils = GrpcUtil.ColorUtils(okHttpClientTransport3.FlutterError);
                            String host = uriColorUtils.getHost() != null ? uriColorUtils.getHost() : okHttpClientTransport3.FlutterError;
                            OkHttpClientTransport okHttpClientTransport4 = OkHttpClientTransport.this;
                            URI uriColorUtils2 = GrpcUtil.ColorUtils(okHttpClientTransport4.FlutterError);
                            if (uriColorUtils2.getPort() != -1) {
                                port = uriColorUtils2.getPort();
                            } else {
                                port = okHttpClientTransport4.ColorUtilsCompanion.getPort();
                            }
                            SSLSocket sSLSocketIsEnabledMessageCompanion = OkHttpTlsUpgrader.IsEnabledMessageCompanion(sSLSocketFactory, hostnameVerifier, socket2, host, port, OkHttpClientTransport.this._BOUNDARY);
                            session = sSLSocketIsEnabledMessageCompanion.getSession();
                            socket = sSLSocketIsEnabledMessageCompanion;
                        } else {
                            session = null;
                            socket = socket2;
                        }
                        socket.setTcpNoDelay(true);
                        BufferedSource bufferedSourceIsEnabledMessage2 = Okio.IsEnabledMessage(Okio.ColorUtilsCompanion(socket));
                        asyncSink.ColorUtilsCompanion(Okio.FlutterError(socket), socket);
                        OkHttpClientTransport okHttpClientTransport5 = OkHttpClientTransport.this;
                        okHttpClientTransport5.IsEnabledMessageCompanion = new Attributes.Builder(okHttpClientTransport5.IsEnabledMessageCompanion, (byte) 0).ColorUtilsCompanion(Grpc.IsEnabledMessageCompanion, socket.getRemoteSocketAddress()).ColorUtilsCompanion(Grpc.IsEnabledMessage, socket.getLocalSocketAddress()).ColorUtilsCompanion(Grpc.ColorUtilsCompanion, session).ColorUtilsCompanion(GrpcAttributes.ColorUtilsCompanion, session == null ? SecurityLevel.NONE : SecurityLevel.PRIVACY_AND_INTEGRITY).IsEnabledMessage();
                        OkHttpClientTransport okHttpClientTransport6 = OkHttpClientTransport.this;
                        okHttpClientTransport6._CREATION = okHttpClientTransport6.new ClientFrameHandler(okHttpClientTransport6.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage2, true));
                        synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                            OkHttpClientTransport.this.ITrustedWebActivityService = (Socket) Preconditions.checkNotNull(socket, "socket");
                            if (session != null) {
                                OkHttpClientTransport.this.IPostMessageService_Parcel = new InternalChannelz.Security(new InternalChannelz.Tls(session));
                            }
                        }
                    } catch (StatusException e) {
                        OkHttpClientTransport.this.IsEnabledMessageCompanion(0, ErrorCode.INTERNAL_ERROR, e.ColorUtils);
                        okHttpClientTransport = OkHttpClientTransport.this;
                        clientFrameHandler = okHttpClientTransport.new ClientFrameHandler(okHttpClientTransport.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage, true));
                        okHttpClientTransport._CREATION = clientFrameHandler;
                    } catch (Exception e2) {
                        OkHttpClientTransport.this.ColorUtilsCompanion(e2);
                        okHttpClientTransport = OkHttpClientTransport.this;
                        clientFrameHandler = okHttpClientTransport.new ClientFrameHandler(okHttpClientTransport.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage, true));
                        okHttpClientTransport._CREATION = clientFrameHandler;
                    }
                } catch (Throwable th) {
                    OkHttpClientTransport okHttpClientTransport7 = OkHttpClientTransport.this;
                    okHttpClientTransport7._CREATION = okHttpClientTransport7.new ClientFrameHandler(okHttpClientTransport7.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage, true));
                    throw th;
                }
            }

            /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpClientTransport$3$1 */
            class AnonymousClass1 implements Source {
                @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // okio.Source
                public long read(Buffer buffer, long j) {
                    return -1L;
                }

                AnonymousClass1() {
                }

                @Override // okio.Source
                /* JADX INFO: renamed from: timeout */
                public Timeout getIsEnabledMessageCompanion() {
                    return Timeout.NONE;
                }
            }
        });
        try {
            synchronized (this.IPostMessageServiceDefault) {
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter2 = this.ICustomTabsCallback_Parcel;
                try {
                    exceptionHandlingFrameWriter2.FlutterError.ColorUtilsCompanion();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter2.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
                Settings settings = new Settings();
                OkHttpSettingsUtil.ColorUtilsCompanion(settings, 7, this.ICustomTabsService_Parcel);
                this.ICustomTabsCallback_Parcel.IsEnabledMessageCompanion(settings);
                if (this.ICustomTabsService_Parcel > 65535) {
                    this.ICustomTabsCallback_Parcel.ColorUtils(0, r1 - 65535);
                }
            }
            countDownLatch2.countDown();
            this.ITrustedWebActivityCallback_Parcel.execute(new Runnable() { // from class: io.grpc.okhttp.OkHttpClientTransport.4
                AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (OkHttpClientTransport.this.IsEnabledMessage != null) {
                        OkHttpClientTransport.this.IsEnabledMessage.run();
                    }
                    OkHttpClientTransport.this.ICustomTabsService.execute(OkHttpClientTransport.this._CREATION);
                    synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                        OkHttpClientTransport.this.ArtificialStackFrames = Integer.MAX_VALUE;
                        OkHttpClientTransport.this.FlutterError();
                    }
                    if (OkHttpClientTransport.this.ColorUtils != null) {
                        OkHttpClientTransport.this.ColorUtils.set(null);
                    }
                }
            });
            return null;
        } catch (Throwable th) {
            countDownLatch2.countDown();
            throw th;
        }
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpClientTransport$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ AsyncSink IsEnabledMessage;
        final /* synthetic */ CountDownLatch IsEnabledMessageCompanion;

        AnonymousClass3(CountDownLatch countDownLatch2, AsyncSink asyncSinkFlutterError2) {
            countDownLatch = countDownLatch2;
            asyncSink = asyncSinkFlutterError2;
        }

        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        @Override // java.lang.Runnable
        public void run() {
            OkHttpClientTransport okHttpClientTransport;
            ClientFrameHandler clientFrameHandler;
            Socket socketIsEnabledMessage;
            SSLSession session;
            Socket socket;
            int port;
            try {
                countDownLatch.await();
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
            BufferedSource bufferedSourceIsEnabledMessage = Okio.IsEnabledMessage(new Source() { // from class: io.grpc.okhttp.OkHttpClientTransport.3.1
                @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
                public void close() {
                }

                @Override // okio.Source
                public long read(Buffer buffer, long j) {
                    return -1L;
                }

                AnonymousClass1() {
                }

                @Override // okio.Source
                /* JADX INFO: renamed from: timeout */
                public Timeout getIsEnabledMessageCompanion() {
                    return Timeout.NONE;
                }
            });
            try {
                try {
                    if (OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0 == null) {
                        socketIsEnabledMessage = OkHttpClientTransport.this.ITrustedWebActivityCallbackStub.createSocket(OkHttpClientTransport.this.ColorUtilsCompanion.getAddress(), OkHttpClientTransport.this.ColorUtilsCompanion.getPort());
                    } else if (OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils instanceof InetSocketAddress) {
                        OkHttpClientTransport okHttpClientTransport2 = OkHttpClientTransport.this;
                        socketIsEnabledMessage = okHttpClientTransport2.IsEnabledMessage(okHttpClientTransport2.WakelockPlusApiCompanionExternalSyntheticLambda0.FlutterError, (InetSocketAddress) OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils, OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage, OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion);
                    } else {
                        Status status = Status.WakelockPlusApi;
                        StringBuilder sb = new StringBuilder("Unsupported SocketAddress implementation ");
                        sb.append(OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.getClass());
                        String string = sb.toString();
                        if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                            status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
                        }
                        throw new StatusException(status);
                    }
                    Socket socket2 = socketIsEnabledMessage;
                    if (OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda1 != null) {
                        SSLSocketFactory sSLSocketFactory = OkHttpClientTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                        HostnameVerifier hostnameVerifier = OkHttpClientTransport.this.ICustomTabsServiceStub;
                        OkHttpClientTransport okHttpClientTransport3 = OkHttpClientTransport.this;
                        URI uriColorUtils = GrpcUtil.ColorUtils(okHttpClientTransport3.FlutterError);
                        String host = uriColorUtils.getHost() != null ? uriColorUtils.getHost() : okHttpClientTransport3.FlutterError;
                        OkHttpClientTransport okHttpClientTransport4 = OkHttpClientTransport.this;
                        URI uriColorUtils2 = GrpcUtil.ColorUtils(okHttpClientTransport4.FlutterError);
                        if (uriColorUtils2.getPort() != -1) {
                            port = uriColorUtils2.getPort();
                        } else {
                            port = okHttpClientTransport4.ColorUtilsCompanion.getPort();
                        }
                        SSLSocket sSLSocketIsEnabledMessageCompanion = OkHttpTlsUpgrader.IsEnabledMessageCompanion(sSLSocketFactory, hostnameVerifier, socket2, host, port, OkHttpClientTransport.this._BOUNDARY);
                        session = sSLSocketIsEnabledMessageCompanion.getSession();
                        socket = sSLSocketIsEnabledMessageCompanion;
                    } else {
                        session = null;
                        socket = socket2;
                    }
                    socket.setTcpNoDelay(true);
                    BufferedSource bufferedSourceIsEnabledMessage2 = Okio.IsEnabledMessage(Okio.ColorUtilsCompanion(socket));
                    asyncSink.ColorUtilsCompanion(Okio.FlutterError(socket), socket);
                    OkHttpClientTransport okHttpClientTransport5 = OkHttpClientTransport.this;
                    okHttpClientTransport5.IsEnabledMessageCompanion = new Attributes.Builder(okHttpClientTransport5.IsEnabledMessageCompanion, (byte) 0).ColorUtilsCompanion(Grpc.IsEnabledMessageCompanion, socket.getRemoteSocketAddress()).ColorUtilsCompanion(Grpc.IsEnabledMessage, socket.getLocalSocketAddress()).ColorUtilsCompanion(Grpc.ColorUtilsCompanion, session).ColorUtilsCompanion(GrpcAttributes.ColorUtilsCompanion, session == null ? SecurityLevel.NONE : SecurityLevel.PRIVACY_AND_INTEGRITY).IsEnabledMessage();
                    OkHttpClientTransport okHttpClientTransport6 = OkHttpClientTransport.this;
                    okHttpClientTransport6._CREATION = okHttpClientTransport6.new ClientFrameHandler(okHttpClientTransport6.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage2, true));
                    synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                        OkHttpClientTransport.this.ITrustedWebActivityService = (Socket) Preconditions.checkNotNull(socket, "socket");
                        if (session != null) {
                            OkHttpClientTransport.this.IPostMessageService_Parcel = new InternalChannelz.Security(new InternalChannelz.Tls(session));
                        }
                    }
                } catch (StatusException e) {
                    OkHttpClientTransport.this.IsEnabledMessageCompanion(0, ErrorCode.INTERNAL_ERROR, e.ColorUtils);
                    okHttpClientTransport = OkHttpClientTransport.this;
                    clientFrameHandler = okHttpClientTransport.new ClientFrameHandler(okHttpClientTransport.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage, true));
                    okHttpClientTransport._CREATION = clientFrameHandler;
                } catch (Exception e2) {
                    OkHttpClientTransport.this.ColorUtilsCompanion(e2);
                    okHttpClientTransport = OkHttpClientTransport.this;
                    clientFrameHandler = okHttpClientTransport.new ClientFrameHandler(okHttpClientTransport.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage, true));
                    okHttpClientTransport._CREATION = clientFrameHandler;
                }
            } catch (Throwable th) {
                OkHttpClientTransport okHttpClientTransport7 = OkHttpClientTransport.this;
                okHttpClientTransport7._CREATION = okHttpClientTransport7.new ClientFrameHandler(okHttpClientTransport7.ITrustedWebActivityServiceStub.FlutterError(bufferedSourceIsEnabledMessage, true));
                throw th;
            }
        }

        /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpClientTransport$3$1 */
        class AnonymousClass1 implements Source {
            @Override // okio.Source, java.io.Closeable, java.lang.AutoCloseable
            public void close() {
            }

            @Override // okio.Source
            public long read(Buffer buffer, long j) {
                return -1L;
            }

            AnonymousClass1() {
            }

            @Override // okio.Source
            /* JADX INFO: renamed from: timeout */
            public Timeout getIsEnabledMessageCompanion() {
                return Timeout.NONE;
            }
        }
    }

    /* JADX INFO: renamed from: io.grpc.okhttp.OkHttpClientTransport$4 */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (OkHttpClientTransport.this.IsEnabledMessage != null) {
                OkHttpClientTransport.this.IsEnabledMessage.run();
            }
            OkHttpClientTransport.this.ICustomTabsService.execute(OkHttpClientTransport.this._CREATION);
            synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                OkHttpClientTransport.this.ArtificialStackFrames = Integer.MAX_VALUE;
                OkHttpClientTransport.this.FlutterError();
            }
            if (OkHttpClientTransport.this.ColorUtils != null) {
                OkHttpClientTransport.this.ColorUtils.set(null);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:137:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x010d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.net.Socket IsEnabledMessage(java.net.InetSocketAddress r17, java.net.InetSocketAddress r18, java.lang.String r19, java.lang.String r20) throws io.grpc.StatusException {
        /*
            Method dump skipped, instruction units count: 556
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.OkHttpClientTransport.IsEnabledMessage(java.net.InetSocketAddress, java.net.InetSocketAddress, java.lang.String, java.lang.String):java.net.Socket");
    }

    private static String IsEnabledMessage(Source source) throws IOException {
        Buffer buffer = new Buffer();
        while (source.read(buffer, 1L) != -1) {
            if (buffer.IsEnabledMessageCompanion(buffer.size - 1) == 10) {
                return buffer.FlutterError(Long.MAX_VALUE);
            }
        }
        StringBuilder sb = new StringBuilder("\\n not found: ");
        sb.append(buffer.ColorUtils(buffer.size).FlutterError());
        throw new EOFException(sb.toString());
    }

    public String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.IEngagementSignalsCallbackStub.ColorUtils).add("address", this.ColorUtilsCompanion).toString();
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void IsEnabledMessage(Status status) {
        synchronized (this.IPostMessageServiceDefault) {
            if (this.ToggleMessageCompanion != null) {
                return;
            }
            this.ToggleMessageCompanion = status;
            this.IEngagementSignalsCallback.IsEnabledMessageCompanion(status);
            Messages_gKt();
        }
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void FlutterError(Status status) {
        IsEnabledMessage(status);
        synchronized (this.IPostMessageServiceDefault) {
            Iterator<Map.Entry<Integer, OkHttpClientStream>> it = this.ICustomTabsCallbackDefault.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Integer, OkHttpClientStream> next = it.next();
                it.remove();
                next.getValue().IsEnabledMessageCompanion.IsEnabledMessage(status, false, new Metadata());
                ColorUtils(next.getValue());
            }
            for (OkHttpClientStream okHttpClientStream : this.WakelockPlusApiCodec) {
                okHttpClientStream.IsEnabledMessageCompanion.FlutterError(status, ClientStreamListener.RpcProgress.MISCARRIED, true, new Metadata());
                ColorUtils(okHttpClientStream);
            }
            this.WakelockPlusApiCodec.clear();
            Messages_gKt();
        }
    }

    @Override // io.grpc.okhttp.OutboundFlowController.Transport
    public final OutboundFlowController.StreamState[] IsEnabledMessageCompanion() {
        OutboundFlowController.StreamState[] streamStateArr;
        synchronized (this.IPostMessageServiceDefault) {
            streamStateArr = new OutboundFlowController.StreamState[this.ICustomTabsCallbackDefault.size()];
            Iterator<OkHttpClientStream> it = this.ICustomTabsCallbackDefault.values().iterator();
            int i = 0;
            while (it.hasNext()) {
                streamStateArr[i] = it.next().IsEnabledMessageCompanion.ColorUtils();
                i++;
            }
        }
        return streamStateArr;
    }

    @Override // io.grpc.okhttp.ExceptionHandlingFrameWriter.TransportExceptionHandler
    public final void ColorUtilsCompanion(Throwable th) {
        Preconditions.checkNotNull(th, "failureCause");
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsCallback, th)) {
            status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
        }
        IsEnabledMessageCompanion(0, ErrorCode.INTERNAL_ERROR, status);
    }

    public void IsEnabledMessageCompanion(int i, ErrorCode errorCode, Status status) {
        synchronized (this.IPostMessageServiceDefault) {
            if (this.ToggleMessageCompanion == null) {
                this.ToggleMessageCompanion = status;
                this.IEngagementSignalsCallback.IsEnabledMessageCompanion(status);
            }
            if (errorCode != null && !this.ICustomTabsCallbackStubProxy) {
                this.ICustomTabsCallbackStubProxy = true;
                this.ICustomTabsCallback_Parcel.IsEnabledMessage(0, errorCode, new byte[0]);
            }
            Iterator<Map.Entry<Integer, OkHttpClientStream>> it = this.ICustomTabsCallbackDefault.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry<Integer, OkHttpClientStream> next = it.next();
                if (next.getKey().intValue() > i) {
                    it.remove();
                    next.getValue().IsEnabledMessageCompanion.FlutterError(status, ClientStreamListener.RpcProgress.REFUSED, false, new Metadata());
                    ColorUtils(next.getValue());
                }
            }
            for (OkHttpClientStream okHttpClientStream : this.WakelockPlusApiCodec) {
                okHttpClientStream.IsEnabledMessageCompanion.FlutterError(status, ClientStreamListener.RpcProgress.MISCARRIED, true, new Metadata());
                ColorUtils(okHttpClientStream);
            }
            this.WakelockPlusApiCodec.clear();
            Messages_gKt();
        }
    }

    final void ColorUtilsCompanion(int i, @Nullable Status status, ClientStreamListener.RpcProgress rpcProgress, boolean z, @Nullable ErrorCode errorCode, @Nullable Metadata metadata) {
        synchronized (this.IPostMessageServiceDefault) {
            OkHttpClientStream okHttpClientStreamRemove = this.ICustomTabsCallbackDefault.remove(Integer.valueOf(i));
            if (okHttpClientStreamRemove != null) {
                if (errorCode != null) {
                    this.ICustomTabsCallback_Parcel.FlutterError(i, ErrorCode.CANCEL);
                }
                if (status != null) {
                    OkHttpClientStream.TransportState transportState = okHttpClientStreamRemove.IsEnabledMessageCompanion;
                    if (metadata == null) {
                        metadata = new Metadata();
                    }
                    transportState.FlutterError(status, rpcProgress, z, metadata);
                }
                if (!FlutterError()) {
                    Messages_gKt();
                    ColorUtils(okHttpClientStreamRemove);
                }
            }
        }
    }

    private void Messages_gKt() {
        if (this.ToggleMessageCompanion == null || !this.ICustomTabsCallbackDefault.isEmpty() || !this.WakelockPlusApiCodec.isEmpty() || this.ITrustedWebActivityServiceDefault) {
            return;
        }
        this.ITrustedWebActivityServiceDefault = true;
        KeepAliveManager keepAliveManager = this.ICustomTabsServiceStubProxy;
        if (keepAliveManager != null) {
            keepAliveManager.ColorUtils();
        }
        Http2Ping http2Ping = this.ITrustedWebActivityCallback;
        if (http2Ping != null) {
            http2Ping.ColorUtils(IsEnabledMessage());
            this.ITrustedWebActivityCallback = null;
        }
        if (!this.ICustomTabsCallbackStubProxy) {
            this.ICustomTabsCallbackStubProxy = true;
            this.ICustomTabsCallback_Parcel.IsEnabledMessage(0, ErrorCode.NO_ERROR, new byte[0]);
        }
        this.ICustomTabsCallback_Parcel.close();
    }

    final void ColorUtils(OkHttpClientStream okHttpClientStream) {
        if (this.ICustomTabsCallbackStub && this.WakelockPlusApiCodec.isEmpty() && this.ICustomTabsCallbackDefault.isEmpty()) {
            this.ICustomTabsCallbackStub = false;
            KeepAliveManager keepAliveManager = this.ICustomTabsServiceStubProxy;
            if (keepAliveManager != null) {
                synchronized (keepAliveManager) {
                    if (!keepAliveManager.ColorUtilsCompanion) {
                        if (keepAliveManager.ColorUtils == KeepAliveManager.State.PING_SCHEDULED || keepAliveManager.ColorUtils == KeepAliveManager.State.PING_DELAYED) {
                            keepAliveManager.ColorUtils = KeepAliveManager.State.IDLE;
                        }
                        if (keepAliveManager.ColorUtils == KeepAliveManager.State.PING_SENT) {
                            keepAliveManager.ColorUtils = KeepAliveManager.State.IDLE_AND_PING_SENT;
                        }
                    }
                }
            }
        }
        if (okHttpClientStream.ColorUtils) {
            this.IEngagementSignalsCallbackDefault.IsEnabledMessageCompanion(okHttpClientStream, false);
        }
    }

    void IsEnabledMessageCompanion(OkHttpClientStream okHttpClientStream) {
        if (!this.ICustomTabsCallbackStub) {
            this.ICustomTabsCallbackStub = true;
            KeepAliveManager keepAliveManager = this.ICustomTabsServiceStubProxy;
            if (keepAliveManager != null) {
                keepAliveManager.ColorUtilsCompanion();
            }
        }
        if (okHttpClientStream.ColorUtils) {
            this.IEngagementSignalsCallbackDefault.IsEnabledMessageCompanion(okHttpClientStream, true);
        }
    }

    private Throwable IsEnabledMessage() {
        synchronized (this.IPostMessageServiceDefault) {
            Status status = this.ToggleMessageCompanion;
            if (status == null) {
                Status status2 = Status.CoroutineDebuggingKt;
                if (!Objects.equal(status2.ICustomTabsServiceDefault, "Connection closed")) {
                    status2 = new Status(status2.ICustomTabsCallbackStub, "Connection closed", status2.ICustomTabsCallback);
                }
                return new StatusException(status2);
            }
            return new StatusException(status);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    final boolean ColorUtils(int r3) {
        /*
            r2 = this;
            java.lang.Object r0 = r2.IPostMessageServiceDefault
            monitor-enter(r0)
            int r1 = r2.IEngagementSignalsCallback_Parcel     // Catch: java.lang.Throwable -> Le
            if (r3 >= r1) goto Lb
            r1 = 1
            r3 = r3 & r1
            if (r3 == r1) goto Lc
        Lb:
            r1 = 0
        Lc:
            monitor-exit(r0)
            return r1
        Le:
            r3 = move-exception
            monitor-exit(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.OkHttpClientTransport.ColorUtils(int):boolean");
    }

    final OkHttpClientStream IsEnabledMessage(int i) {
        OkHttpClientStream okHttpClientStream;
        synchronized (this.IPostMessageServiceDefault) {
            okHttpClientStream = this.ICustomTabsCallbackDefault.get(Integer.valueOf(i));
        }
        return okHttpClientStream;
    }

    static Status FlutterError(ErrorCode errorCode) {
        Status status = ICustomTabsCallback.get(errorCode);
        if (status != null) {
            return status;
        }
        Status status2 = Status.ICustomTabsCallbackDefault;
        StringBuilder sb = new StringBuilder("Unknown http2 error code: ");
        sb.append(errorCode._CREATION);
        String string = sb.toString();
        return Objects.equal(status2.ICustomTabsServiceDefault, string) ? status2 : new Status(status2.ICustomTabsCallbackStub, string, status2.ICustomTabsCallback);
    }

    class ClientFrameHandler implements FrameReader.Handler, Runnable {
        FrameReader ColorUtilsCompanion;
        private final OkHttpFrameLogger IsEnabledMessageCompanion = new OkHttpFrameLogger(Level.FINE, (Class<?>) OkHttpClientTransport.class);
        boolean FlutterError = true;

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtils(int i, int i2, int i3, boolean z) {
        }

        ClientFrameHandler(FrameReader frameReader) {
            this.ColorUtilsCompanion = frameReader;
        }

        @Override // java.lang.Runnable
        public void run() {
            FrameReader frameReader;
            Status status;
            String name = Thread.currentThread().getName();
            Thread.currentThread().setName("OkHttpClientTransport");
            while (this.ColorUtilsCompanion.ColorUtilsCompanion(this)) {
                try {
                    try {
                        if (OkHttpClientTransport.this.ICustomTabsServiceStubProxy != null) {
                            OkHttpClientTransport.this.ICustomTabsServiceStubProxy.FlutterError();
                        }
                    } catch (IOException e) {
                        OkHttpClientTransport.CoroutineDebuggingKt.log(Level.INFO, "Exception closing frame reader", (Throwable) e);
                    }
                } catch (Throwable th) {
                    try {
                        OkHttpClientTransport okHttpClientTransport = OkHttpClientTransport.this;
                        ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                        Status status2 = Status.WakelockPlusApi;
                        if (!Objects.equal(status2.ICustomTabsServiceDefault, "error in frame handler")) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, "error in frame handler", status2.ICustomTabsCallback);
                        }
                        if (!Objects.equal(status2.ICustomTabsCallback, th)) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, status2.ICustomTabsServiceDefault, th);
                        }
                        okHttpClientTransport.IsEnabledMessageCompanion(0, errorCode, status2);
                        frameReader = this.ColorUtilsCompanion;
                    } catch (Throwable th2) {
                        try {
                            this.ColorUtilsCompanion.close();
                        } catch (IOException e2) {
                            OkHttpClientTransport.CoroutineDebuggingKt.log(Level.INFO, "Exception closing frame reader", (Throwable) e2);
                        }
                        OkHttpClientTransport.this.IEngagementSignalsCallback.FlutterError();
                        Thread.currentThread().setName(name);
                        throw th2;
                    }
                }
            }
            synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                status = OkHttpClientTransport.this.ToggleMessageCompanion;
            }
            if (status == null) {
                Status status3 = Status.CoroutineDebuggingKt;
                status = Objects.equal(status3.ICustomTabsServiceDefault, "End of stream or IOException") ? status3 : new Status(status3.ICustomTabsCallbackStub, "End of stream or IOException", status3.ICustomTabsCallback);
            }
            OkHttpClientTransport.this.IsEnabledMessageCompanion(0, ErrorCode.INTERNAL_ERROR, status);
            frameReader = this.ColorUtilsCompanion;
            frameReader.close();
            OkHttpClientTransport.this.IEngagementSignalsCallback.FlutterError();
            Thread.currentThread().setName(name);
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtilsCompanion(boolean z, int i, BufferedSource bufferedSource, int i2) throws IOException {
            this.IsEnabledMessageCompanion.FlutterError(OkHttpFrameLogger.Direction.INBOUND, i, bufferedSource.getIsEnabledMessage(), i2, z);
            OkHttpClientStream okHttpClientStreamIsEnabledMessage = OkHttpClientTransport.this.IsEnabledMessage(i);
            if (okHttpClientStreamIsEnabledMessage == null) {
                if (OkHttpClientTransport.this.ColorUtils(i)) {
                    synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                        OkHttpClientTransport.this.ICustomTabsCallback_Parcel.FlutterError(i, ErrorCode.STREAM_CLOSED);
                    }
                    bufferedSource.WakelockPlusApiCompanion(i2);
                } else {
                    OkHttpClientTransport okHttpClientTransport = OkHttpClientTransport.this;
                    ErrorCode errorCode = ErrorCode.PROTOCOL_ERROR;
                    StringBuilder sb = new StringBuilder("Received data for unknown stream: ");
                    sb.append(i);
                    OkHttpClientTransport.IsEnabledMessage(okHttpClientTransport, errorCode, sb.toString());
                    return;
                }
            } else {
                long j = i2;
                bufferedSource.Messages_gKt(j);
                Buffer buffer = new Buffer();
                buffer.write(bufferedSource.getIsEnabledMessage(), j);
                Tag tag = okHttpClientStreamIsEnabledMessage.IsEnabledMessageCompanion.ToggleMessageCompanion;
                PerfMark.IsEnabledMessageCompanion();
                synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                    okHttpClientStreamIsEnabledMessage.IsEnabledMessageCompanion.IsEnabledMessageCompanion(buffer, z);
                }
            }
            OkHttpClientTransport.IsEnabledMessage(OkHttpClientTransport.this, i2);
            if (OkHttpClientTransport.this.ICustomTabsServiceDefault >= OkHttpClientTransport.this.ICustomTabsService_Parcel * 0.5f) {
                synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                    OkHttpClientTransport.this.ICustomTabsCallback_Parcel.ColorUtils(0, OkHttpClientTransport.this.ICustomTabsServiceDefault);
                }
                OkHttpClientTransport.WakelockPlusApiCompanioncodec2(OkHttpClientTransport.this);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:60:0x0084  */
        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ColorUtilsCompanion(boolean r8, int r9, java.util.List<io.grpc.okhttp.internal.framed.Header> r10) {
            /*
                Method dump skipped, instruction units count: 246
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.OkHttpClientTransport.ClientFrameHandler.ColorUtilsCompanion(boolean, int, java.util.List):void");
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void FlutterError(int i, ErrorCode errorCode) {
            this.IsEnabledMessageCompanion.ColorUtils(OkHttpFrameLogger.Direction.INBOUND, i, errorCode);
            Status statusIsEnabledMessage = OkHttpClientTransport.FlutterError(errorCode).IsEnabledMessage("Rst Stream");
            boolean z = statusIsEnabledMessage.ICustomTabsCallbackStub == Status.Code.CANCELLED || statusIsEnabledMessage.ICustomTabsCallbackStub == Status.Code.DEADLINE_EXCEEDED;
            synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                OkHttpClientStream okHttpClientStream = (OkHttpClientStream) OkHttpClientTransport.this.ICustomTabsCallbackDefault.get(Integer.valueOf(i));
                if (okHttpClientStream != null) {
                    Tag tag = okHttpClientStream.IsEnabledMessageCompanion.ToggleMessageCompanion;
                    PerfMark.IsEnabledMessageCompanion();
                    OkHttpClientTransport.this.ColorUtilsCompanion(i, statusIsEnabledMessage, errorCode == ErrorCode.REFUSED_STREAM ? ClientStreamListener.RpcProgress.REFUSED : ClientStreamListener.RpcProgress.PROCESSED, z, null, null);
                }
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void FlutterError(Settings settings) {
            boolean zColorUtils;
            this.IsEnabledMessageCompanion.ColorUtils(OkHttpFrameLogger.Direction.INBOUND, settings);
            synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                if (OkHttpSettingsUtil.ColorUtils(settings, 4)) {
                    OkHttpClientTransport.this.ArtificialStackFrames = OkHttpSettingsUtil.IsEnabledMessage(settings, 4);
                }
                if (OkHttpSettingsUtil.ColorUtils(settings, 7)) {
                    zColorUtils = OkHttpClientTransport.this.IPostMessageServiceStub.ColorUtils(OkHttpSettingsUtil.IsEnabledMessage(settings, 7));
                } else {
                    zColorUtils = false;
                }
                if (this.FlutterError) {
                    OkHttpClientTransport.this.IEngagementSignalsCallback.ColorUtils();
                    this.FlutterError = false;
                }
                OkHttpClientTransport.this.ICustomTabsCallback_Parcel.ColorUtilsCompanion(settings);
                if (zColorUtils) {
                    OkHttpClientTransport.this.IPostMessageServiceStub.ColorUtilsCompanion();
                }
                OkHttpClientTransport.this.FlutterError();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void IsEnabledMessageCompanion(boolean z, int i, int i2) {
            Http2Ping http2Ping;
            long j = (((long) i) << 32) | (((long) i2) & KeyboardMap.kValueMask);
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(OkHttpFrameLogger.Direction.INBOUND, j);
            if (!z) {
                synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                    OkHttpClientTransport.this.ICustomTabsCallback_Parcel.IsEnabledMessage(true, i, i2);
                }
                return;
            }
            synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                if (OkHttpClientTransport.this.ITrustedWebActivityCallback == null) {
                    OkHttpClientTransport.CoroutineDebuggingKt.warning("Received unexpected ping ack. No ping outstanding");
                } else if (OkHttpClientTransport.this.ITrustedWebActivityCallback.FlutterError == j) {
                    http2Ping = OkHttpClientTransport.this.ITrustedWebActivityCallback;
                    OkHttpClientTransport.CoroutineDebuggingKt(OkHttpClientTransport.this);
                } else {
                    OkHttpClientTransport.CoroutineDebuggingKt.log(Level.WARNING, String.format(Locale.US, "Received unexpected ping ack. Expecting %d, got %d", Long.valueOf(OkHttpClientTransport.this.ITrustedWebActivityCallback.FlutterError), Long.valueOf(j)));
                }
                http2Ping = null;
            }
            if (http2Ping != null) {
                http2Ping.IsEnabledMessageCompanion();
            }
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void FlutterError(int i, ErrorCode errorCode, ByteString byteString) {
            this.IsEnabledMessageCompanion.ColorUtilsCompanion(OkHttpFrameLogger.Direction.INBOUND, i, errorCode, byteString);
            if (errorCode == ErrorCode.ENHANCE_YOUR_CALM) {
                String strColorUtils = byteString.utf8;
                if (strColorUtils == null) {
                    strColorUtils = Platform.ColorUtils(byteString.getData());
                    byteString.utf8 = strColorUtils;
                }
                OkHttpClientTransport.CoroutineDebuggingKt.log(Level.WARNING, String.format("%s: Received GOAWAY with ENHANCE_YOUR_CALM. Debug data: %s", this, strColorUtils));
                if ("too_many_pings".equals(strColorUtils)) {
                    OkHttpClientTransport.this.INotificationSideChannel.run();
                }
            }
            Status statusIsEnabledMessage = GrpcUtil.Http2Error.IsEnabledMessage(errorCode._CREATION).IsEnabledMessage("Received Goaway");
            if (byteString.ColorUtilsCompanion() > 0) {
                String strColorUtils2 = byteString.utf8;
                if (strColorUtils2 == null) {
                    strColorUtils2 = Platform.ColorUtils(byteString.getData());
                    byteString.utf8 = strColorUtils2;
                }
                statusIsEnabledMessage = statusIsEnabledMessage.IsEnabledMessage(strColorUtils2);
            }
            OkHttpClientTransport.this.IsEnabledMessageCompanion(i, null, statusIsEnabledMessage);
        }

        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        public final void ColorUtilsCompanion(int i, int i2, List<Header> list) throws IOException {
            this.IsEnabledMessageCompanion.ColorUtils(OkHttpFrameLogger.Direction.INBOUND, i, i2, list);
            synchronized (OkHttpClientTransport.this.IPostMessageServiceDefault) {
                OkHttpClientTransport.this.ICustomTabsCallback_Parcel.FlutterError(i, ErrorCode.PROTOCOL_ERROR);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:63:0x0085  */
        /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
        @Override // io.grpc.okhttp.internal.framed.FrameReader.Handler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public final void ColorUtils(int r8, long r9) {
            /*
                r7 = this;
                io.grpc.okhttp.OkHttpFrameLogger r0 = r7.IsEnabledMessageCompanion
                io.grpc.okhttp.OkHttpFrameLogger$Direction r1 = io.grpc.okhttp.OkHttpFrameLogger.Direction.INBOUND
                r0.ColorUtilsCompanion(r1, r8, r9)
                r0 = 0
                int r0 = (r9 > r0 ? 1 : (r9 == r0 ? 0 : -1))
                if (r0 != 0) goto L3e
                if (r8 != 0) goto L19
                io.grpc.okhttp.OkHttpClientTransport r8 = io.grpc.okhttp.OkHttpClientTransport.this
                io.grpc.okhttp.internal.framed.ErrorCode r9 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
                java.lang.String r10 = "Received 0 flow control window increment."
                io.grpc.okhttp.OkHttpClientTransport.IsEnabledMessage(r8, r9, r10)
                return
            L19:
                io.grpc.okhttp.OkHttpClientTransport r0 = io.grpc.okhttp.OkHttpClientTransport.this
                io.grpc.Status r9 = io.grpc.Status.WakelockPlusApi
                java.lang.String r10 = "Received 0 flow control window increment."
                java.lang.String r1 = r9.ICustomTabsServiceDefault
                boolean r1 = com.google.common.base.Objects.equal(r1, r10)
                if (r1 == 0) goto L29
                r2 = r9
                goto L33
            L29:
                io.grpc.Status r1 = new io.grpc.Status
                io.grpc.Status$Code r2 = r9.ICustomTabsCallbackStub
                java.lang.Throwable r9 = r9.ICustomTabsCallback
                r1.<init>(r2, r10, r9)
                r2 = r1
            L33:
                io.grpc.internal.ClientStreamListener$RpcProgress r3 = io.grpc.internal.ClientStreamListener.RpcProgress.PROCESSED
                io.grpc.okhttp.internal.framed.ErrorCode r5 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
                r4 = 0
                r6 = 0
                r1 = r8
                r0.ColorUtilsCompanion(r1, r2, r3, r4, r5, r6)
                return
            L3e:
                io.grpc.okhttp.OkHttpClientTransport r0 = io.grpc.okhttp.OkHttpClientTransport.this
                java.lang.Object r0 = io.grpc.okhttp.OkHttpClientTransport.FlutterError(r0)
                monitor-enter(r0)
                if (r8 != 0) goto L54
                io.grpc.okhttp.OkHttpClientTransport r8 = io.grpc.okhttp.OkHttpClientTransport.this     // Catch: java.lang.Throwable -> L9b
                io.grpc.okhttp.OutboundFlowController r8 = io.grpc.okhttp.OkHttpClientTransport.ToggleMessage(r8)     // Catch: java.lang.Throwable -> L9b
                r1 = 0
                int r9 = (int) r9     // Catch: java.lang.Throwable -> L9b
                r8.ColorUtilsCompanion(r1, r9)     // Catch: java.lang.Throwable -> L9b
                monitor-exit(r0)
                return
            L54:
                io.grpc.okhttp.OkHttpClientTransport r1 = io.grpc.okhttp.OkHttpClientTransport.this     // Catch: java.lang.Throwable -> L9b
                java.util.Map r1 = io.grpc.okhttp.OkHttpClientTransport.WakelockPlusApiCompanionExternalSyntheticLambda0(r1)     // Catch: java.lang.Throwable -> L9b
                java.lang.Integer r2 = java.lang.Integer.valueOf(r8)     // Catch: java.lang.Throwable -> L9b
                java.lang.Object r1 = r1.get(r2)     // Catch: java.lang.Throwable -> L9b
                io.grpc.okhttp.OkHttpClientStream r1 = (io.grpc.okhttp.OkHttpClientStream) r1     // Catch: java.lang.Throwable -> L9b
                if (r1 == 0) goto L77
                io.grpc.okhttp.OkHttpClientTransport r2 = io.grpc.okhttp.OkHttpClientTransport.this     // Catch: java.lang.Throwable -> L9b
                io.grpc.okhttp.OutboundFlowController r2 = io.grpc.okhttp.OkHttpClientTransport.ToggleMessage(r2)     // Catch: java.lang.Throwable -> L9b
                io.grpc.okhttp.OkHttpClientStream$TransportState r1 = r1.IsEnabledMessageCompanion     // Catch: java.lang.Throwable -> L9b
                io.grpc.okhttp.OutboundFlowController$StreamState r1 = r1.ColorUtils()     // Catch: java.lang.Throwable -> L9b
                int r9 = (int) r9     // Catch: java.lang.Throwable -> L9b
                r2.ColorUtilsCompanion(r1, r9)     // Catch: java.lang.Throwable -> L9b
                goto L81
            L77:
                io.grpc.okhttp.OkHttpClientTransport r9 = io.grpc.okhttp.OkHttpClientTransport.this     // Catch: java.lang.Throwable -> L9b
                boolean r9 = r9.ColorUtils(r8)     // Catch: java.lang.Throwable -> L9b
                if (r9 != 0) goto L81
                r9 = 1
                goto L82
            L81:
                r9 = 0
            L82:
                monitor-exit(r0)
                if (r9 == 0) goto L9a
                io.grpc.okhttp.OkHttpClientTransport r9 = io.grpc.okhttp.OkHttpClientTransport.this
                io.grpc.okhttp.internal.framed.ErrorCode r10 = io.grpc.okhttp.internal.framed.ErrorCode.PROTOCOL_ERROR
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "Received window_update for unknown stream: "
                r0.<init>(r1)
                r0.append(r8)
                java.lang.String r8 = r0.toString()
                io.grpc.okhttp.OkHttpClientTransport.IsEnabledMessage(r9, r10, r8)
            L9a:
                return
            L9b:
                r8 = move-exception
                monitor-exit(r0)
                throw r8
            */
            throw new UnsupportedOperationException("Method not decompiled: io.grpc.okhttp.OkHttpClientTransport.ClientFrameHandler.ColorUtils(int, long):void");
        }
    }

    static {
        EnumMap enumMap = new EnumMap(ErrorCode.class);
        ErrorCode errorCode = ErrorCode.NO_ERROR;
        Status status = Status.WakelockPlusApi;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "No error: A GRPC status of OK should have been sent")) {
            status = new Status(status.ICustomTabsCallbackStub, "No error: A GRPC status of OK should have been sent", status.ICustomTabsCallback);
        }
        enumMap.put(errorCode, status);
        ErrorCode errorCode2 = ErrorCode.PROTOCOL_ERROR;
        Status status2 = Status.WakelockPlusApi;
        if (!Objects.equal(status2.ICustomTabsServiceDefault, "Protocol error")) {
            status2 = new Status(status2.ICustomTabsCallbackStub, "Protocol error", status2.ICustomTabsCallback);
        }
        enumMap.put(errorCode2, status2);
        ErrorCode errorCode3 = ErrorCode.INTERNAL_ERROR;
        Status status3 = Status.WakelockPlusApi;
        if (!Objects.equal(status3.ICustomTabsServiceDefault, "Internal error")) {
            status3 = new Status(status3.ICustomTabsCallbackStub, "Internal error", status3.ICustomTabsCallback);
        }
        enumMap.put(errorCode3, status3);
        ErrorCode errorCode4 = ErrorCode.FLOW_CONTROL_ERROR;
        Status status4 = Status.WakelockPlusApi;
        if (!Objects.equal(status4.ICustomTabsServiceDefault, "Flow control error")) {
            status4 = new Status(status4.ICustomTabsCallbackStub, "Flow control error", status4.ICustomTabsCallback);
        }
        enumMap.put(errorCode4, status4);
        ErrorCode errorCode5 = ErrorCode.STREAM_CLOSED;
        Status status5 = Status.WakelockPlusApi;
        if (!Objects.equal(status5.ICustomTabsServiceDefault, "Stream closed")) {
            status5 = new Status(status5.ICustomTabsCallbackStub, "Stream closed", status5.ICustomTabsCallback);
        }
        enumMap.put(errorCode5, status5);
        ErrorCode errorCode6 = ErrorCode.FRAME_TOO_LARGE;
        Status status6 = Status.WakelockPlusApi;
        if (!Objects.equal(status6.ICustomTabsServiceDefault, "Frame too large")) {
            status6 = new Status(status6.ICustomTabsCallbackStub, "Frame too large", status6.ICustomTabsCallback);
        }
        enumMap.put(errorCode6, status6);
        ErrorCode errorCode7 = ErrorCode.REFUSED_STREAM;
        Status status7 = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status7.ICustomTabsServiceDefault, "Refused stream")) {
            status7 = new Status(status7.ICustomTabsCallbackStub, "Refused stream", status7.ICustomTabsCallback);
        }
        enumMap.put(errorCode7, status7);
        ErrorCode errorCode8 = ErrorCode.CANCEL;
        Status status8 = Status.IsEnabledMessage;
        if (!Objects.equal(status8.ICustomTabsServiceDefault, "Cancelled")) {
            status8 = new Status(status8.ICustomTabsCallbackStub, "Cancelled", status8.ICustomTabsCallback);
        }
        enumMap.put(errorCode8, status8);
        ErrorCode errorCode9 = ErrorCode.COMPRESSION_ERROR;
        Status status9 = Status.WakelockPlusApi;
        if (!Objects.equal(status9.ICustomTabsServiceDefault, "Compression error")) {
            status9 = new Status(status9.ICustomTabsCallbackStub, "Compression error", status9.ICustomTabsCallback);
        }
        enumMap.put(errorCode9, status9);
        ErrorCode errorCode10 = ErrorCode.CONNECT_ERROR;
        Status status10 = Status.WakelockPlusApi;
        if (!Objects.equal(status10.ICustomTabsServiceDefault, "Connect error")) {
            status10 = new Status(status10.ICustomTabsCallbackStub, "Connect error", status10.ICustomTabsCallback);
        }
        enumMap.put(errorCode10, status10);
        ErrorCode errorCode11 = ErrorCode.ENHANCE_YOUR_CALM;
        Status status11 = Status.WakelockPlusApiCodec;
        if (!Objects.equal(status11.ICustomTabsServiceDefault, "Enhance your calm")) {
            status11 = new Status(status11.ICustomTabsCallbackStub, "Enhance your calm", status11.ICustomTabsCallback);
        }
        enumMap.put(errorCode11, status11);
        ErrorCode errorCode12 = ErrorCode.INADEQUATE_SECURITY;
        Status status12 = Status.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (!Objects.equal(status12.ICustomTabsServiceDefault, "Inadequate security")) {
            status12 = new Status(status12.ICustomTabsCallbackStub, "Inadequate security", status12.ICustomTabsCallback);
        }
        enumMap.put(errorCode12, status12);
        ICustomTabsCallback = Collections.unmodifiableMap(enumMap);
        CoroutineDebuggingKt = Logger.getLogger(OkHttpClientTransport.class.getName());
    }

    static /* synthetic */ void IsEnabledMessage(OkHttpClientTransport okHttpClientTransport, ErrorCode errorCode, String str) {
        okHttpClientTransport.IsEnabledMessageCompanion(0, errorCode, FlutterError(errorCode).IsEnabledMessage(str));
    }

    void FlutterError(OkHttpClientStream okHttpClientStream) {
        Preconditions.checkState(okHttpClientStream.IsEnabledMessageCompanion.IsEnabledMessage == -1, "StreamId already assigned");
        this.ICustomTabsCallbackDefault.put(Integer.valueOf(this.IEngagementSignalsCallback_Parcel), okHttpClientStream);
        IsEnabledMessageCompanion(okHttpClientStream);
        okHttpClientStream.IsEnabledMessageCompanion.IsEnabledMessageCompanion(this.IEngagementSignalsCallback_Parcel);
        if ((okHttpClientStream.ColorUtilsCompanion.ToggleMessage != MethodDescriptor.MethodType.UNARY && okHttpClientStream.ColorUtilsCompanion.ToggleMessage != MethodDescriptor.MethodType.SERVER_STREAMING) || okHttpClientStream.IsEnabledMessage) {
            ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = this.ICustomTabsCallback_Parcel;
            try {
                exceptionHandlingFrameWriter.FlutterError.ColorUtils();
            } catch (IOException e) {
                exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
            }
        }
        int i = this.IEngagementSignalsCallback_Parcel;
        if (i < 2147483645) {
            this.IEngagementSignalsCallback_Parcel = i + 2;
            return;
        }
        this.IEngagementSignalsCallback_Parcel = Integer.MAX_VALUE;
        ErrorCode errorCode = ErrorCode.NO_ERROR;
        Status status = Status.CoroutineDebuggingKt;
        if (!Objects.equal(status.ICustomTabsServiceDefault, "Stream ids exhausted")) {
            status = new Status(status.ICustomTabsCallbackStub, "Stream ids exhausted", status.ICustomTabsCallback);
        }
        IsEnabledMessageCompanion(Integer.MAX_VALUE, errorCode, status);
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.IEngagementSignalsCallbackStub;
    }
}
