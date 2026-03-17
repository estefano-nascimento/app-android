package io.grpc.inprocess;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import io.flutter.plugins.firebase.crashlytics.Constants;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ClientStreamTracer;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.Decompressor;
import io.grpc.DecompressorRegistry;
import io.grpc.Grpc;
import io.grpc.InternalLogId;
import io.grpc.InternalMetadata;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.SecurityLevel;
import io.grpc.ServerStreamTracer;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.SynchronizationContext;
import io.grpc.inprocess.InProcessTransport;
import io.grpc.internal.ClientStream;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.ClientTransport;
import io.grpc.internal.ConnectionClientTransport;
import io.grpc.internal.GrpcAttributes;
import io.grpc.internal.GrpcUtil;
import io.grpc.internal.InUseStateAggregator;
import io.grpc.internal.InsightBuilder;
import io.grpc.internal.ManagedClientTransport;
import io.grpc.internal.NoopClientStream;
import io.grpc.internal.ObjectPool;
import io.grpc.internal.ServerListener;
import io.grpc.internal.ServerStream;
import io.grpc.internal.ServerStreamListener;
import io.grpc.internal.ServerTransport;
import io.grpc.internal.ServerTransportListener;
import io.grpc.internal.StatsTraceContext;
import io.grpc.internal.StreamListener;
import java.io.InputStream;
import java.lang.Thread;
import java.net.SocketAddress;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
final class InProcessTransport implements ServerTransport, ConnectionClientTransport {
    private static final Logger IsEnabledMessage = Logger.getLogger(InProcessTransport.class.getName());
    private ScheduledExecutorService ArtificialStackFrames;
    private final int ColorUtils;
    private final Attributes ColorUtilsCompanion;
    private Status CoroutineDebuggingKt;
    private final SocketAddress FlutterError;
    private ServerTransportListener ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private Thread.UncaughtExceptionHandler ICustomTabsCallbackStubProxy;
    private final String ICustomTabsServiceDefault;
    private final String IsEnabledMessageCompanion;
    private final InternalLogId Messages_gKt;
    private final Optional<ServerListener> ToggleMessage;
    private final boolean ToggleMessageCompanion;
    private final InUseStateAggregator<InProcessStream> WakelockPlusApi;
    private int WakelockPlusApiCodec;
    private ManagedClientTransport.Listener WakelockPlusApiCompanion;
    private ObjectPool<ScheduledExecutorService> WakelockPlusApiCompanionExternalSyntheticLambda0;
    private List<ServerStreamTracer.Factory> WakelockPlusApiCompanionExternalSyntheticLambda1;
    private Attributes WakelockPlusApiCompanioncodec2;
    private boolean _BOUNDARY;
    private final Set<InProcessStream> _CREATION;

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$1 */
    class AnonymousClass1 implements Thread.UncaughtExceptionHandler {
        AnonymousClass1() {
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            if (th instanceof Error) {
                throw new Error(th);
            }
            throw new RuntimeException(th);
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$2 */
    class AnonymousClass2 extends InUseStateAggregator<InProcessStream> {
        AnonymousClass2() {
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public final void IsEnabledMessage() {
            InProcessTransport.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(true);
        }

        @Override // io.grpc.internal.InUseStateAggregator
        public final void ColorUtils() {
            InProcessTransport.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(false);
        }
    }

    private InProcessTransport(SocketAddress socketAddress, int i, String str, String str2, Attributes attributes, Optional<ServerListener> optional, boolean z) {
        this._CREATION = Collections.newSetFromMap(new IdentityHashMap());
        this.ICustomTabsCallbackStubProxy = new Thread.UncaughtExceptionHandler() { // from class: io.grpc.inprocess.InProcessTransport.1
            AnonymousClass1() {
            }

            @Override // java.lang.Thread.UncaughtExceptionHandler
            public void uncaughtException(Thread thread, Throwable th) {
                if (th instanceof Error) {
                    throw new Error(th);
                }
                throw new RuntimeException(th);
            }
        };
        this.WakelockPlusApi = new InUseStateAggregator<InProcessStream>() { // from class: io.grpc.inprocess.InProcessTransport.2
            AnonymousClass2() {
            }

            @Override // io.grpc.internal.InUseStateAggregator
            public final void IsEnabledMessage() {
                InProcessTransport.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(true);
            }

            @Override // io.grpc.internal.InUseStateAggregator
            public final void ColorUtils() {
                InProcessTransport.this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(false);
            }
        };
        this.FlutterError = socketAddress;
        this.ColorUtils = i;
        this.IsEnabledMessageCompanion = str;
        this.ICustomTabsServiceDefault = GrpcUtil.FlutterError("inprocess", str2);
        Preconditions.checkNotNull(attributes, "eagAttrs");
        this.ColorUtilsCompanion = Attributes.ColorUtils().ColorUtilsCompanion(GrpcAttributes.ColorUtilsCompanion, SecurityLevel.PRIVACY_AND_INTEGRITY).ColorUtilsCompanion(GrpcAttributes.IsEnabledMessage, attributes).ColorUtilsCompanion(Grpc.IsEnabledMessageCompanion, socketAddress).ColorUtilsCompanion(Grpc.IsEnabledMessage, socketAddress).IsEnabledMessage();
        this.ToggleMessage = optional;
        this.Messages_gKt = InternalLogId.ColorUtils(getClass(), socketAddress.toString());
        this.ToggleMessageCompanion = z;
    }

    public InProcessTransport(SocketAddress socketAddress, int i, String str, String str2, Attributes attributes, boolean z) {
        this(socketAddress, i, str, str2, attributes, Optional.absent(), z);
    }

    @Override // io.grpc.internal.ManagedClientTransport
    @CheckReturnValue
    public final Runnable IsEnabledMessageCompanion(ManagedClientTransport.Listener listener) {
        synchronized (this) {
            this.WakelockPlusApiCompanion = listener;
            if (this.ToggleMessage.isPresent()) {
                this.ArtificialStackFrames = this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils();
                this.ICustomTabsCallback = this.ToggleMessage.get().IsEnabledMessageCompanion(this);
            } else {
                InProcessServer inProcessServerColorUtilsCompanion = InProcessServer.ColorUtilsCompanion(this.FlutterError);
                if (inProcessServerColorUtilsCompanion != null) {
                    this.WakelockPlusApiCodec = inProcessServerColorUtilsCompanion.IsEnabledMessage;
                    ObjectPool<ScheduledExecutorService> objectPool = inProcessServerColorUtilsCompanion.FlutterError;
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0 = objectPool;
                    this.ArtificialStackFrames = objectPool.ColorUtils();
                    this.WakelockPlusApiCompanionExternalSyntheticLambda1 = inProcessServerColorUtilsCompanion.IsEnabledMessageCompanion;
                    this.ICustomTabsCallback = inProcessServerColorUtilsCompanion.IsEnabledMessageCompanion(this);
                }
            }
            if (this.ICustomTabsCallback == null) {
                Status status = Status.CoroutineDebuggingKt;
                StringBuilder sb = new StringBuilder("Could not find server: ");
                sb.append(this.FlutterError);
                String string = sb.toString();
                if (!Objects.equal(status.ICustomTabsServiceDefault, string)) {
                    status = new Status(status.ICustomTabsCallbackStub, string, status.ICustomTabsCallback);
                }
                this.CoroutineDebuggingKt = status;
                return new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.3
                    final /* synthetic */ Status ColorUtilsCompanion;

                    AnonymousClass3(Status status2) {
                        status = status2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        synchronized (InProcessTransport.this) {
                            InProcessTransport.this.IsEnabledMessageCompanion(status);
                            InProcessTransport.this.ColorUtilsCompanion();
                        }
                    }
                };
            }
            return new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.4
                AnonymousClass4() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    synchronized (InProcessTransport.this) {
                        Attributes attributesIsEnabledMessage = Attributes.ColorUtils().ColorUtilsCompanion(Grpc.IsEnabledMessageCompanion, InProcessTransport.this.FlutterError).ColorUtilsCompanion(Grpc.IsEnabledMessage, InProcessTransport.this.FlutterError).IsEnabledMessage();
                        InProcessTransport inProcessTransport = InProcessTransport.this;
                        inProcessTransport.WakelockPlusApiCompanioncodec2 = inProcessTransport.ICustomTabsCallback.ColorUtils(attributesIsEnabledMessage);
                        InProcessTransport.this.WakelockPlusApiCompanion.ColorUtils();
                    }
                }
            };
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$3 */
    class AnonymousClass3 implements Runnable {
        final /* synthetic */ Status ColorUtilsCompanion;

        AnonymousClass3(Status status2) {
            status = status2;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (InProcessTransport.this) {
                InProcessTransport.this.IsEnabledMessageCompanion(status);
                InProcessTransport.this.ColorUtilsCompanion();
            }
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$4 */
    class AnonymousClass4 implements Runnable {
        AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (InProcessTransport.this) {
                Attributes attributesIsEnabledMessage = Attributes.ColorUtils().ColorUtilsCompanion(Grpc.IsEnabledMessageCompanion, InProcessTransport.this.FlutterError).ColorUtilsCompanion(Grpc.IsEnabledMessage, InProcessTransport.this.FlutterError).IsEnabledMessage();
                InProcessTransport inProcessTransport = InProcessTransport.this;
                inProcessTransport.WakelockPlusApiCompanioncodec2 = inProcessTransport.ICustomTabsCallback.ColorUtils(attributesIsEnabledMessage);
                InProcessTransport.this.WakelockPlusApiCompanion.ColorUtils();
            }
        }
    }

    @Override // io.grpc.internal.ClientTransport
    public final ClientStream ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, ClientStreamTracer[] clientStreamTracerArr) {
        int iColorUtilsCompanion;
        synchronized (this) {
            StatsTraceContext statsTraceContextColorUtilsCompanion = StatsTraceContext.ColorUtilsCompanion(clientStreamTracerArr);
            Status status = this.CoroutineDebuggingKt;
            if (status == null) {
                metadata.FlutterError(GrpcUtil._CREATION, this.ICustomTabsServiceDefault);
                if (this.WakelockPlusApiCodec != Integer.MAX_VALUE && (iColorUtilsCompanion = ColorUtilsCompanion(metadata)) > this.WakelockPlusApiCodec) {
                    Status status2 = Status.WakelockPlusApiCodec;
                    String str = String.format(Locale.US, "Request metadata larger than %d: %d", Integer.valueOf(this.WakelockPlusApiCodec), Integer.valueOf(iColorUtilsCompanion));
                    if (!Objects.equal(status2.ICustomTabsServiceDefault, str)) {
                        status2 = new Status(status2.ICustomTabsCallbackStub, str, status2.ICustomTabsCallback);
                    }
                    return new NoopClientStream() { // from class: io.grpc.inprocess.InProcessTransport.5
                        final /* synthetic */ StatsTraceContext FlutterError;
                        final /* synthetic */ Status IsEnabledMessageCompanion;

                        AnonymousClass5(StatsTraceContext statsTraceContextColorUtilsCompanion2, Status status22) {
                            statsTraceContext = statsTraceContextColorUtilsCompanion2;
                            status = status22;
                        }

                        @Override // io.grpc.internal.NoopClientStream, io.grpc.internal.ClientStream
                        public final void FlutterError(ClientStreamListener clientStreamListener) {
                            statsTraceContext.ColorUtils(status);
                            clientStreamListener.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata());
                        }
                    };
                }
                return new InProcessStream(this, methodDescriptor, metadata, callOptions, this.IsEnabledMessageCompanion, statsTraceContextColorUtilsCompanion2, (byte) 0).ColorUtils;
            }
            return new NoopClientStream() { // from class: io.grpc.inprocess.InProcessTransport.5
                final /* synthetic */ StatsTraceContext FlutterError;
                final /* synthetic */ Status IsEnabledMessageCompanion;

                AnonymousClass5(StatsTraceContext statsTraceContextColorUtilsCompanion2, Status status3) {
                    statsTraceContext = statsTraceContextColorUtilsCompanion2;
                    status = status3;
                }

                @Override // io.grpc.internal.NoopClientStream, io.grpc.internal.ClientStream
                public final void FlutterError(ClientStreamListener clientStreamListener) {
                    statsTraceContext.ColorUtils(status);
                    clientStreamListener.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata());
                }
            };
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$5 */
    class AnonymousClass5 extends NoopClientStream {
        final /* synthetic */ StatsTraceContext FlutterError;
        final /* synthetic */ Status IsEnabledMessageCompanion;

        AnonymousClass5(StatsTraceContext statsTraceContextColorUtilsCompanion2, Status status3) {
            statsTraceContext = statsTraceContextColorUtilsCompanion2;
            status = status3;
        }

        @Override // io.grpc.internal.NoopClientStream, io.grpc.internal.ClientStream
        public final void FlutterError(ClientStreamListener clientStreamListener) {
            statsTraceContext.ColorUtils(status);
            clientStreamListener.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata());
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$6 */
    class AnonymousClass6 implements Runnable {
        final /* synthetic */ ClientTransport.PingCallback ColorUtilsCompanion;
        final /* synthetic */ Status IsEnabledMessage;

        AnonymousClass6(ClientTransport.PingCallback pingCallback, Status status) {
            pingCallback = pingCallback;
            status = status;
        }

        @Override // java.lang.Runnable
        public void run() {
            ClientTransport.PingCallback pingCallback = pingCallback;
            new StatusRuntimeException(status);
            pingCallback.IsEnabledMessageCompanion();
        }
    }

    @Override // io.grpc.internal.ClientTransport
    public final void ColorUtils(ClientTransport.PingCallback pingCallback, Executor executor) {
        synchronized (this) {
            if (this.ICustomTabsCallbackDefault) {
                executor.execute(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.6
                    final /* synthetic */ ClientTransport.PingCallback ColorUtilsCompanion;
                    final /* synthetic */ Status IsEnabledMessage;

                    AnonymousClass6(ClientTransport.PingCallback pingCallback2, Status status) {
                        pingCallback = pingCallback2;
                        status = status;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        ClientTransport.PingCallback pingCallback2 = pingCallback;
                        new StatusRuntimeException(status);
                        pingCallback2.IsEnabledMessageCompanion();
                    }
                });
            } else {
                executor.execute(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport.7
                    final /* synthetic */ ClientTransport.PingCallback ColorUtils;

                    @Override // java.lang.Runnable
                    public void run() {
                    }

                    AnonymousClass7(ClientTransport.PingCallback pingCallback2) {
                        pingCallback = pingCallback2;
                    }
                });
            }
        }
    }

