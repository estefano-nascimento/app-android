package io.grpc.okhttp;

import com.google.common.base.Preconditions;
import io.grpc.Attributes;
import io.grpc.Metadata;
import io.grpc.Status;
import io.grpc.internal.AbstractServerStream;
import io.grpc.internal.AbstractStream;
import io.grpc.internal.StatsTraceContext;
import io.grpc.internal.TransportTracer;
import io.grpc.internal.WritableBuffer;
import io.grpc.okhttp.OkHttpServerStream;
import io.grpc.okhttp.OkHttpServerTransport;
import io.grpc.okhttp.OutboundFlowController;
import io.grpc.okhttp.OutboundFlowController.StreamState;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.Header;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import java.io.IOException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes10.dex */
class OkHttpServerStream extends AbstractServerStream {
    private final Attributes ColorUtils;
    private final Sink ColorUtilsCompanion;
    private final TransportTracer FlutterError;
    private final TransportState IsEnabledMessage;
    private final String IsEnabledMessageCompanion;

    public OkHttpServerStream(TransportState transportState, Attributes attributes, String str, StatsTraceContext statsTraceContext, TransportTracer transportTracer) {
        super(new OkHttpWritableBufferAllocator(), statsTraceContext);
        this.ColorUtilsCompanion = new Sink();
        this.IsEnabledMessage = (TransportState) Preconditions.checkNotNull(transportState, "state");
        this.ColorUtils = (Attributes) Preconditions.checkNotNull(attributes, "transportAttrs");
        this.IsEnabledMessageCompanion = str;
        this.FlutterError = (TransportTracer) Preconditions.checkNotNull(transportTracer, "transportTracer");
    }

    @Override // io.grpc.internal.ServerStream
    public final int ToggleMessage() {
        return this.IsEnabledMessage.WakelockPlusApiCompanion;
    }

    class Sink implements AbstractServerStream.Sink {
        Sink() {
        }

