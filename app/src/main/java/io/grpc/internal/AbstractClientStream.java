package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.io.ByteStreams;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.Codec;
import io.grpc.Compressor;
import io.grpc.Deadline;
import io.grpc.Decompressor;
import io.grpc.DecompressorRegistry;
import io.grpc.Grpc;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.AbstractStream;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.MessageFramer;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes5.dex */
public abstract class AbstractClientStream extends AbstractStream implements ClientStream, MessageFramer.Sink {
    private static final Logger ColorUtilsCompanion = Logger.getLogger(AbstractClientStream.class.getName());
    public boolean ColorUtils;
    private final Framer FlutterError;
    private volatile boolean IsEnabledMessage;
    private Metadata IsEnabledMessageCompanion;
    private final TransportTracer ToggleMessage;
    private boolean ToggleMessageCompanion;

    public interface Sink {
        void ColorUtilsCompanion(Metadata metadata, @Nullable byte[] bArr);

        void ColorUtilsCompanion(Status status);

        void IsEnabledMessage(@Nullable WritableBuffer writableBuffer, boolean z, boolean z2, int i);
    }

    protected abstract Sink Messages_gKt();

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.internal.AbstractStream
    /* JADX INFO: renamed from: ToggleMessageCompanion, reason: merged with bridge method [inline-methods] */
    public abstract TransportState WakelockPlusApiCompanionExternalSyntheticLambda0();