    /* JADX INFO: renamed from: io.grpc.inprocess.InProcessTransport$7 */
    class AnonymousClass7 implements Runnable {
        final /* synthetic */ ClientTransport.PingCallback ColorUtils;

        @Override // java.lang.Runnable
        public void run() {
        }

        AnonymousClass7(ClientTransport.PingCallback pingCallback2) {
            pingCallback = pingCallback2;
        }
    }

    @Override // io.grpc.internal.ManagedClientTransport
    public final void IsEnabledMessage(Status status) {
        synchronized (this) {
            if (this._BOUNDARY) {
                return;
            }
            this.CoroutineDebuggingKt = status;
            IsEnabledMessageCompanion(status);
            if (this._CREATION.isEmpty()) {
                ColorUtilsCompanion();
            }
        }
    }

    @Override // io.grpc.internal.ServerTransport
    public final void Q_() {
        synchronized (this) {
            Status status = Status.CoroutineDebuggingKt;
            if (!Objects.equal(status.ICustomTabsServiceDefault, "InProcessTransport shutdown by the server-side")) {
                status = new Status(status.ICustomTabsCallbackStub, "InProcessTransport shutdown by the server-side", status.ICustomTabsCallback);
            }
            IsEnabledMessage(status);
        }
    }

    @Override // io.grpc.internal.ServerTransport, io.grpc.internal.ManagedClientTransport
    public final void FlutterError(Status status) {
        Preconditions.checkNotNull(status, Constants.REASON);
        synchronized (this) {
            IsEnabledMessage(status);
            if (this.ICustomTabsCallbackDefault) {
                return;
            }
            Iterator it = new ArrayList(this._CREATION).iterator();
            while (it.hasNext()) {
                ((InProcessStream) it.next()).ColorUtils.IsEnabledMessage(status);
            }
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.Messages_gKt.ColorUtils).add("address", this.FlutterError).toString();
    }

