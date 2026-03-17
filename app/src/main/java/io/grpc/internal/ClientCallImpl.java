package io.grpc.internal;

import com.appsamurai.storyly.exoplayer2.common.C;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.util.concurrent.MoreExecutors;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.ClientCall;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.Contexts;
import io.grpc.Deadline;
import io.grpc.DecompressorRegistry;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.RetriableStream;
import io.grpc.internal.StreamListener;
import io.perfmark.Link;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes5.dex */
final class ClientCallImpl<ReqT, RespT> extends ClientCall<ReqT, RespT> {
    private volatile boolean ArtificialStackFrames;
    boolean ColorUtilsCompanion;
    private final ScheduledExecutorService CoroutineDebuggingKt;
    private final MethodDescriptor<ReqT, RespT> ICustomTabsCallback;
    private volatile ScheduledFuture<?> ICustomTabsCallbackDefault;
    private final boolean ICustomTabsCallbackStub;
    private final Tag ICustomTabsService;
    private final boolean Messages_gKt;
    private boolean ToggleMessage;
    private final Executor ToggleMessageCompanion;
    private CallOptions WakelockPlusApi;
    private final Context WakelockPlusApiCompanionExternalSyntheticLambda0;
    private final CallTracer WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final ClientStreamProvider WakelockPlusApiCompanioncodec2;
    private ClientStream _BOUNDARY;
    private boolean _CREATION;
    private static final Logger WakelockPlusApiCompanion = Logger.getLogger(ClientCallImpl.class.getName());
    private static final byte[] IsEnabledMessage = "gzip".getBytes(Charset.forName(C.ASCII_NAME));
    private static final double FlutterError = TimeUnit.SECONDS.toNanos(1) * 1.0d;
    private final ClientCallImpl<ReqT, RespT>.ContextCancellationListener WakelockPlusApiCodec = new ContextCancellationListener(this, 0 == true ? 1 : 0);
    DecompressorRegistry ColorUtils = DecompressorRegistry.FlutterError();
    CompressorRegistry IsEnabledMessageCompanion = CompressorRegistry.IsEnabledMessage();

    interface ClientStreamProvider {
        ClientStream ColorUtils(MethodDescriptor<?, ?> methodDescriptor, CallOptions callOptions, Metadata metadata, Context context);
    }

    static /* synthetic */ boolean IsEnabledMessage(ClientCallImpl clientCallImpl) {
        clientCallImpl.ArtificialStackFrames = true;
        return true;
    }

    static /* synthetic */ Deadline IsEnabledMessageCompanion(ClientCallImpl clientCallImpl) {
        Deadline deadline = clientCallImpl.WakelockPlusApi.ColorUtilsCompanion;
        Deadline deadlineColorUtilsCompanion = clientCallImpl.WakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtilsCompanion();
        if (deadline == null) {
            return deadlineColorUtilsCompanion;
        }
        if (deadlineColorUtilsCompanion == null) {
            return deadline;
        }
        deadline.IsEnabledMessage(deadlineColorUtilsCompanion);
        deadline.IsEnabledMessage(deadlineColorUtilsCompanion);
        return deadline.FlutterError - deadlineColorUtilsCompanion.FlutterError < 0 ? deadline : deadlineColorUtilsCompanion;
    }

    ClientCallImpl(MethodDescriptor<ReqT, RespT> methodDescriptor, Executor executor, CallOptions callOptions, ClientStreamProvider clientStreamProvider, ScheduledExecutorService scheduledExecutorService, CallTracer callTracer) {
        this.ICustomTabsCallback = methodDescriptor;
        String str = methodDescriptor.ColorUtils;
        this.ICustomTabsService = PerfMark.ColorUtils();
        if (executor == MoreExecutors.directExecutor()) {
            this.ToggleMessageCompanion = new SerializeReentrantCallsDirectExecutor();
            this.Messages_gKt = true;
        } else {
            this.ToggleMessageCompanion = new SerializingExecutor(executor);
            this.Messages_gKt = false;
        }
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = callTracer;
        this.WakelockPlusApiCompanionExternalSyntheticLambda0 = Context.IsEnabledMessage();
        this.ICustomTabsCallbackStub = methodDescriptor.ToggleMessage == MethodDescriptor.MethodType.UNARY || methodDescriptor.ToggleMessage == MethodDescriptor.MethodType.SERVER_STREAMING;
        this.WakelockPlusApi = callOptions;
        this.WakelockPlusApiCompanioncodec2 = clientStreamProvider;
        this.CoroutineDebuggingKt = scheduledExecutorService;
        PerfMark.IsEnabledMessageCompanion();
    }

