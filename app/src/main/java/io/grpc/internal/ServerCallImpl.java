package io.grpc.internal;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.MoreExecutors;
import io.grpc.Attributes;
import io.grpc.Codec;
import io.grpc.Compressor;
import io.grpc.CompressorRegistry;
import io.grpc.Context;
import io.grpc.DecompressorRegistry;
import io.grpc.InternalDecompressorRegistry;
import io.grpc.InternalStatus;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.ServerCall;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;
import io.grpc.internal.StreamListener;
import io.perfmark.PerfMark;
import io.perfmark.Tag;
import java.io.InputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes10.dex */
final class ServerCallImpl<ReqT, RespT> extends ServerCall<ReqT, RespT> {
    private static final Logger ColorUtils = Logger.getLogger(ServerCallImpl.class.getName());
    private boolean ArtificialStackFrames;
    private Compressor ColorUtilsCompanion;
    private boolean FlutterError;
    private volatile boolean IsEnabledMessage;
    final Context.CancellableContext IsEnabledMessageCompanion;
    private final CompressorRegistry Messages_gKt;
    private final byte[] ToggleMessage;
    private final DecompressorRegistry ToggleMessageCompanion;
    private final MethodDescriptor<ReqT, RespT> WakelockPlusApi;
    private final ServerStream WakelockPlusApiCodec;
    private boolean WakelockPlusApiCompanion;
    private CallTracer WakelockPlusApiCompanionExternalSyntheticLambda1;
    private final Tag WakelockPlusApiCompanioncodec2;

    static /* synthetic */ boolean IsEnabledMessageCompanion(ServerCallImpl serverCallImpl) {
        serverCallImpl.IsEnabledMessage = true;
        return true;
    }

    ServerCallImpl(ServerStream serverStream, MethodDescriptor<ReqT, RespT> methodDescriptor, Metadata metadata, Context.CancellableContext cancellableContext, DecompressorRegistry decompressorRegistry, CompressorRegistry compressorRegistry, CallTracer callTracer, Tag tag) {
        this.WakelockPlusApiCodec = serverStream;
        this.WakelockPlusApi = methodDescriptor;
        this.IsEnabledMessageCompanion = cancellableContext;
        this.ToggleMessage = (byte[]) metadata.IsEnabledMessage(GrpcUtil.WakelockPlusApiCompanionExternalSyntheticLambda1);
        this.ToggleMessageCompanion = decompressorRegistry;
        this.Messages_gKt = compressorRegistry;
        this.WakelockPlusApiCompanionExternalSyntheticLambda1 = callTracer;
        callTracer.FlutterError.FlutterError();
        callTracer.ColorUtils = callTracer.WakelockPlusApi.ColorUtils();
        this.WakelockPlusApiCompanioncodec2 = tag;
    }