    public void IsEnabledMessageCompanion(Status status) {
        synchronized (this) {
            if (this._BOUNDARY) {
                return;
            }
            this._BOUNDARY = true;
            this.WakelockPlusApiCompanion.IsEnabledMessageCompanion(status);
        }
    }

    public void ColorUtilsCompanion() {
        synchronized (this) {
            if (this.ICustomTabsCallbackDefault) {
                return;
            }
            this.ICustomTabsCallbackDefault = true;
            ScheduledExecutorService scheduledExecutorService = this.ArtificialStackFrames;
            if (scheduledExecutorService != null) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion(scheduledExecutorService);
                this.ArtificialStackFrames = null;
            }
            this.WakelockPlusApiCompanion.FlutterError();
            ServerTransportListener serverTransportListener = this.ICustomTabsCallback;
            if (serverTransportListener != null) {
                serverTransportListener.ColorUtils();
            }
        }
    }

    public static int ColorUtilsCompanion(Metadata metadata) {
        byte[][] bArrIsEnabledMessage = InternalMetadata.IsEnabledMessage(metadata);
        long length = 0;
        for (int i = 0; i < bArrIsEnabledMessage.length; i += 2) {
            length += (long) (bArrIsEnabledMessage[i].length + 32 + bArrIsEnabledMessage[i + 1].length);
        }
        return (int) Math.min(length, 2147483647L);
    }

