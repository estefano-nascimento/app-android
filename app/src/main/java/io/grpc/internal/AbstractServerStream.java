package io.grpc.internal;

import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.Decompressor;
import io.grpc.InternalStatus;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.AbstractStream;
import io.grpc.internal.MessageFramer;
import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class AbstractServerStream extends AbstractStream implements ServerStream, MessageFramer.Sink {
    private boolean ColorUtils;
    private final StatsTraceContext ColorUtilsCompanion;
    private boolean IsEnabledMessage;
    private final MessageFramer IsEnabledMessageCompanion;

    public interface Sink {
        void FlutterError(WritableBuffer writableBuffer, boolean z, int i);

        void IsEnabledMessage(Metadata metadata, boolean z);

        void IsEnabledMessage(Status status);

        void IsEnabledMessageCompanion(Metadata metadata);
    }

    @Override // io.grpc.internal.ServerStream
    public String IsEnabledMessageCompanion() {
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // io.grpc.internal.AbstractStream
    /* JADX INFO: renamed from: Messages_gKt, reason: merged with bridge method [inline-methods] */
    public abstract TransportState WakelockPlusApiCompanionExternalSyntheticLambda0();

    protected abstract Sink WakelockPlusApi();

    public AbstractServerStream(WritableBufferAllocator writableBufferAllocator, StatsTraceContext statsTraceContext) {
        this.ColorUtilsCompanion = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
        this.IsEnabledMessageCompanion = new MessageFramer(this, writableBufferAllocator, statsTraceContext);
    }

    @Override // io.grpc.internal.ServerStream
    public final void ColorUtilsCompanion(Metadata metadata) {
        Preconditions.checkNotNull(metadata, "headers");
        this.ColorUtils = true;
        WakelockPlusApi().IsEnabledMessageCompanion(metadata);
    }

    @Override // io.grpc.internal.MessageFramer.Sink
    public final void IsEnabledMessageCompanion(WritableBuffer writableBuffer, boolean z, boolean z2, int i) {
        if (writableBuffer == null) {
            return;
        }
        if (z) {
            z2 = false;
        }
        WakelockPlusApi().FlutterError(writableBuffer, z2, i);
    }

    @Override // io.grpc.internal.ServerStream
    public final void IsEnabledMessage(Status status, Metadata metadata) {
        Preconditions.checkNotNull(status, "status");
        Preconditions.checkNotNull(metadata, "trailers");
        if (this.IsEnabledMessage) {
            return;
        }
        this.IsEnabledMessage = true;
        WakelockPlusApiCodec();
        metadata.ColorUtils(InternalStatus.IsEnabledMessage);
        metadata.ColorUtils(InternalStatus.IsEnabledMessageCompanion);
        metadata.FlutterError(InternalStatus.IsEnabledMessage, status);
        if (status.ICustomTabsServiceDefault != null) {
            metadata.FlutterError(InternalStatus.IsEnabledMessageCompanion, status.ICustomTabsServiceDefault);
        }
        TransportState.IsEnabledMessageCompanion(WakelockPlusApiCompanionExternalSyntheticLambda0(), status);
        WakelockPlusApi().IsEnabledMessage(metadata, this.ColorUtils);
    }

    @Override // io.grpc.internal.ServerStream
    public final void IsEnabledMessage(Status status) {
        WakelockPlusApi().IsEnabledMessage(status);
    }

    @Override // io.grpc.internal.AbstractStream, io.grpc.internal.Stream
    public final boolean ColorUtilsCompanion() {
        return super.ColorUtilsCompanion();
    }

    @Override // io.grpc.internal.ServerStream
    public final void IsEnabledMessageCompanion(Decompressor decompressor) {
        TransportState transportStateWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.ColorUtils.IsEnabledMessageCompanion((Decompressor) Preconditions.checkNotNull(decompressor, "decompressor"));
    }

    @Override // io.grpc.internal.ServerStream
    public Attributes FlutterError() {
        return Attributes.FlutterError;
    }

    @Override // io.grpc.internal.ServerStream
    public final void IsEnabledMessageCompanion(ServerStreamListener serverStreamListener) {
        TransportState transportStateWakelockPlusApiCompanionExternalSyntheticLambda0 = WakelockPlusApiCompanionExternalSyntheticLambda0();
        Preconditions.checkState(transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion == null, "setListener should be called only once");
        transportStateWakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessageCompanion = (ServerStreamListener) Preconditions.checkNotNull(serverStreamListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    public static abstract class TransportState extends AbstractStream.TransportState {
        private boolean ColorUtilsCompanion;

        @Nullable
        private Status IsEnabledMessage;
        ServerStreamListener IsEnabledMessageCompanion;
        private Runnable Messages_gKt;
        private final StatsTraceContext ToggleMessage;
        private boolean ToggleMessageCompanion;
        private boolean WakelockPlusApi;
        private boolean WakelockPlusApiCompanion;

        static /* synthetic */ void IsEnabledMessageCompanion(TransportState transportState, Status status) {
            Preconditions.checkState(transportState.IsEnabledMessage == null, "closedStatus can only be set once");
            transportState.IsEnabledMessage = status;
        }

        public TransportState(int i, StatsTraceContext statsTraceContext, TransportTracer transportTracer) {
            super(i, statsTraceContext, (TransportTracer) Preconditions.checkNotNull(transportTracer, "transportTracer"));
            this.WakelockPlusApi = false;
            this.ColorUtilsCompanion = false;
            this.WakelockPlusApiCompanion = false;
            this.ToggleMessage = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
        }

        @Override // io.grpc.internal.AbstractStream.TransportState
        public final void ColorUtilsCompanion() {
            super.ColorUtilsCompanion();
            TransportTracer transportTracerFlutterError = FlutterError();
            transportTracerFlutterError.ToggleMessage++;
            transportTracerFlutterError.Messages_gKt = transportTracerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public final void ColorUtilsCompanion(boolean z) {
            this.ColorUtilsCompanion = true;
            if (this.WakelockPlusApi && !this.WakelockPlusApiCompanion) {
                if (z) {
                    Status status = Status.WakelockPlusApi;
                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Encountered end-of-stream mid-frame")) {
                        status = new Status(status.ICustomTabsCallbackStub, "Encountered end-of-stream mid-frame", status.ICustomTabsCallback);
                    }
                    ColorUtilsCompanion(new StatusRuntimeException(status));
                    this.Messages_gKt = null;
                    return;
                }
                this.IsEnabledMessageCompanion.IsEnabledMessageCompanion();
            }
            Runnable runnable = this.Messages_gKt;
            if (runnable != null) {
                runnable.run();
                this.Messages_gKt = null;
            }
        }

        public final void IsEnabledMessage(ReadableBuffer readableBuffer, boolean z) {
            Preconditions.checkState(!this.WakelockPlusApi, "Past end of stream");
            try {
                this.ColorUtils.ColorUtils(readableBuffer);
            } catch (Throwable th) {
                ColorUtilsCompanion(th);
            }
            if (z) {
                this.WakelockPlusApi = true;
                this.ColorUtils.IsEnabledMessageCompanion();
            }
        }

        public final void ColorUtils() {
            if (this.ColorUtilsCompanion) {
                this.Messages_gKt = null;
                FlutterError(Status.WakelockPlusApiCompanioncodec2);
            } else {
                this.Messages_gKt = new Runnable() { // from class: io.grpc.internal.AbstractServerStream.TransportState.2
                    @Override // java.lang.Runnable
                    public void run() {
                        TransportState.this.FlutterError(Status.WakelockPlusApiCompanioncodec2);
                    }
                };
                this.WakelockPlusApiCompanion = true;
                this.ColorUtils.close();
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void FlutterError(Status status) {
            TransportTracer transportTracerFlutterError;
            Preconditions.checkState((Status.Code.OK == status.ICustomTabsCallbackStub && this.IsEnabledMessage == null) ? false : true);
            if (this.ToggleMessageCompanion) {
                return;
            }
            if (Status.Code.OK != status.ICustomTabsCallbackStub) {
                this.ToggleMessage.ColorUtils(status);
                transportTracerFlutterError = FlutterError();
            } else {
                this.ToggleMessage.ColorUtils(this.IsEnabledMessage);
                transportTracerFlutterError = FlutterError();
                if (Status.Code.OK == this.IsEnabledMessage.ICustomTabsCallbackStub) {
                    transportTracerFlutterError.ArtificialStackFrames++;
                }
                this.ToggleMessageCompanion = true;
                IsEnabledMessage();
                this.IsEnabledMessageCompanion.ColorUtils(status);
            }
            transportTracerFlutterError.WakelockPlusApiCompanion++;
            this.ToggleMessageCompanion = true;
            IsEnabledMessage();
            this.IsEnabledMessageCompanion.ColorUtils(status);
        }

        @Override // io.grpc.internal.AbstractStream.TransportState
        protected final /* bridge */ /* synthetic */ StreamListener IsEnabledMessageCompanion() {
            return this.IsEnabledMessageCompanion;
        }

        public final void ColorUtils(final Status status) {
            Preconditions.checkArgument(!(Status.Code.OK == status.ICustomTabsCallbackStub), "status must not be OK");
            if (this.ColorUtilsCompanion) {
                this.Messages_gKt = null;
                FlutterError(status);
            } else {
                this.Messages_gKt = new Runnable() { // from class: io.grpc.internal.AbstractServerStream.TransportState.1
                    @Override // java.lang.Runnable
                    public void run() {
                        TransportState.this.FlutterError(status);
                    }
                };
                this.WakelockPlusApiCompanion = true;
                this.ColorUtils.close();
            }
        }
    }

    @Override // io.grpc.internal.AbstractStream
    protected final /* bridge */ /* synthetic */ Framer WakelockPlusApiCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // io.grpc.internal.ServerStream
    public final StatsTraceContext P_() {
        return this.ColorUtilsCompanion;
    }
}