        @Override // io.grpc.internal.AbstractServerStream.Sink
        public final void IsEnabledMessageCompanion(Metadata metadata) {
            PerfMark.ToggleMessageCompanion();
            try {
                List<Header> listIsEnabledMessageCompanion = Headers.IsEnabledMessageCompanion(metadata);
                synchronized (OkHttpServerStream.this.IsEnabledMessage.IsEnabledMessage) {
                    TransportState.IsEnabledMessage(OkHttpServerStream.this.IsEnabledMessage, listIsEnabledMessageCompanion);
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }

        @Override // io.grpc.internal.AbstractServerStream.Sink
        public final void FlutterError(WritableBuffer writableBuffer, boolean z, int i) {
            PerfMark.ToggleMessageCompanion();
            Buffer buffer = ((OkHttpWritableBuffer) writableBuffer).ColorUtilsCompanion;
            int i2 = (int) buffer.size;
            if (i2 > 0) {
                OkHttpServerStream.this.IsEnabledMessageCompanion(i2);
            }
            try {
                synchronized (OkHttpServerStream.this.IsEnabledMessage.IsEnabledMessage) {
                    TransportState.FlutterError(OkHttpServerStream.this.IsEnabledMessage, buffer, z);
                    TransportTracer transportTracer = OkHttpServerStream.this.FlutterError;
                    if (i != 0) {
                        transportTracer.ToggleMessageCompanion += (long) i;
                        transportTracer.ColorUtilsCompanion = transportTracer.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
                    }
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }

        @Override // io.grpc.internal.AbstractServerStream.Sink
        public final void IsEnabledMessage(Metadata metadata, boolean z) {
            PerfMark.ToggleMessageCompanion();
            try {
                List<Header> listColorUtils = Headers.ColorUtils(metadata, z);
                synchronized (OkHttpServerStream.this.IsEnabledMessage.IsEnabledMessage) {
                    TransportState.ColorUtilsCompanion(OkHttpServerStream.this.IsEnabledMessage, listColorUtils);
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }

        @Override // io.grpc.internal.AbstractServerStream.Sink
        public final void IsEnabledMessage(Status status) {
            PerfMark.ToggleMessageCompanion();
            try {
                synchronized (OkHttpServerStream.this.IsEnabledMessage.IsEnabledMessage) {
                    OkHttpServerStream.this.IsEnabledMessage.IsEnabledMessageCompanion(ErrorCode.CANCEL, status);
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }
    }

    static class TransportState extends AbstractServerStream.TransportState implements OutboundFlowController.Stream, OkHttpServerTransport.StreamState {
        private final OutboundFlowController.StreamState ArtificialStackFrames;
        final ExceptionHandlingFrameWriter ColorUtilsCompanion;
        final Object IsEnabledMessage;
        boolean Messages_gKt;
        private boolean ToggleMessage;
        final OkHttpServerTransport ToggleMessageCompanion;
        private final int WakelockPlusApi;
        private final Tag WakelockPlusApiCodec;
        final int WakelockPlusApiCompanion;
        private int WakelockPlusApiCompanionExternalSyntheticLambda0;
        private final OutboundFlowController WakelockPlusApiCompanionExternalSyntheticLambda1;
        private int WakelockPlusApiCompanioncodec2;

        static /* synthetic */ void ColorUtilsCompanion(final TransportState transportState, final List list) {
            OutboundFlowController outboundFlowController = transportState.WakelockPlusApiCompanionExternalSyntheticLambda1;
            OutboundFlowController.IsEnabledMessageCompanion(transportState.ArtificialStackFrames, new Runnable() { // from class: io.grpc.okhttp.OkHttpServerStream$TransportState$$ExternalSyntheticLambda0
                @Override // java.lang.Runnable
                public final void run() {
                    OkHttpServerStream.TransportState transportState2 = this.ColorUtils;
                    List<Header> list2 = list;
                    synchronized (transportState2.IsEnabledMessage) {
                        transportState2.ColorUtilsCompanion.ColorUtilsCompanion(true, transportState2.WakelockPlusApiCompanion, list2);
                        if (!transportState2.Messages_gKt) {
                            transportState2.ColorUtilsCompanion.FlutterError(transportState2.WakelockPlusApiCompanion, ErrorCode.NO_ERROR);
                        }
                        transportState2.ToggleMessageCompanion.FlutterError(transportState2.WakelockPlusApiCompanion, true);
                        transportState2.ColorUtils();
                    }
                }
            });
        }

        static /* synthetic */ void FlutterError(TransportState transportState, Buffer buffer, boolean z) {
            if (transportState.ToggleMessage) {
                return;
            }
            transportState.WakelockPlusApiCompanionExternalSyntheticLambda1.IsEnabledMessage(false, transportState.ArtificialStackFrames, buffer, z);
        }

        static /* synthetic */ void IsEnabledMessage(TransportState transportState, List list) {
            transportState.ColorUtilsCompanion.ColorUtilsCompanion(false, transportState.WakelockPlusApiCompanion, list);
            ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = transportState.ColorUtilsCompanion;
            try {
                exceptionHandlingFrameWriter.FlutterError.ColorUtils();
            } catch (IOException e) {
                exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
            }
        }

        public TransportState(OkHttpServerTransport okHttpServerTransport, int i, int i2, StatsTraceContext statsTraceContext, Object obj, ExceptionHandlingFrameWriter exceptionHandlingFrameWriter, OutboundFlowController outboundFlowController, int i3, TransportTracer transportTracer, String str) {
            super(i2, statsTraceContext, transportTracer);
            this.ToggleMessage = false;
            this.ToggleMessageCompanion = (OkHttpServerTransport) Preconditions.checkNotNull(okHttpServerTransport, "transport");
            this.WakelockPlusApiCompanion = i;
            this.IsEnabledMessage = Preconditions.checkNotNull(obj, "lock");
            this.ColorUtilsCompanion = exceptionHandlingFrameWriter;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = outboundFlowController;
            this.WakelockPlusApiCompanioncodec2 = i3;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i3;
            this.WakelockPlusApi = i3;
            this.WakelockPlusApiCodec = PerfMark.ColorUtilsCompanion();
            this.ArtificialStackFrames = outboundFlowController.new StreamState(i, outboundFlowController.ColorUtils, (OutboundFlowController.Stream) Preconditions.checkNotNull(this, "stream"));
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public final void ColorUtilsCompanion(Throwable th) {
            IsEnabledMessageCompanion(ErrorCode.INTERNAL_ERROR, Status.FlutterError(th));
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public final void IsEnabledMessage(int i) {
            int i2 = this.WakelockPlusApiCompanionExternalSyntheticLambda0 - i;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2;
            float f = i2;
            int i3 = this.WakelockPlusApi;
            if (f <= i3 * 0.5f) {
                int i4 = i3 - i2;
                this.WakelockPlusApiCompanioncodec2 += i4;
                this.WakelockPlusApiCompanionExternalSyntheticLambda0 = i2 + i4;
                this.ColorUtilsCompanion.ColorUtils(this.WakelockPlusApiCompanion, i4);
                ExceptionHandlingFrameWriter exceptionHandlingFrameWriter = this.ColorUtilsCompanion;
                try {
                    exceptionHandlingFrameWriter.FlutterError.ColorUtils();
                } catch (IOException e) {
                    exceptionHandlingFrameWriter.IsEnabledMessageCompanion.ColorUtilsCompanion(e);
                }
            }
        }

        @Override // io.grpc.internal.ApplicationThreadDeframerListener.TransportExecutor
        public final void IsEnabledMessageCompanion(Runnable runnable) {
            synchronized (this.IsEnabledMessage) {
                runnable.run();
            }
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final void IsEnabledMessage(Buffer buffer, int i, boolean z) {
            synchronized (this.IsEnabledMessage) {
                PerfMark.IsEnabledMessageCompanion();
                if (z) {
                    this.Messages_gKt = true;
                }
                this.WakelockPlusApiCompanioncodec2 -= i;
                super.IsEnabledMessage(new OkHttpReadableBuffer(buffer), z);
            }
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final void IsEnabledMessage(Status status) {
            PerfMark.IsEnabledMessageCompanion();
            ColorUtils(status);
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final boolean WakelockPlusApi() {
            boolean z;
            synchronized (this.IsEnabledMessage) {
                z = this.Messages_gKt;
            }
            return z;
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final int Messages_gKt() {
            int i;
            synchronized (this.IsEnabledMessage) {
                i = this.WakelockPlusApiCompanioncodec2;
            }
            return i;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void IsEnabledMessageCompanion(ErrorCode errorCode, Status status) {
            if (this.ToggleMessage) {
                return;
            }
            this.ToggleMessage = true;
            this.ColorUtilsCompanion.FlutterError(this.WakelockPlusApiCompanion, errorCode);
            ColorUtils(status);
            this.ToggleMessageCompanion.FlutterError(this.WakelockPlusApiCompanion, true);
        }

        @Override // io.grpc.okhttp.OkHttpServerTransport.StreamState
        public final OutboundFlowController.StreamState ToggleMessage() {
            return this.ArtificialStackFrames;
        }
    }

    @Override // io.grpc.internal.AbstractServerStream
    public final /* bridge */ /* synthetic */ AbstractServerStream.Sink WakelockPlusApi() {
        return this.ColorUtilsCompanion;
    }

    @Override // io.grpc.internal.AbstractServerStream
    /* JADX INFO: renamed from: Messages_gKt */
    public final /* bridge */ /* synthetic */ AbstractServerStream.TransportState WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessage;
    }

    @Override // io.grpc.internal.AbstractServerStream, io.grpc.internal.AbstractStream
    public final /* bridge */ /* synthetic */ AbstractStream.TransportState WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessage;
    }

    @Override // io.grpc.internal.AbstractServerStream, io.grpc.internal.ServerStream
    public final String IsEnabledMessageCompanion() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // io.grpc.internal.AbstractServerStream, io.grpc.internal.ServerStream
    public final Attributes FlutterError() {
        return this.ColorUtils;
    }
}