    @Override // io.grpc.ServerCall
    public final void ColorUtils(int i) {
        PerfMark.WakelockPlusApi();
        try {
            this.WakelockPlusApiCodec.ColorUtils(i);
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    @Override // io.grpc.ServerCall
    public final void ColorUtilsCompanion(Metadata metadata) {
        PerfMark.WakelockPlusApi();
        try {
            Preconditions.checkState(!this.ArtificialStackFrames, "sendHeaders has already been called");
            Preconditions.checkState(!this.FlutterError, "call is closed");
            metadata.ColorUtils(GrpcUtil.IsEnabledMessageCompanion);
            metadata.ColorUtils(GrpcUtil.WakelockPlusApiCompanioncodec2);
            if (this.ColorUtilsCompanion == null || this.ToggleMessage == null || !GrpcUtil.FlutterError(GrpcUtil.ColorUtilsCompanion.split(new String(this.ToggleMessage, GrpcUtil.ICustomTabsCallbackDefault)), this.ColorUtilsCompanion.IsEnabledMessageCompanion())) {
                this.ColorUtilsCompanion = Codec.Identity.IsEnabledMessage;
            }
            metadata.FlutterError(GrpcUtil.WakelockPlusApiCompanioncodec2, this.ColorUtilsCompanion.IsEnabledMessageCompanion());
            this.WakelockPlusApiCodec.IsEnabledMessageCompanion(this.ColorUtilsCompanion);
            metadata.ColorUtils(GrpcUtil.WakelockPlusApiCompanionExternalSyntheticLambda1);
            byte[] bArrColorUtilsCompanion = InternalDecompressorRegistry.ColorUtilsCompanion(this.ToggleMessageCompanion);
            if (bArrColorUtilsCompanion.length != 0) {
                metadata.FlutterError(GrpcUtil.WakelockPlusApiCompanionExternalSyntheticLambda1, bArrColorUtilsCompanion);
            }
            this.ArtificialStackFrames = true;
            this.WakelockPlusApiCodec.ColorUtilsCompanion(metadata);
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    @Override // io.grpc.ServerCall
    public final void IsEnabledMessageCompanion(RespT respt) {
        PerfMark.WakelockPlusApi();
        try {
            Preconditions.checkState(this.ArtificialStackFrames, "sendHeaders has not been called");
            Preconditions.checkState(!this.FlutterError, "call is closed");
            MethodDescriptor.MethodType methodType = this.WakelockPlusApi.ToggleMessage;
            if ((methodType == MethodDescriptor.MethodType.UNARY || methodType == MethodDescriptor.MethodType.CLIENT_STREAMING) && this.WakelockPlusApiCompanion) {
                Status status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "Too many responses")) {
                    status = new Status(status.ICustomTabsCallbackStub, "Too many responses", status.ICustomTabsCallback);
                }
                FlutterError(status);
            } else {
                this.WakelockPlusApiCompanion = true;
                try {
                    this.WakelockPlusApiCodec.FlutterError(this.WakelockPlusApi.FlutterError.FlutterError(respt));
                    MethodDescriptor.MethodType methodType2 = this.WakelockPlusApi.ToggleMessage;
                    if (methodType2 != MethodDescriptor.MethodType.UNARY && methodType2 != MethodDescriptor.MethodType.CLIENT_STREAMING) {
                        this.WakelockPlusApiCodec.ColorUtils();
                    }
                } catch (Error e) {
                    Status status2 = Status.IsEnabledMessage;
                    if (!Objects.equal(status2.ICustomTabsServiceDefault, "Server sendMessage() failed with Error")) {
                        status2 = new Status(status2.ICustomTabsCallbackStub, "Server sendMessage() failed with Error", status2.ICustomTabsCallback);
                    }
                    ColorUtils(status2, new Metadata());
                    throw e;
                } catch (RuntimeException e2) {
                    ColorUtils(Status.FlutterError(e2), new Metadata());
                }
            }
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    @Override // io.grpc.ServerCall
    public final void ColorUtilsCompanion(boolean z) {
        this.WakelockPlusApiCodec.ColorUtils(z);
    }

    @Override // io.grpc.ServerCall
    public final void FlutterError(String str) {
        Preconditions.checkState(!this.ArtificialStackFrames, "sendHeaders has been called");
        Compressor compressor = this.Messages_gKt.FlutterError.get(str);
        this.ColorUtilsCompanion = compressor;
        Preconditions.checkArgument(compressor != null, "Unable to find compressor by name %s", str);
    }

    @Override // io.grpc.ServerCall
    public final boolean FlutterError() {
        if (this.FlutterError) {
            return false;
        }
        return this.WakelockPlusApiCodec.ColorUtilsCompanion();
    }

    @Override // io.grpc.ServerCall
    public final void ColorUtils(Status status, Metadata metadata) {
        MethodDescriptor.MethodType methodType;
        PerfMark.WakelockPlusApi();
        try {
            Preconditions.checkState(!this.FlutterError, "call already closed");
            try {
                this.FlutterError = true;
                if (Status.Code.OK != status.ICustomTabsCallbackStub || (!((methodType = this.WakelockPlusApi.ToggleMessage) == MethodDescriptor.MethodType.UNARY || methodType == MethodDescriptor.MethodType.CLIENT_STREAMING) || this.WakelockPlusApiCompanion)) {
                    this.WakelockPlusApiCodec.IsEnabledMessage(status, metadata);
                } else {
                    Status status2 = Status.WakelockPlusApi;
                    if (!Objects.equal(status2.ICustomTabsServiceDefault, "Completed without a response")) {
                        status2 = new Status(status2.ICustomTabsCallbackStub, "Completed without a response", status2.ICustomTabsCallback);
                    }
                    FlutterError(status2);
                    CallTracer callTracer = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                    if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                        callTracer.ColorUtilsCompanion.FlutterError();
                    } else {
                        callTracer.IsEnabledMessage.FlutterError();
                    }
                }
            } finally {
                CallTracer callTracer2 = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
                if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                    callTracer2.ColorUtilsCompanion.FlutterError();
                } else {
                    callTracer2.IsEnabledMessage.FlutterError();
                }
            }
        } finally {
            PerfMark.WakelockPlusApiCodec();
        }
    }

    @Override // io.grpc.ServerCall
    public final Attributes ColorUtils() {
        return this.WakelockPlusApiCodec.FlutterError();
    }

    @Override // io.grpc.ServerCall
    public final String IsEnabledMessageCompanion() {
        return this.WakelockPlusApiCodec.IsEnabledMessageCompanion();
    }

    private void FlutterError(Status status) {
        ColorUtils.log(Level.WARNING, "Cancelling the stream with status {0}", new Object[]{status});
        this.WakelockPlusApiCodec.IsEnabledMessage(status);
        CallTracer callTracer = this.WakelockPlusApiCompanionExternalSyntheticLambda1;
        if (Status.Code.OK == status.ICustomTabsCallbackStub) {
            callTracer.ColorUtilsCompanion.FlutterError();
        } else {
            callTracer.IsEnabledMessage.FlutterError();
        }
    }

    static final class ServerStreamListenerImpl<ReqT> implements ServerStreamListener {
        private final ServerCall.Listener<ReqT> ColorUtils;
        private final ServerCallImpl<ReqT, ?> ColorUtilsCompanion;
        private final Context.CancellableContext IsEnabledMessage;

        public ServerStreamListenerImpl(ServerCallImpl<ReqT, ?> serverCallImpl, ServerCall.Listener<ReqT> listener, Context.CancellableContext cancellableContext) {
            this.ColorUtilsCompanion = (ServerCallImpl) Preconditions.checkNotNull(serverCallImpl, "call");
            this.ColorUtils = (ServerCall.Listener) Preconditions.checkNotNull(listener, "listener must not be null");
            Context.CancellableContext cancellableContext2 = (Context.CancellableContext) Preconditions.checkNotNull(cancellableContext, "context");
            this.IsEnabledMessage = cancellableContext2;
            cancellableContext2.ColorUtilsCompanion(new Context.CancellationListener() { // from class: io.grpc.internal.ServerCallImpl.ServerStreamListenerImpl.1
                @Override // io.grpc.Context.CancellationListener
                public final void ColorUtils(Context context) {
                    if (context.ColorUtils() != null) {
                        ServerCallImpl.IsEnabledMessageCompanion(ServerStreamListenerImpl.this.ColorUtilsCompanion);
                    }
                }
            }, MoreExecutors.directExecutor());
        }

        @Override // io.grpc.internal.StreamListener
        public final void ColorUtils(StreamListener.MessageProducer messageProducer) {
            Tag unused = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
            PerfMark.WakelockPlusApi();
            try {
                if (((ServerCallImpl) this.ColorUtilsCompanion).IsEnabledMessage) {
                    GrpcUtil.ColorUtils(messageProducer);
                } else {
                    while (true) {
                        try {
                            InputStream inputStreamFlutterError = messageProducer.FlutterError();
                            if (inputStreamFlutterError == null) {
                                break;
                            }
                            try {
                                this.ColorUtils.FlutterError(((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApi.IsEnabledMessage.ColorUtils(inputStreamFlutterError));
                                inputStreamFlutterError.close();
                            } finally {
                            }
                        } catch (Throwable th) {
                            GrpcUtil.ColorUtils(messageProducer);
                            Throwables.throwIfUnchecked(th);
                            throw new RuntimeException(th);
                        }
                    }
                }
            } finally {
                Tag unused2 = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void IsEnabledMessageCompanion() {
            ServerCallImpl<ReqT, ?> serverCallImpl;
            Tag unused = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
            PerfMark.WakelockPlusApi();
            try {
                if (((ServerCallImpl) this.ColorUtilsCompanion).IsEnabledMessage) {
                    serverCallImpl = this.ColorUtilsCompanion;
                } else {
                    this.ColorUtils.IsEnabledMessageCompanion();
                    serverCallImpl = this.ColorUtilsCompanion;
                }
                Tag unused2 = ((ServerCallImpl) serverCallImpl).WakelockPlusApiCompanioncodec2;
                PerfMark.WakelockPlusApiCodec();
            } catch (Throwable th) {
                Tag unused3 = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
                PerfMark.WakelockPlusApiCodec();
                throw th;
            }
        }

        @Override // io.grpc.internal.ServerStreamListener
        public final void ColorUtils(Status status) {
            Tag unused = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
            PerfMark.WakelockPlusApi();
            StatusRuntimeException statusRuntimeExceptionIsEnabledMessageCompanion = null;
            try {
                try {
                    if (Status.Code.OK == status.ICustomTabsCallbackStub) {
                        this.ColorUtils.ColorUtils();
                    } else {
                        ServerCallImpl.IsEnabledMessageCompanion((ServerCallImpl) this.ColorUtilsCompanion);
                        this.ColorUtils.ColorUtilsCompanion();
                        Status status2 = Status.IsEnabledMessage;
                        if (!Objects.equal(status2.ICustomTabsServiceDefault, "RPC cancelled")) {
                            status2 = new Status(status2.ICustomTabsCallbackStub, "RPC cancelled", status2.ICustomTabsCallback);
                        }
                        statusRuntimeExceptionIsEnabledMessageCompanion = InternalStatus.IsEnabledMessageCompanion(status2);
                    }
                } finally {
                    this.IsEnabledMessage.ColorUtilsCompanion(null);
                }
            } finally {
                Tag unused2 = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
                PerfMark.WakelockPlusApiCodec();
            }
        }

        @Override // io.grpc.internal.StreamListener
        public final void FlutterError() {
            ServerCallImpl<ReqT, ?> serverCallImpl;
            Tag unused = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
            PerfMark.WakelockPlusApi();
            try {
                if (((ServerCallImpl) this.ColorUtilsCompanion).IsEnabledMessage) {
                    serverCallImpl = this.ColorUtilsCompanion;
                } else {
                    this.ColorUtils.FlutterError();
                    serverCallImpl = this.ColorUtilsCompanion;
                }
                Tag unused2 = ((ServerCallImpl) serverCallImpl).WakelockPlusApiCompanioncodec2;
                PerfMark.WakelockPlusApiCodec();
            } catch (Throwable th) {
                Tag unused3 = ((ServerCallImpl) this.ColorUtilsCompanion).WakelockPlusApiCompanioncodec2;
                PerfMark.WakelockPlusApiCodec();
                throw th;
            }
        }
    }

    @Override // io.grpc.ServerCall
    public final boolean IsEnabledMessage() {
        return this.IsEnabledMessage;
    }

    @Override // io.grpc.ServerCall
    public final MethodDescriptor<ReqT, RespT> Messages_gKt() {
        return this.WakelockPlusApi;
    }
}
