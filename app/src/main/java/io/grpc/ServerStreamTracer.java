package io.grpc;

import javax.annotation.Nullable;

/* JADX INFO: loaded from: classes10.dex */
public abstract class ServerStreamTracer extends StreamTracer {

    public static abstract class Factory {
        public abstract ServerStreamTracer IsEnabledMessageCompanion();
    }

    public static abstract class ServerCallInfo<ReqT, RespT> {
        public abstract MethodDescriptor<ReqT, RespT> ColorUtilsCompanion();

        public abstract Attributes FlutterError();

        @Nullable
        public abstract String IsEnabledMessageCompanion();
    }

    public static Context IsEnabledMessageCompanion(Context context) {
        return context;
    }

    @Deprecated
    public static final class ReadOnlyServerCall<ReqT, RespT> extends ForwardingServerCall<ReqT, RespT> {
        private final ServerCallInfo<ReqT, RespT> ColorUtils;

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final boolean FlutterError() {
            return false;
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final boolean IsEnabledMessage() {
            return false;
        }

        private ReadOnlyServerCall(ServerCallInfo<ReqT, RespT> serverCallInfo) {
            this.ColorUtils = serverCallInfo;
        }

        @Override // io.grpc.ServerCall
        public final MethodDescriptor<ReqT, RespT> Messages_gKt() {
            return this.ColorUtils.ColorUtilsCompanion();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final Attributes ColorUtils() {
            return this.ColorUtils.FlutterError();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall, io.grpc.ServerCall
        public final String IsEnabledMessageCompanion() {
            return this.ColorUtils.IsEnabledMessageCompanion();
        }

        @Override // io.grpc.ForwardingServerCall, io.grpc.PartialForwardingServerCall
        protected final ServerCall<ReqT, RespT> ColorUtilsCompanion() {
            throw new UnsupportedOperationException();
        }

        public static /* synthetic */ ReadOnlyServerCall ColorUtils(ServerCallInfo serverCallInfo) {
            return new ReadOnlyServerCall(serverCallInfo);
        }
    }
}
