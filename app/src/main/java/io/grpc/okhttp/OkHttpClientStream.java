package io.grpc.okhttp;

import com.dynatrace.android.agent.Global;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.io.BaseEncoding;
import io.grpc.Attributes;
import io.grpc.CallOptions;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.Status;
import io.grpc.internal.AbstractClientStream;
import io.grpc.internal.AbstractStream;
import io.grpc.internal.ClientStreamListener;
import io.grpc.internal.Http2ClientStreamTransportState;
import io.grpc.internal.StatsTraceContext;
import io.grpc.internal.TransportTracer;
import io.grpc.internal.WritableBuffer;
import io.grpc.okhttp.OutboundFlowController;
import io.grpc.okhttp.OutboundFlowController.StreamState;
import io.grpc.okhttp.internal.framed.ErrorCode;
import io.grpc.okhttp.internal.framed.Header;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import java.io.EOFException;
import java.util.List;
import okio.Buffer;

/* JADX INFO: loaded from: classes5.dex */
class OkHttpClientStream extends AbstractClientStream {
    private static final Buffer FlutterError = new Buffer();
    final MethodDescriptor<?, ?> ColorUtilsCompanion;
    boolean IsEnabledMessage;
    final TransportState IsEnabledMessageCompanion;
    private String Messages_gKt;
    private final StatsTraceContext ToggleMessage;
    private final Sink ToggleMessageCompanion;
    private final String WakelockPlusApi;
    private final Attributes WakelockPlusApiCompanion;

    static /* synthetic */ boolean IsEnabledMessage(OkHttpClientStream okHttpClientStream) {
        okHttpClientStream.IsEnabledMessage = true;
        return true;
    }

    OkHttpClientStream(MethodDescriptor<?, ?> methodDescriptor, Metadata metadata, ExceptionHandlingFrameWriter exceptionHandlingFrameWriter, OkHttpClientTransport okHttpClientTransport, OutboundFlowController outboundFlowController, Object obj, int i, int i2, String str, String str2, StatsTraceContext statsTraceContext, TransportTracer transportTracer, CallOptions callOptions, boolean z) {
        super(new OkHttpWritableBufferAllocator(), statsTraceContext, transportTracer, metadata, callOptions, z && methodDescriptor.ColorUtilsCompanion);
        this.ToggleMessageCompanion = new Sink();
        this.IsEnabledMessage = false;
        this.ToggleMessage = (StatsTraceContext) Preconditions.checkNotNull(statsTraceContext, "statsTraceCtx");
        this.ColorUtilsCompanion = methodDescriptor;
        this.Messages_gKt = str;
        this.WakelockPlusApi = str2;
        this.WakelockPlusApiCompanion = okHttpClientTransport.IsEnabledMessageCompanion;
        this.IsEnabledMessageCompanion = new TransportState(i, statsTraceContext, obj, exceptionHandlingFrameWriter, outboundFlowController, okHttpClientTransport, i2, methodDescriptor.ColorUtils);
    }

    @Override // io.grpc.internal.ClientStream
    public final void ColorUtilsCompanion(String str) {
        this.Messages_gKt = (String) Preconditions.checkNotNull(str, "authority");
    }

    class Sink implements AbstractClientStream.Sink {
        Sink() {
        }

