package io.grpc.stub;

import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import io.grpc.Metadata;
import io.grpc.MethodDescriptor;
import io.grpc.ServerCall;
import io.grpc.ServerCallHandler;
import io.grpc.Status;
import io.grpc.StatusRuntimeException;

/* JADX INFO: loaded from: classes10.dex */
public final class ServerCalls {

    public interface BidiStreamingMethod<ReqT, RespT> extends StreamingRequestMethod<ReqT, RespT> {
    }

    public interface ClientStreamingMethod<ReqT, RespT> extends StreamingRequestMethod<ReqT, RespT> {
    }

    public interface ServerStreamingMethod<ReqT, RespT> extends UnaryRequestMethod<ReqT, RespT> {
    }

    interface StreamingRequestMethod<ReqT, RespT> {
        StreamObserver<ReqT> invoke(StreamObserver<RespT> streamObserver);
    }

    public interface UnaryMethod<ReqT, RespT> extends UnaryRequestMethod<ReqT, RespT> {
    }

    interface UnaryRequestMethod<ReqT, RespT> {
        void invoke(ReqT reqt, StreamObserver<RespT> streamObserver);
    }

    private ServerCalls() {
    }

    public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> IsEnabledMessageCompanion(UnaryMethod<ReqT, RespT> unaryMethod) {
        return new UnaryServerCallHandler(unaryMethod, false);
    }

    public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> ColorUtils(ServerStreamingMethod<ReqT, RespT> serverStreamingMethod) {
        return new UnaryServerCallHandler(serverStreamingMethod, true);
    }

    public static <ReqT, RespT> ServerCallHandler<ReqT, RespT> ColorUtilsCompanion(BidiStreamingMethod<ReqT, RespT> bidiStreamingMethod) {
        return new StreamingServerCallHandler(bidiStreamingMethod);
    }

    static final class UnaryServerCallHandler<ReqT, RespT> implements ServerCallHandler<ReqT, RespT> {
        private final UnaryRequestMethod<ReqT, RespT> ColorUtilsCompanion;
        private final boolean FlutterError;

        UnaryServerCallHandler(UnaryRequestMethod<ReqT, RespT> unaryRequestMethod, boolean z) {
            this.ColorUtilsCompanion = unaryRequestMethod;
            this.FlutterError = z;
        }

        @Override // io.grpc.ServerCallHandler
        public final ServerCall.Listener<ReqT> IsEnabledMessageCompanion(ServerCall<ReqT, RespT> serverCall, Metadata metadata) {
            MethodDescriptor.MethodType methodType = serverCall.Messages_gKt().ToggleMessage;
            Preconditions.checkArgument(methodType == MethodDescriptor.MethodType.UNARY || methodType == MethodDescriptor.MethodType.SERVER_STREAMING, "asyncUnaryRequestCall is only for clientSendsOneMessage methods");
            ServerCallStreamObserverImpl serverCallStreamObserverImpl = new ServerCallStreamObserverImpl(serverCall, this.FlutterError);
            serverCall.ColorUtils(2);
            return new UnaryServerCallListener(serverCallStreamObserverImpl, serverCall);
        }

        final class UnaryServerCallListener extends ServerCall.Listener<ReqT> {
            private final ServerCall<ReqT, RespT> ColorUtils;
            private ReqT ColorUtilsCompanion;
            private final ServerCallStreamObserverImpl<ReqT, RespT> FlutterError;
            private boolean IsEnabledMessage = true;
            private boolean ToggleMessageCompanion;

            UnaryServerCallListener(ServerCallStreamObserverImpl<ReqT, RespT> serverCallStreamObserverImpl, ServerCall<ReqT, RespT> serverCall) {
                this.ColorUtils = serverCall;
                this.FlutterError = serverCallStreamObserverImpl;
            }

            @Override // io.grpc.ServerCall.Listener
            public final void FlutterError(ReqT reqt) {
                if (this.ColorUtilsCompanion == null) {
                    this.ColorUtilsCompanion = reqt;
                    return;
                }
                ServerCall<ReqT, RespT> serverCall = this.ColorUtils;
                Status status = Status.WakelockPlusApi;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "Too many requests")) {
                    status = new Status(status.ICustomTabsCallbackStub, "Too many requests", status.ICustomTabsCallback);
                }
                serverCall.ColorUtils(status, new Metadata());
                this.IsEnabledMessage = false;
            }