    class InProcessStream {
        private final InProcessClientStream ColorUtils;
        private volatile String ColorUtilsCompanion;
        private final CallOptions IsEnabledMessage;
        private final Metadata IsEnabledMessageCompanion;
        private final InProcessServerStream ToggleMessage;
        private final MethodDescriptor<?, ?> WakelockPlusApiCompanion;

        /* synthetic */ InProcessStream(InProcessTransport inProcessTransport, MethodDescriptor methodDescriptor, Metadata metadata, CallOptions callOptions, String str, StatsTraceContext statsTraceContext, byte b) {
            this(methodDescriptor, metadata, callOptions, str, statsTraceContext);
        }

        static /* synthetic */ void IsEnabledMessage(InProcessStream inProcessStream) {
            synchronized (InProcessTransport.this) {
                boolean zRemove = InProcessTransport.this._CREATION.remove(inProcessStream);
                if (GrpcUtil.ColorUtilsCompanion(inProcessStream.IsEnabledMessage)) {
                    InProcessTransport.this.WakelockPlusApi.IsEnabledMessageCompanion(inProcessStream, false);
                }
                if (InProcessTransport.this._CREATION.isEmpty() && zRemove && InProcessTransport.this._BOUNDARY) {
                    InProcessTransport.this.ColorUtilsCompanion();
                }
            }
        }

        private InProcessStream(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, CallOptions callOptions, String str, StatsTraceContext statsTraceContext) {
            this.WakelockPlusApiCompanion = (MethodDescriptor) Preconditions.checkNotNull(methodDescriptor, "method");
            this.IsEnabledMessageCompanion = (Metadata) Preconditions.checkNotNull(metadata, "headers");
            this.IsEnabledMessage = (CallOptions) Preconditions.checkNotNull(callOptions, "callOptions");
            this.ColorUtilsCompanion = str;
            this.ColorUtils = new InProcessClientStream(callOptions, statsTraceContext);
            this.ToggleMessage = new InProcessServerStream(methodDescriptor, metadata);
        }

        class InProcessServerStream implements ServerStream {
            private Status ColorUtils;
            final StatsTraceContext ColorUtilsCompanion;
            private Metadata IsEnabledMessage;
            ClientStreamListener IsEnabledMessageCompanion;
            private final SynchronizationContext Messages_gKt;
            private ArrayDeque<StreamListener.MessageProducer> ToggleMessage = new ArrayDeque<>();
            private boolean ToggleMessageCompanion;
            private int WakelockPlusApi;
            private int WakelockPlusApiCompanion;

            @Override // io.grpc.internal.Stream
            public final void ColorUtils() {
            }

            @Override // io.grpc.internal.Stream
            public final void ColorUtils(boolean z) {
            }

            @Override // io.grpc.internal.Stream
            public final void IsEnabledMessage() {
            }

            @Override // io.grpc.internal.Stream
            public final void IsEnabledMessageCompanion(Compressor compressor) {
            }

            @Override // io.grpc.internal.ServerStream
            public final void IsEnabledMessageCompanion(Decompressor decompressor) {
            }

            @Override // io.grpc.internal.ServerStream
            public final int ToggleMessage() {
                return -1;
            }

            static /* synthetic */ void IsEnabledMessage(InProcessServerStream inProcessServerStream, ClientStreamListener clientStreamListener) {
                synchronized (inProcessServerStream) {
                    inProcessServerStream.IsEnabledMessageCompanion = clientStreamListener;
                }
            }

            InProcessServerStream(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata) {
                this.Messages_gKt = new SynchronizationContext(InProcessTransport.this.ICustomTabsCallbackStubProxy);
                List list = InProcessTransport.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                String str = methodDescriptor.ColorUtils;
                this.ColorUtilsCompanion = StatsTraceContext.ColorUtilsCompanion((List<? extends ServerStreamTracer.Factory>) list);
            }

            @Override // io.grpc.internal.ServerStream
            public final void IsEnabledMessageCompanion(ServerStreamListener serverStreamListener) {
                InProcessClientStream.ColorUtilsCompanion(InProcessStream.this.ColorUtils, serverStreamListener);
            }