        @Override // io.grpc.internal.AbstractClientStream.Sink
        public final void ColorUtilsCompanion(Metadata metadata, byte[] bArr) {
            PerfMark.ToggleMessageCompanion();
            StringBuilder sb = new StringBuilder("/");
            sb.append(OkHttpClientStream.this.ColorUtilsCompanion.ColorUtils);
            String string = sb.toString();
            if (bArr != null) {
                OkHttpClientStream.IsEnabledMessage(OkHttpClientStream.this);
                StringBuilder sb2 = new StringBuilder();
                sb2.append(string);
                sb2.append(Global.QUESTION);
                sb2.append(BaseEncoding.base64().encode(bArr));
                string = sb2.toString();
            }
            try {
                synchronized (OkHttpClientStream.this.IsEnabledMessageCompanion.WakelockPlusApiCodec) {
                    TransportState.ColorUtils(OkHttpClientStream.this.IsEnabledMessageCompanion, metadata, string);
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }

        @Override // io.grpc.internal.AbstractClientStream.Sink
        public final void IsEnabledMessage(WritableBuffer writableBuffer, boolean z, boolean z2, int i) {
            Buffer buffer;
            PerfMark.ToggleMessageCompanion();
            if (writableBuffer != null) {
                buffer = ((OkHttpWritableBuffer) writableBuffer).ColorUtilsCompanion;
                int i2 = (int) buffer.size;
                if (i2 > 0) {
                    OkHttpClientStream.this.IsEnabledMessageCompanion(i2);
                }
            } else {
                buffer = OkHttpClientStream.FlutterError;
            }
            try {
                synchronized (OkHttpClientStream.this.IsEnabledMessageCompanion.WakelockPlusApiCodec) {
                    TransportState.IsEnabledMessageCompanion(OkHttpClientStream.this.IsEnabledMessageCompanion, buffer, z, z2);
                    TransportTracer transportTracerWakelockPlusApi = OkHttpClientStream.this.WakelockPlusApi();
                    if (i != 0) {
                        transportTracerWakelockPlusApi.ToggleMessageCompanion += (long) i;
                        transportTracerWakelockPlusApi.ColorUtilsCompanion = transportTracerWakelockPlusApi.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
                    }
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }

        @Override // io.grpc.internal.AbstractClientStream.Sink
        public final void ColorUtilsCompanion(Status status) {
            PerfMark.ToggleMessageCompanion();
            try {
                synchronized (OkHttpClientStream.this.IsEnabledMessageCompanion.WakelockPlusApiCodec) {
                    OkHttpClientStream.this.IsEnabledMessageCompanion.ColorUtils(status, true, (Metadata) null);
                }
            } finally {
                PerfMark.WakelockPlusApiCompanion();
            }
        }
    }

    class TransportState extends Http2ClientStreamTransportState implements OutboundFlowController.Stream {
        private final ExceptionHandlingFrameWriter ArtificialStackFrames;
        private int CoroutineDebuggingKt;
        private Buffer ICustomTabsCallback;
        private final OkHttpClientTransport ICustomTabsCallbackDefault;
        private int ICustomTabsServiceDefault;
        int IsEnabledMessage;
        private boolean ToggleMessage;
        final Tag ToggleMessageCompanion;
        private boolean WakelockPlusApi;
        private final Object WakelockPlusApiCodec;
        private boolean WakelockPlusApiCompanion;
        private final OutboundFlowController WakelockPlusApiCompanionExternalSyntheticLambda0;
        private OutboundFlowController.StreamState WakelockPlusApiCompanionExternalSyntheticLambda1;
        private final int WakelockPlusApiCompanioncodec2;
        private boolean _BOUNDARY;
        private List<Header> _CREATION;

        static /* synthetic */ void ColorUtils(TransportState transportState, Metadata metadata, String str) {
            transportState._CREATION = Headers.FlutterError(metadata, str, OkHttpClientStream.this.Messages_gKt, OkHttpClientStream.this.WakelockPlusApi, OkHttpClientStream.this.IsEnabledMessage, transportState.ICustomTabsCallbackDefault.WakelockPlusApiCompanionExternalSyntheticLambda1 == null);
            OkHttpClientTransport okHttpClientTransport = transportState.ICustomTabsCallbackDefault;
            OkHttpClientStream okHttpClientStream = OkHttpClientStream.this;
            if (okHttpClientTransport.ToggleMessageCompanion != null) {
                okHttpClientStream.IsEnabledMessageCompanion.FlutterError(okHttpClientTransport.ToggleMessageCompanion, ClientStreamListener.RpcProgress.MISCARRIED, true, new Metadata());
            } else if (okHttpClientTransport.ICustomTabsCallbackDefault.size() >= okHttpClientTransport.ArtificialStackFrames) {
                okHttpClientTransport.WakelockPlusApiCodec.add(okHttpClientStream);
                okHttpClientTransport.IsEnabledMessageCompanion(okHttpClientStream);
            } else {
                okHttpClientTransport.FlutterError(okHttpClientStream);
            }
        }

        static /* synthetic */ void IsEnabledMessageCompanion(TransportState transportState, Buffer buffer, boolean z, boolean z2) {
            if (transportState.WakelockPlusApiCompanion) {
                return;
            }
            if (transportState.WakelockPlusApi) {
                transportState.ICustomTabsCallback.write(buffer, (int) buffer.size);
                transportState._BOUNDARY |= z;
                transportState.ToggleMessage |= z2;
            } else {
                Preconditions.checkState(transportState.IsEnabledMessage != -1, "streamId should be set");
                transportState.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(z, transportState.WakelockPlusApiCompanionExternalSyntheticLambda1, buffer, z2);
            }
        }

        public TransportState(int i, StatsTraceContext statsTraceContext, Object obj, ExceptionHandlingFrameWriter exceptionHandlingFrameWriter, OutboundFlowController outboundFlowController, OkHttpClientTransport okHttpClientTransport, int i2, String str) {
            super(i, statsTraceContext, OkHttpClientStream.this.WakelockPlusApi());
            this.ICustomTabsCallback = new Buffer();
            this._BOUNDARY = false;
            this.ToggleMessage = false;
            this.WakelockPlusApiCompanion = false;
            this.WakelockPlusApi = true;
            this.IsEnabledMessage = -1;
            this.WakelockPlusApiCodec = Preconditions.checkNotNull(obj, "lock");
            this.ArtificialStackFrames = exceptionHandlingFrameWriter;
            this.WakelockPlusApiCompanionExternalSyntheticLambda0 = outboundFlowController;
            this.ICustomTabsCallbackDefault = okHttpClientTransport;
            this.ICustomTabsServiceDefault = i2;
            this.CoroutineDebuggingKt = i2;
            this.WakelockPlusApiCompanioncodec2 = i2;
            this.ToggleMessageCompanion = PerfMark.ColorUtilsCompanion();
        }

        public final void IsEnabledMessageCompanion(int i) {
            Preconditions.checkState(this.IsEnabledMessage == -1, "the stream has been started with id %s", i);
            this.IsEnabledMessage = i;
            OutboundFlowController outboundFlowController = this.WakelockPlusApiCompanionExternalSyntheticLambda0;
            this.WakelockPlusApiCompanionExternalSyntheticLambda1 = outboundFlowController.new StreamState(i, outboundFlowController.ColorUtils, (OutboundFlowController.Stream) Preconditions.checkNotNull(this, "stream"));
            OkHttpClientStream.this.IsEnabledMessageCompanion.ColorUtilsCompanion();
            if (this.WakelockPlusApi) {
                this.ArtificialStackFrames.ColorUtils(OkHttpClientStream.this.IsEnabledMessage, false, this.IsEnabledMessage, 0, this._CREATION);
                StatsTraceContext unused = OkHttpClientStream.this.ToggleMessage;
                this._CREATION = null;
                if (this.ICustomTabsCallback.size > 0) {
                    this.WakelockPlusApiCompanionExternalSyntheticLambda0.IsEnabledMessage(this._BOUNDARY, this.WakelockPlusApiCompanionExternalSyntheticLambda1, this.ICustomTabsCallback, this.ToggleMessage);
                }
                this.WakelockPlusApi = false;
            }
        }

        @Override // io.grpc.internal.AbstractStream.TransportState
        public final void ColorUtilsCompanion() {
            super.ColorUtilsCompanion();
            TransportTracer transportTracerFlutterError = FlutterError();
            transportTracerFlutterError.ToggleMessage++;
            transportTracerFlutterError.ColorUtils = transportTracerFlutterError.WakelockPlusApiCompanionExternalSyntheticLambda1.ColorUtils();
        }

        @Override // io.grpc.internal.Http2ClientStreamTransportState
        public final void FlutterError(Status status, boolean z, Metadata metadata) throws EOFException {
            ColorUtils(status, false, metadata);
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public final void ColorUtilsCompanion(Throwable th) throws EOFException {
            ColorUtils(Status.FlutterError(th), true, new Metadata());
        }

        @Override // io.grpc.internal.ApplicationThreadDeframerListener.TransportExecutor
        public final void IsEnabledMessageCompanion(Runnable runnable) {
            synchronized (this.WakelockPlusApiCodec) {
                runnable.run();
            }
        }

        public final void IsEnabledMessage(List<Header> list, boolean z) {
            if (z) {
                FlutterError(Utils.ColorUtils(list));
            } else {
                IsEnabledMessageCompanion(Utils.IsEnabledMessageCompanion(list));
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void ColorUtils(Status status, boolean z, Metadata metadata) throws EOFException {
            if (this.WakelockPlusApiCompanion) {
                return;
            }
            this.WakelockPlusApiCompanion = true;
            if (!this.WakelockPlusApi) {
                this.ICustomTabsCallbackDefault.ColorUtilsCompanion(this.IsEnabledMessage, status, ClientStreamListener.RpcProgress.PROCESSED, z, ErrorCode.CANCEL, metadata);
                return;
            }
            OkHttpClientTransport okHttpClientTransport = this.ICustomTabsCallbackDefault;
            OkHttpClientStream okHttpClientStream = OkHttpClientStream.this;
            okHttpClientTransport.WakelockPlusApiCodec.remove(okHttpClientStream);
            okHttpClientTransport.ColorUtils(okHttpClientStream);
            this._CREATION = null;
            Buffer buffer = this.ICustomTabsCallback;
            buffer.WakelockPlusApiCompanion(buffer.size);
            this.WakelockPlusApi = false;
            if (metadata == null) {
                metadata = new Metadata();
            }
            IsEnabledMessage(status, true, metadata);
        }

        final OutboundFlowController.StreamState ColorUtils() {
            OutboundFlowController.StreamState streamState;
            synchronized (this.WakelockPlusApiCodec) {
                streamState = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
            }
            return streamState;
        }

        @Override // io.grpc.internal.MessageDeframer.Listener
        public final void IsEnabledMessage(int i) {
            int i2 = this.CoroutineDebuggingKt - i;
            this.CoroutineDebuggingKt = i2;
            float f = i2;
            int i3 = this.WakelockPlusApiCompanioncodec2;
            if (f <= i3 * 0.5f) {
                int i4 = i3 - i2;
                this.ICustomTabsServiceDefault += i4;
                this.CoroutineDebuggingKt = i2 + i4;
                this.ArtificialStackFrames.ColorUtils(this.IsEnabledMessage, i4);
            }
        }

        @Override // io.grpc.internal.Http2ClientStreamTransportState, io.grpc.internal.AbstractClientStream.TransportState, io.grpc.internal.MessageDeframer.Listener
        public final void ColorUtilsCompanion(boolean z) {
            if (!((AbstractClientStream.TransportState) this).ColorUtilsCompanion) {
                this.ICustomTabsCallbackDefault.ColorUtilsCompanion(this.IsEnabledMessage, null, ClientStreamListener.RpcProgress.PROCESSED, false, ErrorCode.CANCEL, null);
            } else {
                this.ICustomTabsCallbackDefault.ColorUtilsCompanion(this.IsEnabledMessage, null, ClientStreamListener.RpcProgress.PROCESSED, false, null, null);
            }
            super.ColorUtilsCompanion(z);
        }

        public final void IsEnabledMessageCompanion(Buffer buffer, boolean z) {
            int i = this.ICustomTabsServiceDefault - ((int) buffer.size);
            this.ICustomTabsServiceDefault = i;
            if (i < 0) {
                this.ArtificialStackFrames.FlutterError(this.IsEnabledMessage, ErrorCode.FLOW_CONTROL_ERROR);
                OkHttpClientTransport okHttpClientTransport = this.ICustomTabsCallbackDefault;
                int i2 = this.IsEnabledMessage;
                Status status = Status.WakelockPlusApi;
                okHttpClientTransport.ColorUtilsCompanion(i2, Objects.equal(status.ICustomTabsServiceDefault, "Received data size exceeded our receiving window size") ? status : new Status(status.ICustomTabsCallbackStub, "Received data size exceeded our receiving window size", status.ICustomTabsCallback), ClientStreamListener.RpcProgress.PROCESSED, false, null, null);
                return;
            }
            super.FlutterError(new OkHttpReadableBuffer(buffer), z);
        }
    }

    @Override // io.grpc.internal.AbstractClientStream
    public final /* bridge */ /* synthetic */ AbstractClientStream.Sink Messages_gKt() {
        return this.ToggleMessageCompanion;
    }

    @Override // io.grpc.internal.AbstractClientStream
    /* JADX INFO: renamed from: ToggleMessageCompanion */
    public final /* bridge */ /* synthetic */ AbstractClientStream.TransportState WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // io.grpc.internal.AbstractClientStream, io.grpc.internal.AbstractStream
    public final /* bridge */ /* synthetic */ AbstractStream.TransportState WakelockPlusApiCompanionExternalSyntheticLambda0() {
        return this.IsEnabledMessageCompanion;
    }

    @Override // io.grpc.internal.ClientStream
    public final Attributes FlutterError() {
        return this.WakelockPlusApiCompanion;
    }
}