    public AbstractClientStream(WritableBufferAllocator writableBufferAllocator, StatsTraceContext statsTraceContext, TransportTracer transportTracer, Metadata metadata, CallOptions callOptions, boolean z) {
        Preconditions.checkNotNull(metadata, "headers");
        this.ToggleMessage = (TransportTracer) Preconditions.checkNotNull(transportTracer, "transportTracer");
        this.ColorUtils = GrpcUtil.ColorUtilsCompanion(callOptions);
        this.ToggleMessageCompanion = z;
        if (!z) {
            this.FlutterError = new MessageFramer(this, writableBufferAllocator, statsTraceContext);
            this.IsEnabledMessageCompanion = metadata;
        } else {
            this.FlutterError = new GetFramer(metadata, statsTraceContext);
        }
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(Deadline deadline) {
        this.IsEnabledMessageCompanion.ColorUtils(GrpcUtil.ICustomTabsCallback);
        this.IsEnabledMessageCompanion.FlutterError(GrpcUtil.ICustomTabsCallback, Long.valueOf(Math.max(0L, deadline.FlutterError(TimeUnit.NANOSECONDS))));
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(int i) {
        this.FlutterError.IsEnabledMessageCompanion(i);
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(int i) {
        WakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtils.FlutterError(i);
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(boolean z) {
        WakelockPlusApiCompanionExternalSyntheticLambda0().ToggleMessage = z;
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(DecompressorRegistry decompressorRegistry) {
        TransportState.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0(), decompressorRegistry);
    }

    @Override // io.grpc.internal.ClientStream
    public final void FlutterError(ClientStreamListener clientStreamListener) {
        TransportState transportStateWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        Preconditions.checkState(transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion == null, "Already called setListener");
        transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = (ClientStreamListener) Preconditions.checkNotNull(clientStreamListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        if (this.ToggleMessageCompanion) {
            return;
        }
        Messages_gKt().ColorUtilsCompanion(this.IsEnabledMessageCompanion, null);
        this.IsEnabledMessageCompanion = null;
    }

    @Override // io.grpc.internal.MessageFramer.Sink
    public final void IsEnabledMessageCompanion(WritableBuffer writableBuffer, boolean z, boolean z2, int i) {
        Preconditions.checkArgument(writableBuffer != null || z, "null frame before EOS");
        Messages_gKt().IsEnabledMessage(writableBuffer, z, z2, i);
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessageCompanion() {
        if (WakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtilsCompanion) {
            return;
        }
        WakelockPlusApiCompanionExternalSyntheticLambda0().ColorUtilsCompanion = true;
        WakelockPlusApiCodec();
    }

    @Override // io.grpc.internal.AbstractStream, io.grpc.internal.Stream
    public final boolean ColorUtilsCompanion() {
        return super.ColorUtilsCompanion() && !this.IsEnabledMessage;
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtils(InsightBuilder insightBuilder) {
        Attributes attributesFlutterError = FlutterError();
        insightBuilder.IsEnabledMessageCompanion("remote_addr", attributesFlutterError.IsEnabledMessage.get(Grpc.IsEnabledMessageCompanion));
    }

    public static abstract class TransportState extends AbstractStream.TransportState {
        public volatile boolean ColorUtilsCompanion;
        private DecompressorRegistry IsEnabledMessage;
        ClientStreamListener IsEnabledMessageCompanion;
        private boolean Messages_gKt;
        private boolean ToggleMessage;
        private boolean ToggleMessageCompanion;
        private Runnable WakelockPlusApi;
        private boolean WakelockPlusApiCodec;
        private final StatsTraceContext WakelockPlusApiCompanion;
        private boolean WakelockPlusApiCompanionExternalSyntheticLambda1;

        static /* synthetic */ void IsEnabledMessageCompanion(TransportState transportState, DecompressorRegistry decompressorRegistry) {
            Preconditions.checkState(transportState.IsEnabledMessageCompanion == null, "Already called start");
            transportState.IsEnabledMessage = (DecompressorRegistry) Preconditions.checkNotNull(decompressorRegistry, "decompressorRegistry");
        }

        protected TransportState(int i, StatsTraceContext statsTraceContext, TransportTracer transportTracer) {
            super(i, statsTraceContext, transportTracer);
            this.IsEnabledMessage = DecompressorRegistry.FlutterError();
            this.Messages_gKt = false;
            this.WakelockPlusApiCompanion = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public void ColorUtilsCompanion(boolean z) {
            Preconditions.checkState(this.WakelockPlusApiCompanionExternalSyntheticLambda1, "status should have been reported on deframer closed");
            this.Messages_gKt = true;
            if (this.WakelockPlusApiCodec && z) {
                Status status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "Encountered end-of-stream mid-frame")) {
                    status = new Status(status.ICustomTabsCallbackStub, "Encountered end-of-stream mid-frame", status.ICustomTabsCallback);
                }
                FlutterError(status, ClientStreamListener.RpcProgress.PROCESSED, true, new Metadata());
            }
            Runnable runnable = this.WakelockPlusApi;
            if (runnable != null) {
                runnable.run();
                this.WakelockPlusApi = null;
            }
        }

        protected final void ColorUtilsCompanion(Metadata metadata) {
            boolean z;
            Preconditions.checkState(!this.WakelockPlusApiCompanionExternalSyntheticLambda1, "Received headers on closed stream");
            String str = (String) metadata.IsEnabledMessage(GrpcUtil.IsEnabledMessage);
            if (!this.ToggleMessage || str == null) {
                z = false;
            } else if (str.equalsIgnoreCase("gzip")) {
                GzipInflatingBuffer gzipInflatingBuffer = new GzipInflatingBuffer();
                MessageDeframer messageDeframer = this.FlutterError;
                Preconditions.checkState(messageDeframer.ColorUtils == Codec.Identity.IsEnabledMessage, "per-message decompressor already set");
                Preconditions.checkState(messageDeframer.FlutterError == null, "full stream decompressor already set");
                messageDeframer.FlutterError = (GzipInflatingBuffer) Preconditions.checkNotNull(gzipInflatingBuffer, "Can't pass a null full stream decompressor");
                messageDeframer.ToggleMessageCompanion = null;
                this.ColorUtils = new ApplicationThreadDeframer(this, this, this.FlutterError);
                z = true;
            } else {
                if (!str.equalsIgnoreCase("identity")) {
                    Status status = Status.WakelockPlusApi;
                    String str2 = String.format("Can't find full stream decompressor for %s", str);
                    if (!Objects.equal(status.ICustomTabsServiceDefault, str2)) {
                        status = new Status(status.ICustomTabsCallbackStub, str2, status.ICustomTabsCallback);
                    }
                    ColorUtilsCompanion(new StatusRuntimeException(status));
                    return;
                }
                z = false;
            }
            String str3 = (String) metadata.IsEnabledMessage(GrpcUtil.WakelockPlusApiCompanioncodec2);
            if (str3 != null) {
                DecompressorRegistry.DecompressorInfo decompressorInfo = this.IsEnabledMessage.FlutterError.get(str3);
                Decompressor decompressor = decompressorInfo != null ? decompressorInfo.FlutterError : null;
                if (decompressor == null) {
                    Status status2 = Status.WakelockPlusApi;
                    String str4 = String.format("Can't find decompressor for %s", str3);
                    if (!Objects.equal(status2.ICustomTabsServiceDefault, str4)) {
                        status2 = new Status(status2.ICustomTabsCallbackStub, str4, status2.ICustomTabsCallback);
                    }
                    ColorUtilsCompanion(new StatusRuntimeException(status2));
                    return;
                }
                if (decompressor != Codec.Identity.IsEnabledMessage) {
                    if (z) {
                        Status status3 = Status.WakelockPlusApi;
                        if (!Objects.equal(status3.ICustomTabsServiceDefault, "Full stream and gRPC message encoding cannot both be set")) {
                            status3 = new Status(status3.ICustomTabsCallbackStub, "Full stream and gRPC message encoding cannot both be set", status3.ICustomTabsCallback);
                        }
                        ColorUtilsCompanion(new StatusRuntimeException(status3));
                        return;
                    }
                    this.ColorUtils.IsEnabledMessageCompanion(decompressor);
                }
            }
            this.IsEnabledMessageCompanion.IsEnabledMessageCompanion(metadata);
        }

        protected final void ColorUtilsCompanion(ReadableBuffer readableBuffer) throws Throwable {
            boolean z;
            Preconditions.checkNotNull(readableBuffer, "frame");
            try {
                if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                    try {
                        this.ColorUtils.ColorUtils(readableBuffer);
                        return;
                    } catch (Throwable th) {
                        try {
                            ColorUtilsCompanion(th);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            z = false;
                        }
                    }
                } else {
                    AbstractClientStream.ColorUtilsCompanion.log(Level.INFO, "Received data on closed stream");
                    readableBuffer.close();
                    return;
                }
            } catch (Throwable th3) {
                th = th3;
                z = true;
            }
            if (z) {
                readableBuffer.close();
            }
            throw th;
        }

        protected final void ColorUtilsCompanion(Metadata metadata, Status status) {
            Preconditions.checkNotNull(status, "status");
            Preconditions.checkNotNull(metadata, "trailers");
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1) {
                FlutterError(status, ClientStreamListener.RpcProgress.PROCESSED, false, metadata);
            } else {
                AbstractClientStream.ColorUtilsCompanion.log(Level.INFO, "Received trailers on closed stream:\n {1}\n {2}", new Object[]{status, metadata});
            }
        }

        public final void IsEnabledMessage(Status status, boolean z, Metadata metadata) {
            FlutterError(status, ClientStreamListener.RpcProgress.PROCESSED, z, metadata);
        }

        public final void FlutterError(final Status status, final ClientStreamListener.RpcProgress rpcProgress, boolean z, final Metadata metadata) {
            Preconditions.checkNotNull(status, "status");
            Preconditions.checkNotNull(metadata, "trailers");
            if (!this.WakelockPlusApiCompanionExternalSyntheticLambda1 || z) {
                this.WakelockPlusApiCompanionExternalSyntheticLambda1 = true;
                this.WakelockPlusApiCodec = Status.Code.OK == status.ICustomTabsCallbackStub;
                IsEnabledMessage();
                if (this.Messages_gKt) {
                    this.WakelockPlusApi = null;
                    FlutterError(status, rpcProgress, metadata);
                    return;
                }
                this.WakelockPlusApi = new Runnable() { // from class: io.grpc.internal.AbstractClientStream.TransportState.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TransportState.this.FlutterError(status, rpcProgress, metadata);
                    }
                };
                if (z) {
                    this.ColorUtils.close();
                } else {
                    this.ColorUtils.IsEnabledMessageCompanion();
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void FlutterError(Status status, ClientStreamListener.RpcProgress rpcProgress, Metadata metadata) {
            if (this.ToggleMessageCompanion) {
                return;
            }
            this.ToggleMessageCompanion = true;
            this.WakelockPlusApiCompanion.ColorUtils(status);
            this.IsEnabledMessageCompanion.ColorUtils(status, rpcProgress, metadata);
            if (FlutterError() != null) {
                TransportTracer transportTracerFlutterError = FlutterError();
                if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                    transportTracerFlutterError.ArtificialStackFrames++;
                } else {
                    transportTracerFlutterError.WakelockPlusApiCompanion++;
                }
            }
        }

        @Override // io.grpc.internal.AbstractStream.TransportState
        protected final /* bridge */ /* synthetic */ StreamListener IsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }
    }

    class GetFramer implements Framer {
        private Metadata ColorUtils;
        private final StatsTraceContext ColorUtilsCompanion;
        private boolean IsEnabledMessage;
        private byte[] IsEnabledMessageCompanion;

        @Override // io.grpc.internal.Framer
        public final void ColorUtilsCompanion() {
        }

        @Override // io.grpc.internal.Framer
        public final Framer FlutterError(boolean z) {
            return this;
        }

        @Override // io.grpc.internal.Framer
        public final Framer IsEnabledMessageCompanion(Compressor compressor) {
            return this;
        }

        @Override // io.grpc.internal.Framer
        public final void IsEnabledMessageCompanion(int i) {
        }

        public GetFramer(Metadata metadata, StatsTraceContext statsTraceContext) {
            this.ColorUtils = (Metadata) Preconditions.checkNotNull(metadata, "headers");
            this.ColorUtilsCompanion = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
        }

        @Override // io.grpc.internal.Framer
        public final void IsEnabledMessageCompanion(InputStream inputStream) {
            Preconditions.checkState(this.IsEnabledMessageCompanion == null, "writePayload should not be called multiple times");
            try {
                byte[] byteArray = ByteStreams.toByteArray(inputStream);
                this.IsEnabledMessageCompanion = byteArray;
                StatsTraceContext statsTraceContext = this.ColorUtilsCompanion;
                int length = byteArray.length;
                int length2 = byteArray.length;
                int length3 = byteArray.length;
                statsTraceContext.FlutterError(byteArray.length);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        @Override // io.grpc.internal.Framer
        public final void ColorUtils() {
            this.IsEnabledMessage = true;
            Preconditions.checkState(this.IsEnabledMessageCompanion != null, "Lack of request message. GET request is only supported for unary requests");
            AbstractClientStream.this.Messages_gKt().ColorUtilsCompanion(this.ColorUtils, this.IsEnabledMessageCompanion);
            this.IsEnabledMessageCompanion = null;
            this.ColorUtils = null;
        }

        @Override // io.grpc.internal.Framer
        public final boolean IsEnabledMessage() {
            return this.IsEnabledMessage;
        }
    }

    @Override // io.grpc.internal.ClientStream
    public final void IsEnabledMessage(Status status) {
        Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "Should not cancel with OK status");
        this.IsEnabledMessage = true;
        Messages_gKt().ColorUtilsCompanion(status);
    }

    public final TransportTracer WakelockPlusApi() {
        return this.ToggleMessage;
    }

    @Override // io.grpc.internal.AbstractStream
    protected final Framer WakelockPlusApiCompanion() {
        return this.FlutterError;
    }
}