            @Override // io.grpc.ServerCall.Listener
            public final void IsEnabledMessageCompanion() {
                if (this.IsEnabledMessage) {
                    if (this.ColorUtilsCompanion != null) {
                        UnaryServerCallHandler.this.ColorUtilsCompanion.invoke(this.ColorUtilsCompanion, this.FlutterError);
                        this.ColorUtilsCompanion = null;
                        ((ServerCallStreamObserverImpl) this.FlutterError).ToggleMessageCompanion = true;
                        if (this.ToggleMessageCompanion) {
                            this.ToggleMessageCompanion = true;
                            if (((ServerCallStreamObserverImpl) this.FlutterError).WakelockPlusApi != null) {
                                ((ServerCallStreamObserverImpl) this.FlutterError).WakelockPlusApi.run();
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    ServerCall<ReqT, RespT> serverCall = this.ColorUtils;
                    Status status = Status.WakelockPlusApi;
                    if (!Objects.equal(status.ICustomTabsServiceDefault, "Half-closed without a request")) {
                        status = new Status(status.ICustomTabsCallbackStub, "Half-closed without a request", status.ICustomTabsCallback);
                    }
                    serverCall.ColorUtils(status, new Metadata());
                }
            }

            @Override // io.grpc.ServerCall.Listener
            public final void ColorUtilsCompanion() {
                if (((ServerCallStreamObserverImpl) this.FlutterError).WakelockPlusApiCompanion == null) {
                    this.FlutterError.IsEnabledMessage = true;
                } else {
                    ((ServerCallStreamObserverImpl) this.FlutterError).WakelockPlusApiCompanion.run();
                }
            }

            @Override // io.grpc.ServerCall.Listener
            public final void FlutterError() {
                this.ToggleMessageCompanion = true;
                if (((ServerCallStreamObserverImpl) this.FlutterError).WakelockPlusApi != null) {
                    ((ServerCallStreamObserverImpl) this.FlutterError).WakelockPlusApi.run();
                }
            }

            @Override // io.grpc.ServerCall.Listener
            public final void ColorUtils() {
                if (((ServerCallStreamObserverImpl) this.FlutterError).ToggleMessage != null) {
                    ((ServerCallStreamObserverImpl) this.FlutterError).ToggleMessage.run();
                }
            }
        }
    }

    static final class StreamingServerCallHandler<ReqT, RespT> implements ServerCallHandler<ReqT, RespT> {
        private final StreamingRequestMethod<ReqT, RespT> ColorUtils;
        private final boolean IsEnabledMessage = true;

        StreamingServerCallHandler(StreamingRequestMethod<ReqT, RespT> streamingRequestMethod) {
            this.ColorUtils = streamingRequestMethod;
        }

        @Override // io.grpc.ServerCallHandler
        public final ServerCall.Listener<ReqT> IsEnabledMessageCompanion(ServerCall<ReqT, RespT> serverCall, Metadata metadata) {
            ServerCallStreamObserverImpl serverCallStreamObserverImpl = new ServerCallStreamObserverImpl(serverCall, this.IsEnabledMessage);
            StreamObserver<ReqT> streamObserverInvoke = this.ColorUtils.invoke(serverCallStreamObserverImpl);
            serverCallStreamObserverImpl.ToggleMessageCompanion = true;
            if (serverCallStreamObserverImpl.ColorUtilsCompanion) {
                serverCall.ColorUtils(1);
            }
            return new StreamingServerCallListener(streamObserverInvoke, serverCallStreamObserverImpl, serverCall);
        }

        final class StreamingServerCallListener extends ServerCall.Listener<ReqT> {
            private boolean ColorUtils = false;
            private final StreamObserver<ReqT> ColorUtilsCompanion;
            private final ServerCall<ReqT, RespT> IsEnabledMessage;
            private final ServerCallStreamObserverImpl<ReqT, RespT> IsEnabledMessageCompanion;

            StreamingServerCallListener(StreamObserver<ReqT> streamObserver, ServerCallStreamObserverImpl<ReqT, RespT> serverCallStreamObserverImpl, ServerCall<ReqT, RespT> serverCall) {
                this.ColorUtilsCompanion = streamObserver;
                this.IsEnabledMessageCompanion = serverCallStreamObserverImpl;
                this.IsEnabledMessage = serverCall;
            }

            @Override // io.grpc.ServerCall.Listener
            public final void FlutterError(ReqT reqt) {
                this.ColorUtilsCompanion.IsEnabledMessageCompanion(reqt);
                if (((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).ColorUtilsCompanion) {
                    this.IsEnabledMessage.ColorUtils(1);
                }
            }

            @Override // io.grpc.ServerCall.Listener
            public final void IsEnabledMessageCompanion() {
                this.ColorUtils = true;
                this.ColorUtilsCompanion.ColorUtils();
            }

            @Override // io.grpc.ServerCall.Listener
            public final void ColorUtilsCompanion() {
                if (((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).WakelockPlusApiCompanion == null) {
                    this.IsEnabledMessageCompanion.IsEnabledMessage = true;
                } else {
                    ((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).WakelockPlusApiCompanion.run();
                }
                if (this.ColorUtils) {
                    return;
                }
                StreamObserver<ReqT> streamObserver = this.ColorUtilsCompanion;
                Status status = Status.IsEnabledMessage;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "client cancelled")) {
                    status = new Status(status.ICustomTabsCallbackStub, "client cancelled", status.ICustomTabsCallback);
                }
                streamObserver.IsEnabledMessage(new StatusRuntimeException(status));
            }

            @Override // io.grpc.ServerCall.Listener
            public final void FlutterError() {
                if (((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).WakelockPlusApi != null) {
                    ((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).WakelockPlusApi.run();
                }
            }

            @Override // io.grpc.ServerCall.Listener
            public final void ColorUtils() {
                if (((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).ToggleMessage != null) {
                    ((ServerCallStreamObserverImpl) this.IsEnabledMessageCompanion).ToggleMessage.run();
                }
            }
        }
    }

    static final class ServerCallStreamObserverImpl<ReqT, RespT> extends ServerCallStreamObserver<RespT> {
        final ServerCall<ReqT, RespT> ColorUtils;
        volatile boolean IsEnabledMessage;
        private boolean Messages_gKt;
        private Runnable ToggleMessage;
        private boolean ToggleMessageCompanion;
        private Runnable WakelockPlusApi;
        private final boolean WakelockPlusApiCodec;
        private Runnable WakelockPlusApiCompanion;
        private boolean ColorUtilsCompanion = true;
        private boolean IsEnabledMessageCompanion = false;
        private boolean FlutterError = false;

        ServerCallStreamObserverImpl(ServerCall<ReqT, RespT> serverCall, boolean z) {
            this.ColorUtils = serverCall;
            this.WakelockPlusApiCodec = z;
        }

        @Override // io.grpc.stub.StreamObserver
        public final void IsEnabledMessageCompanion(RespT respt) {
            if (this.IsEnabledMessage && this.WakelockPlusApiCodec) {
                Status status = Status.IsEnabledMessage;
                if (!Objects.equal(status.ICustomTabsServiceDefault, "call already cancelled. Use ServerCallStreamObserver.setOnCancelHandler() to disable this exception")) {
                    status = new Status(status.ICustomTabsCallbackStub, "call already cancelled. Use ServerCallStreamObserver.setOnCancelHandler() to disable this exception", status.ICustomTabsCallback);
                }
                throw new StatusRuntimeException(status);
            }
            Preconditions.checkState(!this.IsEnabledMessageCompanion, "Stream was terminated by error, no further calls are allowed");
            Preconditions.checkState(!this.FlutterError, "Stream is already completed, no further calls are allowed");
            if (!this.Messages_gKt) {
                this.ColorUtils.ColorUtilsCompanion(new Metadata());
                this.Messages_gKt = true;
            }
            this.ColorUtils.IsEnabledMessageCompanion(respt);
        }

        @Override // io.grpc.stub.StreamObserver
        public final void IsEnabledMessage(Throwable th) {
            Metadata metadataIsEnabledMessage = Status.IsEnabledMessage(th);
            if (metadataIsEnabledMessage == null) {
                metadataIsEnabledMessage = new Metadata();
            }
            this.ColorUtils.ColorUtils(Status.FlutterError(th), metadataIsEnabledMessage);
            this.IsEnabledMessageCompanion = true;
        }

        @Override // io.grpc.stub.StreamObserver
        public final void ColorUtils() {
            this.ColorUtils.ColorUtils(Status.WakelockPlusApiCompanioncodec2, new Metadata());
            this.FlutterError = true;
        }

        @Override // io.grpc.stub.CallStreamObserver
        public final boolean FlutterError() {
            return this.ColorUtils.FlutterError();
        }
    }

    public static void ColorUtils(MethodDescriptor<?, ?> methodDescriptor, StreamObserver<?> streamObserver) {
        Preconditions.checkNotNull(methodDescriptor, "methodDescriptor");
        Preconditions.checkNotNull(streamObserver, "responseObserver");
        Status status = Status._CREATION;
        String str = String.format("Method %s is unimplemented", methodDescriptor.ColorUtils);
        if (!Objects.equal(status.ICustomTabsServiceDefault, str)) {
            status = new Status(status.ICustomTabsCallbackStub, str, status.ICustomTabsCallback);
        }
        streamObserver.IsEnabledMessage(new StatusRuntimeException(status));
    }

    public static <ReqT> StreamObserver<ReqT> ColorUtilsCompanion(MethodDescriptor<?, ?> methodDescriptor, StreamObserver<?> streamObserver) {
        ColorUtils(methodDescriptor, streamObserver);
        return new NoopStreamObserver();
    }

    static class NoopStreamObserver<V> implements StreamObserver<V> {
        @Override // io.grpc.stub.StreamObserver
        public final void ColorUtils() {
        }

        @Override // io.grpc.stub.StreamObserver
        public final void IsEnabledMessage(Throwable th) {
        }

        @Override // io.grpc.stub.StreamObserver
        public final void IsEnabledMessageCompanion(V v) {
        }

        NoopStreamObserver() {
        }
    }
}
