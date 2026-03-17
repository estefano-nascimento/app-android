package io.grpc.internal;

import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.MoreExecutors;
import com.google.common.util.concurrent.SettableFuture;
import io.grpc.Attributes;
import io.grpc.BinaryLog;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.Contexts;
import io.grpc.Deadline;
import io.grpc.Decompressor;
import io.grpc.DecompressorRegistry;
import io.grpc.HandlerRegistry;
import io.grpc.InternalChannelz;
import io.grpc.InternalInstrumented;
import io.grpc.InternalLogId;
import io.grpc.InternalServerInterceptors;
import io.grpc.InternalStatus;
import io.grpc.InternalWithLogId;
import io.grpc.Metadata;
import io.grpc.PersistentHashArrayMappedTrie;
import io.grpc.Server;
import io.grpc.ServerCall;
import io.grpc.ServerCallExecutorSupplier;
import io.grpc.ServerCallHandler;
import io.grpc.ServerInterceptor;
import io.grpc.ServerMethodDefinition;
import io.grpc.ServerStreamTracer;
import io.grpc.ServerTransportFilter;
import io.grpc.Status;
import io.grpc.StreamTracer;
import io.grpc.internal.ServerCallImpl;
import io.grpc.internal.StreamListener;
import io.perfmark.Link;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.FutureTask;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerImpl extends Server implements InternalInstrumented<InternalChannelz.ServerStats> {
    private final Object ArtificialStackFrames;
    private final InternalChannelz ColorUtilsCompanion;
    private boolean CoroutineDebuggingKt;
    private final HandlerRegistry ICustomTabsCallback;
    private boolean ICustomTabsCallbackDefault;
    private final Deadline.Ticker ICustomTabsCallbackStub;
    private boolean ICustomTabsCallbackStubProxy;
    private Status ICustomTabsCallback_Parcel;
    private final InternalServer ICustomTabsService;
    private final List<ServerTransportFilter> ICustomTabsServiceDefault;
    private final Set<ServerTransport> ICustomTabsServiceStubProxy;
    private boolean ICustomTabsService_Parcel;
    private final BinaryLog IsEnabledMessage;
    private final ObjectPool<? extends Executor> Messages_gKt;
    private final ServerCallExecutorSupplier ToggleMessage;
    private final DecompressorRegistry ToggleMessageCompanion;
    private Executor WakelockPlusApi;
    private final InternalLogId WakelockPlusApiCodec;
    private final CompressorRegistry WakelockPlusApiCompanion;
    private final long WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final ServerInterceptor[] WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final HandlerRegistry WakelockPlusApiCompanioncodec2;
    private final CallTracer _BOUNDARY;
    private final Context _CREATION;
    private static final Logger FlutterError = Logger.getLogger(ServerImpl.class.getName());
    private static final ServerStreamListener ColorUtils = new NoopListener(0);

    static /* synthetic */ boolean CoroutineDebuggingKt(ServerImpl serverImpl) {
        serverImpl.ICustomTabsCallbackDefault = true;
        return true;
    }

    static /* synthetic */ void IsEnabledMessage(ServerImpl serverImpl, ServerTransport serverTransport) {
        synchronized (serverImpl.ArtificialStackFrames) {
            if (!serverImpl.ICustomTabsServiceStubProxy.remove(serverTransport)) {
                throw new AssertionError("Transport already removed");
            }
            InternalChannelz.IsEnabledMessage(serverImpl.ColorUtilsCompanion.ColorUtils.get(Long.valueOf(InternalChannelz.FlutterError((InternalWithLogId) serverImpl))), serverTransport);
            serverImpl.FlutterError();
        }
    }

    static /* synthetic */ boolean _BOUNDARY(ServerImpl serverImpl) {
        serverImpl.ICustomTabsService_Parcel = true;
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void FlutterError() {
        synchronized (this.ArtificialStackFrames) {
            if (this.CoroutineDebuggingKt && this.ICustomTabsServiceStubProxy.isEmpty() && this.ICustomTabsService_Parcel) {
                if (this.ICustomTabsCallbackStubProxy) {
                    throw new AssertionError("Server already terminated");
                }
                this.ICustomTabsCallbackStubProxy = true;
                this.ColorUtilsCompanion.FlutterError((InternalInstrumented<InternalChannelz.ServerStats>) this);
                Executor executor = this.WakelockPlusApi;
                if (executor != null) {
                    this.Messages_gKt.ColorUtilsCompanion(executor);
                    this.WakelockPlusApi = null;
                }
                this.ArtificialStackFrames.notifyAll();
            }
        }
    }

    final class ServerListenerImpl implements ServerListener {
        final /* synthetic */ ServerImpl FlutterError;

        @Override // io.grpc.internal.ServerListener
        public final ServerTransportListener IsEnabledMessageCompanion(ServerTransport serverTransport) {
            synchronized (this.FlutterError.ArtificialStackFrames) {
                this.FlutterError.ICustomTabsServiceStubProxy.add(serverTransport);
            }
            final ServerTransportListenerImpl serverTransportListenerImpl = this.FlutterError.new ServerTransportListenerImpl(serverTransport);
            if (ServerImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0 != Long.MAX_VALUE) {
                serverTransportListenerImpl.IsEnabledMessage = serverTransportListenerImpl.ColorUtilsCompanion.IsEnabledMessage().schedule(new Runnable() { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1TransportShutdownNow
                    @Override // java.lang.Runnable
                    public void run() {
                        ServerTransport serverTransport2 = ServerTransportListenerImpl.this.ColorUtilsCompanion;
                        Status status = Status.IsEnabledMessage;
                        if (!Objects.equal(status.ICustomTabsServiceDefault, "Handshake timeout exceeded")) {
                            status = new Status(status.ICustomTabsCallbackStub, "Handshake timeout exceeded", status.ICustomTabsCallback);
                        }
                        serverTransport2.FlutterError(status);
                    }
                }, ServerImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0, TimeUnit.MILLISECONDS);
            } else {
                serverTransportListenerImpl.IsEnabledMessage = new FutureTask(new Runnable() { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1
                    @Override // java.lang.Runnable
                    public void run() {
                    }
                }, null);
            }
            InternalChannelz internalChannelz = ServerImpl.this.ColorUtilsCompanion;
            ServerImpl serverImpl = ServerImpl.this;
            InternalChannelz.ColorUtilsCompanion(internalChannelz.ColorUtils.get(Long.valueOf(InternalChannelz.FlutterError((InternalWithLogId) serverImpl))), serverTransportListenerImpl.ColorUtilsCompanion);
            return serverTransportListenerImpl;
        }

        @Override // io.grpc.internal.ServerListener
        public final void ColorUtils() {
            synchronized (this.FlutterError.ArtificialStackFrames) {
                if (this.FlutterError.ICustomTabsCallbackDefault) {
                    return;
                }
                ArrayList<ServerTransport> arrayList = new ArrayList(this.FlutterError.ICustomTabsServiceStubProxy);
                Status status = this.FlutterError.ICustomTabsCallback_Parcel;
                ServerImpl.CoroutineDebuggingKt(this.FlutterError);
                for (ServerTransport serverTransport : arrayList) {
                    if (status == null) {
                        serverTransport.Q_();
                    } else {
                        serverTransport.FlutterError(status);
                    }
                }
                synchronized (this.FlutterError.ArtificialStackFrames) {
                    ServerImpl._BOUNDARY(this.FlutterError);
                    this.FlutterError.FlutterError();
                }
            }
        }
    }

    final class ServerTransportListenerImpl implements ServerTransportListener {
        private Attributes ColorUtils;
        final ServerTransport ColorUtilsCompanion;
        Future<?> IsEnabledMessage;

        ServerTransportListenerImpl(ServerTransport serverTransport) {
            this.ColorUtilsCompanion = serverTransport;
        }

        @Override // io.grpc.internal.ServerTransportListener
        public final Attributes ColorUtils(Attributes attributes) {
            this.IsEnabledMessage.cancel(false);
            this.IsEnabledMessage = null;
            Iterator it = ServerImpl.this.ICustomTabsServiceDefault.iterator();
            while (it.hasNext()) {
                attributes = (Attributes) Preconditions.checkNotNull(ServerTransportFilter.IsEnabledMessageCompanion(attributes), "Filter %s returned null", (ServerTransportFilter) it.next());
            }
            this.ColorUtils = attributes;
            return attributes;
        }

        @Override // io.grpc.internal.ServerTransportListener
        public final void ColorUtils() {
            Future<?> future = this.IsEnabledMessage;
            if (future != null) {
                future.cancel(false);
                this.IsEnabledMessage = null;
            }
            for (ServerTransportFilter serverTransportFilter : ServerImpl.this.ICustomTabsServiceDefault) {
            }
            ServerImpl.IsEnabledMessage(ServerImpl.this, this.ColorUtilsCompanion);
        }

        @Override // io.grpc.internal.ServerTransportListener
        public final void FlutterError(ServerStream serverStream, String str, Metadata metadata) {
            Executor serializingExecutor;
            boolean z;
            ScheduledExecutorService scheduledExecutorService;
            Context.CancellableContext cancellableContext;
            serverStream.ToggleMessage();
            Tag tagColorUtils = PerfMark.ColorUtils();
            PerfMark.WakelockPlusApi();
            try {
                if (ServerImpl.this.ToggleMessage != null || ServerImpl.this.WakelockPlusApi != MoreExecutors.directExecutor()) {
                    serializingExecutor = new SerializingExecutor(ServerImpl.this.WakelockPlusApi);
                } else {
                    serializingExecutor = new SerializeReentrantCallsDirectExecutor();
                    serverStream.IsEnabledMessage();
                }
                Executor executor = serializingExecutor;
                Metadata.Key<String> key = GrpcUtil.WakelockPlusApiCompanioncodec2;
                int i = 0;
                while (true) {
                    z = true;
                    if (i >= metadata.FlutterError) {
                        break;
                    }
                    if (Metadata.FlutterError(key.IsEnabledMessageCompanion, (byte[]) metadata.IsEnabledMessageCompanion[i * 2])) {
                        String str2 = (String) metadata.IsEnabledMessage(GrpcUtil.WakelockPlusApiCompanioncodec2);
                        DecompressorRegistry.DecompressorInfo decompressorInfo = ServerImpl.this.ToggleMessageCompanion.FlutterError.get(str2);
                        Decompressor decompressor = decompressorInfo != null ? decompressorInfo.FlutterError : null;
                        if (decompressor != null) {
                            serverStream.IsEnabledMessageCompanion(decompressor);
                        } else {
                            serverStream.IsEnabledMessageCompanion(ServerImpl.ColorUtils);
                            Status status = Status._CREATION;
                            String str3 = String.format("Can't find decompressor for %s", str2);
                            if (!Objects.equal(status.ICustomTabsServiceDefault, str3)) {
                                status = new Status(status.ICustomTabsCallbackStub, str3, status.ICustomTabsCallback);
                            }
                            serverStream.IsEnabledMessage(status, new Metadata());
                        }
                    } else {
                        i++;
                    }
                }
                StatsTraceContext statsTraceContext = (StatsTraceContext) Preconditions.checkNotNull(serverStream.P_(), "statsTraceCtx not present from stream");
                Long l = (Long) metadata.IsEnabledMessage(GrpcUtil.ICustomTabsCallback);
                Context contextIsEnabledMessageCompanion = (Context) Preconditions.checkNotNull(ServerImpl.this._CREATION, "context");
                for (StreamTracer streamTracer : statsTraceContext.IsEnabledMessage) {
                    contextIsEnabledMessageCompanion = ServerStreamTracer.IsEnabledMessageCompanion(contextIsEnabledMessageCompanion);
                    Preconditions.checkNotNull(contextIsEnabledMessageCompanion, "%s returns null context", streamTracer);
                }
                Context context = new Context(contextIsEnabledMessageCompanion, PersistentHashArrayMappedTrie.ColorUtils(contextIsEnabledMessageCompanion.IsEnabledMessage, io.grpc.InternalServer.ColorUtils, ServerImpl.this));
                if (l != null) {
                    Deadline deadlineIsEnabledMessageCompanion = Deadline.IsEnabledMessageCompanion(l.longValue(), TimeUnit.NANOSECONDS, ServerImpl.this.ICustomTabsCallbackStub);
                    ScheduledExecutorService scheduledExecutorServiceIsEnabledMessage = this.ColorUtilsCompanion.IsEnabledMessage();
                    Context.IsEnabledMessage(deadlineIsEnabledMessageCompanion, "deadline");
                    Context.IsEnabledMessage(scheduledExecutorServiceIsEnabledMessage, "scheduler");
                    Deadline deadlineColorUtilsCompanion = context.ColorUtilsCompanion();
                    if (deadlineColorUtilsCompanion != null) {
                        deadlineColorUtilsCompanion.IsEnabledMessage(deadlineIsEnabledMessageCompanion);
                        scheduledExecutorService = scheduledExecutorServiceIsEnabledMessage;
                        long j = deadlineColorUtilsCompanion.FlutterError - deadlineIsEnabledMessageCompanion.FlutterError;
                        if (j < 0 || j <= 0) {
                            deadlineIsEnabledMessageCompanion = deadlineColorUtilsCompanion;
                            z = false;
                        }
                    } else {
                        scheduledExecutorService = scheduledExecutorServiceIsEnabledMessage;
                    }
                    Context.CancellableContext cancellableContext2 = new Context.CancellableContext(context, deadlineIsEnabledMessageCompanion, (byte) 0);
                    if (z) {
                        Context.CancellableContext.IsEnabledMessage(cancellableContext2, deadlineIsEnabledMessageCompanion, scheduledExecutorService);
                    }
                    cancellableContext = cancellableContext2;
                } else {
                    cancellableContext = new Context.CancellableContext(context, (byte) 0);
                }
                Link linkToggleMessage = PerfMark.ToggleMessage();
                JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener = new JumpToApplicationThreadServerStreamListener(executor, ServerImpl.this.WakelockPlusApi, serverStream, cancellableContext, tagColorUtils);
                serverStream.IsEnabledMessageCompanion(jumpToApplicationThreadServerStreamListener);
                SettableFuture settableFutureCreate = SettableFuture.create();
                executor.execute(new ContextRunnable(cancellableContext, tagColorUtils, linkToggleMessage, str, serverStream, jumpToApplicationThreadServerStreamListener, settableFutureCreate, statsTraceContext, metadata, executor) { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1MethodLookup
                    final /* synthetic */ Metadata ColorUtils;
                    final /* synthetic */ Context.CancellableContext ColorUtilsCompanion;
                    final /* synthetic */ JumpToApplicationThreadServerStreamListener IsEnabledMessage;
                    final /* synthetic */ SettableFuture IsEnabledMessageCompanion;
                    final /* synthetic */ String Messages_gKt;
                    final /* synthetic */ Link ToggleMessage;
                    final /* synthetic */ StatsTraceContext ToggleMessageCompanion;
                    final /* synthetic */ Tag WakelockPlusApi;
                    final /* synthetic */ ServerStream WakelockPlusApiCompanion;
                    final /* synthetic */ Executor WakelockPlusApiCompanionExternalSyntheticLambda1;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(cancellableContext);
                        this.ColorUtilsCompanion = cancellableContext;
                        this.WakelockPlusApi = tagColorUtils;
                        this.ToggleMessage = linkToggleMessage;
                        this.Messages_gKt = str;
                        this.WakelockPlusApiCompanion = serverStream;
                        this.IsEnabledMessage = jumpToApplicationThreadServerStreamListener;
                        this.IsEnabledMessageCompanion = settableFutureCreate;
                        this.ToggleMessageCompanion = statsTraceContext;
                        this.ColorUtils = metadata;
                        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = executor;
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Executor executorFlutterError;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            ServerMethodDefinition<?, ?> serverMethodDefinitionIsEnabledMessageCompanion = ServerImpl.this.ICustomTabsCallback.IsEnabledMessageCompanion(this.Messages_gKt);
                            if (serverMethodDefinitionIsEnabledMessageCompanion == null) {
                                HandlerRegistry handlerRegistry = ServerImpl.this.WakelockPlusApiCompanioncodec2;
                                String str4 = this.Messages_gKt;
                                this.WakelockPlusApiCompanion.IsEnabledMessageCompanion();
                                serverMethodDefinitionIsEnabledMessageCompanion = handlerRegistry.IsEnabledMessageCompanion(str4);
                            }
                            if (serverMethodDefinitionIsEnabledMessageCompanion == null) {
                                Status status2 = Status._CREATION;
                                StringBuilder sb = new StringBuilder("Method not found: ");
                                sb.append(this.Messages_gKt);
                                String string = sb.toString();
                                if (!Objects.equal(status2.ICustomTabsServiceDefault, string)) {
                                    status2 = new Status(status2.ICustomTabsCallbackStub, string, status2.ICustomTabsCallback);
                                }
                                this.IsEnabledMessage.IsEnabledMessage(ServerImpl.ColorUtils);
                                this.WakelockPlusApiCompanion.IsEnabledMessage(status2, new Metadata());
                                this.ColorUtilsCompanion.ColorUtilsCompanion(null);
                                this.IsEnabledMessageCompanion.cancel(false);
                            } else {
                                ServerMethodDefinition serverMethodDefinitionFlutterError = ServerTransportListenerImpl.FlutterError(ServerTransportListenerImpl.this, this.WakelockPlusApiCompanion, serverMethodDefinitionIsEnabledMessageCompanion, this.ToggleMessageCompanion);
                                ServerCallImpl serverCallImpl = new ServerCallImpl(this.WakelockPlusApiCompanion, serverMethodDefinitionFlutterError.ColorUtilsCompanion, this.ColorUtils, this.ColorUtilsCompanion, ServerImpl.this.ToggleMessageCompanion, ServerImpl.this.WakelockPlusApiCompanion, ServerImpl.this._BOUNDARY, this.WakelockPlusApi);
                                if (ServerImpl.this.ToggleMessage != null && (executorFlutterError = ServerImpl.this.ToggleMessage.FlutterError()) != null) {
                                    SerializingExecutor serializingExecutor2 = (SerializingExecutor) this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                    Preconditions.checkNotNull(executorFlutterError, "'executor' must not be null.");
                                    serializingExecutor2.ColorUtilsCompanion = executorFlutterError;
                                }
                                this.IsEnabledMessageCompanion.set(ServerTransportListenerImpl.this.new ServerCallParameters(serverCallImpl, serverMethodDefinitionFlutterError.FlutterError));
                            }
                        } catch (Throwable th) {
                            try {
                                this.IsEnabledMessage.IsEnabledMessage(ServerImpl.ColorUtils);
                                this.WakelockPlusApiCompanion.IsEnabledMessage(Status.FlutterError(th), new Metadata());
                                this.ColorUtilsCompanion.ColorUtilsCompanion(null);
                                this.IsEnabledMessageCompanion.cancel(false);
                                throw th;
                            } finally {
                                PerfMark.WakelockPlusApiCodec();
                            }
                        }
                    }
                });
                executor.execute(new ContextRunnable(cancellableContext, tagColorUtils, linkToggleMessage, settableFutureCreate, str, metadata, serverStream, jumpToApplicationThreadServerStreamListener) { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1HandleServerCall
                    final /* synthetic */ SettableFuture ColorUtils;
                    final /* synthetic */ JumpToApplicationThreadServerStreamListener ColorUtilsCompanion;
                    final /* synthetic */ Metadata FlutterError;
                    final /* synthetic */ Context.CancellableContext IsEnabledMessageCompanion;
                    final /* synthetic */ Link Messages_gKt;
                    final /* synthetic */ Tag ToggleMessage;
                    final /* synthetic */ String WakelockPlusApi;
                    final /* synthetic */ ServerStream WakelockPlusApiCompanion;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(cancellableContext);
                        this.IsEnabledMessageCompanion = cancellableContext;
                        this.ToggleMessage = tagColorUtils;
                        this.Messages_gKt = linkToggleMessage;
                        this.ColorUtils = settableFutureCreate;
                        this.WakelockPlusApi = str;
                        this.FlutterError = metadata;
                        this.WakelockPlusApiCompanion = serverStream;
                        this.ColorUtilsCompanion = jumpToApplicationThreadServerStreamListener;
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            ServerStreamListener serverStreamListener = ServerImpl.ColorUtils;
                            if (!this.ColorUtils.isCancelled()) {
                                try {
                                    this.ColorUtilsCompanion.IsEnabledMessage(ServerTransportListenerImpl.ColorUtils(this.WakelockPlusApi, (ServerCallParameters) Futures.getDone(this.ColorUtils), this.FlutterError));
                                    this.IsEnabledMessageCompanion.ColorUtilsCompanion(new Context.CancellationListener() { // from class: io.grpc.internal.ServerImpl.ServerTransportListenerImpl.1HandleServerCall.1ServerStreamCancellationListener
                                        @Override // io.grpc.Context.CancellationListener
                                        public final void ColorUtils(Context context2) {
                                            Status statusIsEnabledMessage = Contexts.IsEnabledMessage(context2);
                                            if (Status.ToggleMessage.ICustomTabsCallbackStub.equals(statusIsEnabledMessage.ICustomTabsCallbackStub)) {
                                                C1HandleServerCall.this.WakelockPlusApiCompanion.IsEnabledMessage(statusIsEnabledMessage);
                                            }
                                        }
                                    }, MoreExecutors.directExecutor());
                                } finally {
                                }
                            }
                        } finally {
                            PerfMark.WakelockPlusApiCodec();
                        }
                    }
                });
            } finally {
                PerfMark.WakelockPlusApiCodec();
            }
        }

        final class ServerCallParameters<ReqT, RespT> {
            ServerCallImpl<ReqT, RespT> ColorUtils;
            ServerCallHandler<ReqT, RespT> ColorUtilsCompanion;

            public ServerCallParameters(ServerCallImpl<ReqT, RespT> serverCallImpl, ServerCallHandler<ReqT, RespT> serverCallHandler) {
                this.ColorUtils = serverCallImpl;
                this.ColorUtilsCompanion = serverCallHandler;
            }
        }

        static /* synthetic */ ServerMethodDefinition FlutterError(ServerTransportListenerImpl serverTransportListenerImpl, ServerStream serverStream, ServerMethodDefinition serverMethodDefinition, StatsTraceContext statsTraceContext) {
            ServerCallInfoImpl serverCallInfoImpl = new ServerCallInfoImpl(serverMethodDefinition.ColorUtilsCompanion, serverStream.FlutterError(), serverStream.IsEnabledMessageCompanion());
            for (StreamTracer streamTracer : statsTraceContext.IsEnabledMessage) {
                ServerStreamTracer.ReadOnlyServerCall.ColorUtils(serverCallInfoImpl);
            }
            ServerCallHandler serverCallHandlerIsEnabledMessage = serverMethodDefinition.FlutterError;
            for (ServerInterceptor serverInterceptor : ServerImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                serverCallHandlerIsEnabledMessage = InternalServerInterceptors.IsEnabledMessage(serverInterceptor, serverCallHandlerIsEnabledMessage);
            }
            return ServerImpl.this.IsEnabledMessage != null ? ServerImpl.this.IsEnabledMessage.IsEnabledMessage() : new ServerMethodDefinition(serverMethodDefinition.ColorUtilsCompanion, serverCallHandlerIsEnabledMessage);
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
        static /* synthetic */ ServerStreamListener ColorUtils(String str, ServerCallParameters serverCallParameters, Metadata metadata) {
            ServerCall.Listener listenerIsEnabledMessageCompanion = serverCallParameters.ColorUtilsCompanion.IsEnabledMessageCompanion(serverCallParameters.ColorUtils, metadata);
            if (listenerIsEnabledMessageCompanion == null) {
                StringBuilder sb = new StringBuilder("startCall() returned a null listener for method ");
                sb.append(str);
                throw new NullPointerException(sb.toString());
            }
            ServerCallImpl<ReqT, RespT> serverCallImpl = serverCallParameters.ColorUtils;
            return new ServerCallImpl.ServerStreamListenerImpl(serverCallImpl, listenerIsEnabledMessageCompanion, serverCallImpl.IsEnabledMessageCompanion);
        }
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("logId", this.WakelockPlusApiCodec.ColorUtils).add("transportServer", this.ICustomTabsService).toString();
    }

    static final class NoopListener implements ServerStreamListener {
        @Override // io.grpc.internal.ServerStreamListener
        public final void ColorUtils(Status status) {
        }

        @Override // io.grpc.internal.StreamListener
        public final void FlutterError() {
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void IsEnabledMessageCompanion() {
        }

        private NoopListener() {
        }

        /* synthetic */ NoopListener(byte b) {
            this();
        }

        @Override // io.grpc.internal.StreamListener
        public final void ColorUtils(StreamListener.MessageProducer messageProducer) {
            while (true) {
                InputStream inputStreamFlutterError = messageProducer.FlutterError();
                if (inputStreamFlutterError == null) {
                    return;
                }
                try {
                    inputStreamFlutterError.close();
                } catch (IOException e) {
                    while (true) {
                        InputStream inputStreamFlutterError2 = messageProducer.FlutterError();
                        if (inputStreamFlutterError2 != null) {
                            try {
                                inputStreamFlutterError2.close();
                            } catch (IOException e2) {
                                ServerImpl.FlutterError.log(Level.WARNING, "Exception closing stream", (Throwable) e2);
                            }
                        } else {
                            throw new RuntimeException(e);
                        }
                    }
                }
            }
        }
    }

    static final class JumpToApplicationThreadServerStreamListener implements ServerStreamListener {
        private final ServerStream ColorUtils;
        private final Executor ColorUtilsCompanion;
        private ServerStreamListener FlutterError;
        private final Executor IsEnabledMessage;
        private final Context.CancellableContext IsEnabledMessageCompanion;
        private final Tag ToggleMessageCompanion;

        static /* synthetic */ void ColorUtils(JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener, Throwable th) {
            ServerStream serverStream = jumpToApplicationThreadServerStreamListener.ColorUtils;
            Status status = Status.ICustomTabsCallbackDefault;
            if (!Objects.equal(status.ICustomTabsCallback, th)) {
                status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
            }
            serverStream.IsEnabledMessage(status, new Metadata());
        }

        static /* synthetic */ ServerStreamListener IsEnabledMessageCompanion(JumpToApplicationThreadServerStreamListener jumpToApplicationThreadServerStreamListener) {
            ServerStreamListener serverStreamListener = jumpToApplicationThreadServerStreamListener.FlutterError;
            if (serverStreamListener != null) {
                return serverStreamListener;
            }
            throw new IllegalStateException("listener unset");
        }

        public JumpToApplicationThreadServerStreamListener(Executor executor, Executor executor2, ServerStream serverStream, Context.CancellableContext cancellableContext, Tag tag) {
            this.ColorUtilsCompanion = executor;
            this.IsEnabledMessage = executor2;
            this.ColorUtils = serverStream;
            this.IsEnabledMessageCompanion = cancellableContext;
            this.ToggleMessageCompanion = tag;
        }

        final void IsEnabledMessage(ServerStreamListener serverStreamListener) {
            Preconditions.checkNotNull(serverStreamListener, "listener must not be null");
            Preconditions.checkState(this.FlutterError == null, "Listener already set");
            this.FlutterError = serverStreamListener;
        }

        @Override // io.grpc.internal.StreamListener
        public final void ColorUtils(final StreamListener.MessageProducer messageProducer) {
            PerfMark.WakelockPlusApi();
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            try {
                this.ColorUtilsCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1MessagesAvailable
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.IsEnabledMessageCompanion);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused = JumpToApplicationThreadServerStreamListener.this.ToggleMessageCompanion;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            JumpToApplicationThreadServerStreamListener.IsEnabledMessageCompanion(JumpToApplicationThreadServerStreamListener.this).ColorUtils(messageProducer);
                        } finally {
                        }
                    }
                });
            } finally {
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void IsEnabledMessageCompanion() {
            PerfMark.WakelockPlusApi();
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            try {
                this.ColorUtilsCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1HalfClosed
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.IsEnabledMessageCompanion);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused = JumpToApplicationThreadServerStreamListener.this.ToggleMessageCompanion;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            JumpToApplicationThreadServerStreamListener.IsEnabledMessageCompanion(JumpToApplicationThreadServerStreamListener.this).IsEnabledMessageCompanion();
                        } finally {
                        }
                    }
                });
            } finally {
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void ColorUtils(final Status status) {
            PerfMark.WakelockPlusApi();
            try {
                if (Status.Code.OK != status.ICustomTabsCallbackStub) {
                    Throwable thIsEnabledMessageCompanion = status.ICustomTabsCallback;
                    if (thIsEnabledMessageCompanion == null) {
                        Status status2 = Status.IsEnabledMessage;
                        if (!Objects.equal(status2.ICustomTabsServiceDefault, "RPC cancelled")) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, "RPC cancelled", status2.ICustomTabsCallback);
                        }
                        thIsEnabledMessageCompanion = InternalStatus.IsEnabledMessageCompanion(status2);
                    }
                    this.IsEnabledMessage.execute(new ContextCloser(this.IsEnabledMessageCompanion, thIsEnabledMessageCompanion));
                }
                final Link linkToggleMessage = PerfMark.ToggleMessage();
                this.ColorUtilsCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1Closed
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.IsEnabledMessageCompanion);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused = JumpToApplicationThreadServerStreamListener.this.ToggleMessageCompanion;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            JumpToApplicationThreadServerStreamListener.IsEnabledMessageCompanion(JumpToApplicationThreadServerStreamListener.this).ColorUtils(status);
                        } finally {
                            Tag unused2 = JumpToApplicationThreadServerStreamListener.this.ToggleMessageCompanion;
                            PerfMark.WakelockPlusApiCodec();
                        }
                    }
                });
            } finally {
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void FlutterError() {
            PerfMark.WakelockPlusApi();
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            try {
                this.ColorUtilsCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ServerImpl.JumpToApplicationThreadServerStreamListener.1OnReady
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(JumpToApplicationThreadServerStreamListener.this.IsEnabledMessageCompanion);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused = JumpToApplicationThreadServerStreamListener.this.ToggleMessageCompanion;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            JumpToApplicationThreadServerStreamListener.IsEnabledMessageCompanion(JumpToApplicationThreadServerStreamListener.this).FlutterError();
                        } finally {
                        }
                    }
                });
            } finally {
                PerfMark.WakelockPlusApiCodec();
            }
        }
    }

    static final class ContextCloser implements Runnable {
        private final Context.CancellableContext ColorUtils;
        private final Throwable FlutterError;

        ContextCloser(Context.CancellableContext cancellableContext, Throwable th) {
            this.ColorUtils = cancellableContext;
            this.FlutterError = th;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.ColorUtils.ColorUtilsCompanion(this.FlutterError);
        }
    }

    @Override // io.grpc.InternalWithLogId
    public final InternalLogId ColorUtils() {
        return this.WakelockPlusApiCodec;
    }
}