    final class ContextCancellationListener implements Context.CancellationListener {
        private ContextCancellationListener() {
        }

        /* synthetic */ ContextCancellationListener(ClientCallImpl clientCallImpl, byte b) {
            this();
        }

        @Override // io.grpc.Context.CancellationListener
        public final void ColorUtils(Context context) {
            ClientCallImpl.this._BOUNDARY.IsEnabledMessage(Contexts.IsEnabledMessage(context));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x006b A[Catch: all -> 0x0312, TryCatch #0 {all -> 0x0312, blocks: (B:3:0x0003, B:7:0x000c, B:9:0x002b, B:10:0x003b, B:12:0x0049, B:14:0x004d, B:16:0x005f, B:18:0x006b, B:19:0x0079, B:21:0x007d, B:23:0x0085, B:25:0x00a2, B:24:0x0094, B:26:0x00a4, B:28:0x00a8, B:30:0x00ae, B:31:0x00c5, B:32:0x00d3, B:34:0x00d7, B:36:0x00dd, B:37:0x00f4, B:38:0x0102, B:40:0x0108, B:42:0x0114, B:44:0x0126, B:46:0x0138, B:47:0x0141, B:49:0x014d, B:50:0x0152, B:52:0x015e, B:53:0x0165, B:61:0x0187, B:63:0x018d, B:72:0x01b4, B:76:0x01e6, B:88:0x025d, B:90:0x0261, B:91:0x0266, B:93:0x026c, B:94:0x0275, B:96:0x027b, B:97:0x0288, B:99:0x028e, B:101:0x029d, B:102:0x02a2, B:104:0x02ab, B:105:0x02b0, B:107:0x02dd, B:109:0x02e9, B:111:0x02ed, B:112:0x0307, B:114:0x030b, B:75:0x01dc, B:68:0x01a3, B:77:0x01ec, B:80:0x0202, B:82:0x0208, B:84:0x0229, B:86:0x0248, B:85:0x022f, B:87:0x024f, B:58:0x0176, B:43:0x0124), top: B:120:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x01dc A[Catch: all -> 0x0312, TryCatch #0 {all -> 0x0312, blocks: (B:3:0x0003, B:7:0x000c, B:9:0x002b, B:10:0x003b, B:12:0x0049, B:14:0x004d, B:16:0x005f, B:18:0x006b, B:19:0x0079, B:21:0x007d, B:23:0x0085, B:25:0x00a2, B:24:0x0094, B:26:0x00a4, B:28:0x00a8, B:30:0x00ae, B:31:0x00c5, B:32:0x00d3, B:34:0x00d7, B:36:0x00dd, B:37:0x00f4, B:38:0x0102, B:40:0x0108, B:42:0x0114, B:44:0x0126, B:46:0x0138, B:47:0x0141, B:49:0x014d, B:50:0x0152, B:52:0x015e, B:53:0x0165, B:61:0x0187, B:63:0x018d, B:72:0x01b4, B:76:0x01e6, B:88:0x025d, B:90:0x0261, B:91:0x0266, B:93:0x026c, B:94:0x0275, B:96:0x027b, B:97:0x0288, B:99:0x028e, B:101:0x029d, B:102:0x02a2, B:104:0x02ab, B:105:0x02b0, B:107:0x02dd, B:109:0x02e9, B:111:0x02ed, B:112:0x0307, B:114:0x030b, B:75:0x01dc, B:68:0x01a3, B:77:0x01ec, B:80:0x0202, B:82:0x0208, B:84:0x0229, B:86:0x0248, B:85:0x022f, B:87:0x024f, B:58:0x0176, B:43:0x0124), top: B:120:0x0003 }] */
    @Override // io.grpc.ClientCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void start(final io.grpc.ClientCall.Listener<RespT> r12, io.grpc.Metadata r13) {
        /*
            Method dump skipped, instruction units count: 791
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ClientCallImpl.start(io.grpc.ClientCall$Listener, io.grpc.Metadata):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void ColorUtils() {
        this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(this.WakelockPlusApiCodec);
        ScheduledFuture<?> scheduledFuture = this.ICustomTabsCallbackDefault;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
    }

    class DeadlineTimer implements Runnable {
        private final long ColorUtils;

        DeadlineTimer(long j) {
            this.ColorUtils = j;
        }

        @Override // java.lang.Runnable
        public void run() {
            InsightBuilder insightBuilder = new InsightBuilder();
            ClientCallImpl.this._BOUNDARY.ColorUtils(insightBuilder);
            long jAbs = Math.abs(this.ColorUtils) / TimeUnit.SECONDS.toNanos(1L);
            long jAbs2 = Math.abs(this.ColorUtils);
            long nanos = TimeUnit.SECONDS.toNanos(1L);
            StringBuilder sb = new StringBuilder("deadline exceeded after ");
            if (this.ColorUtils < 0) {
                sb.append('-');
            }
            sb.append(jAbs);
            sb.append(String.format(Locale.US, ".%09d", Long.valueOf(jAbs2 % nanos)));
            sb.append("s. ");
            sb.append(insightBuilder);
            ClientCallImpl.this._BOUNDARY.IsEnabledMessage(Status.ToggleMessage.IsEnabledMessage(sb.toString()));
        }
    }

    @Override // io.grpc.ClientCall
    public final void request(int i) {
        PerfMark.WakelockPlusApi();
        try {
            boolean z = true;
            Preconditions.checkState(this._BOUNDARY != null, "Not started");
            if (i < 0) {
                z = false;
            }
            Preconditions.checkArgument(z, "Number requested must be non-negative");
            this._BOUNDARY.ColorUtils(i);
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051 A[Catch: all -> 0x006d, TryCatch #1 {all -> 0x006d, blocks: (B:9:0x001e, B:11:0x0022, B:13:0x0026, B:23:0x0051, B:26:0x005a, B:27:0x0064, B:16:0x002f, B:18:0x003a, B:21:0x0045), top: B:38:0x001e, outer: #0 }] */
    @Override // io.grpc.ClientCall
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void cancel(@javax.annotation.Nullable java.lang.String r4, @javax.annotation.Nullable java.lang.Throwable r5) {
        /*
            r3 = this;
            io.perfmark.PerfMark.WakelockPlusApi()
            if (r4 != 0) goto L17
            if (r5 != 0) goto L17
            java.util.concurrent.CancellationException r5 = new java.util.concurrent.CancellationException     // Catch: java.lang.Throwable -> L76
            java.lang.String r0 = "Cancelled without a message or cause"
            r5.<init>(r0)     // Catch: java.lang.Throwable -> L76
            java.util.logging.Logger r0 = io.grpc.internal.ClientCallImpl.WakelockPlusApiCompanion     // Catch: java.lang.Throwable -> L76
            java.util.logging.Level r1 = java.util.logging.Level.WARNING     // Catch: java.lang.Throwable -> L76
            java.lang.String r2 = "Cancelling without a message or cause is suboptimal"
            r0.log(r1, r2, r5)     // Catch: java.lang.Throwable -> L76
        L17:
            boolean r0 = r3.ToggleMessage     // Catch: java.lang.Throwable -> L76
            if (r0 != 0) goto L72
            r0 = 1
            r3.ToggleMessage = r0     // Catch: java.lang.Throwable -> L76
            io.grpc.internal.ClientStream r0 = r3._BOUNDARY     // Catch: java.lang.Throwable -> L6d
            if (r0 == 0) goto L69
            io.grpc.Status r0 = io.grpc.Status.IsEnabledMessage     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L3a
            java.lang.String r1 = r0.ICustomTabsServiceDefault     // Catch: java.lang.Throwable -> L6d
            boolean r1 = com.google.common.base.Objects.equal(r1, r4)     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto L2f
            goto L4f
        L2f:
            io.grpc.Status r1 = new io.grpc.Status     // Catch: java.lang.Throwable -> L6d
            io.grpc.Status$Code r2 = r0.ICustomTabsCallbackStub     // Catch: java.lang.Throwable -> L6d
            java.lang.Throwable r0 = r0.ICustomTabsCallback     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r2, r4, r0)     // Catch: java.lang.Throwable -> L6d
        L38:
            r0 = r1
            goto L4f
        L3a:
            java.lang.String r4 = "Call cancelled without message"
            java.lang.String r1 = r0.ICustomTabsServiceDefault     // Catch: java.lang.Throwable -> L6d
            boolean r1 = com.google.common.base.Objects.equal(r1, r4)     // Catch: java.lang.Throwable -> L6d
            if (r1 == 0) goto L45
            goto L4f
        L45:
            io.grpc.Status r1 = new io.grpc.Status     // Catch: java.lang.Throwable -> L6d
            io.grpc.Status$Code r2 = r0.ICustomTabsCallbackStub     // Catch: java.lang.Throwable -> L6d
            java.lang.Throwable r0 = r0.ICustomTabsCallback     // Catch: java.lang.Throwable -> L6d
            r1.<init>(r2, r4, r0)     // Catch: java.lang.Throwable -> L6d
            goto L38
        L4f:
            if (r5 == 0) goto L64
            java.lang.Throwable r4 = r0.ICustomTabsCallback     // Catch: java.lang.Throwable -> L6d
            boolean r4 = com.google.common.base.Objects.equal(r4, r5)     // Catch: java.lang.Throwable -> L6d
            if (r4 == 0) goto L5a
            goto L64
        L5a:
            io.grpc.Status r4 = new io.grpc.Status     // Catch: java.lang.Throwable -> L6d
            io.grpc.Status$Code r1 = r0.ICustomTabsCallbackStub     // Catch: java.lang.Throwable -> L6d
            java.lang.String r0 = r0.ICustomTabsServiceDefault     // Catch: java.lang.Throwable -> L6d
            r4.<init>(r1, r0, r5)     // Catch: java.lang.Throwable -> L6d
            r0 = r4
        L64:
            io.grpc.internal.ClientStream r4 = r3._BOUNDARY     // Catch: java.lang.Throwable -> L6d
            r4.IsEnabledMessage(r0)     // Catch: java.lang.Throwable -> L6d
        L69:
            r3.ColorUtils()     // Catch: java.lang.Throwable -> L76
            goto L72
        L6d:
            r4 = move-exception
            r3.ColorUtils()     // Catch: java.lang.Throwable -> L76
            throw r4     // Catch: java.lang.Throwable -> L76
        L72:
            io.perfmark.PerfMark.WakelockPlusApiCodec()
            return
        L76:
            r4 = move-exception
            io.perfmark.PerfMark.WakelockPlusApiCodec()
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: io.grpc.internal.ClientCallImpl.cancel(java.lang.String, java.lang.Throwable):void");
    }

    @Override // io.grpc.ClientCall
    public final void halfClose() {
        PerfMark.WakelockPlusApi();
        try {
            Preconditions.checkState(this._BOUNDARY != null, "Not started");
            Preconditions.checkState(!this.ToggleMessage, "call was cancelled");
            Preconditions.checkState(!this._CREATION, "call already half-closed");
            this._CREATION = true;
            this._BOUNDARY.IsEnabledMessageCompanion();
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    @Override // io.grpc.ClientCall
    public final void sendMessage(ReqT reqt) {
        PerfMark.WakelockPlusApi();
        try {
            Preconditions.checkState(this._BOUNDARY != null, "Not started");
            Preconditions.checkState(!this.ToggleMessage, "call was cancelled");
            Preconditions.checkState(!this._CREATION, "call was half-closed");
            try {
                ClientStream clientStream = this._BOUNDARY;
                if (clientStream instanceof RetriableStream) {
                    RetriableStream retriableStream = (RetriableStream) clientStream;
                    RetriableStream.State state = retriableStream.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (state.ToggleMessageCompanion) {
                        state.Messages_gKt.FlutterError.FlutterError(retriableStream.WakelockPlusApiCompanioncodec2.IsEnabledMessage.FlutterError(reqt));
                    } else {
                        retriableStream.ColorUtilsCompanion(new RetriableStream.BufferEntry() { // from class: io.grpc.internal.RetriableStream.1SendMessageEntry
                            final /* synthetic */ Object IsEnabledMessage;

                            C1SendMessageEntry(Object reqt2) {
                                obj = reqt2;
                            }

                            @Override // io.grpc.internal.RetriableStream.BufferEntry
                            public final void ColorUtilsCompanion(Substream substream) {
                                substream.FlutterError.FlutterError(RetriableStream.this.WakelockPlusApiCompanioncodec2.IsEnabledMessage.FlutterError((ReqT) obj));
                                substream.FlutterError.ColorUtils();
                            }
                        });
                    }
                } else {
                    clientStream.FlutterError(this.ICustomTabsCallback.IsEnabledMessage.FlutterError(reqt2));
                }
                if (!this.ICustomTabsCallbackStub) {
                    this._BOUNDARY.ColorUtils();
                }
            } catch (Error e) {
                ClientStream clientStream2 = this._BOUNDARY;
                Status status = Status.IsEnabledMessage;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "Client sendMessage() failed with Error")) {
                    status = new Status(status.ICustomTabsCallbackStub, "Client sendMessage() failed with Error", status.ICustomTabsCallback);
                }
                clientStream2.IsEnabledMessage(status);
                throw e;
            } catch (RuntimeException e2) {
                ClientStream clientStream3 = this._BOUNDARY;
                Status status2 = Status.IsEnabledMessage;
                if (!Objects.equal(status2.ICustomTabsCallback, e2)) {
                    status2 = new Status(status2.ICustomTabsCallbackStub, status2.ICustomTabsServiceDefault, e2);
                }
                if (!Objects.equal(status2.ICustomTabsServiceDefault, "Failed to stream message")) {
                    status2 = new Status(status2.ICustomTabsCallbackStub, "Failed to stream message", status2.ICustomTabsCallback);
                }
                clientStream3.IsEnabledMessage(status2);
            }
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    @Override // io.grpc.ClientCall
    public final void setMessageCompression(boolean z) {
        Preconditions.checkState(this._BOUNDARY != null, "Not started");
        this._BOUNDARY.ColorUtils(z);
    }

    @Override // io.grpc.ClientCall
    public final boolean isReady() {
        if (this._CREATION) {
            return false;
        }
        return this._BOUNDARY.ColorUtilsCompanion();
    }

    @Override // io.grpc.ClientCall
    public final Attributes getAttributes() {
        ClientStream clientStream = this._BOUNDARY;
        if (clientStream != null) {
            return clientStream.FlutterError();
        }
        return Attributes.FlutterError;
    }

    public final String toString() {
        return MoreObjects.toStringHelper(this).add("method", this.ICustomTabsCallback).toString();
    }

    class ClientStreamListenerImpl implements ClientStreamListener {
        private Status ColorUtilsCompanion;
        private final ClientCall.Listener<RespT> FlutterError;

        static /* synthetic */ void IsEnabledMessageCompanion(ClientStreamListenerImpl clientStreamListenerImpl, Status status) {
            clientStreamListenerImpl.ColorUtilsCompanion = status;
            ClientCallImpl.this._BOUNDARY.IsEnabledMessage(status);
        }

        public ClientStreamListenerImpl(ClientCall.Listener<RespT> listener) {
            this.FlutterError = (ClientCall.Listener) Preconditions.checkNotNull(listener, "observer");
        }

        @Override // io.grpc.internal.ClientStreamListener
        public final void IsEnabledMessageCompanion(final Metadata metadata) {
            Tag unused = ClientCallImpl.this.ICustomTabsService;
            PerfMark.WakelockPlusApi();
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            try {
                ClientCallImpl.this.ToggleMessageCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ClientCallImpl.ClientStreamListenerImpl.1HeadersRead
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ClientCallImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            if (ClientStreamListenerImpl.this.ColorUtilsCompanion == null) {
                                try {
                                    ClientStreamListenerImpl.this.FlutterError.onHeaders(metadata);
                                } catch (Throwable th) {
                                    ClientStreamListenerImpl clientStreamListenerImpl = ClientStreamListenerImpl.this;
                                    Status status = Status.IsEnabledMessage;
                                    if (!Objects.equal(status.ICustomTabsCallback, th)) {
                                        status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
                                    }
                                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Failed to read headers")) {
                                        status = new Status(status.ICustomTabsCallbackStub, "Failed to read headers", status.ICustomTabsCallback);
                                    }
                                    ClientStreamListenerImpl.IsEnabledMessageCompanion(clientStreamListenerImpl, status);
                                }
                            }
                        } finally {
                            Tag unused3 = ClientCallImpl.this.ICustomTabsService;
                            PerfMark.WakelockPlusApiCodec();
                        }
                    }
                });
            } finally {
                Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void ColorUtils(final StreamListener.MessageProducer messageProducer) {
            Tag unused = ClientCallImpl.this.ICustomTabsService;
            PerfMark.WakelockPlusApi();
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            try {
                ClientCallImpl.this.ToggleMessageCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ClientCallImpl.ClientStreamListenerImpl.1MessagesAvailable
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ClientCallImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            if (ClientStreamListenerImpl.this.ColorUtilsCompanion != null) {
                                GrpcUtil.ColorUtils(messageProducer);
                            } else {
                                while (true) {
                                    try {
                                        InputStream inputStreamFlutterError = messageProducer.FlutterError();
                                        if (inputStreamFlutterError == null) {
                                            break;
                                        }
                                        try {
                                            ClientStreamListenerImpl.this.FlutterError.onMessage(ClientCallImpl.this.ICustomTabsCallback.FlutterError.ColorUtils(inputStreamFlutterError));
                                            inputStreamFlutterError.close();
                                        } finally {
                                        }
                                    } catch (Throwable th) {
                                        GrpcUtil.ColorUtils(messageProducer);
                                        ClientStreamListenerImpl clientStreamListenerImpl = ClientStreamListenerImpl.this;
                                        Status status = Status.IsEnabledMessage;
                                        if (!Objects.equal(status.ICustomTabsCallback, th)) {
                                            status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
                                        }
                                        if (!Objects.equal(status.ICustomTabsServiceDefault, "Failed to read message.")) {
                                            status = new Status(status.ICustomTabsCallbackStub, "Failed to read message.", status.ICustomTabsCallback);
                                        }
                                        ClientStreamListenerImpl.IsEnabledMessageCompanion(clientStreamListenerImpl, status);
                                    }
                                }
                            }
                        } finally {
                            Tag unused3 = ClientCallImpl.this.ICustomTabsService;
                            PerfMark.WakelockPlusApiCodec();
                        }
                    }
                });
            } finally {
                Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.ClientStreamListener
        public final void ColorUtils(final Status status, ClientStreamListener.RpcProgress rpcProgress, final Metadata metadata) {
            Tag unused = ClientCallImpl.this.ICustomTabsService;
            PerfMark.WakelockPlusApi();
            try {
                Deadline deadlineIsEnabledMessageCompanion = ClientCallImpl.IsEnabledMessageCompanion(ClientCallImpl.this);
                if (status.ICustomTabsCallbackStub == Status.Code.CANCELLED && deadlineIsEnabledMessageCompanion != null && deadlineIsEnabledMessageCompanion.ColorUtilsCompanion()) {
                    InsightBuilder insightBuilder = new InsightBuilder();
                    ClientCallImpl.this._BOUNDARY.ColorUtils(insightBuilder);
                    Status status2 = Status.ToggleMessage;
                    StringBuilder sb = new StringBuilder("ClientCall was cancelled at or after deadline. ");
                    sb.append(insightBuilder);
                    status = status2.IsEnabledMessage(sb.toString());
                    metadata = new Metadata();
                }
                final Link linkToggleMessage = PerfMark.ToggleMessage();
                ClientCallImpl.this.ToggleMessageCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ClientCallImpl.ClientStreamListenerImpl.1StreamClosed
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ClientCallImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            Status status3 = status;
                            Metadata metadata2 = metadata;
                            if (ClientStreamListenerImpl.this.ColorUtilsCompanion != null) {
                                status3 = ClientStreamListenerImpl.this.ColorUtilsCompanion;
                                metadata2 = new Metadata();
                            }
                            ClientCallImpl.IsEnabledMessage(ClientCallImpl.this);
                            try {
                                ClientCallImpl clientCallImpl = ClientCallImpl.this;
                                ClientStreamListenerImpl.this.FlutterError.onClose(status3, metadata2);
                            } finally {
                                ClientCallImpl.this.ColorUtils();
                                CallTracer callTracer = ClientCallImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                                if (Status.Code.OK == status3.ICustomTabsCallbackStub) {
                                    callTracer.ColorUtilsCompanion.FlutterError();
                                } else {
                                    callTracer.IsEnabledMessage.FlutterError();
                                }
                            }
                        } finally {
                            Tag unused3 = ClientCallImpl.this.ICustomTabsService;
                            PerfMark.WakelockPlusApiCodec();
                        }
                    }
                });
            } finally {
                Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void FlutterError() {
            MethodDescriptor.MethodType methodType = ClientCallImpl.this.ICustomTabsCallback.ToggleMessage;
            if (methodType == MethodDescriptor.MethodType.UNARY || methodType == MethodDescriptor.MethodType.SERVER_STREAMING) {
                return;
            }
            Tag unused = ClientCallImpl.this.ICustomTabsService;
            PerfMark.WakelockPlusApi();
            final Link linkToggleMessage = PerfMark.ToggleMessage();
            try {
                ClientCallImpl.this.ToggleMessageCompanion.execute(new ContextRunnable() { // from class: io.grpc.internal.ClientCallImpl.ClientStreamListenerImpl.1StreamOnReady
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(ClientCallImpl.this.WakelockPlusApiCompanionExternalSyntheticLambda0);
                    }

                    @Override // io.grpc.internal.ContextRunnable
                    public final void IsEnabledMessage() {
                        Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                        PerfMark.WakelockPlusApi();
                        PerfMark.FlutterError();
                        try {
                            if (ClientStreamListenerImpl.this.ColorUtilsCompanion == null) {
                                try {
                                    ClientStreamListenerImpl.this.FlutterError.onReady();
                                } catch (Throwable th) {
                                    ClientStreamListenerImpl clientStreamListenerImpl = ClientStreamListenerImpl.this;
                                    Status status = Status.IsEnabledMessage;
                                    if (!Objects.equal(status.ICustomTabsCallback, th)) {
                                        status = new Status(status.ICustomTabsCallbackStub, status.ICustomTabsServiceDefault, th);
                                    }
                                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Failed to call onReady.")) {
                                        status = new Status(status.ICustomTabsCallbackStub, "Failed to call onReady.", status.ICustomTabsCallback);
                                    }
                                    ClientStreamListenerImpl.IsEnabledMessageCompanion(clientStreamListenerImpl, status);
                                }
                            }
                        } finally {
                            Tag unused3 = ClientCallImpl.this.ICustomTabsService;
                            PerfMark.WakelockPlusApiCodec();
                        }
                    }
                });
            } finally {
                Tag unused2 = ClientCallImpl.this.ICustomTabsService;
                PerfMark.WakelockPlusApiCodec();
            }
        }
    }
}