            @Override // io.grpc.internal.Stream
            public final void ColorUtils(int i) {
                if (InProcessStream.this.ColorUtils.IsEnabledMessageCompanion(i)) {
                    synchronized (this) {
                        if (!this.ToggleMessageCompanion) {
                            this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda3
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.ColorUtils.IsEnabledMessageCompanion.FlutterError();
                                }
                            }, "runnable is null"));
                        }
                    }
                }
                this.Messages_gKt.IsEnabledMessage();
            }

            public boolean IsEnabledMessageCompanion(int i) {
                synchronized (this) {
                    if (this.ToggleMessageCompanion) {
                        return false;
                    }
                    int i2 = this.WakelockPlusApi;
                    boolean z = i2 > 0;
                    this.WakelockPlusApi = i2 + i;
                    while (this.WakelockPlusApi > 0 && !this.ToggleMessage.isEmpty()) {
                        this.WakelockPlusApi--;
                        final StreamListener.MessageProducer messageProducerPoll = this.ToggleMessage.poll();
                        this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda1
                            @Override // java.lang.Runnable
                            public final void run() {
                                InProcessTransport.InProcessStream.InProcessServerStream inProcessServerStream = this.IsEnabledMessageCompanion;
                                inProcessServerStream.IsEnabledMessageCompanion.ColorUtils(messageProducerPoll);
                            }
                        }, "runnable is null"));
                    }
                    if (this.ToggleMessage.isEmpty() && this.ColorUtils != null) {
                        this.ToggleMessageCompanion = true;
                        StatsTraceContext statsTraceContext = InProcessStream.this.ColorUtils.IsEnabledMessageCompanion;
                        InProcessStream.this.ColorUtils.IsEnabledMessageCompanion.ColorUtils(this.ColorUtils);
                        final Status status = this.ColorUtils;
                        final Metadata metadata = this.IsEnabledMessage;
                        this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                InProcessTransport.InProcessStream.InProcessServerStream inProcessServerStream = this.FlutterError;
                                inProcessServerStream.IsEnabledMessageCompanion.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, metadata);
                            }
                        }, "runnable is null"));
                    }
                    boolean z2 = this.WakelockPlusApi > 0;
                    this.Messages_gKt.IsEnabledMessage();
                    return !z && z2;
                }
            }

            @Override // io.grpc.internal.Stream
            public final void FlutterError(InputStream inputStream) {
                synchronized (this) {
                    if (this.ToggleMessageCompanion) {
                        return;
                    }
                    StatsTraceContext statsTraceContext = InProcessStream.this.ColorUtils.IsEnabledMessageCompanion;
                    StatsTraceContext statsTraceContext2 = InProcessStream.this.ColorUtils.IsEnabledMessageCompanion;
                    this.WakelockPlusApiCompanion++;
                    final SingleMessageProducer singleMessageProducer = new SingleMessageProducer(inputStream, (byte) 0);
                    int i = this.WakelockPlusApi;
                    if (i > 0) {
                        this.WakelockPlusApi = i - 1;
                        this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda0
                            @Override // java.lang.Runnable
                            public final void run() {
                                InProcessTransport.InProcessStream.InProcessServerStream inProcessServerStream = this.FlutterError;
                                inProcessServerStream.IsEnabledMessageCompanion.ColorUtils(singleMessageProducer);
                            }
                        }, "runnable is null"));
                    } else {
                        this.ToggleMessage.add(singleMessageProducer);
                    }
                    this.Messages_gKt.IsEnabledMessage();
                }
            }

            @Override // io.grpc.internal.Stream
            public final boolean ColorUtilsCompanion() {
                synchronized (this) {
                    if (this.ToggleMessageCompanion) {
                        return false;
                    }
                    return this.WakelockPlusApi > 0;
                }
            }

            @Override // io.grpc.internal.ServerStream
            public final void ColorUtilsCompanion(final Metadata metadata) {
                int iColorUtilsCompanion;
                if (InProcessTransport.this.ColorUtils != Integer.MAX_VALUE && (iColorUtilsCompanion = InProcessTransport.ColorUtilsCompanion(metadata)) > InProcessTransport.this.ColorUtils) {
                    Status status = Status.IsEnabledMessage;
                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Client cancelled the RPC")) {
                        status = new Status(status.ICustomTabsCallbackStub, "Client cancelled the RPC", status.ICustomTabsCallback);
                    }
                    InProcessStream.this.ColorUtils.ColorUtilsCompanion(status, status);
                    Status status2 = Status.WakelockPlusApiCodec;
                    String str = String.format(Locale.US, "Response header metadata larger than %d: %d", Integer.valueOf(InProcessTransport.this.ColorUtils), Integer.valueOf(iColorUtilsCompanion));
                    if (!Objects.equal(status2.ICustomTabsServiceDefault, str)) {
                        status2 = new Status(status2.ICustomTabsCallbackStub, str, status2.ICustomTabsCallback);
                    }
                    ColorUtilsCompanion(status2, new Metadata());
                    return;
                }
                synchronized (this) {
                    if (this.ToggleMessageCompanion) {
                        return;
                    }
                    StatsTraceContext statsTraceContext = InProcessStream.this.ColorUtils.IsEnabledMessageCompanion;
                    this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda5
                        @Override // java.lang.Runnable
                        public final void run() {
                            InProcessTransport.InProcessStream.InProcessServerStream inProcessServerStream = this.FlutterError;
                            inProcessServerStream.IsEnabledMessageCompanion.IsEnabledMessageCompanion(metadata);
                        }
                    }, "runnable is null"));
                    this.Messages_gKt.IsEnabledMessage();
                }
            }

            @Override // io.grpc.internal.ServerStream
            public final void IsEnabledMessage(Status status, Metadata metadata) {
                InProcessStream.this.ColorUtils.ColorUtilsCompanion(Status.WakelockPlusApiCompanioncodec2, status);
                if (InProcessTransport.this.ColorUtils != Integer.MAX_VALUE) {
                    int iColorUtilsCompanion = InProcessTransport.ColorUtilsCompanion(metadata) + (status.ICustomTabsServiceDefault == null ? 0 : status.ICustomTabsServiceDefault.length());
                    if (iColorUtilsCompanion > InProcessTransport.this.ColorUtils) {
                        status = Status.WakelockPlusApiCodec;
                        String str = String.format(Locale.US, "Response header metadata larger than %d: %d", Integer.valueOf(InProcessTransport.this.ColorUtils), Integer.valueOf(iColorUtilsCompanion));
                        if (!Objects.equal(status.ICustomTabsServiceDefault, str)) {
                            status = new Status(status.ICustomTabsCallbackStub, str, status.ICustomTabsCallback);
                        }
                        metadata = new Metadata();
                    }
                }
                ColorUtilsCompanion(status, metadata);
            }

            private void ColorUtilsCompanion(Status status, final Metadata metadata) {
                final Status statusIsEnabledMessageCompanion = InProcessTransport.IsEnabledMessageCompanion(status, InProcessTransport.this.ToggleMessageCompanion);
                synchronized (this) {
                    if (this.ToggleMessageCompanion) {
                        return;
                    }
                    if (this.ToggleMessage.isEmpty()) {
                        this.ToggleMessageCompanion = true;
                        StatsTraceContext statsTraceContext = InProcessStream.this.ColorUtils.IsEnabledMessageCompanion;
                        InProcessStream.this.ColorUtils.IsEnabledMessageCompanion.ColorUtils(statusIsEnabledMessageCompanion);
                        this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda6
                            @Override // java.lang.Runnable
                            public final void run() {
                                InProcessTransport.InProcessStream.InProcessServerStream inProcessServerStream = this.ColorUtils;
                                inProcessServerStream.IsEnabledMessageCompanion.ColorUtils(statusIsEnabledMessageCompanion, ClientStreamListener.RpcProgress.PROCESSED, metadata);
                            }
                        }, "runnable is null"));
                    } else {
                        this.ColorUtils = statusIsEnabledMessageCompanion;
                        this.IsEnabledMessage = metadata;
                    }
                    this.Messages_gKt.IsEnabledMessage();
                    InProcessStream.IsEnabledMessage(InProcessStream.this);
                }
            }

            @Override // io.grpc.internal.ServerStream
            public final void IsEnabledMessage(Status status) {
                Status status2 = Status.IsEnabledMessage;
                if (!Objects.equal(status2.ICustomTabsServiceDefault, "server cancelled stream")) {
                    status2 = new Status(status2.ICustomTabsCallbackStub, "server cancelled stream", status2.ICustomTabsCallback);
                }
                if (IsEnabledMessageCompanion(status2)) {
                    InProcessStream.this.ColorUtils.ColorUtilsCompanion(status, status);
                    InProcessStream.IsEnabledMessage(InProcessStream.this);
                }
            }

            public boolean IsEnabledMessageCompanion(final Status status) {
                synchronized (this) {
                    if (this.ToggleMessageCompanion) {
                        return false;
                    }
                    this.ToggleMessageCompanion = true;
                    while (true) {
                        StreamListener.MessageProducer messageProducerPoll = this.ToggleMessage.poll();
                        if (messageProducerPoll == null) {
                            InProcessStream.this.ColorUtils.IsEnabledMessageCompanion.ColorUtils(status);
                            this.Messages_gKt.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessServerStream$$ExternalSyntheticLambda4
                                @Override // java.lang.Runnable
                                public final void run() {
                                    InProcessTransport.InProcessStream.InProcessServerStream inProcessServerStream = this.FlutterError;
                                    inProcessServerStream.IsEnabledMessageCompanion.ColorUtils(status, ClientStreamListener.RpcProgress.PROCESSED, new Metadata());
                                }
                            }, "runnable is null"));
                            this.Messages_gKt.IsEnabledMessage();
                            return true;
                        }
                        while (true) {
                            InputStream inputStreamFlutterError = messageProducerPoll.FlutterError();
                            if (inputStreamFlutterError != null) {
                                try {
                                    inputStreamFlutterError.close();
                                } catch (Throwable th) {
                                    InProcessTransport.IsEnabledMessage.log(Level.WARNING, "Exception closing stream", th);
                                }
                            }
                        }
                    }
                }
            }

            @Override // io.grpc.internal.ServerStream
            public final Attributes FlutterError() {
                return InProcessTransport.this.WakelockPlusApiCompanioncodec2;
            }

            @Override // io.grpc.internal.ServerStream
            public final String IsEnabledMessageCompanion() {
                return InProcessStream.this.ColorUtilsCompanion;
            }

            @Override // io.grpc.internal.ServerStream
            public final StatsTraceContext P_() {
                return this.ColorUtilsCompanion;
            }
        }

        class InProcessClientStream implements ClientStream {
            final CallOptions ColorUtils;
            ServerStreamListener ColorUtilsCompanion;
            private boolean FlutterError;
            final StatsTraceContext IsEnabledMessageCompanion;
            private int Messages_gKt;
            private final SynchronizationContext ToggleMessage;
            private boolean ToggleMessageCompanion;
            private ArrayDeque<StreamListener.MessageProducer> WakelockPlusApi = new ArrayDeque<>();
            private int WakelockPlusApiCompanion;

            @Override // io.grpc.internal.Stream
            public final void ColorUtils() {
            }

            @Override // io.grpc.internal.ClientStream
            public final void ColorUtils(InsightBuilder insightBuilder) {
            }

            @Override // io.grpc.internal.Stream
            public final void ColorUtils(boolean z) {
            }

            @Override // io.grpc.internal.ClientStream
            public final void ColorUtilsCompanion(int i) {
            }

            @Override // io.grpc.internal.ClientStream
            public final void FlutterError(int i) {
            }

            @Override // io.grpc.internal.ClientStream
            public final void FlutterError(boolean z) {
            }

            @Override // io.grpc.internal.Stream
            public final void IsEnabledMessage() {
            }

            @Override // io.grpc.internal.ClientStream
            public final void IsEnabledMessage(DecompressorRegistry decompressorRegistry) {
            }

            @Override // io.grpc.internal.Stream
            public final void IsEnabledMessageCompanion(Compressor compressor) {
            }

            static /* synthetic */ void ColorUtilsCompanion(InProcessClientStream inProcessClientStream, ServerStreamListener serverStreamListener) {
                synchronized (inProcessClientStream) {
                    inProcessClientStream.ColorUtilsCompanion = serverStreamListener;
                }
            }

            InProcessClientStream(CallOptions callOptions, StatsTraceContext statsTraceContext) {
                this.ToggleMessage = new SynchronizationContext(InProcessTransport.this.ICustomTabsCallbackStubProxy);
                this.ColorUtils = callOptions;
                this.IsEnabledMessageCompanion = statsTraceContext;
            }

            @Override // io.grpc.internal.Stream
            public final void ColorUtils(int i) {
                if (InProcessStream.this.ToggleMessage.IsEnabledMessageCompanion(i)) {
                    synchronized (this) {
                        if (!this.FlutterError) {
                            this.ToggleMessage.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessClientStream$$ExternalSyntheticLambda0
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.ColorUtilsCompanion.ColorUtilsCompanion.FlutterError();
                                }
                            }, "runnable is null"));
                        }
                    }
                    this.ToggleMessage.IsEnabledMessage();
                }
            }

            public boolean IsEnabledMessageCompanion(int i) {
                synchronized (this) {
                    if (this.FlutterError) {
                        return false;
                    }
                    int i2 = this.Messages_gKt;
                    boolean z = i2 > 0;
                    this.Messages_gKt = i2 + i;
                    while (this.Messages_gKt > 0 && !this.WakelockPlusApi.isEmpty()) {
                        this.Messages_gKt--;
                        final StreamListener.MessageProducer messageProducerPoll = this.WakelockPlusApi.poll();
                        this.ToggleMessage.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessClientStream$$ExternalSyntheticLambda3
                            @Override // java.lang.Runnable
                            public final void run() {
                                InProcessTransport.InProcessStream.InProcessClientStream inProcessClientStream = this.FlutterError;
                                inProcessClientStream.ColorUtilsCompanion.ColorUtils(messageProducerPoll);
                            }
                        }, "runnable is null"));
                    }
                    if (this.WakelockPlusApi.isEmpty() && this.ToggleMessageCompanion) {
                        this.ToggleMessageCompanion = false;
                        this.ToggleMessage.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessClientStream$$ExternalSyntheticLambda4
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.IsEnabledMessage.ColorUtilsCompanion.IsEnabledMessageCompanion();
                            }
                        }, "runnable is null"));
                    }
                    boolean z2 = this.Messages_gKt > 0;
                    this.ToggleMessage.IsEnabledMessage();
                    return !z && z2;
                }
            }

            @Override // io.grpc.internal.Stream
            public final void FlutterError(InputStream inputStream) {
                synchronized (this) {
                    if (this.FlutterError) {
                        return;
                    }
                    StatsTraceContext statsTraceContext = InProcessStream.this.ToggleMessage.ColorUtilsCompanion;
                    StatsTraceContext statsTraceContext2 = InProcessStream.this.ToggleMessage.ColorUtilsCompanion;
                    this.WakelockPlusApiCompanion++;
                    final SingleMessageProducer singleMessageProducer = new SingleMessageProducer(inputStream, (byte) 0);
                    int i = this.Messages_gKt;
                    if (i > 0) {
                        this.Messages_gKt = i - 1;
                        this.ToggleMessage.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessClientStream$$ExternalSyntheticLambda5
                            @Override // java.lang.Runnable
                            public final void run() {
                                InProcessTransport.InProcessStream.InProcessClientStream inProcessClientStream = this.FlutterError;
                                inProcessClientStream.ColorUtilsCompanion.ColorUtils(singleMessageProducer);
                            }
                        }, "runnable is null"));
                    } else {
                        this.WakelockPlusApi.add(singleMessageProducer);
                    }
                    this.ToggleMessage.IsEnabledMessage();
                }
            }

            @Override // io.grpc.internal.Stream
            public final boolean ColorUtilsCompanion() {
                synchronized (this) {
                    if (this.FlutterError) {
                        return false;
                    }
                    return this.Messages_gKt > 0;
                }
            }

            @Override // io.grpc.internal.ClientStream
            public final void IsEnabledMessage(Status status) {
                Status statusIsEnabledMessageCompanion = InProcessTransport.IsEnabledMessageCompanion(status, InProcessTransport.this.ToggleMessageCompanion);
                if (ColorUtilsCompanion(statusIsEnabledMessageCompanion, statusIsEnabledMessageCompanion)) {
                    InProcessStream.this.ToggleMessage.IsEnabledMessageCompanion(status);
                    InProcessStream.IsEnabledMessage(InProcessStream.this);
                }
            }

            public boolean ColorUtilsCompanion(final Status status, Status status2) {
                synchronized (this) {
                    if (this.FlutterError) {
                        return false;
                    }
                    this.FlutterError = true;
                    while (true) {
                        StreamListener.MessageProducer messageProducerPoll = this.WakelockPlusApi.poll();
                        if (messageProducerPoll == null) {
                            InProcessStream.this.ToggleMessage.ColorUtilsCompanion.ColorUtils(status2);
                            this.ToggleMessage.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessClientStream$$ExternalSyntheticLambda1
                                @Override // java.lang.Runnable
                                public final void run() {
                                    InProcessTransport.InProcessStream.InProcessClientStream inProcessClientStream = this.ColorUtilsCompanion;
                                    inProcessClientStream.ColorUtilsCompanion.ColorUtils(status);
                                }
                            }, "runnable is null"));
                            this.ToggleMessage.IsEnabledMessage();
                            return true;
                        }
                        while (true) {
                            InputStream inputStreamFlutterError = messageProducerPoll.FlutterError();
                            if (inputStreamFlutterError != null) {
                                try {
                                    inputStreamFlutterError.close();
                                } catch (Throwable th) {
                                    InProcessTransport.IsEnabledMessage.log(Level.WARNING, "Exception closing stream", th);
                                }
                            }
                        }
                    }
                }
            }

            @Override // io.grpc.internal.ClientStream
            public final void IsEnabledMessageCompanion() {
                synchronized (this) {
                    if (this.FlutterError) {
                        return;
                    }
                    if (this.WakelockPlusApi.isEmpty()) {
                        this.ToggleMessage.IsEnabledMessageCompanion.add((Runnable) Preconditions.checkNotNull(new Runnable() { // from class: io.grpc.inprocess.InProcessTransport$InProcessStream$InProcessClientStream$$ExternalSyntheticLambda2
                            @Override // java.lang.Runnable
                            public final void run() {
                                this.ColorUtilsCompanion.ColorUtilsCompanion.IsEnabledMessageCompanion();
                            }
                        }, "runnable is null"));
                    } else {
                        this.ToggleMessageCompanion = true;
                    }
                    this.ToggleMessage.IsEnabledMessage();
                }
            }

            @Override // io.grpc.internal.ClientStream
            public final void ColorUtilsCompanion(String str) {
                InProcessStream.this.ColorUtilsCompanion = str;
            }

            @Override // io.grpc.internal.ClientStream
            public final void FlutterError(ClientStreamListener clientStreamListener) {
                InProcessServerStream.IsEnabledMessage(InProcessStream.this.ToggleMessage, clientStreamListener);
                synchronized (InProcessTransport.this) {
                    InProcessTransport.this._CREATION.add(InProcessStream.this);
                    if (GrpcUtil.ColorUtilsCompanion(this.ColorUtils)) {
                        InProcessTransport.this.WakelockPlusApi.IsEnabledMessageCompanion(InProcessStream.this, true);
                    }
                    InProcessTransport.this.ICustomTabsCallback.FlutterError(InProcessStream.this.ToggleMessage, InProcessStream.this.WakelockPlusApiCompanion.ColorUtils, InProcessStream.this.IsEnabledMessageCompanion);
                }
            }

            @Override // io.grpc.internal.ClientStream
            public final Attributes FlutterError() {
                return InProcessTransport.this.ColorUtilsCompanion;
            }

            @Override // io.grpc.internal.ClientStream
            public final void IsEnabledMessage(Deadline deadline) {
                InProcessStream.this.IsEnabledMessageCompanion.ColorUtils(GrpcUtil.ICustomTabsCallback);
                InProcessStream.this.IsEnabledMessageCompanion.FlutterError(GrpcUtil.ICustomTabsCallback, Long.valueOf(Math.max(0L, deadline.FlutterError(TimeUnit.NANOSECONDS))));
            }
        }
    }

    static class SingleMessageProducer implements StreamListener.MessageProducer {
        private InputStream IsEnabledMessageCompanion;

        /* synthetic */ SingleMessageProducer(InputStream inputStream, byte b) {
            this(inputStream);
        }

        private SingleMessageProducer(InputStream inputStream) {
            this.IsEnabledMessageCompanion = inputStream;
        }

        @Override // io.grpc.internal.StreamListener.MessageProducer
        @Nullable
        public final InputStream FlutterError() {
            InputStream inputStream = this.IsEnabledMessageCompanion;
            this.IsEnabledMessageCompanion = null;
            return inputStream;
        }
    }

    static /* synthetic */ Status IsEnabledMessageCompanion(Status status, boolean z) {
        if (status == null) {
            return null;
        }
        Status statusFlutterError = Status.FlutterError(status.ICustomTabsCallbackStub._BOUNDARY);
        String str = status.ICustomTabsServiceDefault;
        if (!Objects.equal(statusFlutterError.ICustomTabsServiceDefault, str)) {
            statusFlutterError = new Status(statusFlutterError.ICustomTabsCallbackStub, str, statusFlutterError.ICustomTabsCallback);
        }
        if (!z) {
            return statusFlutterError;
        }
        Throwable th = status.ICustomTabsCallback;
        return Objects.equal(statusFlutterError.ICustomTabsCallback, th) ? statusFlutterError : new Status(statusFlutterError.ICustomTabsCallbackStub, statusFlutterError.ICustomTabsServiceDefault, th);
    }

    @Override // io.grpc.internal.ServerTransport
    public final ScheduledExecutorService IsEnabledMessage() {
        return this.ArtificialStackFrames;
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.Messages_gKt;
    }
}
